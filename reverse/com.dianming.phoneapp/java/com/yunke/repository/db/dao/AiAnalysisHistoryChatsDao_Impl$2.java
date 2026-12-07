package com.yunke.repository.db.dao;
 class AiAnalysisHistoryChatsDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao_Impl this$0;

    AiAnalysisHistoryChatsDao_Impl$2(com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM ai_analysis_history_chats_table where userId=? AND type=? AND id IN (SELECT id FROM ai_analysis_history_chats_table where userId=? AND type=? ORDER BY time ASC LIMIT ?)";
    }
}
