package com.yunke.repository.db.dao;
public interface NotificationMessageDao {

    public abstract int checkDuplicateMessage(String p0, String p1);

    public abstract int deleteAllExceptionMessages();

    public abstract int deleteExceptionMessagesByInstance(int p0, int p1);

    public abstract int deleteExceptionMessagesByTimeRange(int p0, long p1, long p2);

    public abstract int deleteFailedMessages();

    public abstract int deleteMessagesByExceptionType(int p0);

    public abstract int deleteNotificationMessage(com.yunke.repository.db.table.NotificationMessageModel p0);

    public abstract int deleteNotificationMessageById(int p0);

    public abstract int deleteOldMessages(long p0);

    public abstract int deleteOldUnmanagedMessages(long p0);

    public abstract int getAllExceptionMessageCount();

    public abstract java.util.List getAllExceptionMessages();

    public abstract java.util.List getAllNormalMessages();

    public abstract java.util.List getAllNotificationMessages();

    public abstract java.util.List getAllNotificationMessagesByExceptionType(int p0);

    public abstract java.util.List getAllUserIds();

    public abstract java.util.List getAllWechatInstanceNumbers();

    public abstract java.util.List getCloneAppNotificationMessages();

    public abstract int getFailedMessageCount();

    public abstract java.util.List getFailedMessages();

    public abstract java.util.List getFriendVerificationMessages();

    public abstract com.yunke.repository.db.table.NotificationMessageModel getLatestFriendVerificationMessage();

    public abstract com.yunke.repository.db.table.NotificationMessageModel getLatestFriendVerificationMessage(int p0);

    public abstract com.yunke.repository.db.table.NotificationMessageModel getLatestNotificationMessage(int p0, String p1);

    public abstract java.util.List getMainAppNotificationMessages();

    public abstract int getMessageCountByExceptionType(int p0);

    public abstract int getMessageCountByInstanceNumber(int p0);

    public abstract int getMessageCountByUserId(int p0);

    public abstract java.util.List getMessagesByExceptionTypeAndInstance(int p0, int p1);

    public abstract int getNormalMessageCount();

    public abstract com.yunke.repository.db.table.NotificationMessageModel getNotificationMessageById(int p0);

    public abstract java.util.List getNotificationMessagesByCompositeKey(String p0);

    public abstract com.yunke.repository.db.table.NotificationMessageModel getNotificationMessagesByExceptionType(String p0, int p1);

    public abstract java.util.List getNotificationMessagesByExceptionType(int p0);

    public abstract java.util.List getNotificationMessagesByInstanceNumber(int p0);

    public abstract java.util.List getNotificationMessagesBySenderName(String p0);

    public abstract java.util.List getNotificationMessagesByTimeRange(long p0, long p1);

    public abstract java.util.List getNotificationMessagesByType(int p0);

    public abstract java.util.List getNotificationMessagesByUserId(int p0);

    public abstract com.yunke.repository.db.table.NotificationMessageModel getRecentSimilarMessage(String p0, String p1, long p2);

    public abstract com.yunke.repository.db.table.NotificationMessageModel getTodayLatestFriendVerificationMessage(int p0, long p1, long p2);

    public abstract int incrementFailCount(int p0, long p1);

    public abstract long insertNotificationMessage(com.yunke.repository.db.table.NotificationMessageModel p0);

    public abstract java.util.List insertNotificationMessages(java.util.List p0);

    public abstract int isCompositeKeyExists(String p0);

    public abstract int resetFailCount(int p0, long p1);

    public abstract int updateNotificationMessage(com.yunke.repository.db.table.NotificationMessageModel p0);
}
