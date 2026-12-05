pipeline {
    agent any
    
    // Déclenchement toutes les 2 minutes si un changement est détecté sur GitHub
    triggers { pollSCM('H/2 * * * *') }
    
    environment {
        JUNIT_JAR = 'lib/junit-platform-console-standalone-1.10.2.jar'
    }
    
    stages {
        stage('Build') {
            steps {
                sh 'rm -rf build && mkdir -p build/classes'
                sh 'javac -d build/classes $(find src -name "*.java")'
            }
        }
        
        stage('Test') {
            steps {
                sh 'mkdir -p build/test-classes'
                // Compilation des tests avec le JAR JUnit
                sh 'javac -d build/test-classes -cp build/classes:$JUNIT_JAR $(find test -name "*.java")'
                // Exécution des tests et génération du rapport XML
                sh 'java -jar $JUNIT_JAR execute --class-path build/classes:build/test-classes --scan-class-path --reports-dir build/test-reports'
            }
            post {
                always {
                    // Publier les résultats des tests dans Jenkins
                    junit 'build/test-reports/*.xml'
                }
            }
        }
pipeline {
    agent any
    
    triggers { pollSCM('H/2 * * * *') }
    
    environment {
        JUNIT_JAR = 'lib/junit-platform-console-standalone-1.10.2.jar'
    }
    
    stages {
        stage('Build') {
            steps {
                sh 'rm -rf build && mkdir -p build/classes'
                sh 'javac -d build/classes $(find src -name "*.java")'
            }
        }
        
        stage('Test') {
            steps {
                sh 'mkdir -p build/test-classes'
                sh 'javac -d build/test-classes -cp build/classes:$JUNIT_JAR $(find test -name "*.java")'
                sh 'java -jar $JUNIT_JAR execute --class-path build/classes:build/test-classes --scan-class-path --reports-dir build/test-reports'
            }
            post {
                always {
                    junit 'build/test-reports/*.xml'
                }
            }
        }
        
        stage('Docker build') {
            steps {
                sh 'docker build -t devopsquiz:$BUILD_NUMBER -t devopsquiz:latest .'
            }
        }
        
        stage('Smoke test') {
            steps {
                sh 'echo "4" | docker run -i --rm devopsquiz:latest | grep "Au revoir"'
            }
        }
        
        stage('Deploy') {
            steps {
                sh 'docker rm -f devopsquiz || true'
                sh 'docker run -dit --name devopsquiz -v quiz-data:/app/data devopsquiz:latest'
            }
        }
    }
}
    }
}
