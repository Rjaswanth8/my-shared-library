def call(String dir = 'frontend') {
    dir(dir) {
        sh 'npm run build'
    }
}
