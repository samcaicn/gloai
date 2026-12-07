package com.yunke.repository.db.dao;
public interface AiSnsInteractionDao {

    public abstract int aiSnsInteractionDelete();

    public abstract long aiSnsInteractionInsert(com.yunke.repository.db.table.AiSnsInteractionModel p0);

    public abstract com.yunke.repository.db.table.AiSnsInteractionModel selectAiSnsInteractionModel(String p0, String p1);

    public abstract int updateAiSnsInteractionModel(com.yunke.repository.db.table.AiSnsInteractionModel p0);

    public abstract int updateAiSnsInteractionReply(String p0, String p1, java.util.Date p2);
}
