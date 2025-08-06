import React, { useState, useEffect } from 'react';
import {
  Card,
  CardContent,
  Typography,
  Box,
  Avatar,
  IconButton,
  Button,
  LinearProgress,
  Chip,
} from '@mui/material';
import {
  Person as PersonIcon,
  Description as CVIcon,
  Quiz as TestIcon,
  RecordVoiceOver as InterviewIcon,
  TrendingUp as TrendingIcon,
  Star as StarIcon,
} from '@mui/icons-material';
import { useNavigate } from 'react-router-dom';
import { Layout } from '../components/Layout';
import { useAuth } from '../context/AuthContext';
import { authService } from '../services/authService';

interface DashboardStats {
  totalCVsUploaded: number;
  totalTestsTaken: number;
  totalInterviews: number;
  averageTestScore?: number;
  averageInterviewScore?: number;
}

const Dashboard: React.FC = () => {
  const navigate = useNavigate();
  const { user } = useAuth();
  const [stats, setStats] = useState<DashboardStats>({
    totalCVsUploaded: 0,
    totalTestsTaken: 0,
    totalInterviews: 0,
  });
  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    const fetchDashboardData = async () => {
      try {
        const dashboardData = await authService.getDashboard();
        setStats({
          totalCVsUploaded: dashboardData.totalCVsUploaded || 0,
          totalTestsTaken: dashboardData.totalTestsTaken || 0,
          totalInterviews: dashboardData.totalInterviews || 0,
          averageTestScore: dashboardData.averageTestScore,
          averageInterviewScore: dashboardData.averageInterviewScore,
        });
      } catch (error) {
        console.error('Failed to fetch dashboard data:', error);
      } finally {
        setIsLoading(false);
      }
    };

    fetchDashboardData();
  }, []);

  const quickActions = [
    {
      title: 'Upload CV',
      description: 'Get AI-powered feedback on your resume',
      icon: <CVIcon fontSize="large" />,
      color: '#1976d2',
      action: () => navigate('/cv-upload'),
    },
    {
      title: 'Take Aptitude Test',
      description: 'Assess your skills with domain-specific tests',
      icon: <TestIcon fontSize="large" />,
      color: '#388e3c',
      action: () => navigate('/aptitude-test'),
    },
    {
      title: 'Mock Interview',
      description: 'Practice with AI-driven interview sessions',
      icon: <InterviewIcon fontSize="large" />,
      color: '#f57c00',
      action: () => navigate('/mock-interview'),
    },
  ];

  const StatCard: React.FC<{
    title: string;
    value: number | string;
    icon: React.ReactNode;
    color: string;
    subtitle?: string;
  }> = ({ title, value, icon, color, subtitle }) => (
    <Card sx={{ height: '100%' }}>
      <CardContent>
        <Box display="flex" alignItems="center" justifyContent="space-between">
          <Box>
            <Typography color="textSecondary" gutterBottom>
              {title}
            </Typography>
            <Typography variant="h4" component="div">
              {value}
            </Typography>
            {subtitle && (
              <Typography variant="body2" color="textSecondary">
                {subtitle}
              </Typography>
            )}
          </Box>
          <Avatar sx={{ bgcolor: color, width: 56, height: 56 }}>
            {icon}
          </Avatar>
        </Box>
      </CardContent>
    </Card>
  );

  return (
    <Layout>
      <Box>
        {/* Welcome Section */}
        <Card sx={{ mb: 3, bgcolor: 'primary.main', color: 'primary.contrastText' }}>
          <CardContent>
            <Box display="flex" alignItems="center" justifyContent="space-between">
              <Box>
                <Typography variant="h4" gutterBottom>
                  Welcome back, {user?.firstName}!
                </Typography>
                <Typography variant="h6">
                  Ready to boost your career potential? Let's get started.
                </Typography>
                <Chip
                  icon={<StarIcon />}
                  label={`${user?.domain || 'General'} Professional`}
                  sx={{ mt: 1, bgcolor: 'rgba(255,255,255,0.2)' }}
                />
              </Box>
              <Avatar
                sx={{
                  width: 80,
                  height: 80,
                  bgcolor: 'secondary.main',
                  fontSize: '2rem',
                }}
              >
                {user?.firstName?.charAt(0)}{user?.lastName?.charAt(0)}
              </Avatar>
            </Box>
          </CardContent>
        </Card>

        {/* Statistics */}
        <Box sx={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(250px, 1fr))', gap: 3, mb: 3 }}>
          <StatCard
            title="CVs Reviewed"
            value={stats.totalCVsUploaded}
            icon={<CVIcon />}
            color="#1976d2"
          />
          <StatCard
            title="Tests Taken"
            value={stats.totalTestsTaken}
            icon={<TestIcon />}
            color="#388e3c"
            subtitle={stats.averageTestScore ? `Avg: ${stats.averageTestScore.toFixed(1)}%` : ''}
          />
          <StatCard
            title="Interviews Completed"
            value={stats.totalInterviews}
            icon={<InterviewIcon />}
            color="#f57c00"
            subtitle={stats.averageInterviewScore ? `Avg: ${stats.averageInterviewScore.toFixed(1)}%` : ''}
          />
          <StatCard
            title="Progress Score"
            value={`${Math.round((stats.totalCVsUploaded + stats.totalTestsTaken + stats.totalInterviews) * 10)}%`}
            icon={<TrendingIcon />}
            color="#7b1fa2"
            subtitle="Overall completion"
          />
        </Box>

        {/* Quick Actions */}
        <Typography variant="h5" gutterBottom sx={{ mt: 4, mb: 2 }}>
          Quick Actions
        </Typography>
        <Box sx={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(300px, 1fr))', gap: 3 }}>
          {quickActions.map((action, index) => (
            <Card 
              key={index}
              sx={{ 
                height: '100%', 
                cursor: 'pointer',
                transition: 'transform 0.2s',
                '&:hover': {
                  transform: 'translateY(-4px)',
                  boxShadow: 3,
                },
              }}
              onClick={action.action}
            >
              <CardContent>
                <Box textAlign="center">
                  <Avatar
                    sx={{
                      bgcolor: action.color,
                      width: 72,
                      height: 72,
                      mx: 'auto',
                      mb: 2,
                    }}
                  >
                    {action.icon}
                  </Avatar>
                  <Typography variant="h6" gutterBottom>
                    {action.title}
                  </Typography>
                  <Typography variant="body2" color="textSecondary" paragraph>
                    {action.description}
                  </Typography>
                  <Button variant="contained" fullWidth>
                    Get Started
                  </Button>
                </Box>
              </CardContent>
            </Card>
          ))}
        </Box>

        {/* Progress Section */}
        <Card sx={{ mt: 3 }}>
          <CardContent>
            <Typography variant="h6" gutterBottom>
              Your Journey Progress
            </Typography>
            <Box sx={{ mb: 2 }}>
              <Typography variant="body2" color="textSecondary">
                Complete all activities to maximize your job readiness
              </Typography>
            </Box>
            <Box sx={{ mb: 1 }}>
              <Typography variant="body2">CV Analysis</Typography>
              <LinearProgress 
                variant="determinate" 
                value={stats.totalCVsUploaded > 0 ? 100 : 0} 
                sx={{ height: 8, borderRadius: 4 }}
              />
            </Box>
            <Box sx={{ mb: 1 }}>
              <Typography variant="body2">Aptitude Assessment</Typography>
              <LinearProgress 
                variant="determinate" 
                value={Math.min(stats.totalTestsTaken * 20, 100)} 
                sx={{ height: 8, borderRadius: 4 }}
              />
            </Box>
            <Box>
              <Typography variant="body2">Interview Practice</Typography>
              <LinearProgress 
                variant="determinate" 
                value={Math.min(stats.totalInterviews * 25, 100)} 
                sx={{ height: 8, borderRadius: 4 }}
              />
            </Box>
          </CardContent>
        </Card>
      </Box>
    </Layout>
  );
};

export default Dashboard;