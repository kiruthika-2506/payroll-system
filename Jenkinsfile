pipeline {
    agent any

    environment {
        IMAGE_NAME = "payroll-system"
        IMAGE_TAG = "v1"
    }

    tools {
        maven "Maven3"
        jdk "JDK17"
    }

    stages {

        stage('Checkout Code') {
            steps {
                git url: 'https://github.com/kiruthika-2506/payroll-system', branch: 'main'
            }
        }

        stage('Build Project') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Run JUnit Tests') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t %IMAGE_NAME%:%IMAGE_TAG% .'
            }
        }

        stage('List Docker Images') {
            steps {
                bat 'docker images'
            }
        }

        stage('Deploy to Kubernetes') {
            steps {
                bat 'kubectl apply -f deployment.yaml'
                bat 'kubectl apply -f service.yaml'
            }
        }
    }

    post {
        success {
            echo '✅ Pipeline executed successfully!'
        }

        failure {
            echo '❌ Pipeline failed. Check logs.'
        }
    }
}