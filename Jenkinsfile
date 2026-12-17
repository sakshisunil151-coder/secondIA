pipeline {
    agent any

    tools {
        maven 'Maven-3.9.16'
        jdk 'JDK-25.0.2'
    }

    environment {
        DOCKER_BIN = 'C:\\Users\\Student-A\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin'
        DOCKER_IMAGE = 'sakshisunil1/second-ia-app'
        DOCKER_CREDS = credentials('dockerhub-creds')
        SONAR_PROJECT_KEY = 'second-ia'
        SONAR_PROJECT_NAME = 'second-IA'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Tool Versions') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
                bat '"%DOCKER_BIN%\\docker.exe" --version'
            }
        }

        stage('Maven Clean & Build') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=%SONAR_PROJECT_KEY% -Dsonar.projectName=%SONAR_PROJECT_NAME%'
                }
            }
        }

        stage('Docker Build') {
            steps {
                withEnv(["PATH+DOCKER=${env.DOCKER_BIN}"]) {
                    bat '"%DOCKER_BIN%\\docker.exe" build -t %DOCKER_IMAGE%:%BUILD_NUMBER% -t %DOCKER_IMAGE%:latest .'
                }
            }
        }

        stage('Docker Hub Push') {
            steps {
                withEnv(["PATH+DOCKER=${env.DOCKER_BIN}"]) {
                    bat '<nul set /p="%DOCKER_CREDS_PSW%"| "%DOCKER_BIN%\\docker.exe" login -u %DOCKER_CREDS_USR% --password-stdin'
                    bat '"%DOCKER_BIN%\\docker.exe" push %DOCKER_IMAGE%:%BUILD_NUMBER%'
                    bat '"%DOCKER_BIN%\\docker.exe" push %DOCKER_IMAGE%:latest'
                }
            }
        }
    }

    post {
        always {
            bat '"%DOCKER_BIN%\\docker.exe" logout || exit /b 0'
        }
    }
}

