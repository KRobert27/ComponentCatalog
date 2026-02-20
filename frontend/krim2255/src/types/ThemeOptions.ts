import { ThemeOptions } from '@mui/material';

export type ThemeType = 'light' | 'dark' | 'blue';

export const themeOptionsByType: Record<ThemeType, ThemeOptions> = {
  light: {
    palette: {
      mode: 'light',
      primary: {
        main: '#0d47a1',
      },
      secondary: {
        main: '#4caf50',
      },
      text: {
        primary: 'rgba(0, 0, 0, 0.77)',
        secondary: 'rgba(0, 0, 0, 1)',
      },
    },
  },
  dark: {
    palette: {
      mode: 'dark',
      primary: {
        main: '#673ab7',
      },
      secondary: {
        main: '#673ab7',
      },
      text: {
        primary: 'rgba(255, 255, 255, 0.87)',
        secondary: 'rgba(255, 255, 255, 1)',
      },
    },
  },
  blue: {
    palette: {
      mode: 'light',
      primary: {
        main: '#1565c0',
      },
      background: {
        default: '#e3f2fd',
      },
      secondary: {
        main: '#4caf50',
      },
      text: {
        primary: 'rgba(0, 51, 102, 1)',
        secondary: 'rgba(0, 102, 204, 1)',
      },
    },
  },
};
