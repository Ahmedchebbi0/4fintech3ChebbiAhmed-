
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
                        withEnv([
                            'SPRING_DATASOURCE_URL=jdbc:mysql://mysql-devops:3306/test_db?createDatabaseIfNotExist=true'
                        ]) {
                            sh '''
                                export SPRING_DATASOURCE_PASSWORD="$DB_PASSWORD"
                                chmod +x mvnw
                                ./mvnw clean verify
                            '''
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

        stage('Build et déploiement Docker') {
            steps {
                withCredentials([string(credentialsId: 'mysql-root-password', variable: 'DB_PASSWORD')]) {
                    sh '''
                        set -e

                        docker build -t ahmedchebbi_4fintech3_appgestionprojets:1.0 backend

                        docker rm -f springboot-app || true

                        docker run -d \
                            --name springboot-app \
                            --network devops-network \
                            -p 8081:8080 \
                            -e SPRING_DATASOURCE_URL="jdbc:mysql://mysql-devops:3306/test_db?createDatabaseIfNotExist=true" \
                            -e SPRING_DATASOURCE_USERNAME=root \
                            -e SPRING_DATASOURCE_PASSWORD="$DB_PASSWORD" \
                            ahmedchebbi_4fintech3_appgestionprojets:1.0
                    '''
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
