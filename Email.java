public non-sealed class Email extends Notification {

    @Override
    public void sendNotification(NotificationDTO notify){
        System.out.println("Notification To "+notify.type()+"  :"+notify.message());
    }
}
