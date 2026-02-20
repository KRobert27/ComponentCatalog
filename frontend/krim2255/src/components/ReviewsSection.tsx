import { useEffect, useState } from 'react';
import {
  Typography,
  Rating,
  Card,
  CardContent,
  CircularProgress,
  Alert,
  Pagination,
  Button,
  Box,
  useTheme,
} from '@mui/material';
import { useTranslation } from 'react-i18next';
import { toast } from 'react-toastify';
import { useDeleteReview, useReviewsByComponent } from '../query/reviews.query';
import { ReviewOutDto } from '../types/Reviews';

function ReviewsSection({ componentId }: { componentId: number }) {
  const { data: reviews, isLoading, isError, error } = useReviewsByComponent(componentId);

  const { mutate: removeReview, isError: isDeleteError, error: deleteError } = useDeleteReview();

  const { t } = useTranslation();
  const theme = useTheme();

  const [page, setPage] = useState(1);
  const perPage = 3;

  const paginatedReviews = reviews?.slice((page - 1) * perPage, page * perPage);

  const handlePageChange = (value: number) => {
    setPage(value);
  };

  const handleDeleteReview = (reviewId: number) => {
    removeReview(
      { componentId, reviewId },
      {
        onSuccess: () => {
          if (reviews) {
            const remainingItems = reviews.length - 1;
            const lastPage = Math.ceil(remainingItems / perPage);
            if (page > lastPage && lastPage > 0) {
              setPage(lastPage);
            }
          }
          toast.success(t('review_deleted_successfully'), {
            style: { backgroundColor: theme.palette.background.default, color: theme.palette.text.primary },
          });
        },
        onError: () => {
          toast.error(t('error_delete_review'), {
            style: { backgroundColor: theme.palette.background.default, color: theme.palette.text.primary },
          });
        },
      },
    );
  };

  useEffect(() => {
    if (reviews) {
      const totalReviews = reviews.length;
      const lastPage = Math.ceil(totalReviews / perPage);
      if (page < lastPage) {
        setPage(lastPage);
      }
    }
  }, [reviews]);

  const averageRating = reviews ? reviews.reduce((sum, review) => sum + review.rating, 0) / reviews.length : 0;

  return (
    <div style={{ marginTop: '1rem' }}>
      <Box display="flex" justifyContent="space-between" alignItems="center">
        <Typography variant="h4">{t('reviews')}</Typography>
        {reviews && reviews.length > 0 && (
          <Box display="flex" alignItems="center">
            <Typography variant="h5" style={{ marginRight: '0.5rem' }}>
              {t('avg_rating')}
            </Typography>
            <Rating value={averageRating} readOnly size="large" precision={0.5} />
          </Box>
        )}
      </Box>

      {isLoading && (
        <div style={{ display: 'flex', justifyContent: 'center' }}>
          <CircularProgress />
        </div>
      )}

      {isError && (
        <Alert severity="error" style={{ marginTop: '1rem' }}>
          {t('error')}: {error?.message}
        </Alert>
      )}

      {isDeleteError && (
        <Alert severity="error" style={{ marginTop: '1rem', marginBottom: '1rem' }}>
          {t('error_delete_review')}: {deleteError?.message}
        </Alert>
      )}

      {reviews && reviews.length === 0 && !isLoading && <Typography>{t('no_reviews')}</Typography>}

      {reviews && reviews.length > 0 && (
        <div>
          {paginatedReviews?.map((review: ReviewOutDto) => (
            <Card
              key={review.id}
              sx={{
                backgroundColor: 'background.default',
                boxShadow: 3,
                borderRadius: '0.5rem',
                padding: '0.5rem',
                margin: '0.5rem',
              }}
            >
              <CardContent style={{ position: 'relative', paddingTop: '1.5rem', paddingRight: '5rem' }}>
                <Rating
                  name="read-only"
                  value={review.rating}
                  size="small"
                  readOnly
                  style={{ position: 'absolute', top: 0, right: 0, paddingRight: '1rem' }}
                />
                <Typography variant="body2">{review.content}</Typography>
                <Button
                  variant="contained"
                  color="error"
                  size="small"
                  onClick={() => handleDeleteReview(review.id)}
                  style={{
                    marginLeft: '0.5rem',
                    marginRight: '0.5rem',
                    position: 'absolute',
                    bottom: 0,
                    right: 0,
                    marginBottom: '0.5rem',
                  }}
                >
                  {t('delete')}
                </Button>
              </CardContent>
            </Card>
          ))}

          {reviews.length > 0 && (
            <Pagination
              count={Math.ceil((reviews?.length ?? 0) / perPage)}
              page={page}
              onChange={(_, value) => handlePageChange(value)}
              color="primary"
              style={{ display: 'flex', justifyContent: 'center', marginTop: '1rem' }}
            />
          )}
        </div>
      )}
    </div>
  );
}

export default ReviewsSection;
