package com.yunke.repository.db.dao;
public interface WechatFriendOperationRecordDao {

    public abstract varargs void wechatFriendOperationDelete(com.yunke.repository.db.table.WechatFriendOperationRecordModel[] p0);

    public abstract void wechatFriendOperationDeleteSql();

    public abstract long wechatFriendOperationInsert(com.yunke.repository.db.table.WechatFriendOperationRecordModel p0);

    public abstract java.util.List wechatFriendOperationQuerySyncCommunicationTime(String p0);

    public abstract com.yunke.repository.db.table.WechatFriendOperationRecordModel wechatFriendOperationQuerySyncUpdateInfo(String p0);

    public abstract int wechatFriendOperationUpdate(com.yunke.repository.db.table.WechatFriendOperationRecordModel p0);
}
