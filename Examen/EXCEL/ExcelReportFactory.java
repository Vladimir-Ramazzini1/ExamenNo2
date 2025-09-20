package Examen.EXCEL;
import java.util.List;
import java.util.Map;

public class ExcelReportFactory implements ReportFactory {
    private DatabaseConnection dbConnection;
    
    public ExcelReportFactory(DatabaseConnection dbConnection) {
        this.dbConnection = dbConnection;
    }
    
    @Override
    public ReportGenerator createReportGenerator() {
        return new ExcelReportGenerator();
    }
    
    @Override
    public List<Map<String, Object>> executeQuery(String query) {
        return dbConnection.executeQuery(query);
    }
}