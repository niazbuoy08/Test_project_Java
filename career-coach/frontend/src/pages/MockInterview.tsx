import React from 'react';
import { Layout } from '../components/Layout';
import { Typography, Card, CardContent } from '@mui/material';

const MockInterview: React.FC = () => {
  return (
    <Layout>
      <Card>
        <CardContent>
          <Typography variant="h4" gutterBottom>
            Mock Interview
          </Typography>
          <Typography variant="body1">
            Mock interview functionality coming soon...
          </Typography>
        </CardContent>
      </Card>
    </Layout>
  );
};

export default MockInterview;