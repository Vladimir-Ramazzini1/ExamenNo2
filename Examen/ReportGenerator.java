import java.util.List;
import java.util.Map;

public interface ReportGenerator {
    String generateReport(List<Map<String, Object>> data);
}