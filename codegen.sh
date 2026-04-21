#mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen ${URL}"
#
#mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen --viewport-size=800,600"
#
#mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args='codegen --device="iPhone 13"'
#
#mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args='codegen --timezone="Europe/Rome" --geolocation="41.890221,12.492348" --lang="it-IT" bing.com/maps'
#
#mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen ${URL} --save-storage=login.json"
#
#mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen --load-storage=login.json ${URL}"

mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="show-trace Tracing.zip"
