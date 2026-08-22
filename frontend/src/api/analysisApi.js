import axios from "axios";

const BASE_URL = import.meta.env.VITE_API_URL || "http://localhost:8080/api";

export const analyseVideo = async (url) => {
  const response = await axios.post(`${BASE_URL}/analyse`, { url });
  return response.data;
};

export const getHistory = async () => {
  const response = await axios.get(`${BASE_URL}/history`);
  return response.data;
};
