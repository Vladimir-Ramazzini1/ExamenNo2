package Examen.HTML;
import java.util.List;
import java.util.Map;

public class HTMLReportFactory implements ReportFactory {
    private DatabaseConnection dbConnection;
    
    public HTMLReportFactory(DatabaseConnection dbConnection) {
        this.dbConnection = dbConnection;
    }
    
    @Override
    public ReportGenerator createReportGenerator() {
        return new HTMLReportGenerator();
    }
    
    @Override
    public List<Map<String, Object>> executeQuery(String query) {
        return dbConnection.executeQuery(query);
    }
}