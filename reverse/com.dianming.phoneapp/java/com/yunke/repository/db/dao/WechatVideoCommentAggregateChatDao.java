package com.yunke.repository.db.dao;
public interface WechatVideoCommentAggregateChatDao {

    public abstract long aggregateChatInsert(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p0);

    public abstract java.util.List aggregateChatInsertAll(java.util.List p0);

    public abstract void delAll();

    public abstract int deleteTask(String p0);

    public abstract void deleteTask(String p0, String p1);

    public abstract Object executeInTransaction(kotlin.jvm.functions.Function1 p0, kotlin.coroutines.Continuation p1);

    public abstract com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel getAggregateChatNotSend(String p0);

    public abstract java.util.List getTasksWithFailuresAndDistinctTaskKey();

    public abstract com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageFromId(int p0);

    public abstract com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageInteractionByTaskKey(String p0, Integer p1, String p2, String p3, String p4);

    public abstract com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageInteractionByTaskKeyOne(Integer p0, String p1);

    public abstract java.util.List selectPrivateSendMessageInteractionModel(String p0);

    public abstract com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel(String p0, Integer p1);

    public abstract com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel(String p0, Integer p1, String p2, String p3);

    public abstract com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModelByToday(String p0, Integer p1);

    public abstract com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyModel(String p0, Integer p1);

    public abstract int updateAggregateChatSend(int p0, String p1, String p2, int p3);

    public abstract int updateAggregateChatSend(int p0, String p1, String p2, int p3, int p4);

    public abstract void updateModel(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p0);
}
