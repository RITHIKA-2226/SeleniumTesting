
package testng.practice.reporting;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

import org.testng.IReporter;
import org.testng.ISuite;
import org.testng.ISuiteResult;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.xml.XmlSuite;

public class CustomReportListener implements IReporter {

    @Override
    public void generateReport(
            List<XmlSuite> xmlSuites,
            List<ISuite> suites,
            String outputDirectory) {

        try {
            PrintWriter writer = new PrintWriter(
                new FileWriter(outputDirectory + "/custom-report.html")
            );

            writer.println("<html><body>");
            writer.println("<h1>My Custom TestNG Report</h1>");

            for (ISuite suite : suites) {

                writer.println("<h2>Suite: " + suite.getName() + "</h2>");

                Map<String, ISuiteResult> results =
                        suite.getResults();

                for (ISuiteResult result : results.values()) {

                    ITestContext context = result.getTestContext();

                    writer.println("<h3>Test: " + context.getName() + "</h3>");

                    writer.println("<p>Passed: "
                        + context.getPassedTests().size() + "</p>");

                    writer.println("<p>Failed: "
                        + context.getFailedTests().size() + "</p>");

                    writer.println("<p>Skipped: "
                        + context.getSkippedTests().size() + "</p>");
                }
            }

            writer.println("</body></html>");
            writer.close();

            System.out.println("Custom HTML report generated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
