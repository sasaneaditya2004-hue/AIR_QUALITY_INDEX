import { useState } from "react";

function App() {
  const [city, setCity] = useState("");
  const [data, setData] = useState(null);

  const search = async () => {
    const res = await fetch(`http://localhost:8080/api/aqi?city=${city}`);
    const json = await res.json();
    setData(json);
  };

  return (
    <div style={{padding:"40px"}}>
      <h1>AQI Search Engine 🌍</h1>

      <input
        placeholder="Enter city..."
        value={city}
        onChange={(e)=>setCity(e.target.value)}
      />

      <button onClick={search}>Search</button>

      {data && (
        <div>
          <h2>{data.city}</h2>
          <h1>AQI: {data.aqi}</h1>
          <p>Status: {data.category}</p>
          <p>Main Pollutant: {data.dominentPollutant}</p>

          <h3>Pollutants</h3>
          <p>PM2.5: {data.pm25}</p>
          <p>PM10: {data.pm10}</p>
          <p>NO₂: {data.no2}</p>
          <p>O₃: {data.o3}</p>
          <p>CO: {data.co}</p>

          <h3>Weather</h3>
          <p>Temp: {data.temperature}°C</p>
          <p>Humidity: {data.humidity}%</p>
        </div>
      )}
    </div>
  );
}

export default App;
