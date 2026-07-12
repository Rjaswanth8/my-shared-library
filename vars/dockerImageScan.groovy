def call(String imageName, String imageTag, String dockerHubUser) {
    sh "trivy image ${dockerHubUser}/${imageName}:${imageTag}"
}
