package com.yunke.repository.db.dao;
public interface AiAnalysisHistoryChatsDao {

    public abstract void aiAnalysisChatsDaoInsert(com.yunke.repository.db.table.AiAnalysisHistoryChatsModel p0);

    public abstract int deleteByIds(java.util.List p0);

    public abstract int deleteOldestRecords(String p0, String p1, int p2);

    public abstract java.util.List get(String p0, String p1);

    public abstract java.util.List getAiAnalysisChatsBody(String p0, String p1);

    public abstract java.util.List getAiAnalysisChatsBodyWithLimit(String p0, String p1, int p2);

    public abstract java.util.List getChatsByUserIdAndFriendId(String p0, String p1);

    public abstract java.util.List getChatsByUserIdAndType(String p0, String p1);

    public abstract java.util.List getChatsByUserIdAndTypeWithLimit(String p0, String p1, int p2);

    public abstract int getChatsCount(String p0, String p1);
}
