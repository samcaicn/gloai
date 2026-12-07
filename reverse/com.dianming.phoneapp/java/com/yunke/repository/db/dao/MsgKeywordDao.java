package com.yunke.repository.db.dao;
public interface MsgKeywordDao {

    public abstract void insertMsgKeyword(com.yunke.repository.db.table.MsgKeywordModel p0);

    public abstract com.yunke.repository.db.table.MsgKeywordModel queryCombinationMsg(String p0, String p1);

    public abstract com.yunke.repository.db.table.MsgKeywordModel queryRecentSameMessage(String p0, String p1, String p2);
}
