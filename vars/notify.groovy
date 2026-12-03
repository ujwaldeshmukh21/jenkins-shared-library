
def call(String status = 'SUCCESS') {
    echo "Pipeline Status: ${status}"

    if (status == 'SUCCESS') {
        echo 'Application pipeline completed successfully!'
    } else {
        echo 'Application pipeline failed. Please check the logs.'
    }
}
