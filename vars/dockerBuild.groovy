
def call() {
    echo 'Starting Docker Build...'

    sh 'docker build -t maven-app:latest .'

    echo 'Docker Image Created Successfully!'
}
