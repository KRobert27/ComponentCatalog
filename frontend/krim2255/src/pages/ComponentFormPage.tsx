import { useNavigate, useParams } from 'react-router-dom';
import React, { useEffect, useState } from 'react';
import { Alert, Box, Button, CircularProgress, TextField, Typography } from '@mui/material';
import { toast } from 'react-toastify';
import axios from 'axios';
import { useTranslation } from 'react-i18next';
import { Helmet } from 'react-helmet-async';
import { useTheme } from '@mui/material/styles';
import { useComponentById, useCreateComponent, useUpdateComponent } from '../query/components.query';
import { ComponentInDto } from '../types/Component';

function ComponentFormPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const { t } = useTranslation();
  const theme = useTheme();

  const isEditing = Boolean(id);

  const { data: component, isLoading, isError } = useComponentById(Number(id));
  const { mutate: createComponent, isError: isCreateError, error: createError } = useCreateComponent();
  const { mutate: updateComponent, isError: isUpdateError, error: updateError } = useUpdateComponent();

  const [name, setName] = useState('');
  const [type, setType] = useState('');
  const [price, setPrice] = useState('');
  const [weight, setWeight] = useState('');
  const [inStock, setInStock] = useState(true);

  useEffect(() => {
    if (id && component) {
      setName(component.name);
      setType(component.type);
      setPrice(component.price.toString());
      setWeight(component.weight.toString());
      setInStock(component.inStock);
    } else {
      setName('');
      setType('');
      setPrice('');
      setWeight('');
      setInStock(false);
    }
  }, [id, component]);

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();

    const componentData: ComponentInDto = {
      name,
      type,
      price: Number(price),
      weight: Number(weight),
      inStock,
    };
    if (isEditing) {
      updateComponent(
        { id: Number(id), component: componentData },
        {
          onSuccess: (data) => {
            toast.success(t('component_updated_successfully'), {
              style: { backgroundColor: theme.palette.background.default, color: theme.palette.text.primary },
            });
            navigate(`/components/${data.id}`);
          },
          onError: () => {
            toast.error(t('error_update_component'), {
              style: { backgroundColor: theme.palette.background.default, color: theme.palette.text.primary },
            });
          },
        },
      );
    } else {
      createComponent(componentData, {
        onSuccess: (data) => {
          toast.success(t('component_added_successfully'), {
            style: { backgroundColor: theme.palette.background.default, color: theme.palette.text.primary },
          });
          navigate(`/components/${data.id}`);
        },
        onError: () => {
          toast.error(t('error_create_component'), {
            style: { backgroundColor: theme.palette.background.default, color: theme.palette.text.primary },
          });
        },
      });
    }
  };
  if (isLoading && isEditing) {
    return (
      <div style={{ display: 'flex', justifyContent: 'center', marginTop: '1rem' }}>
        <CircularProgress />
      </div>
    );
  }
  if (isError && !component) {
    return (
      <div style={{ padding: '1rem' }}>
        <Typography variant="h4" gutterBottom>
          {t('component_not_found')}
        </Typography>
        <Button variant="outlined" color="secondary" onClick={() => navigate('/')} sx={{ ml: 2 }}>
          {t('go_back')}
        </Button>
      </div>
    );
  }
  return (
    <div
      style={{
        display: 'flex',
        justifyContent: 'center',
        alignItems: 'center',
        paddingTop: '2rem',
      }}
    >
      <Helmet>
        <title>{isEditing ? t('edit_component') : t('add_new_component')}</title>
      </Helmet>
      <Box
        sx={{
          width: '35%',
          padding: '2rem',
          backgroundColor: theme.palette.background.default === '#e3f2fd' ? '#fff' : theme.palette.background.default,
          borderRadius: '0.5rem',
          boxShadow: '0 0.25rem 0.625rem rgba(0, 0, 0, 0.1)',
          border: `0.05rem solid ${theme.palette.primary.main}`,
        }}
      >
        <Typography variant="h4" gutterBottom>
          {isEditing ? t('edit_component') : t('add_new_component')}
        </Typography>

        {isError && (
          <Alert severity="error" sx={{ marginTop: '1rem' }}>
            {t('failed_to_load_component')}
          </Alert>
        )}
        {isCreateError && (
          <Alert severity="error" sx={{ marginTop: '1rem' }}>
            {axios.isAxiosError(createError) &&
              (createError?.response?.data.join(', ') || t('error_creating_component'))}
          </Alert>
        )}
        {isUpdateError && (
          <Alert severity="error" sx={{ marginTop: '1rem' }}>
            {axios.isAxiosError(updateError) &&
              (updateError?.response?.data.join(', ') || t('error_updating_component'))}
          </Alert>
        )}
        <Box component="form" sx={{ mt: 2 }} onSubmit={handleSubmit}>
          <TextField
            label={t('name')}
            value={name}
            onChange={(e) => setName(e.target.value)}
            fullWidth
            required
            sx={{
              marginBottom: '1rem',
            }}
          />
          <TextField
            label={t('type')}
            value={type}
            onChange={(e) => setType(e.target.value)}
            fullWidth
            required
            sx={{ marginBottom: '1rem' }}
          />
          <TextField
            label={t('price')}
            value={price}
            onChange={(e) => setPrice(e.target.value)}
            fullWidth
            type="number"
            required
            sx={{ marginBottom: '1rem' }}
          />
          <TextField
            label={t('weight')}
            value={weight}
            onChange={(e) => setWeight(e.target.value)}
            fullWidth
            type="number"
            required
            sx={{ marginBottom: '1rem' }}
          />
          <Box
            sx={{
              textDecoration: 'none',
              color: 'text.secondary',
            }}
          >
            <label htmlFor="inStock">
              <input id="inStock" type="checkbox" checked={inStock} onChange={() => setInStock((prev) => !prev)} />
              {t('in_stock')}
            </label>
          </Box>
          <Box sx={{ mt: 2, display: 'flex', justifyContent: 'flex-end' }}>
            <Button variant="outlined" color="error" onClick={() => navigate('/')} sx={{ mr: 2 }}>
              {t('cancel')}
            </Button>
            <Button type="submit" variant="contained" color="primary">
              {isEditing ? t('update') : t('create')}
            </Button>
          </Box>
        </Box>
      </Box>
    </div>
  );
}

export default ComponentFormPage;
