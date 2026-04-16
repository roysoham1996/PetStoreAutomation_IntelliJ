pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo 'Build App'
            }
        }
        stage('Test') {
            steps {
                echo 'Test App'
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploy App'
            }
        }
    }
    
    post
    {
        always
        {
            emailext body: 'PetStoreAutomation_IntelliJ  execution in jenkins', subject: 'CICD pipeline status practice', to: 'rsoham344@gmail.com'
        }
    }
    
}
