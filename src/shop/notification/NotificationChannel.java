package shop.notification;

public interface NotificationChannel {
    default String channelName(){
            return "";
    }
    boolean send(CustomerContact contact, String message);
}
