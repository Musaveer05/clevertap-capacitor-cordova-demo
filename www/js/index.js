document.addEventListener('deviceready', onDeviceReady, false);

function onDeviceReady() {
    console.log('Device is ready!');

    if (typeof CleverTap !== 'undefined') {
        // Initialize CleverTap SDK
        CleverTap.notifyDeviceReady();
        console.log('CleverTap SDK initialized.');

        // Register push notification listener
        document.addEventListener('onPushNotification', onPushNotification, false);

    } else {
        console.error('CleverTap plugin not found!');
    }
}

// Push notification handler
function onPushNotification(event) {
    // console.log('Push notification received:', event.onPushNotification);
    const payload = event.notification;

    console.log('Push notification received:', payload);
    console.log('Payload JSON:', JSON.stringify(payload, null, 2));

    const actionId = payload.actionId;

    console.log('Action ID:', actionId);

    // You can also perform logic based on it
    if (actionId === 'Id') {
        console.log('User tapped on action button');
        // Perform your custom logic here
    }

}
