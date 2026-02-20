import { useNavigate, useParams } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import { CircularProgress, Alert, Typography, useTheme } from '@mui/material';
import { toast } from 'react-toastify';
import { Helmet } from 'react-helmet-async';
import { useComponentById, useDeleteComponent } from '../query/components.query';
import ComponentCard from '../components/ComponentCard';

function ComponentDetailsPage() {
  const { id } = useParams();
  const { t } = useTranslation();
  const theme = useTheme();
  const navigate = useNavigate();

  const idNumber = Number(id);

  const { data: component, isLoading, isError, error } = useComponentById(idNumber);
  const { mutate: deleteComponent, isError: deleteError, error: deleteErrorMessage } = useDeleteComponent();

  const handleDelete = () => {
    deleteComponent(idNumber, {
      onSuccess: () => {
        toast.success(t('component_deleted_successfully'), {
          style: { backgroundColor: theme.palette.background.default, color: theme.palette.text.primary },
        });
        navigate('/');
      },
      onError: () => {
        toast.error(t('error_delete_component'), {
          style: { backgroundColor: theme.palette.background.default, color: theme.palette.text.primary },
        });
      },
    });
  };

  const handleEdit = () => {
    navigate(`/components/edit/${id}`);
  };

  return (
    <div style={{ padding: '1rem' }}>
      <Helmet>
        <title>{t('details')}</title>
      </Helmet>
      <Typography variant="h4">{t('component_details')}</Typography>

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

      {Number.isNaN(idNumber) && (
        <Alert severity="error" style={{ marginTop: '1rem' }}>
          {t('error_400')}
        </Alert>
      )}

      {component && !isLoading && !isError && (
        <ComponentCard component={component} onEdit={handleEdit} onDelete={handleDelete} />
      )}

      {deleteError && (
        <Alert severity="error" style={{ marginTop: '1rem' }}>
          {t('error_delete_component')} {deleteErrorMessage?.message}
        </Alert>
      )}
    </div>
  );
}

export default ComponentDetailsPage;
