import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            String url = "jdbc:mysql://localhost:3306/ventas_db";
            String user = "usuario";
            String password = "contraseña";
            
            DatabaseConnection dbConnection = new DatabaseConnection(url, user, password);
            
            // Crear fábricas
            ReportFactory pdfFactory = new PDFReportFactory(dbConnection);
            ReportFactory excelFactory = new ExcelReportFactory(dbConnection);
            ReportFactory htmlFactory = new HTMLReportFactory(dbConnection);
            
            // Query para obtener datos
            String query = "SELECT * FROM sales_data";
            
            // Generar reporte PDF
            generateReport(pdfFactory, query, "PDF");
            
            // Generar reporte Excel
            generateReport(excelFactory, query, "Excel");
            
            // Generar reporte HTML
            generateReport(htmlFactory, query, "HTML");
            
            dbConnection.close();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void generateReport(ReportFactory factory, String query, String reportType) {
        try {
            // Obtener datos
            List<Map<String, Object>> data = factory.executeQuery(query);
            
            // Generar reporte
            ReportGenerator generator = factory.createReportGenerator();
            String reportPath = generator.generateReport(data);
            
            System.out.println(reportType + " reporte generado: " + reportPath);
            
        } catch (Exception e) {
            System.out.println("Error generando reporte " + reportType + ": " + e.getMessage());
        }
    }
}