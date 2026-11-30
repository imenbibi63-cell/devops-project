pipeline {
    agent any

    // Nom de l'installation Maven dans Jenkins -> Administrer Jenkins -> Tools
    tools {
        maven 'M2_HOME'
    }

    stages {
        stage('GIT') {
            steps {
               git branch: 'main', url: 'https://github.com/imenbibi63-cell/devops-project.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Tests') {
            steps {
                // Lance les tests + genere le rapport JaCoCo (target/site/jacoco/jacoco.xml)
                sh 'mvn test'
            }
        }

        stage('SonarQube') {
            steps {
                // 'sonarqube' = nom du serveur dans Administrer Jenkins -> System
                withSonarQubeEnv('sonarqube') {
                    sh 'mvn sonar:sonar'
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }
    }
}
