def call(String dir = 'frontend') {
    dir(dir) {
        sh 'npm install'
    }
}
