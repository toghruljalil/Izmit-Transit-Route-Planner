import java.awt.Desktop;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MapWiew {
    public static void gorsellestir(double[] baslangic, double[] hedef, List<GraphNodes> nodes, String rota, String rota2, String rota3, boolean istaxi) {
        StringBuilder markers = new StringBuilder();
        List<String> coordinates = new ArrayList<>();

        //Baslangic noktasi
        markers.append("L.marker([")
                .append(baslangic[0]).append(", ").append(baslangic[1]).append("], {icon: L.icon({")
                .append("iconUrl: 'https://cdn-icons-png.flaticon.com/128/14090/14090489.png', ")
                .append("iconSize: [36, 36], ")
                .append("iconAnchor: [18, 36], ")
                .append("popupAnchor: [0, -32] })})")
                .append(".addTo(map)")
                .append(".bindTooltip(\"")
                .append("Başlangıç Noktası")
                .append("\", { permanent: false, direction: \"right\" });\n");

        coordinates.add("[" + baslangic[0] + ", " + baslangic[1] + "]");

        //Rota uzerindeki duraklar
        if(!istaxi)
        {
            for (GraphNodes node : nodes) {
                String icon = "";
                if(node.type.equals("bus")) {
                    icon = "https://cdn-icons-png.flaticon.com/128/3448/3448306.png";
                }
                else if(node.type.equals("tram")) {
                    icon = "https://cdn-icons-png.flaticon.com/128/18317/18317277.png";
                }
                markers.append("L.marker([")
                        .append(node.lat).append(", ").append(node.lon).append("], {icon: L.icon({")
                        .append("iconUrl: '")
                        .append(icon).append("', ")
                        .append("iconSize: [36, 36], ")
                        .append("iconAnchor: [18, 36], ")
                        .append("popupAnchor: [0, -36] })})")
                        .append(".addTo(map)")
                        .append(".bindTooltip(\"")
                        .append(node.name)
                        .append("\", { permanent: false, direction: \"right\" });\n");

                coordinates.add("[" + node.lat + ", " + node.lon + "]");
            }
        }

        //Hedef noktasi
        markers.append("L.marker([")
                .append(hedef[0]).append(", ").append(hedef[1]).append("], {icon: L.icon({")
                .append("iconUrl: 'https://cdn-icons-png.flaticon.com/128/1531/1531222.png', ")
                .append("iconSize: [36, 36], ")
                .append("iconAnchor: [18, 36], ")
                .append("popupAnchor: [0, -32] })})")
                .append(".addTo(map)")
                .append(".bindTooltip(\"")
                .append("Hedef Noktası")
                .append("\", { permanent: false, direction: \"right\" });\n");

        coordinates.add("[" + hedef[0] + ", " + hedef[1] + "]");

        //Cizgiler
        String polyline = "var route = L.polyline([" + String.join(", ", coordinates) + "], {color: 'green'}).addTo(map);\n";

        String htmlContent = "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "<title>Yolculuk Rotanız</title>\n" +
                "<meta charset=\"utf-8\" />\n" +
                "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "<link rel=\"stylesheet\" href=\"https://unpkg.com/leaflet@1.7.1/dist/leaflet.css\" />\n" +
                "<script src=\"https://unpkg.com/leaflet@1.7.1/dist/leaflet.js\"></script>\n" +
                "<style>\n" +
                "#map { height: 400px; width: 100%; margin-bottom: 10px; }\n" +
                "#infoText {\n" +
                "    font-size: 16px;\n" +
                "    text-align: left;\n" +
                "    padding: 20px;\n" +
                "    background-color: #f4f4f4;\n" +
                "    border: 1px solid #ddd;\n" +
                "    margin-top: 20px;\n" +
                "    border-radius: 5px;\n" +
                "    width: 30%;\n" +
                "    box-sizing: border-box;\n" +
                "    display: inline-block;\n" +
                "}\n" +
                "#infoText2 {\n" +
                "    font-size: 16px;\n" +
                "    text-align: left;\n" +
                "    padding: 20px;\n" +
                "    background-color: #f4f4f4;\n" +
                "    border: 1px solid #ddd;\n" +
                "    margin-top: 20px;\n" +
                "    border-radius: 5px;\n" +
                "    width: 30%;\n" +
                "    box-sizing: border-box;\n" +
                "    display: inline-block;\n" +
                "    margin-left: 20px;\n" +
                "}\n" +
                "#infoText3 {\n" +
                "    font-size: 16px;\n" +
                "    text-align: left;\n" +
                "    padding: 20px;\n" +
                "    background-color: #f4f4f4;\n" +
                "    border: 1px solid #ddd;\n" +
                "    margin-top: 20px;\n" +
                "    border-radius: 5px;\n" +
                "    width: 30%;\n" +
                "    box-sizing: border-box;\n" +
                "    display: inline-block;\n" +
                "    margin-left: 20px;\n" +
                "}\n" +
                ".color-btn {\n" +
                "    padding: 10px 15px;\n" +
                "    margin: 5px;\n" +
                "    border: none;\n" +
                "    border-radius: 4px;\n" +
                "    color: white;\n" +
                "    font-weight: bold;\n" +
                "    cursor: pointer;\n" +
                "}\n" +
                "#green-btn { background-color: #4CAF50; }\n" +
                "#blue-btn { background-color: #2196F3; }\n" +
                "#red-btn { background-color: #f44336; }\n" +
                "</style>\n" +
                "</head>\n" +
                "<body>\n" +
                "<h2>Yolculuk Rotanız</h2>\n" +
                "<div id=\"map\"></div>\n" +
                "<div>\n" +
                "    <button id=\"green-btn\" class=\"color-btn\">En Kısa</button>\n" +
                "    <button id=\"blue-btn\" class=\"color-btn\">En Ucuz</button>\n" +
                "    <button id=\"red-btn\" class=\"color-btn\">En Hızlı</button>\n" +
                "</div>\n" +
                "<div id=\"infoText\"><pre>" + rota + "</pre></div>\n" +
                "<div id=\"infoText2\"><pre>" + rota2 + "</pre></div>\n" +
                "<div id=\"infoText3\"><pre>" + rota3 + "</pre></div>\n" +
                "<script>\n" +
                "var map = L.map('map').setView([40.76, 29.95], 14);\n" +
                "L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {\n" +
                "    attribution: '&copy; OpenStreetMap contributors'\n" +
                "}).addTo(map);\n" +
                markers +
                polyline +
                "document.getElementById('green-btn').addEventListener('click', function() {\n" +
                "    route.setStyle({color: 'green'});\n" +
                "});\n" +
                "document.getElementById('blue-btn').addEventListener('click', function() {\n" +
                "    route.setStyle({color: 'blue'});\n" +
                "});\n" +
                "document.getElementById('red-btn').addEventListener('click', function() {\n" +
                "    route.setStyle({color: 'red'});\n" +
                "});\n" +
                "</script>\n" +
                "</body>\n" +
                "</html>";

        try (FileWriter writer = new FileWriter("map.html")) {
            writer.write(htmlContent);
            Desktop.getDesktop().browse(new File("map.html").toURI());
            System.out.println("Harita başarıyla açıldı.");
        } catch (IOException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
}