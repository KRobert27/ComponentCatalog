import { useState } from 'react';
import { Card, CardContent, Typography, Button, Alert, useTheme } from '@mui/material';
import axios from 'axios';
import { toast } from 'react-toastify';
import { useTranslation } from 'react-i18next';
import { ComponentOutDto } from '../types/Component';
import ReviewsSection from './ReviewsSection';
import ReviewForm from './ReviewForm';
import { useCreateReview } from '../query/reviews.query';

function ComponentCard({
  component,
  onEdit,
  onDelete,
}: {
  component: ComponentOutDto;
  onEdit: () => void;
  onDelete: () => void;
}) {
  const [showReviews, setShowReviews] = useState(false);
  const [showReviewForm, setShowReviewForm] = useState(false);

  const { t } = useTranslation();
  const theme = useTheme();

  const { mutate: createReview, isError: isCreateReviewError, error: createReviewError } = useCreateReview();

  const handleShowReviews = () => {
    setShowReviews(!showReviews);
  };

  const handleAddReviewClick = () => {
    setShowReviewForm(true);
  };
  const handleCancelReviewForm = () => {
    setShowReviewForm(false);
  };

  const handleSubmitReview = (rating: number, comment: string) => {
    createReview(
      {
        componentId: component.id,
        review: {
          rating,
          content: comment,
        },
      },
      {
        onSuccess: () => {
          toast.success(t('review_added_successfully'), {
            style: { backgroundColor: theme.palette.background.default, color: theme.palette.text.primary },
          });
        },
        onError: () => {
          toast.error(t('error_adding_review'), {
            style: { backgroundColor: theme.palette.background.default, color: theme.palette.text.primary },
          });
        },
      },
    );
    setShowReviewForm(false);
  };

  return (
    <>
      <Card
        sx={{
          boxShadow: 3,
          borderRadius: '0.5rem',
          padding: '0.5rem',
          margin: '0.5rem',
        }}
      >
        <CardContent>
          <Typography variant="h5">
            {t('name')}: {component.name}
          </Typography>
          <Typography variant="body1" color="text.primary">
            <strong>{t('id')}:</strong> {component.id}
          </Typography>
          <Typography variant="body1" color="text.primary">
            <strong>{t('type')}:</strong> {component.type}
          </Typography>
          <Typography variant="body1" color="text.primary">
            <strong>{t('price')}:</strong> {component.price} $
          </Typography>
          <Typography variant="body1" color="text.primary">
            <strong>{t('weight')}:</strong> {component.weight} g
          </Typography>
          <Typography variant="body1" color="text.primary">
            <strong>{t('in_stock')}:</strong> {component.inStock ? 'In Stock' : 'Out of Stock'}
          </Typography>
          <div style={{ marginTop: '1rem' }}>
            <Button variant="contained" color="primary" onClick={onEdit}>
              {t('edit')}
            </Button>
            <Button variant="contained" color="error" onClick={onDelete} style={{ marginLeft: '0.5rem' }}>
              {t('delete')}
            </Button>
          </div>
        </CardContent>
      </Card>
      <div style={{ marginTop: '1rem', display: 'flex', justifyContent: 'center' }}>
        <Button variant="contained" onClick={handleShowReviews} color="primary">
          {showReviews ? t('hide_reviews') : t('show_reviews')}
        </Button>
        <Button variant="contained" color="primary" onClick={handleAddReviewClick} style={{ marginLeft: '1rem' }}>
          {t('add_review')}
        </Button>
      </div>
      {isCreateReviewError && (
        <Alert severity="error" sx={{ marginTop: '1rem' }}>
          {axios.isAxiosError(createReviewError) &&
            (createReviewError?.response?.data.join(', ') || t('error_adding_review'))}
        </Alert>
      )}

      {showReviewForm && (
        <Card
          sx={{
            backgroundColor: 'background.default',
            borderRadius: '0.5rem',
            padding: '0.5rem',
            margin: '0.5rem',
            boxShadow: 0,
          }}
        >
          <CardContent>
            <ReviewForm onCancel={handleCancelReviewForm} onSubmit={handleSubmitReview} />
          </CardContent>
        </Card>
      )}

      {showReviews && (
        <Card
          sx={{
            boxShadow: 3,
            borderRadius: '0.5rem',
            padding: '0.5rem',
            margin: '0.5rem',
          }}
        >
          <CardContent>
            <ReviewsSection componentId={component.id} />
          </CardContent>
        </Card>
      )}
    </>
  );
}

export default ComponentCard;
