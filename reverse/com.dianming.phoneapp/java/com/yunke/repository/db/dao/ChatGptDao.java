package com.yunke.repository.db.dao;
public interface ChatGptDao {

    public abstract void chatGptInsert(com.yunke.repository.db.table.ChatGptModel p0);

    public abstract java.util.List chatGptQueryData(String p0, int p1, int p2);

    public abstract com.yunke.repository.db.table.ChatGptModel chatGptQueryKey(String p0, String p1);

    public abstract void chatGptUpdate(String p0, String p1, String p2);
}
