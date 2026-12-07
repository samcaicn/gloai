package com.yunke.repository.db.dao;
 class AiSnsInteractionDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.AiSnsInteractionDao_Impl this$0;

    AiSnsInteractionDao_Impl$3(com.yunke.repository.db.dao.AiSnsInteractionDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM ai_sns_interaction_model WHERE createTime < DATE(\'now\', \'-14 days\')";
    }
}
