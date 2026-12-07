package com.yunke.rpa.model.db.dao;
 class LiveBarrageDao_Impl$3 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.rpa.model.db.dao.LiveBarrageDao_Impl this$0;

    public LiveBarrageDao_Impl$3(com.yunke.rpa.model.db.dao.LiveBarrageDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.rpa.model.db.BarrageEntity p5)
    {
        p4.bindLong(1, p5.getId());
        p4.bindLong(2, p5.getTaskId());
        p4.bindString(3, p5.getNickname());
        if (p5.getUid() != null) {
            p4.bindString(4, p5.getUid());
        } else {
            p4.bindNull(4);
        }
        p4.bindLong(5, ((long) p5.getHideNickName()));
        p4.bindString(6, p5.getMsg());
        String v3_3 = com.yunke.rpa.model.db.dao.LiveBarrageDao_Impl.a(this.this$0).dateToTimestamp(p5.getRecordTime());
        if (v3_3 != null) {
            p4.bindLong(7, v3_3.longValue());
        } else {
            p4.bindNull(7);
        }
        p4.bindLong(8, ((long) p5.isUpload()));
        if (p5.getMsgKey() != null) {
            p4.bindString(9, p5.getMsgKey());
        } else {
            p4.bindNull(9);
        }
        if (p5.getMsgType() != null) {
            p4.bindLong(10, ((long) p5.getMsgType().intValue()));
        } else {
            p4.bindNull(10);
        }
        if (p5.getCloudUuid() != null) {
            p4.bindString(11, p5.getCloudUuid());
            return;
        } else {
            p4.bindNull(11);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.rpa.model.db.BarrageEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT INTO `live_barrage_table` (`id`,`taskId`,`nickname`,`uid`,`hideNickName`,`msg`,`recordTime`,`isUpload`,`msgKey`,`msgType`,`cloudUuid`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
    }
}
