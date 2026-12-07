package com.yunke.rpa.model.db.dao;
 class LiveSingleDataDao_Impl$3 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.rpa.model.db.dao.LiveSingleDataDao_Impl this$0;

    public LiveSingleDataDao_Impl$3(com.yunke.rpa.model.db.dao.LiveSingleDataDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.rpa.model.db.LiveSingleDataEntity p5)
    {
        p4.bindLong(1, p5.getTaskId());
        if (p5.getAnchorName() != null) {
            p4.bindString(2, p5.getAnchorName());
        } else {
            p4.bindNull(2);
        }
        if (p5.getStartTime() != null) {
            p4.bindString(3, p5.getStartTime());
        } else {
            p4.bindNull(3);
        }
        if (p5.getLiveDuration() != null) {
            p4.bindString(4, p5.getLiveDuration());
        } else {
            p4.bindNull(4);
        }
        if (p5.getVirtualGifts() != null) {
            p4.bindString(5, p5.getVirtualGifts());
        } else {
            p4.bindNull(5);
        }
        if (p5.getGiftGivers() != null) {
            p4.bindString(6, p5.getGiftGivers());
        } else {
            p4.bindNull(6);
        }
        if (p5.getEstimatedIncome() != null) {
            p4.bindString(7, p5.getEstimatedIncome());
        } else {
            p4.bindNull(7);
        }
        if (p5.getExposureCount() != null) {
            p4.bindString(8, p5.getExposureCount());
        } else {
            p4.bindNull(8);
        }
        if (p5.getAudienceCount() != null) {
            p4.bindString(9, p5.getAudienceCount());
        } else {
            p4.bindNull(9);
        }
        if (p5.getEnterRoomRate() != null) {
            p4.bindString(10, p5.getEnterRoomRate());
        } else {
            p4.bindNull(10);
        }
        if (p5.getCommentCount() != null) {
            p4.bindString(11, p5.getCommentCount());
        } else {
            p4.bindNull(11);
        }
        if (p5.getCommentRate() != null) {
            p4.bindString(12, p5.getCommentRate());
        } else {
            p4.bindNull(12);
        }
        if (p5.getLikeCount() != null) {
            p4.bindString(13, p5.getLikeCount());
        } else {
            p4.bindNull(13);
        }
        if (p5.getLikeRate() != null) {
            p4.bindString(14, p5.getLikeRate());
        } else {
            p4.bindNull(14);
        }
        if (p5.getAverageStayTime() != null) {
            p4.bindString(15, p5.getAverageStayTime());
        } else {
            p4.bindNull(15);
        }
        if (p5.getFollowCount() != null) {
            p4.bindString(16, p5.getFollowCount());
        } else {
            p4.bindNull(16);
        }
        p4.bindLong(17, ((long) p5.isUpload()));
        int v3_3 = com.yunke.rpa.model.db.dao.LiveSingleDataDao_Impl.a(this.this$0).dateToTimestamp(p5.getRecordTime());
        if (v3_3 != 0) {
            p4.bindLong(18, v3_3.longValue());
        } else {
            p4.bindNull(18);
        }
        p4.bindLong(19, p5.getTaskId());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE `live_single_data_table` SET `taskId` = ?,`anchorName` = ?,`startTime` = ?,`liveDuration` = ?,`virtualGifts` = ?,`giftGivers` = ?,`estimatedIncome` = ?,`exposureCount` = ?,`audienceCount` = ?,`enterRoomRate` = ?,`commentCount` = ?,`commentRate` = ?,`likeCount` = ?,`likeRate` = ?,`averageStayTime` = ?,`followCount` = ?,`isUpload` = ?,`recordTime` = ? WHERE `taskId` = ?";
    }
}
