package com.yunke.rpa.model.db.dao;
 class EndLiveDao_Impl$2 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.rpa.model.db.dao.EndLiveDao_Impl this$0;

    public EndLiveDao_Impl$2(com.yunke.rpa.model.db.dao.EndLiveDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.rpa.model.db.EndLiveEntity p5)
    {
        p4.bindLong(1, p5.getTaskId());
        p4.bindString(2, p5.getLiveTaskId());
        if (p5.getFollowCount() != null) {
            p4.bindString(3, p5.getFollowCount());
        } else {
            p4.bindNull(3);
        }
        if (p5.getViewDuration() != null) {
            p4.bindString(4, p5.getViewDuration());
        } else {
            p4.bindNull(4);
        }
        if (p5.getGiftGivers() != null) {
            p4.bindString(5, p5.getGiftGivers());
        } else {
            p4.bindNull(5);
        }
        if (p5.getVirtualGifts() != null) {
            p4.bindString(6, p5.getVirtualGifts());
        } else {
            p4.bindNull(6);
        }
        if (p5.getAudienceCount() != null) {
            p4.bindString(7, p5.getAudienceCount());
        } else {
            p4.bindNull(7);
        }
        if (p5.getLikeCount() != null) {
            p4.bindString(8, p5.getLikeCount());
        } else {
            p4.bindNull(8);
        }
        if (p5.getDealOrderCount() != null) {
            p4.bindString(9, p5.getDealOrderCount());
        } else {
            p4.bindNull(9);
        }
        if (p5.getTransactionAmount() != null) {
            p4.bindString(10, p5.getTransactionAmount());
        } else {
            p4.bindNull(10);
        }
        if (p5.getProductExposure() != null) {
            p4.bindString(11, p5.getProductExposure());
        } else {
            p4.bindNull(11);
        }
        if (p5.getConversionRate() != null) {
            p4.bindString(12, p5.getConversionRate());
        } else {
            p4.bindNull(12);
        }
        p4.bindLong(13, ((long) p5.isUpload()));
        Long v3_3 = com.yunke.rpa.model.db.dao.EndLiveDao_Impl.a(this.this$0).dateToTimestamp(p5.getRecordTime());
        if (v3_3 != null) {
            p4.bindLong(14, v3_3.longValue());
            return;
        } else {
            p4.bindNull(14);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.rpa.model.db.EndLiveEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT INTO `live_end_table` (`taskId`,`liveTaskId`,`followCount`,`viewDuration`,`giftGivers`,`virtualGifts`,`audienceCount`,`likeCount`,`dealOrderCount`,`transactionAmount`,`productExposure`,`conversionRate`,`isUpload`,`recordTime`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
