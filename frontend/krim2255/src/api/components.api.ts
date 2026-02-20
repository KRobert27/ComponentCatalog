import { ComponentInDto, ComponentOutDto } from '../types/Component';
import componentsApi from './common.api';

export const getComponents = async (): Promise<ComponentOutDto[]> => {
  const response = await componentsApi.get('');
  return response.data;
};

export const getComponentById = async (id: number): Promise<ComponentOutDto> => {
  const response = await componentsApi.get(`/${id}`);
  return response.data;
};

export const createComponent = async (component: ComponentInDto): Promise<ComponentOutDto> => {
  const response = await componentsApi.post('', component);
  return response.data;
};

export const updateComponent = async ({
  id,
  component,
}: {
  id: number;
  component: ComponentInDto;
}): Promise<ComponentOutDto> => {
  const response = await componentsApi.put(`/${id}`, component);
  return response.data;
};

export const deleteComponent = async (id: number): Promise<void> => {
  await componentsApi.delete(`/${id}`);
};
