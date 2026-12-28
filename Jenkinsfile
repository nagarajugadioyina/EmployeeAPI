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
                echo 'Building EmployeeAPI project...'
                bat 'mvn clean package -DskipTests'
            }
        }

    }
}