import axios from 'axios';
import type { AxiosInstance } from 'axios';
import { toast } from 'sonner';
import { useStore } from '../store/store';

export const apiAuthors = axios.create({ baseURL: 'http://localhost:8070' });
export const apiBooks = axios.create({ baseURL: 'http://localhost:8080' });
export const apiCustomers = axios.create({ baseURL: 'http://localhost:8090' });

const setupInterceptors = (instance: AxiosInstance) => {
  instance.interceptors.request.use((config) => {
    useStore.getState().setLoading(true);
    return config;
  });

  instance.interceptors.response.use(
    (response) => {
      useStore.getState().setLoading(false);
      return response;
    },
    (error) => {
      useStore.getState().setLoading(false);
      const message = error.response?.data?.message || error.message || 'Ocurrió un error inesperado';
      useStore.getState().setError(message);
      toast.error(message);
      return Promise.reject(error);
    }
  );
};

setupInterceptors(apiAuthors);
setupInterceptors(apiBooks);
setupInterceptors(apiCustomers);
