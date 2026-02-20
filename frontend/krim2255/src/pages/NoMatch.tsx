import { useEffect } from 'react';
import { Helmet } from 'react-helmet-async';
import { useTranslation } from 'react-i18next';
import { useLocation, useNavigate } from 'react-router-dom';

function NoMatch() {
  const location = useLocation();
  const navigate = useNavigate();
  const { t } = useTranslation();

  useEffect(() => {
    const timeout = setTimeout(() => {
      navigate('/');
    }, 3000);

    return () => clearTimeout(timeout);
  }, [navigate]);

  return (
    <h3>
      <Helmet>
        <title>{t('not_found')}</title>
      </Helmet>
      {t('could_not_find_page')}
      <i>{location.pathname}</i>, {t('redirecting_to_home')}
    </h3>
  );
}

export default NoMatch;
