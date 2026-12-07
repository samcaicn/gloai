package com.yunke.repository.db;
public abstract class AppDB extends androidx.room.RoomDatabase {
    public static final com.yunke.repository.db.AppDB$Companion Companion;
    private static volatile com.yunke.repository.db.AppDB appDB;

    static AppDB()
    {
        com.yunke.repository.db.AppDB.Companion = new com.yunke.repository.db.AppDB$Companion(0);
        return;
    }

    public AppDB()
    {
        return;
    }

    public static final synthetic com.yunke.repository.db.AppDB access$getAppDB$cp()
    {
        return com.yunke.repository.db.AppDB.appDB;
    }

    public static final synthetic void access$setAppDB$cp(com.yunke.repository.db.AppDB p0)
    {
        com.yunke.repository.db.AppDB.appDB = p0;
        return;
    }

    public abstract com.yunke.repository.db.dao.AddressBookFriendDao getAddressBookFriendDao();

    public abstract com.yunke.repository.db.dao.AggregateChatDao getAggregateChatDao();

    public abstract com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao getAiAnalysisHistoryChatsDao();

    public abstract com.yunke.repository.db.dao.AiSnsInteractionDao getAiSnsInteractionDao();

    public abstract com.yunke.repository.db.dao.TokerTiktokAvatarDao getAppAvatarDao();

    public abstract com.yunke.repository.db.dao.AppInstanceDao getAppInstanceDao();

    public abstract com.yunke.repository.db.dao.AssociateFriendsDao getAssociateFriendsDao();

    public abstract com.yunke.repository.db.dao.AutoReplyGroupDao getAutoReplyGroupDao();

    public abstract com.yunke.repository.db.dao.AutoReplyKeysDao getAutoReplyKeysDao();

    public abstract com.yunke.repository.db.dao.AutoReplyMessageDao getAutoReplyMessageDao();

    public abstract com.yunke.repository.db.dao.AutoSendFriendsDao getAutoSendFriendsDao();

    public abstract com.yunke.repository.db.dao.ChatGptDao getChatGptDao();

    public abstract com.yunke.repository.db.dao.CrashLogUploadDao getCrashLogUploadDao();

    public abstract com.yunke.repository.db.dao.DailyExecutionFrequencyDao getDailyExecutionFrequencyDao();

    public abstract com.yunke.repository.db.dao.FunctionClickStatisticsDao getFunctionClickStatisticsDao();

    public abstract com.yunke.repository.db.dao.FunctionalFrequencyDao getFunctionalFrequencyDao();

    public abstract com.yunke.repository.db.dao.GptChatHistoryDao getGptChatHistoryDao();

    public abstract com.yunke.repository.db.dao.InputAddPersonDao getInputAddDao();

    public abstract com.yunke.repository.db.dao.MessageReplyDao getMessageReplyDao();

    public abstract com.yunke.repository.db.dao.MsgKeywordDao getMsgKeywordDao();

    public abstract com.yunke.repository.db.dao.NewPhraseryDao getNewPhraseryDao();

    public abstract com.yunke.repository.db.dao.NotificationMessageDao getNotificationMessageDao();

    public abstract com.yunke.repository.db.dao.NotificationMessagePendingReplyDao getNotificationMessagePendingReplyDao();

    public abstract com.yunke.repository.db.dao.OpenMoreHostingSettingDao getOpenMoreHostingSettingDao();

    public abstract com.yunke.repository.db.dao.PendingTasksDao getPendingTasksDao();

    public abstract com.yunke.repository.db.dao.PhoneAddressBookDao getPhoneAddressBookDao();

    public abstract com.yunke.repository.db.dao.RpaFunctionDao getRpaFunctionDao();

    public abstract com.yunke.repository.db.dao.ScriptLibraryDao getScriptLibraryDao();

    public abstract com.yunke.repository.db.dao.TaskAddFriendDao getTaskAddFriendDao();

    public abstract com.yunke.repository.db.dao.TaskQueueDao getTaskQueueDao();

    public abstract com.yunke.repository.db.dao.TaskTiktokAddFriendsDao getTaskTiktokAddFriendsDao();

    public abstract com.yunke.repository.db.dao.TaskTimeoutRetryDao getTaskTimeoutRetryModel();

    public abstract com.yunke.repository.db.dao.TaskWindowsDao getTaskWindowsDao();

    public abstract com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao getTiktokLocalityLookHistoryDao();

    public abstract com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao getTiktokReplyCommentHistoryDao();

    public abstract com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao getTiktokSendPrivateHistoryDao();

    public abstract com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao getTiktokVideoCommentAggregateChatDao();

    public abstract com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao getTiktokVideoCommentMessageReplyDao();

    public abstract com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao getTokerTiktokLabelHistoryDao();

    public abstract com.yunke.repository.db.dao.WechatFriendInformationDao getWechatFriendInformationDao();

    public abstract com.yunke.repository.db.dao.WechatFriendLabelDao getWechatFriendLabelDao();

    public abstract com.yunke.repository.db.dao.WechatFriendOperationRecordDao getWechatFriendOperationDao();

    public abstract com.yunke.repository.db.dao.WechatRoomMsgDao getWechatRoomMsgDao();

    public abstract com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao getWechatVideoCommentAggregateChatDao();

    public abstract com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao getWechatVideoCommentMessageReplyDao();

    public abstract com.yunke.repository.db.dao.WxzConfigDao getWxzConfigDao();

    public abstract com.yunke.repository.db.dao.XHSAvatarDao getXhsAvatarDao();

    public abstract com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao getXhsVideoCommentAggregateChatDao();

    public abstract com.yunke.repository.db.dao.XhsVideoCommentMessageReplyDao getXhsVideoCommentMessageReplyDao();
}
