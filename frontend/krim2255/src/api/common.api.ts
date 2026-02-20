import axios from 'axios';

const componentsApi = axios.create({
  baseURL: 'http://localhost:8080/components',
  headers: {
    'Content-Type': 'application/json',
  },
});

export default componentsApi;
