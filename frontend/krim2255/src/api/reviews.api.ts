import { ReviewInDto, ReviewOutDto } from '../types/Reviews';
import componentsApi from './common.api';

export const getReviewsByComponent = async (componentId: number): Promise<ReviewOutDto[]> => {
  const response = await componentsApi.get(`/${componentId}/reviews`);
  return response.data;
};

export const createReview = async ({
  componentId,
  review,
}: {
  componentId: number;
  review: ReviewInDto;
}): Promise<ReviewOutDto> => {
  const response = await componentsApi.post(`/${componentId}/reviews`, review);
  return response.data;
};

export const deleteReview = async (componentId: number, reviewId: number): Promise<void> => {
  await componentsApi.delete(`/${componentId}/reviews/${reviewId}`);
};
