import React from 'react';
import { Layout } from '../components/Layout';
import { Typography, Card, CardContent } from '@mui/material';

const Profile: React.FC = () => {
  return (
    <Layout>
      <Card>
        <CardContent>
          <Typography variant="h4" gutterBottom>
            User Profile
          </Typography>
          <Typography variant="body1">
            Profile management coming soon...
          </Typography>
        </CardContent>
      </Card>
    </Layout>
  );
};

export default Profile;