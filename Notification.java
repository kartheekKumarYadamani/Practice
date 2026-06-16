public sealed class Notification permits Whatsapp,Email,SMS {
    public void sendNotification(NotificationDTO notify){
    }
    public static void main(String[] args) {

        NotificationDTO notifyWT=new NotificationDTO("WhatsApp","Hello from BelenITS");
        NotificationDTO notifyEmail=new NotificationDTO("Email","Hello from BelenITS");
        NotificationDTO notifySMS=new NotificationDTO("SMS","Hello from BelenITS");
        Notification wt=new Whatsapp();
        wt.sendNotification(notifyWT);
        Notification email= new Email();
        email.sendNotification(notifyEmail);
        Notification sms= new SMS();
        sms.sendNotification(notifySMS);

    }
}
