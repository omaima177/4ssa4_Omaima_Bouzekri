pipeline {
    agent any

    environment {
        LOCAL_IMAGE = 'bouzekriomaima_4ssa4_gestionprojets'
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
                    sh 'docker build -t $LOCAL_IMAGE:$BUILD_NUMBER -t $LOCAL_IMAGE:latest .'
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
                        docker tag $LOCAL_IMAGE:$BUILD_NUMBER $DH_USER/$LOCAL_IMAGE:$BUILD_NUMBER
                        docker tag $LOCAL_IMAGE:latest $DH_USER/$LOCAL_IMAGE:latest
                        docker push $DH_USER/$LOCAL_IMAGE:$BUILD_NUMBER
                        docker push $DH_USER/$LOCAL_IMAGE:latest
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
