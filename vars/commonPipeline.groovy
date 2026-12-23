def call(String repoUrl, String branchName) {
    pipeline {
        agent any

        tools {
            maven 'Maven3'
            jdk 'JDK21'
        }

        stages {
            stage('Git Checkout') {
                steps {
                    git branch: branchName, url: repoUrl
                }
            }

            stage('Maven Build') {
                steps {
                    sh 'mvn clean package -DskipTests'
                }
            }

            stage('Unit Testing') {
                steps {
                    sh 'mvn test'
                }
            }
        }

        post {
            success {
                echo 'CI Pipeline Completed Successfully'
            }
            failure {
                echo 'CI Pipeline Failed'
            }
        }
    }
}
