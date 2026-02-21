package builder;

public class ReportDirector {

    public void constructReport(IReportBuilder builder) {
        builder.setHeader("Отчёт");
        builder.setContent("Основная часть");
        builder.setFooter("Конец отчёта");
    }
}