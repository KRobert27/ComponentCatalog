import { Button, TextField, Rating, Card, CardContent, Typography } from '@mui/material';
import { useState } from 'react';
import { useTranslation } from 'react-i18next';

function ReviewForm({
  onCancel,
  onSubmit,
}: {
  onCancel: () => void;
  onSubmit: (rating: number, comment: string) => void;
}) {
  const [rating, setRating] = useState<number | null>(2);
  const [comment, setComment] = useState<string>('');
  const { t } = useTranslation();

  const handleSubmit = () => {
    if (rating !== null && comment.trim()) {
      onSubmit(rating, comment);
      setRating(null);
      setComment('');
    }
  };

  return (
    <Card
      sx={{
        boxShadow: 3,
        borderRadius: '0.5rem',
        padding: '0.5rem',
        margin: '0.5rem',
      }}
    >
      <CardContent>
        <Typography variant="h6">{t('add_review')}</Typography>
        <div style={{ marginTop: '1rem' }}>
          <Rating value={rating} onChange={(_, newValue) => setRating(newValue)} size="large" />
        </div>
        <div style={{ marginTop: '1rem' }}>
          <TextField
            label={t('comment')}
            variant="outlined"
            multiline
            rows={4}
            fullWidth
            value={comment}
            onChange={(e) => setComment(e.target.value)}
            style={{ marginBottom: '1rem' }}
          />
        </div>
        <div style={{ marginTop: '1rem' }}>
          <Button variant="outlined" color="error" onClick={onCancel}>
            {t('cancel')}
          </Button>
          <Button
            variant="contained"
            color="success"
            onClick={handleSubmit}
            style={{ marginLeft: '1rem' }}
            disabled={!comment.trim()}
          >
            {t('submit')}
          </Button>
        </div>
      </CardContent>
    </Card>
  );
}

export default ReviewForm;
