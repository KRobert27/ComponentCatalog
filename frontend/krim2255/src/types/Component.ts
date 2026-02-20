export type ComponentOutDto = {
  id: number;
  name: string;
  type: string;
  price: number;
  weight: number;
  inStock: boolean;
};

export type ComponentInDto = {
  name: string;
  type: string;
  price: number;
  weight: number;
  inStock: boolean;
};
