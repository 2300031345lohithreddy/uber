import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import "../App.css";
import { compareFare } from '../api/fareService';

function Home() {
  const [formData, setFormData] = useState({
    country: '',
    city: '',
    pickup: '',
    drop: '',
    time: '',
  });

  const navigate = useNavigate();

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const res = await compareFare(formData);
      const data = res.data;

      navigate('/results', {
        state: {
          fareResults: data,
          pickup: formData.pickup,
          drop: formData.drop,
          distance: data.distance || "N/A"
        },
      });
    } catch (err) {
      console.error("Error comparing fares:", err);
    }
  };

  return (
    <div className="container">
      <h1>🚖 Compare Fares: Uber, Ola, Rapido</h1>
      <form onSubmit={handleSubmit}>
        {['country', 'city', 'pickup', 'drop', 'time'].map((field) => (
          <label key={field}>
            {field.charAt(0).toUpperCase() + field.slice(1)}:
            <input
              type={field === 'time' ? 'time' : 'text'}
              name={field}
              value={formData[field]}
              onChange={handleChange}
              required
            />
          </label>
        ))}
        <button type="submit">Compare Fares</button>
      </form>
    </div>
  );
}

export default Home;
