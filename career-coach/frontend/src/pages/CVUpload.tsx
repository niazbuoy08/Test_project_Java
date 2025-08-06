import React from 'react';
import { Layout } from '../components/Layout';
import { Typography, Card, CardContent } from '@mui/material';

const CVUpload: React.FC = () => {
  return (
    <Layout>
      <Card>
        <CardContent>
          <Typography variant="h4" gutterBottom>
            CV Upload & Review
          </Typography>
          <Typography variant="body1">
            CV upload functionality coming soon...
          </Typography>
        </CardContent>
      </Card>
    </Layout>
  );
};

export default CVUpload;