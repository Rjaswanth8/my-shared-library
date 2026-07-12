def call(String credentialsId) {
    withSonarQubeEnv(credentialsId: credentialsId) {
        sh 'npx sonar-scanner'
    }
}
