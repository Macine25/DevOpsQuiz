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
