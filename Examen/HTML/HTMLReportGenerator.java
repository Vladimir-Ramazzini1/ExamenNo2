package Examen.HTML;

import java.util.List;
import java.util.Map;

public class HTMLReportGenerator implements ReportGenerator {
    @Override
    public String generateReport(List<Map<String, Object>> data) {
        System.out.println("Generando reporte HTML con " + data.size() + " registros");
        
        return "reporte.html";
    }
}