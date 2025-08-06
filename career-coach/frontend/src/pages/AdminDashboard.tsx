import React from 'react';
import { Layout } from '../components/Layout';
import { Typography, Card, CardContent } from '@mui/material';

const AdminDashboard: React.FC = () => {
  return (
    <Layout>
      <Card>
        <CardContent>
          <Typography variant="h4" gutterBottom>
            Admin Dashboard
          </Typography>
          <Typography variant="body1">
            Admin dashboard functionality coming soon...
          </Typography>
        </CardContent>
      </Card>
    </Layout>
  );
};

export default AdminDashboard;