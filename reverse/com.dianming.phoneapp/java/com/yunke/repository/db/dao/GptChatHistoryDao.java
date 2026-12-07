package com.yunke.repository.db.dao;
public interface GptChatHistoryDao {

    public abstract void chatHistoryInsert(com.yunke.repository.db.table.GptChatHistoryModel p0);

    public abstract String getChatHistory(String p0, String p1);
}
