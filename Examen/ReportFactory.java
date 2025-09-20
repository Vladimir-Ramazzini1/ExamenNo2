import java.util.List;
import java.util.Map;

public interface ReportFactory {
    ReportGenerator createReportGenerator();
    List<Map<String, Object>> executeQuery(String query);
}