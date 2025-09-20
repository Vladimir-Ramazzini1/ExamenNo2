package Examen.PDF;

import java.util.List;
import java.util.Map;

public class PDFReportGenerator implements ReportGenerator {
    @Override
    public String generateReport(List<Map<String, Object>> data) {
        System.out.println("Generando reporte PDF con " + data.size() + " registros");
        
        return "reporte.pdf";
    }
}