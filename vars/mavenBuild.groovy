def call(String goals = 'clean package') {
    echo "Starting Maven build"
    sh "mvn ${goals}"
    echo "Maven build completed"
}
