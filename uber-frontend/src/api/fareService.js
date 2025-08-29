// src/services/fareService.js
import axios from "axios";

// ✅ Match backend controller mapping
const BASE_URL = "http://localhost:8082/api/fares";

export const compareFare = async (fareData) => {
  try {
    const response = await axios.post(`${BASE_URL}/compare`, fareData);
    return response.data;
  } catch (error) {
    console.error("❌ Error comparing fare:", error);
    throw error;
  }
};

export const saveFare = async (fareData) => {
  try {
    const response = await axios.post(`${BASE_URL}/save`, fareData);
    return response.data;
  } catch (error) {
    console.error("❌ Error saving fare:", error);
    throw error;
  }
};

export const getAllFares = async () => {
  try {
    const response = await axios.get(`${BASE_URL}/all`);
    return response.data;
  } catch (error) {
    console.error("❌ Error fetching all fares:", error);
    throw error;
  }
};
