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

    }
}