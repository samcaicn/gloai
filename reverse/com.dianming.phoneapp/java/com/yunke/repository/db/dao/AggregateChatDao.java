package com.yunke.repository.db.dao;
public interface AggregateChatDao {

    public abstract long aggregateChatInsert(com.yunke.repository.db.table.AggregateChatModel p0);

    public abstract int checkDuplicateMessage(String p0, String p1, String p2, int p3);

    public abstract void delAll();

    public abstract int deleteTask(String p0);

    public abstract void deleteTask(String p0, String p1);

    public abstract com.yunke.repository.db.table.AggregateChatModel getAggregateChatNotSend(String p0, String p1);

    public abstract com.yunke.repository.db.table.AggregateChatModel selectPrivateSendMessageFromId(int p0);

    public abstract java.util.List selectPrivateSendMessageInteractionModel(String p0);

    public abstract com.yunke.repository.db.table.AggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel(String p0, Integer p1, java.util.List p2, Integer p3);

    public abstract com.yunke.repository.db.table.AggregateChatModel selectPrivateSendMessageInteractionOnlyModel(String p0, Integer p1, java.util.List p2, Integer p3);

    public abstract int updateAggregateChatSend(int p0, String p1, String p2, int p3);

    public abstract int updateAggregateChatSend(int p0, String p1, String p2, int p3, int p4);

    public abstract void updateModel(com.yunke.repository.db.table.AggregateChatModel p0);
}
