# AIR_QUALITY_INDEX

# AQI Search Application

This project allows users to search for Air Quality Index (AQI) by city.

## Tech Stack
Backend: Node.js + Express + Axios + Node-Cache
Frontend: HTML + CSS + JavaScript
API Provider: https://aqicn.org/api/

## How to Run

1. Go to /server folder
2. Run: npm install
3. Add your AQI API Key in server.js
4. Run: node server.js
5. Open /client/index.html in browser

## API

Endpoint: GET /api/aqi?city=Delhi

## Features
- AQI search by city name
- Displays temperature, humidity, wind
- Displays PM2.5, PM10, SO2, NO2
- Cache enabled for performance
  
