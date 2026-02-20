import { CircularProgress, Alert } from '@mui/material';
import { useTranslation } from 'react-i18next';
import { Helmet } from 'react-helmet-async';
import { useComponents } from '../query/components.query';
import ComponentTable from '../components/ComponentTable';

function HomePage() {
  const { data: components, isLoading, isError, error } = useComponents();

  const { t } = useTranslation();

  return (
    <div style={{ padding: '1rem' }}>
      <Helmet>
        <title>{t('components')}</title>
      </Helmet>
      <h1>{t('components')}</h1>

      {isLoading && (
        <div style={{ display: 'flex', justifyContent: 'center', marginTop: '1rem' }}>
          <CircularProgress />
        </div>
      )}

      {isError && (
        <Alert severity="error" style={{ marginTop: '1rem' }}>
          {t('error')}: {error?.message}
        </Alert>
      )}

      {components && !isLoading && !isError && <ComponentTable components={components} />}
    </div>
  );
}

export default HomePage;
