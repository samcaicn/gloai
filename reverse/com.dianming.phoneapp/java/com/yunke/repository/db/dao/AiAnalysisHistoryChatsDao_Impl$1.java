package com.yunke.repository.db.dao;
 class AiAnalysisHistoryChatsDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao_Impl this$0;

    AiAnalysisHistoryChatsDao_Impl$1(com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.AiAnalysisHistoryChatsModel p5)
    {
        p4.bindLong(1, ((long) p5.getId()));
        if (p5.getUserId() != null) {
            p4.bindString(2, p5.getUserId());
        } else {
            p4.bindNull(2);
        }
        if (p5.getType() != null) {
            p4.bindString(3, p5.getType());
        } else {
            p4.bindNull(3);
        }
        if (p5.getThirdUserId() != null) {
            p4.bindString(4, p5.getThirdUserId());
        } else {
            p4.bindNull(4);
        }
        if (p5.getThirdUserNickName() != null) {
            p4.bindString(5, p5.getThirdUserNickName());
        } else {
            p4.bindNull(5);
        }
        if (p5.getThirdFriendId() != null) {
            p4.bindString(6, p5.getThirdFriendId());
        } else {
            p4.bindNull(6);
        }
        if (p5.getThirdFriendNickName() != null) {
            p4.bindString(7, p5.getThirdFriendNickName());
        } else {
            p4.bindNull(7);
        }
        if (p5.getMsgType() != null) {
            p4.bindString(8, p5.getMsgType());
        } else {
            p4.bindNull(8);
        }
        if (p5.getContent() != null) {
            p4.bindString(9, p5.getContent());
        } else {
            p4.bindNull(9);
        }
        p4.bindLong(10, p5.getTime());
        if (p5.getRole() != null) {
            p4.bindString(11, p5.getRole());
        } else {
            p4.bindNull(11);
        }
        p4.bindLong(12, ((long) p5.getUploadStatus()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.AiAnalysisHistoryChatsModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR ABORT INTO `ai_analysis_history_chats_table` (`id`,`userId`,`type`,`thirdUserId`,`thirdUserNickName`,`thirdFriendId`,`thirdFriendNickName`,`msgType`,`content`,`time`,`role`,`uploadStatus`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
    }
}
