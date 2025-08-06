import React from 'react';
import { Container, Typography, Card, CardContent } from '@mui/material';

const Register: React.FC = () => {
  return (
    <Container maxWidth="sm">
      <Card sx={{ mt: 8 }}>
        <CardContent>
          <Typography variant="h4" align="center">
            Register Page
          </Typography>
          <Typography variant="body1" align="center" sx={{ mt: 2 }}>
            Registration form coming soon...
          </Typography>
        </CardContent>
      </Card>
    </Container>
  );
};

export default Register;