
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/Ahmedchebbi0/4fintech3ChebbiAhmed-.git'
            }
        }

        stage('Tests et couverture JaCoCo') {
            steps {
                dir('backend') {
                    withCredentials([string(credentialsId: 'mysql-root-password', variable: 'DB_PASSWORD')]) {
                        withEnv(['SPRING_DATASOURCE_URL=jdbc:mysql://mysql-devops:3306/test_db?createDatabaseIfNotExist=true']) {
                            sh 'chmod +x mvnw'
                            sh './mvnw clean verify'
                        }
                    }
                }
            }
        }

        stage('Analyse SonarQube') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube') {
                        sh '''
                            ./mvnw sonar:sonar \
                            -Dsonar.projectKey=2.-AppGestionDesProjets \
                            -Dsonar.projectName="2. AppGestionDesProjets" \
                            -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                        '''
                    }
                }
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'backend/target/site/jacoco/**',
                             allowEmptyArchive: true
        }
    }
}
