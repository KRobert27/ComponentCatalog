import { useEffect, useMemo, useState } from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import { QueryClientProvider } from '@tanstack/react-query';
import { I18nextProvider } from 'react-i18next';
import { createTheme, CssBaseline, ThemeProvider } from '@mui/material';
import { onMessage } from 'firebase/messaging';
import { ToastContainer, toast } from 'react-toastify';
import { HelmetProvider } from 'react-helmet-async';
import Navbar from './components/navbar/Navbar';
import HomePage from './pages/HomePage';
import ComponentFormPage from './pages/ComponentFormPage';
import ComponentDetailsPage from './pages/ComponentDetailsPage';
import { queryClient } from './query/common.query';
import NoMatch from './pages/NoMatch';
import i18n from './i18n';
import { generateToken, messaging } from './firebase';
import { ThemeType, themeOptionsByType } from './types/ThemeOptions';

function App() {
  const [themeType, setThemeType] = useState<ThemeType>(() => {
    const storedTheme = localStorage.getItem('app-theme') as ThemeType;
    return storedTheme || 'light';
  });

  const theme = useMemo(() => {
    const themeOptions = themeOptionsByType[themeType];
    return createTheme(themeOptions);
  }, [themeType]);

  const toggleTheme = () => {
    const themeOrder: ThemeType[] = ['light', 'dark', 'blue'];
    const currentIndex = themeOrder.indexOf(themeType);
    const nextTheme = themeOrder[(currentIndex + 1) % themeOrder.length];
    setThemeType(nextTheme);
    localStorage.setItem('app-theme', nextTheme);
  };

  useEffect(() => {
    generateToken();
    onMessage(messaging, (payload) => {
      console.log('Message received. ', payload);
      if (payload.notification && payload.notification.body) {
        toast.info(payload.notification.body, {
          position: 'top-right',
          style: { backgroundColor: theme.palette.background.default, color: theme.palette.text.primary },
        });
      } else {
        console.warn('Notification payload is undefined or incomplete');
      }
    });
  }, []);

  return (
    <HelmetProvider>
      <ThemeProvider theme={theme}>
        <ToastContainer pauseOnHover={false} position="top-center" autoClose={2000} />
        <CssBaseline />
        <I18nextProvider i18n={i18n}>
          <QueryClientProvider client={queryClient}>
            <Router>
              <Navbar toggleTheme={toggleTheme} />
              <Routes>
                <Route path="/" element={<HomePage />} />
                <Route path="/components/new" element={<ComponentFormPage />} />
                <Route path="/components/:id" element={<ComponentDetailsPage />} />
                <Route path="/components/edit/:id" element={<ComponentFormPage />} />
                <Route path="*" element={<NoMatch />} />
              </Routes>
            </Router>
          </QueryClientProvider>
        </I18nextProvider>
      </ThemeProvider>
    </HelmetProvider>
  );
}

export default App;
