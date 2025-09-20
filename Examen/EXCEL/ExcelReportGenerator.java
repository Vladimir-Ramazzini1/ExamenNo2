package Examen.EXCEL;
import java.util.List;
import java.util.Map;

public class ExcelReportGenerator implements ReportGenerator {
    @Override
    public String generateReport(List<Map<String, Object>> data) {
        System.out.println("Generando reporte Excel con " + data.size() + " registros");
        
        return "reporte.xlsx";
    }
}