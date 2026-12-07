package com.yunke.repository.db.dao;
 class AiSnsInteractionDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.repository.db.dao.AiSnsInteractionDao_Impl this$0;

    AiSnsInteractionDao_Impl$2(com.yunke.repository.db.dao.AiSnsInteractionDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.AiSnsInteractionModel p6)
    {
        p5.bindLong(1, ((long) p6.getId()));
        if (p6.getUserId() != null) {
            p5.bindString(2, p6.getUserId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getMd5() != null) {
            p5.bindString(3, p6.getMd5());
        } else {
            p5.bindNull(3);
        }
        if (p6.getWxNickName() != null) {
            p5.bindString(4, p6.getWxNickName());
        } else {
            p5.bindNull(4);
        }
        if (p6.getContent() != null) {
            p5.bindString(5, p6.getContent());
        } else {
            p5.bindNull(5);
        }
        long v0_11 = com.yunke.repository.db.dao.AiSnsInteractionDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_11 != 0) {
            p5.bindLong(6, v0_11.longValue());
        } else {
            p5.bindNull(6);
        }
        if (p6.getReply() != null) {
            p5.bindString(7, p6.getReply());
        } else {
            p5.bindNull(7);
        }
        if (p6.getLike() != null) {
            p5.bindString(8, p6.getLike());
        } else {
            p5.bindNull(8);
        }
        long v0_19 = com.yunke.repository.db.dao.AiSnsInteractionDao_Impl.a(this.this$0).dateToTimestamp(p6.getReplyTime());
        if (v0_19 != 0) {
            p5.bindLong(9, v0_19.longValue());
        } else {
            p5.bindNull(9);
        }
        if (p6.getStatus() != null) {
            p5.bindString(10, p6.getStatus());
        } else {
            p5.bindNull(10);
        }
        p5.bindLong(11, ((long) p6.getId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.AiSnsInteractionModel) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE OR ABORT `ai_sns_interaction_model` SET `id` = ?,`userId` = ?,`md5` = ?,`wxNickName` = ?,`content` = ?,`createTime` = ?,`reply` = ?,`like` = ?,`replyTime` = ?,`status` = ? WHERE `id` = ?";
    }
}
