import { Link } from 'react-router-dom';
import { AppBar, Toolbar, Typography, IconButton, MenuItem, Select, Box } from '@mui/material';
import { Brightness6 } from '@mui/icons-material';
import { useTranslation } from 'react-i18next';
import { useTheme } from '@mui/material/styles';

function Navbar({ toggleTheme }: { toggleTheme: () => void }) {
  const { i18n, t } = useTranslation();
  const theme = useTheme();
  const currentLanguage = i18n.language;

  const changeLanguage = (lng: string) => {
    i18n.changeLanguage(lng);
    localStorage.setItem('i18nextLng', lng);
  };

  return (
    <AppBar position="sticky" color="default" sx={{ backgroundColor: theme.palette.background.default }}>
      <Toolbar sx={{ justifyContent: 'space-between' }}>
        <Box sx={{ display: 'flex', alignItems: 'center', gap: 3 }}>
          <Typography
            component={Link}
            to="/"
            sx={{
              textDecoration: 'none',
              color: theme.palette.text.primary,
              '&:hover': {
                color: theme.palette.text.secondary,
              },
            }}
          >
            {t('components')}
          </Typography>
          <Typography
            component={Link}
            to="/components/new"
            sx={{
              textDecoration: 'none',
              color: theme.palette.text.primary,
              '&:hover': {
                color: theme.palette.text.secondary,
              },
            }}
          >
            {t('add_component')}
          </Typography>
        </Box>

        <Box sx={{ display: 'flex', alignItems: 'center', gap: 2 }}>
          <IconButton onClick={toggleTheme} aria-label="Toggle dark/light/blue theme" color="inherit">
            <Brightness6 />
          </IconButton>

          <Select
            value={currentLanguage}
            onChange={(e) => changeLanguage(e.target.value)}
            variant="outlined"
            size="small"
            sx={{
              color: theme.palette.text.primary,
              '.MuiOutlinedInput-notchedOutline': {
                border: 'none',
              },
              '&:hover .MuiOutlinedInput-notchedOutline': {
                border: 'none',
              },
            }}
          >
            <MenuItem value="en">
              <Box sx={{ display: 'flex', alignItems: 'center', gap: 1 }}>
                <img src="/flags/en.png" alt="English" style={{ width: 24, height: 24 }} />
                {t('english')}
              </Box>
            </MenuItem>
            <MenuItem value="hu">
              <Box sx={{ display: 'flex', alignItems: 'center', gap: 1 }}>
                <img src="/flags/hu.png" alt="Hungarian" style={{ width: 24, height: 24 }} />
                {t('hungarian')}
              </Box>
            </MenuItem>
            <MenuItem value="ro">
              <Box sx={{ display: 'flex', alignItems: 'center', gap: 1 }}>
                <img src="/flags/ro.png" alt="Romanian" style={{ width: 24, height: 24 }} />
                {t('romanian')}
              </Box>
            </MenuItem>
          </Select>
        </Box>
      </Toolbar>
    </AppBar>
  );
}

export default Navbar;
