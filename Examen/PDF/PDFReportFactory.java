package Examen.PDF;

import java.util.List;
import java.util.Map;

public class PDFReportFactory implements ReportFactory {
    private DatabaseConnection dbConnection;
    
    public PDFReportFactory(DatabaseConnection dbConnection) {
        this.dbConnection = dbConnection;
    }
    
    @Override
    public ReportGenerator createReportGenerator() {
        return new PDFReportGenerator();
    }
    
    @Override
    public List<Map<String, Object>> executeQuery(String query) {
        return dbConnection.executeQuery(query);
    }
}