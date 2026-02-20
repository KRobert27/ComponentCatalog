importScripts('https://www.gstatic.com/firebasejs/10.13.2/firebase-app-compat.js');
importScripts('https://www.gstatic.com/firebasejs/10.13.2/firebase-messaging-compat.js');

firebase.initializeApp({
  apiKey: 'AIzaSyBuYKtVQ0T_q6EFFKed8I425P5p9o_AwX4',
  authDomain: 'component-spa.firebaseapp.com',
  projectId: 'component-spa',
  storageBucket: 'component-spa.firebasestorage.app',
  messagingSenderId: '431890293195',
  appId: '1:431890293195:web:26e323da91901cb668964e',
  measurementId: 'G-18CBF6YQHX',
});

const messaging = firebase.messaging();

messaging.onBackgroundMessage((payload) => {
  console.log('[firebase-messaging-sw.js] Received background message ', payload);
  // const notificationTitle = payload.notification.title;
  // const notificationOptions = {
  //   body: payload.notification.body,
  //   icon: payload.notification.icon,
  // };

  // self.registration.showNotification(notificationTitle, notificationOptions);
});
