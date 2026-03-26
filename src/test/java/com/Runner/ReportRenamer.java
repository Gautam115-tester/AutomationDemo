package com.Runner;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ReportRenamer {
    public static void main(String[] args) {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        File oldFile = new File("./CucumberReport/report.html");
        File newFile = new File("./CucumberReport/report_" + timeStamp + ".html");

        if (oldFile.renameTo(newFile)) {
            System.out.println("Report renamed to: " + newFile.getName());
        } else {
            System.out.println("Failed to rename report.");
        }
    }
}