# Izmit Transit Route Planner

Izmit Transit Route Planner is a Java-based route planning application for public transportation in Izmit. It calculates alternative routes between two locations and compares them by distance, travel time, and cost.

The application supports bus, tram, walking, and taxi options. It also includes passenger discounts, payment method handling, balance calculation, and interactive map visualization.

## Features

- Finds coordinates from user-entered addresses
- Detects the nearest public transport stops
- Calculates the shortest route
- Calculates the fastest route
- Calculates the cheapest route
- Supports bus and tram transfers
- Supports taxi route calculation
- Applies passenger discounts
- Calculates total distance, time, cost, and remaining balance
- Generates an interactive route map with Leaflet.js
- Reads route and taxi data from a JSON file

## Technologies Used

- Java 17
- Maven
- JSON
- OpenStreetMap Nominatim API
- Leaflet.js
- HTML

## Project Structure

```text
Proje/
├── src/main/java/
│   ├── Main.java
│   ├── Graph.java
│   ├── GraphNodes.java
│   ├── GraphEdges.java
│   ├── JsonReader.java
│   ├── LocationFinder.java
│   ├── DistanceCalculator.java
│   ├── EnKisaRota.java
│   ├── EnHizliRota.java
│   ├── EnUcuzRota.java
│   ├── EnYakinDurak.java
│   ├── EnYakinDuragaRota.java
│   ├── YayaRota.java
│   ├── TaksiRota.java
│   ├── OdemeYontemi.java
│   ├── Indirim.java
│   └── MapWiew.java
├── pom.xml
├── map.html
└── README.md
```

## How It Works

1. The user enters a starting location and a destination.
2. The application converts the entered locations into coordinates using OpenStreetMap Nominatim.
3. The nearest public transport stops are found.
4. Stop, transfer, and taxi data are loaded from a JSON file.
5. The application calculates three route alternatives:
   - Shortest route
   - Fastest route
   - Cheapest route
6. The selected route details are displayed with total distance, time, cost, and balance information.
7. The route is visualized on an interactive Leaflet map.

## Route Calculation

The project represents public transportation stops as graph nodes and connections as graph edges.

Different route types are calculated using separate route classes:

- `EnKisaRota` calculates the shortest route by distance.
- `EnHizliRota` calculates the fastest route by travel time.
- `EnUcuzRota` calculates the cheapest route by cost.
- `TaksiRota` calculates taxi distance, duration, and fare.
- `EnYakinDurak` finds the nearest stop to a given coordinate.

## Payment Methods

The application supports the following payment methods:

- Kent Kart
- Credit card
- Debit card
- Card
- Cash

When Kent Kart is selected, passenger discounts can be applied.

## Passenger Types

The application supports different passenger types:

- Student
- Elderly
- Teacher
- Regular passenger

Passenger type affects the final transportation cost.

## Data File

The application uses a JSON file that contains:

- City information
- Taxi opening fee
- Taxi cost per kilometer
- Public transport stops
- Stop coordinates
- Bus and tram connections
- Transfer information
- Distance, time, and cost values

Example JSON structure:

```json
{
  "city": "Izmit",
  "taxi": {
    "openingFee": 100.0,
    "costPerKm": 25.0
  },
  "duraklar": [
    {
      "id": "bus_otogar",
      "name": "Otogar (Bus)",
      "type": "bus",
      "lat": 40.775206,
      "lon": 29.972419,
      "sonDurak": false,
      "nextStops": [
        {
          "stopId": "bus_sekapark",
          "mesafe": 3.5,
          "sure": 10,
          "ucret": 15.0
        }
      ],
      "transfer": {
        "transferStopId": "tram_otogar",
        "transferSure": 2,
        "transferUcret": 7.5
      }
    }
  ]
}
```

Before running the project, make sure the `data.json` file path in the code matches your local file location.

Example:

```java
String filePath = "C:\\Users\\USER\\Desktop\\Proje\\data.json";
```

## Requirements

- Java 17 or higher
- Maven
- Internet connection

Internet connection is required for address lookup through OpenStreetMap Nominatim and for loading map tiles in the generated HTML map.

## Installation

Clone the repository:

```bash
git clone https://github.com/your-username/izmit-transit-route-planner.git
```

Go to the project directory:

```bash
cd izmit-transit-route-planner/Proje
```

Install dependencies:

```bash
mvn clean install
```

## Usage

Run the application from your IDE by running the `Main` class.

You can also run it from the terminal:

```bash
mvn exec:java -Dexec.mainClass="Main"
```

The application asks for:

- Current location
- Destination
- Payment method
- Passenger type
- Balance

Example input:

```text
Suanki konumunuzu giriniz:
Izmit Otogar

Hedef konumunuzu giriniz:
Sekapark

Odeme Yontemi giriniz:
kent kart

Yolcu Tipini giriniz:
ogrenci

Bakiyenizi giriniz:
100
```

## Output

The application prints route details in the console and creates an HTML map file.

The output includes:

- Start stop
- Destination stop
- Route stops
- Total distance
- Total travel time
- Total cost
- Remaining balance
- Discount information

## Map Visualization

The generated map displays:

- Starting point
- Destination point
- Bus stops
- Tram stops
- Route line
- Route details

The map uses Leaflet.js and OpenStreetMap tiles.

## Example Routes

The application can compare routes such as:

- Shortest route based on distance
- Cheapest route based on ticket and transfer cost
- Fastest route based on travel time
- Direct taxi route when cash payment is selected

## Notes

- The application depends on a valid `data.json` file.
- Address search results depend on OpenStreetMap Nominatim.
- The generated map requires internet access to load map tiles and marker icons.
- File paths may need to be updated before running on a different computer.
