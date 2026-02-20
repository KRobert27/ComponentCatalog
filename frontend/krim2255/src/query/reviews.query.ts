import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { createReview, deleteReview, getReviewsByComponent } from '../api/reviews.api';
import { ReviewOutDto } from '../types/Reviews';

export const useReviewsByComponent = (componentId: number) => {
  return useQuery<ReviewOutDto[]>({
    queryKey: ['reviews', componentId],
    queryFn: () => getReviewsByComponent(componentId),
    enabled: !Number.isNaN(componentId),
  });
};

export const useCreateReview = () => {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: createReview,
    onSuccess: (_, variables) => {
      queryClient.invalidateQueries({ queryKey: ['reviews', variables.componentId] });
    },
  });
};

export const useDeleteReview = () => {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: ({ componentId, reviewId }: { componentId: number; reviewId: number }) =>
      deleteReview(componentId, reviewId),
    onSuccess: (_, { componentId }) => {
      queryClient.invalidateQueries({ queryKey: ['reviews', componentId] });
    },
  });
};
