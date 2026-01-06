import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Users from '../components/Users.vue';
import UserDetail from '../components/UserDetail.vue';
import Hosts from '../components/Hosts.vue';
import HostDetail from '../components/HostDetail.vue';
import Guests from '../components/Guests.vue';
import GuestDetail from '../components/GuestDetail.vue';
import Listings from '../components/Listings.vue';
import ListingDetail from '../components/ListingDetail.vue';
import Bookings from '../components/Bookings.vue';
import BookingDetail from '../components/BookingDetail.vue';
import Reviews from '../components/Reviews.vue';
import ReviewDetail from '../components/ReviewDetail.vue';
import Payments from '../components/Payments.vue';
import PaymentDetail from '../components/PaymentDetail.vue';
import Amenitys from '../components/Amenitys.vue';
import AmenityDetail from '../components/AmenityDetail.vue';
import ListingAmenitys from '../components/ListingAmenitys.vue';
import ListingAmenityDetail from '../components/ListingAmenityDetail.vue';
import Messages from '../components/Messages.vue';
import MessageDetail from '../components/MessageDetail.vue';
import Invoices from '../components/Invoices.vue';
import InvoiceDetail from '../components/InvoiceDetail.vue';
import Discounts from '../components/Discounts.vue';
import DiscountDetail from '../components/DiscountDetail.vue';
import ReservationRequests from '../components/ReservationRequests.vue';
import ReservationRequestDetail from '../components/ReservationRequestDetail.vue';
import Issues from '../components/Issues.vue';
import IssueDetail from '../components/IssueDetail.vue';
import HostResponses from '../components/HostResponses.vue';
import HostResponseDetail from '../components/HostResponseDetail.vue';
import Maintenances from '../components/Maintenances.vue';
import MaintenanceDetail from '../components/MaintenanceDetail.vue';
import SupportTickets from '../components/SupportTickets.vue';
import SupportTicketDetail from '../components/SupportTicketDetail.vue';
import Photos from '../components/Photos.vue';
import PhotoDetail from '../components/PhotoDetail.vue';
import Notifications from '../components/Notifications.vue';
import NotificationDetail from '../components/NotificationDetail.vue';
import CalendarEvents from '../components/CalendarEvents.vue';
import CalendarEventDetail from '../components/CalendarEventDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/users',
    name: 'Users',
    component: Users
  },
  {
    path: '/user/:id',
    name: 'UserDetail',
    component: UserDetail,
    props: true
  },
  {
    path: '/hosts',
    name: 'Hosts',
    component: Hosts
  },
  {
    path: '/host/:id',
    name: 'HostDetail',
    component: HostDetail,
    props: true
  },
  {
    path: '/guests',
    name: 'Guests',
    component: Guests
  },
  {
    path: '/guest/:id',
    name: 'GuestDetail',
    component: GuestDetail,
    props: true
  },
  {
    path: '/listings',
    name: 'Listings',
    component: Listings
  },
  {
    path: '/listing/:id',
    name: 'ListingDetail',
    component: ListingDetail,
    props: true
  },
  {
    path: '/bookings',
    name: 'Bookings',
    component: Bookings
  },
  {
    path: '/booking/:id',
    name: 'BookingDetail',
    component: BookingDetail,
    props: true
  },
  {
    path: '/reviews',
    name: 'Reviews',
    component: Reviews
  },
  {
    path: '/review/:id',
    name: 'ReviewDetail',
    component: ReviewDetail,
    props: true
  },
  {
    path: '/payments',
    name: 'Payments',
    component: Payments
  },
  {
    path: '/payment/:id',
    name: 'PaymentDetail',
    component: PaymentDetail,
    props: true
  },
  {
    path: '/amenitys',
    name: 'Amenitys',
    component: Amenitys
  },
  {
    path: '/amenity/:id',
    name: 'AmenityDetail',
    component: AmenityDetail,
    props: true
  },
  {
    path: '/listingAmenitys',
    name: 'ListingAmenitys',
    component: ListingAmenitys
  },
  {
    path: '/listingAmenity/:id',
    name: 'ListingAmenityDetail',
    component: ListingAmenityDetail,
    props: true
  },
  {
    path: '/messages',
    name: 'Messages',
    component: Messages
  },
  {
    path: '/message/:id',
    name: 'MessageDetail',
    component: MessageDetail,
    props: true
  },
  {
    path: '/invoices',
    name: 'Invoices',
    component: Invoices
  },
  {
    path: '/invoice/:id',
    name: 'InvoiceDetail',
    component: InvoiceDetail,
    props: true
  },
  {
    path: '/discounts',
    name: 'Discounts',
    component: Discounts
  },
  {
    path: '/discount/:id',
    name: 'DiscountDetail',
    component: DiscountDetail,
    props: true
  },
  {
    path: '/reservationRequests',
    name: 'ReservationRequests',
    component: ReservationRequests
  },
  {
    path: '/reservationRequest/:id',
    name: 'ReservationRequestDetail',
    component: ReservationRequestDetail,
    props: true
  },
  {
    path: '/issues',
    name: 'Issues',
    component: Issues
  },
  {
    path: '/issue/:id',
    name: 'IssueDetail',
    component: IssueDetail,
    props: true
  },
  {
    path: '/hostResponses',
    name: 'HostResponses',
    component: HostResponses
  },
  {
    path: '/hostResponse/:id',
    name: 'HostResponseDetail',
    component: HostResponseDetail,
    props: true
  },
  {
    path: '/maintenances',
    name: 'Maintenances',
    component: Maintenances
  },
  {
    path: '/maintenance/:id',
    name: 'MaintenanceDetail',
    component: MaintenanceDetail,
    props: true
  },
  {
    path: '/supportTickets',
    name: 'SupportTickets',
    component: SupportTickets
  },
  {
    path: '/supportTicket/:id',
    name: 'SupportTicketDetail',
    component: SupportTicketDetail,
    props: true
  },
  {
    path: '/photos',
    name: 'Photos',
    component: Photos
  },
  {
    path: '/photo/:id',
    name: 'PhotoDetail',
    component: PhotoDetail,
    props: true
  },
  {
    path: '/notifications',
    name: 'Notifications',
    component: Notifications
  },
  {
    path: '/notification/:id',
    name: 'NotificationDetail',
    component: NotificationDetail,
    props: true
  },
  {
    path: '/calendarEvents',
    name: 'CalendarEvents',
    component: CalendarEvents
  },
  {
    path: '/calendarEvent/:id',
    name: 'CalendarEventDetail',
    component: CalendarEventDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
