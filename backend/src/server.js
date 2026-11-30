const express = require("express");
const cors = require("cors");

const app = express();
const PORT = process.env.PORT || 3001;

app.use(cors());
app.use(express.json());

function buildDashboard() {
  // Live-ish fluctuation around design baseline 5.62 kW
  const jitter = (Math.random() - 0.5) * 0.15;
  const currentPowerKw = Math.round((5.62 + jitter) * 100) / 100;

  return {
    system: {
      id: "main",
      name: "Main Solar System",
      deviceCount: 3,
      currentPowerKw,
      maxPowerKw: 10.0,
      changeVsYesterdayPercent: 12.0,
      weather: "Clear Sky",
      imageUrl:
        "https://images.unsplash.com/photo-1509391366360-2e959784a276?w=800",
    },
    weekly: [
      { day: "Mon", powerKw: 4.2, isToday: false },
      { day: "Tue", powerKw: 4.8, isToday: false },
      { day: "Wed", powerKw: 5.1, isToday: false },
      { day: "Thu", powerKw: currentPowerKw, isToday: true },
      { day: "Fri", powerKw: 4.9, isToday: false },
    ],
    hourly: [
      { hourLabel: "12 AM", powerKw: 0.0 },
      { hourLabel: "2 AM", powerKw: 0.0 },
      { hourLabel: "4 AM", powerKw: 0.1 },
      { hourLabel: "6 AM", powerKw: 0.8 },
      { hourLabel: "8 AM", powerKw: 2.4 },
      { hourLabel: "10 AM", powerKw: 4.8 },
      { hourLabel: "12 PM", powerKw: 7.2 },
      { hourLabel: "2 PM", powerKw: 8.5 },
      { hourLabel: "4 PM", powerKw: 6.1 },
      { hourLabel: "6 PM", powerKw: 2.8 },
      { hourLabel: "8 PM", powerKw: 0.4 },
      { hourLabel: "10 PM", powerKw: 0.0 },
      { hourLabel: "12 AM", powerKw: 0.0 },
    ],
  };
}

app.get("/health", (_req, res) => {
  res.json({ status: "ok", service: "SolarView API" });
});

app.get("/api/dashboard", (_req, res) => {
  res.json(buildDashboard());
});

app.get("/api/systems/:id", (req, res) => {
  const data = buildDashboard();
  data.system.id = req.params.id;
  res.json(data);
});

app.listen(PORT, () => {
  console.log(`SolarView API running on http://localhost:${PORT}`);
  console.log(`Dashboard: http://localhost:${PORT}/api/dashboard`);
});
