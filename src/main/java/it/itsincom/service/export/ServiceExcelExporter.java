package it.itsincom.service.export;

import it.itsincom.persistence.entity.Service;
import it.itsincom.persistence.entity.Vehicle;
import jakarta.enterprise.context.ApplicationScoped;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

@ApplicationScoped
public class ServiceExcelExporter {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private static final String[] COLUMNS = {
            "Service ID",
            "License plate",
            "Brand",
            "Model",
            "Owner Tax Code",
            "Status",
            "Arrived at",
            "Started at",
            "Finished at",
            "Delivered at"
    };

    // Method for exporting present vehicles to Excel
    public byte[] exportPresentVehicles(List<Service> services) {


        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Present vehicles");

            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < COLUMNS.length; i++) {
                headerRow.createCell(i).setCellValue(COLUMNS[i]);
            }

            int rowIndex = 1;
            for (Service service : services) {
                Row row = sheet.createRow(rowIndex++);
                Vehicle vehicle = service.getVehicle();

                row.createCell(0).setCellValue(service.getId());
                row.createCell(1).setCellValue(safeString(vehicle != null ? vehicle.getLicensePlate() : null));
                row.createCell(2).setCellValue(safeString(vehicle != null ? vehicle.getBrand() : null));
                row.createCell(3).setCellValue(safeString(vehicle != null ? vehicle.getModel() : null));
                row.createCell(4).setCellValue(
                        vehicle != null && vehicle.getOwner() != null
                                ? safeString(vehicle.getOwner().getTaxCode())
                                : ""
                );
                row.createCell(5).setCellValue(service.getStatus() != null ? service.getStatus() : "");
                row.createCell(6).setCellValue(service.getArrivedAt() != null ? service.getArrivedAt().format(FORMATTER) : "");
                row.createCell(7).setCellValue(service.getStartedAt() != null ? service.getStartedAt().format(FORMATTER) : "");
                row.createCell(8).setCellValue(service.getFinishedAt() != null ? service.getFinishedAt().format(FORMATTER) : "");
                row.createCell(9).setCellValue(service.getDeliveredAt() != null ? service.getDeliveredAt().format(FORMATTER) : "");
            }

            for (int i = 0; i < COLUMNS.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        } catch (IOException e) {
            throw new UncheckedIOException("Error during Excel file generation", e);
        }
    }

    private String safeString(String value) {
        return value != null ? value : "";
    }
}
