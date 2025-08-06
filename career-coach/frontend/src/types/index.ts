export interface User {
  id: number;
  username: string;
  email: string;
  firstName: string;
  lastName: string;
  phoneNumber?: string;
  education?: string;
  experience?: string;
  domain?: string;
  role: 'USER' | 'ADMIN';
  status: 'ACTIVE' | 'INACTIVE' | 'SUSPENDED';
  createdAt: string;
  lastLoginAt?: string;
}

export interface AuthResponse {
  accessToken: string;
  tokenType: string;
  id: number;
  username: string;
  email: string;
  firstName: string;
  lastName: string;
  roles: string[];
}

export interface LoginRequest {
  username: string;
  password: string;
}

export interface RegisterRequest {
  username: string;
  email: string;
  password: string;
  firstName: string;
  lastName: string;
  phoneNumber?: string;
  education?: string;
  experience?: string;
  domain?: string;
}

export interface CV {
  id: number;
  fileName: string;
  originalFileName: string;
  fileSize: number;
  contentType: string;
  overallScore?: number;
  structureScore?: number;
  contentScore?: number;
  formatScore?: number;
  suggestions?: string;
  strengths?: string;
  weaknesses?: string;
  status: 'UPLOADED' | 'PROCESSING' | 'REVIEWED' | 'ERROR';
  uploadedAt: string;
  reviewedAt?: string;
}

export interface TestModule {
  id: number;
  name: string;
  description: string;
  domain: string;
  category: string;
  totalQuestions: number;
  timeLimit: number;
  difficulty: 'Easy' | 'Medium' | 'Hard';
  status: 'ACTIVE' | 'INACTIVE' | 'DRAFT';
}

export interface TestSession {
  id: number;
  testModule: TestModule;
  totalQuestions: number;
  answeredQuestions: number;
  correctAnswers: number;
  wrongAnswers: number;
  skippedQuestions: number;
  score: number;
  timeSpent: number;
  status: 'IN_PROGRESS' | 'COMPLETED' | 'SUBMITTED' | 'TIMED_OUT' | 'ABANDONED';
  startedAt: string;
  completedAt?: string;
  feedback?: string;
  aiAnalysis?: string;
}

export interface Question {
  id: number;
  questionText: string;
  type: 'MULTIPLE_CHOICE' | 'SINGLE_CHOICE' | 'TEXT_INPUT' | 'CODING' | 'TRUE_FALSE';
  difficulty: 'Easy' | 'Medium' | 'Hard';
  timeLimit: number;
  marks: number;
  options?: QuestionOption[];
  correctAnswer: string;
  explanation?: string;
}

export interface QuestionOption {
  id: number;
  optionText: string;
  optionKey: string;
  isCorrect: boolean;
}

export interface InterviewSession {
  id: number;
  jobRole: string;
  domain: string;
  experienceLevel: string;
  type: 'GENERAL' | 'TECHNICAL' | 'HR' | 'BEHAVIORAL' | 'DOMAIN_SPECIFIC';
  status: 'IN_PROGRESS' | 'COMPLETED' | 'PAUSED' | 'CANCELLED';
  totalQuestions: number;
  answeredQuestions: number;
  totalDuration: number;
  overallScore?: number;
  communicationScore?: number;
  confidenceScore?: number;
  technicalScore?: number;
  clarityScore?: number;
  startedAt: string;
  completedAt?: string;
  overallFeedback?: string;
  strengths?: string;
  improvements?: string;
  recommendations?: string;
}

export interface DashboardData {
  user: User;
  totalCVsUploaded: number;
  totalTestsTaken: number;
  totalInterviews: number;
  averageTestScore?: number;
  averageInterviewScore?: number;
}

export interface ApiResponse<T> {
  data?: T;
  message?: string;
  status: number;
  success: boolean;
}

export interface ErrorResponse {
  message: string;
  status: number;
  error: string;
  path: string;
}