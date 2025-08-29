import { useEffect } from 'react';
import { useLocation } from 'react-router-dom';
import { saveFare } from '../api/fareService';
import '../App.css';

function Results() {
  const location = useLocation();
  const fareResults = location.state?.fareResults || [];
  const pickup = location.state?.pickup || "Unknown Pickup";
  const drop = location.state?.drop || "Unknown Drop";
  const distance = location.state?.distance || "N/A";

  // Save fares to backend on mount
  useEffect(() => {
    fareResults.forEach((fare) => {
      const fareData = {
        provider: fare.provider,
        pickupLocation: pickup,
        dropLocation: drop,
        distance: distance,
        fare: fare.estimatedFare,
      };

      saveFare(fareData)
        .then(() => console.log(`${fare.provider} fare saved.`))
        .catch((err) => console.error('Error saving fare:', err));
    });
  }, [fareResults, pickup, drop, distance]);

  // Redirect URL logic
  const getRedirectURL = (provider) => {
    switch (provider.toLowerCase()) {
      case 'uber':
        return 'https://m.uber.com/';
      case 'ola':
        return 'https://book.olacabs.com/';
      case 'rapido':
        return 'https://www.rapido.bike/';
      default:
        return '#';
    }
  };

  return (
    <div className="container">
      <h2>Fare Estimates</h2>
      <p><strong>From:</strong> {pickup} → <strong>To:</strong> {drop}</p>
      <p><strong>Distance:</strong> {distance} km</p>

      <div className="grid">
        {fareResults.map((fare, index) => (
          <div key={index} className="card">
            <strong>{fare.provider}</strong>
            <p>Fare: ₹{fare.estimatedFare}</p>
            <p>Type: {fare.type || "Standard"}</p>
            <p>ETA: {fare.time || "N/A"}</p>
            <a
              href={getRedirectURL(fare.provider)}
              target="_blank"
              rel="noopener noreferrer"
              className="booking-link"
            >
              Book {fare.provider}
            </a>
          </div>
        ))}
      </div>
    </div>
  );
}

export default Results;
