package builder;

public class TextReportBuilder implements IReportBuilder {

    private Report report = new Report();

    @Override
    public void setHeader(String header) {
        report.setHeader("TEXT HEADER: " + header);
    }

    @Override
    public void setContent(String content) {
        report.setContent("TEXT CONTENT: " + content);
    }

    @Override
    public void setFooter(String footer) {
        report.setFooter("TEXT FOOTER: " + footer);
    }

    @Override
    public Report getReport() {
        return report;
    }
}