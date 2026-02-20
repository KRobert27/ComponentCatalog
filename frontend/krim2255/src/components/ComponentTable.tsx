import { Link } from 'react-router-dom';
import { Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Paper, Typography } from '@mui/material';
import { useTranslation } from 'react-i18next';
import { ComponentOutDto } from '../types/Component';

function ComponentTable({ components }: { components: ComponentOutDto[] }) {
  const { t } = useTranslation();

  return (
    <TableContainer component={Paper} style={{ marginTop: '1rem', borderRadius: '0.5rem' }}>
      <Table sx={{ minWidth: 550 }}>
        <TableHead>
          <TableRow>
            <TableCell>
              <strong>{t('name')}</strong>
            </TableCell>
            <TableCell>
              <strong>{t('type')}</strong>
            </TableCell>
          </TableRow>
        </TableHead>
        <TableBody>
          {components.map((component) => (
            <TableRow key={component.id}>
              <TableCell>
                <Typography
                  component={Link}
                  to={`/components/${component.id}`}
                  sx={{
                    color: 'text.primary',
                    textDecoration: 'none',
                    '&:hover': {
                      color: 'text.secondary',
                      textDecoration: 'underline',
                    },
                  }}
                >
                  {component.name}
                </Typography>
              </TableCell>
              <TableCell>{component.type}</TableCell>
            </TableRow>
          ))}
        </TableBody>
      </Table>
    </TableContainer>
  );
}

export default ComponentTable;
