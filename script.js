document.addEventListener("DOMContentLoaded", function () {

    console.log("Hyderabad Metro Navigation System Loaded Successfully!");

    // Get HTML elements
    const sourceSelect = document.getElementById("source");
    const destinationSelect = document.getElementById("destination");
    const searchBtn = document.getElementById("searchBtn");
    const resultDiv = document.getElementById("result");

    // STEP 1: Load all metro stations
    fetch("stations")
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to load stations");
            }
            return response.json();
        })
        .then(stations => {

            console.log("Stations received:", stations);

            stations.forEach(station => {

                const sourceOption = document.createElement("option");
                sourceOption.value = station.stationId;
                sourceOption.textContent = station.stationName;
                sourceSelect.appendChild(sourceOption);

                const destinationOption = document.createElement("option");
                destinationOption.value = station.stationId;
                destinationOption.textContent = station.stationName;
                destinationSelect.appendChild(destinationOption);

            });
        })
        .catch(error => {
            console.error("Station Error:", error);
            alert("Unable to load metro stations!");
        });


    // STEP 2: Find shortest metro route
    searchBtn.addEventListener("click", function () {

        

        const sourceId = sourceSelect.value;
        const destinationId = destinationSelect.value;

        console.log("Source ID:", sourceId);
        console.log("Destination ID:", destinationId);

        // Validate selections
        if (sourceId === "" || destinationId === "") {
            alert("Please select both source and destination stations!");
            return;
        }

        // Check same source and destination
        if (sourceId === destinationId) {

            resultDiv.innerHTML =
                "<h3>Metro Route Details</h3>" +
                "<p>Source and destination stations cannot be the same!</p>";

            alert("Source and destination stations cannot be the same!");
            return;
        }

        // Display loading message
        resultDiv.innerHTML =
            "<h3>Metro Route Details</h3><p>Finding your route...</p>";

        // Send request to RouteServlet
        const url = "findRoute?source="
            + encodeURIComponent(sourceId)
            + "&destination="
            + encodeURIComponent(destinationId);

        fetch(url)
            .then(response => {
                if (!response.ok) {
                    throw new Error("Failed to find route");
                }
                return response.json();
            })
            .then(data => {

                console.log("Route received:", data);

                resultDiv.innerHTML = "";

                const heading = document.createElement("h3");
                heading.textContent = "Metro Route Details";
                resultDiv.appendChild(heading);

                // Check whether route exists
                if (!data.stations || data.stations.length === 0) {

                    const message = document.createElement("p");
                    message.textContent =
                        "No route found between selected stations.";

                    resultDiv.appendChild(message);
                    return;
                }

                // Display shortest route
                const message = document.createElement("p");
                message.textContent = "Shortest Metro Route:";
                resultDiv.appendChild(message);
                
                // Display Journey Summary

const summary = document.createElement("div");

summary.innerHTML = `
    <h3>Journey Summary</h3>

    <p><b>Source Station:</b>
    ${data.stations[0].stationName}</p>

    <p><b>Destination Station:</b>
    ${data.stations[data.stations.length - 1].stationName}</p>

    <p><b>Total Stations:</b>
    ${data.stations.length}</p>

    <p><b>Total Connections:</b>
    ${data.connections}</p>

    <p><b>Total Distance:</b>
    ${data.totalDistance} KM</p>

    <p><b>Travel Time:</b>
    ${data.totalTravelTime} Minutes</p>

    <p><b>Estimated Fare:</b>
    ₹${data.fare}</p>

    <hr>
`;

resultDiv.appendChild(summary);

                // Display station list
                const routeList = document.createElement("ol");

                data.stations.forEach(station => {

                    const listItem = document.createElement("li");
                    listItem.textContent = station.stationName;
                    routeList.appendChild(listItem);

                });

                resultDiv.appendChild(routeList);

                

                console.log("Total Distance:", data.totalDistance);
                console.log("Total Travel Time:", data.totalTravelTime);
                console.log("Total Connections:", data.connections);
                console.log("Estimated Metro Fare:", data.fare);

            })
            .catch(error => {

    console.error("Route Error:", error);

    resultDiv.innerHTML = "";

    const heading = document.createElement("h3");
    heading.textContent = "Metro Route Details";
    resultDiv.appendChild(heading);

    const message = document.createElement("p");

    message.textContent = error.message ||
        "Unable to process your request. Please try again later.";

    resultDiv.appendChild(message);

});

    }); // End of Find Route button event


    
// STEP 3: Load Metro Lines automatically

console.log("Loading Metro Lines...");

fetch("/HyderabadMetroApp/metroLines")
    .then(response => {
        if (!response.ok) {
            throw new Error("Failed to load metro lines");
        }

        return response.json();
    })
    .then(lines => {

        console.log("Metro Lines received:", lines);

        let output = "";

        lines.forEach(line => {
            output += `
                <p>
                    <b>${line.lineName}</b><br>
                    Start: ${line.startStation}<br>
                    End: ${line.endStation}
                </p>
                <hr>
            `;
        });

        document.getElementById("metroLines").innerHTML = output;
    })
    .catch(error => {

        document.getElementById("metroLines").innerHTML =
            "Unable to load metro lines.";

        console.error("Metro Line Error:", error);
    });

}); // End of DOMContentLoaded
