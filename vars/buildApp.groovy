
def call() {
    echo 'Starting Maven Build...'
    sh 'mvn clean compile'
    echo 'Maven Build Completed Successfully!'
}
