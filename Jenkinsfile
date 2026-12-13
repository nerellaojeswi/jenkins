pipeline {
    agent any

    // Names must match Manage Jenkins > Tools
    tools {
        maven 'Maven3'
        jdk   'JDK17'
    }

    environment {
        IMAGE_NAME = 'console-docker-demo'
        IMAGE_TAG  = "${env.BUILD_NUMBER}"
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Maven Build & Test') {
            steps {
                bat 'mvn -B clean package'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker version'
                bat 'docker build -t ${IMAGE_NAME}:${IMAGE_TAG} -t ${IMAGE_NAME}:latest .'
            }
        }

        stage('Docker Run') {
            steps {
                // --rm removes the container after it finishes; output shows in Console Output
                bat 'docker run --rm ${IMAGE_NAME}:${IMAGE_TAG}'
            }
        }
    }

    post {
        always {
            bat 'docker image ls ${IMAGE_NAME} || true'
        }
        success { echo 'Pipeline finished: Git -> Maven -> Docker all OK!' }
        failure { echo 'Pipeline failed - check the stage logs above.' }
    }
}
