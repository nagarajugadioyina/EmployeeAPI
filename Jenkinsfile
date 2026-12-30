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
            credentialsId: 'dockerhub-credentials',
            usernameVariable: 'DOCKER_USER',
            passwordVariable: 'DOCKER_PASS'
        )]) {
            bat 'echo %DOCKER_PASS%| docker login --username %DOCKER_USER% --password-stdin'
            bat 'docker push nagarajugadiboyina/employeeapi:latest'
            bat 'docker logout'
        }
    }
}
stage('Deploy') {
    steps {
        script {
            def status = bat(
                returnStatus: true,
                script: 'docker rm -f employeeapi-container'
            )

            if (status != 0) {
                echo 'No existing container to remove.'
            }
        }

        bat 'docker pull nagarajugadiboyina/employeeapi:latest'

        bat 'docker run -d --restart unless-stopped --name employeeapi-container -p 8082:8080 nagarajugadiboyina/employeeapi:latest'
    }
}

    }
}
