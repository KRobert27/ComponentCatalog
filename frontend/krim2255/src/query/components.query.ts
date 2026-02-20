import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import {
  getComponents,
  getComponentById,
  deleteComponent,
  updateComponent,
  createComponent,
} from '../api/components.api';
import { ComponentOutDto } from '../types/Component';

export const useComponents = () => {
  return useQuery<ComponentOutDto[]>({
    queryKey: ['components'],
    queryFn: getComponents,
  });
};

export const useComponentById = (id: number) => {
  return useQuery<ComponentOutDto>({
    queryKey: ['component', id],
    queryFn: () => getComponentById(id),
    enabled: !Number.isNaN(id),
  });
};

export const useCreateComponent = () => {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: createComponent,
    onSuccess: (data) => {
      queryClient.invalidateQueries({ queryKey: ['components'] });
      queryClient.invalidateQueries({ queryKey: ['component', data.id] });
    },
  });
};

export const useUpdateComponent = () => {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: updateComponent,
    onSuccess: (data) => {
      queryClient.invalidateQueries({ queryKey: ['components'] });
      queryClient.invalidateQueries({ queryKey: ['component', data.id] });
    },
  });
};

export const useDeleteComponent = () => {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: deleteComponent,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['components'] });
    },
  });
};
