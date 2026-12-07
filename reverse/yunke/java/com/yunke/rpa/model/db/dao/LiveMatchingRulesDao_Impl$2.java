package com.yunke.rpa.model.db.dao;
 class LiveMatchingRulesDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.rpa.model.db.dao.LiveMatchingRulesDao_Impl this$0;

    public LiveMatchingRulesDao_Impl$2(com.yunke.rpa.model.db.dao.LiveMatchingRulesDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.rpa.model.db.MatchingRuleRecordEntity p5)
    {
        p4.bindLong(1, ((long) p5.getId()));
        p4.bindLong(2, p5.getTaskId());
        p4.bindString(3, p5.getAction());
        p4.bindString(4, p5.getActionType());
        if (p5.getNickname() != null) {
            p4.bindString(5, p5.getNickname());
        } else {
            p4.bindNull(5);
        }
        if (p5.getMsg() != null) {
            p4.bindString(6, p5.getMsg());
        } else {
            p4.bindNull(6);
        }
        if (p5.getUid() != null) {
            p4.bindString(7, p5.getUid());
        } else {
            p4.bindNull(7);
        }
        if (p5.getMatch_rule_result_id() != null) {
            p4.bindString(8, p5.getMatch_rule_result_id());
        } else {
            p4.bindNull(8);
        }
        if (p5.getMatch_rule_reply_id() != null) {
            p4.bindString(9, p5.getMatch_rule_reply_id());
        } else {
            p4.bindNull(9);
        }
        p4.bindString(10, p5.getMatch_rule_reply_url());
        p4.bindLong(11, ((long) p5.getMatch_rule_replay_duration()));
        p4.bindLong(12, ((long) p5.getPlayState()));
        p4.bindLong(13, ((long) p5.getReplayInterval()));
        if (p5.getReplayContent() != null) {
            p4.bindString(14, p5.getReplayContent());
        } else {
            p4.bindNull(14);
        }
        int v3_4 = com.yunke.rpa.model.db.dao.LiveMatchingRulesDao_Impl.a(this.this$0).dateToTimestamp(p5.getRecord_time());
        if (v3_4 != 0) {
            p4.bindLong(15, v3_4.longValue());
        } else {
            p4.bindNull(15);
        }
        p4.bindLong(16, ((long) p5.getId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE `live_matching_rules_table` SET `id` = ?,`taskId` = ?,`action` = ?,`actionType` = ?,`nickname` = ?,`msg` = ?,`uid` = ?,`match_rule_result_id` = ?,`match_rule_reply_id` = ?,`match_rule_reply_url` = ?,`match_rule_replay_duration` = ?,`playState` = ?,`replayInterval` = ?,`replayContent` = ?,`record_time` = ? WHERE `id` = ?";
    }
}
