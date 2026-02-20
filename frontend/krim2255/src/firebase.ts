// eslint-disable-next-line import/extensions
import { initializeApp } from 'firebase/app';
// eslint-disable-next-line import/extensions
import { getMessaging, getToken } from 'firebase/messaging';

const firebaseConfig = {
  apiKey: 'AIzaSyBuYKtVQ0T_q6EFFKed8I425P5p9o_AwX4',
  authDomain: 'component-spa.firebaseapp.com',
  projectId: 'component-spa',
  storageBucket: 'component-spa.firebasestorage.app',
  messagingSenderId: '431890293195',
  appId: '1:431890293195:web:26e323da91901cb668964e',
  measurementId: 'G-18CBF6YQHX',
};

const app = initializeApp(firebaseConfig);
export const messaging = getMessaging(app);

export const generateToken = async () => {
  const permission = await Notification.requestPermission();
  console.log(permission);

  if (permission === 'granted') {
    const token = await getToken(messaging, {
      vapidKey: 'BIUzXFNz26chmKC2SgtKnYdQ56yCf_EDCfWgAX0y-WxGZooteAOv4yfFwfz0w81JmxwDf0PbT_394Bm0oWqQCPU',
    });
    console.log(token);
  }
};
