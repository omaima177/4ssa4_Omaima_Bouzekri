pipeline {
    agent any

    environment {
        BACK_IMAGE  = 'bouzekriomaima_4ssa4_gestionprojets'
        FRONT_IMAGE = 'bouzekriomaima_4ssa4_gestionprojetsfront'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                dir('backend') {
                    sh 'mvn clean package -DskipTests'
                }
            }
        }

        stage('Tests') {
            steps {
                dir('backend') {
                    sh 'mvn test'
                }
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'backend/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Docker Build') {
            steps {
                dir('backend') {
                    sh 'docker build -t $BACK_IMAGE:$BUILD_NUMBER -t $BACK_IMAGE:latest .'
                }
            }
        }

        stage('Docker Build Frontend') {
            steps {
                dir('frontend') {
                    sh 'docker build -t $FRONT_IMAGE:$BUILD_NUMBER -t $FRONT_IMAGE:latest .'
                }
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                                                  usernameVariable: 'DH_USER',
                                                  passwordVariable: 'DH_PASS')]) {
                    sh '''
                        echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin
                        docker tag $BACK_IMAGE:$BUILD_NUMBER $DH_USER/$BACK_IMAGE:$BUILD_NUMBER
                        docker tag $BACK_IMAGE:latest $DH_USER/$BACK_IMAGE:latest
                        docker push $DH_USER/$BACK_IMAGE:$BUILD_NUMBER
                        docker push $DH_USER/$BACK_IMAGE:latest
                    '''
                }
            }
        }

        stage('Docker Push Frontend') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                                                  usernameVariable: 'DH_USER',
                                                  passwordVariable: 'DH_PASS')]) {
                    sh '''
                        echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin
                        docker tag $FRONT_IMAGE:$BUILD_NUMBER $DH_USER/$FRONT_IMAGE:$BUILD_NUMBER
                        docker tag $FRONT_IMAGE:latest $DH_USER/$FRONT_IMAGE:latest
                        docker push $DH_USER/$FRONT_IMAGE:$BUILD_NUMBER
                        docker push $DH_USER/$FRONT_IMAGE:latest
                    '''
                }
            }
        }
    }

    post {
        always {
            sh 'docker logout || true'
        }
    }
}
