def call(String testClass) {
    if (!(testClass in ['ShippingFeeTest', 'ShippingFeeExtendedTest'])) {
        error("Unsupported test class: ${testClass}")
    }

    echo "MAVEN_CHECK=${testClass}"

    try {
        withEnv(["LAB_TEST_CLASS=${testClass}"]) {
            sh 'mvn -B -Dtest="$LAB_TEST_CLASS" clean test'
        }
    } finally {
        junit testResults: "target/surefire-reports/TEST-lesson.${testClass}.xml",
              allowEmptyResults: true
    }
}