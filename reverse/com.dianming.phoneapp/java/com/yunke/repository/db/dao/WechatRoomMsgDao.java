package com.yunke.repository.db.dao;
public interface WechatRoomMsgDao {

    public abstract void delAll();

    public abstract java.util.List getAccountsAll();

    public abstract long insertAppInstanceModel(com.yunke.repository.db.table.WechatRoomMsgModel p0);

    public abstract void updateSelectById(String p0, boolean p1);
}
