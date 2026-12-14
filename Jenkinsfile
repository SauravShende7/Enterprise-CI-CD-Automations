
pipeline {
    agent any

    options {
        timestamps()
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
                echo 'Source code downloaded successfully'
            }
        }

        stage('Build and Test') {
            steps {
                sh 'java -version'
                sh 'mvn -version'
                sh 'mvn clean test package'
            }
        }

        stage('Archive Artifact') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar',
                                 fingerprint: true
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t enterprise-cicd-webapp:${BUILD_NUMBER} .'
            }
        }

        stage('Docker Deploy') {
            steps {
                sh '''
                    docker rm -f enterprise-app || true

                    docker run -d \
                      --restart unless-stopped \
                      --name enterprise-app \
                      -p 8090:8081 \
                      enterprise-cicd-webapp:${BUILD_NUMBER}
                '''
            }
        }

        stage('Health Check') {
            steps {
                sh '''
                    for i in $(seq 1 15); do
                        if curl -fsS http://localhost:8090/ > /dev/null; then
                            echo "Application is running successfully!"
                            exit 0
                        fi
                        echo "Waiting for application..."
                        sleep 2
                    done

                    echo "Application health check failed!"
                    docker logs enterprise-app
                    exit 1
                '''
            }
        }
    }

    post {
        success {
            echo 'Complete CI/CD Pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Check the console output.'
        }
    }
}
