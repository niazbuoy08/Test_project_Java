import React from 'react';
import { Layout } from '../components/Layout';
import { Typography, Card, CardContent } from '@mui/material';

const AptitudeTest: React.FC = () => {
  return (
    <Layout>
      <Card>
        <CardContent>
          <Typography variant="h4" gutterBottom>
            Aptitude Tests
          </Typography>
          <Typography variant="body1">
            Aptitude test functionality coming soon...
          </Typography>
        </CardContent>
      </Card>
    </Layout>
  );
};

export default AptitudeTest;