pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'GitHub repository connected!'
            }
        }

        stage('Build') {
            steps {
                echo 'Building EmployeeAPI...'
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Docker Check') {
            steps {
                bat 'docker --version'
                bat 'docker ps'
            }
        }
        stage('Docker Build') {
    steps {
        bat 'docker build -t nagarajugadiboyina/employeeapi:latest .'
    }
}

stage('Docker Hub Push') {
    steps {
        withCredentials([usernamePassword(
            credentialsId: 'dockerhub-creds',
            usernameVariable: 'DOCKER_USER',
            passwordVariable: 'DOCKER_PASS'
        )]) {
            bat 'powershell -NoProfile -NonInteractive -Command "$env:DOCKER_PASS | docker login --username $env:DOCKER_USER --password-stdin"'
            bat 'docker push nagarajugadiboyina/employeeapi:latest'
            bat 'docker logout'
        }
    }
}

    }
}