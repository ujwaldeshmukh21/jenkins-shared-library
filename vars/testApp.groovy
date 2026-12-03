
def call() {
    echo 'Starting Unit Tests...'
    sh 'mvn test'
    echo 'Unit Tests Completed Successfully!'
}
