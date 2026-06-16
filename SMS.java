public non-sealed class SMS extends Notification {

    @Override
    public void sendNotification(NotificationDTO notify){
        System.out.println("Notification To "+notify.type()+"  :"+notify.message());
    }
}
