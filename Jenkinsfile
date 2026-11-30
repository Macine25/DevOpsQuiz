pipeline {
    agent any
    triggers { pollSCM('H/2 * * * *') }
    stages {
        stage('Build') {
            steps {
                sh 'rm -rf build && mkdir -p build/classes'
                sh 'javac -d build/classes $(find src -name "*.java")'
            }
        }
    }
}

