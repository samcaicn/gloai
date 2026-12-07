package com.yunke.repository.db.dao;
 class TokerTiktokAvatarDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.TokerTiktokAvatarDao_Impl this$0;

    TokerTiktokAvatarDao_Impl$1(com.yunke.repository.db.dao.TokerTiktokAvatarDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.TokerTiktokAvatarModel p6)
    {
        if (p6.getTiktokId() != null) {
            p5.bindString(1, p6.getTiktokId());
        } else {
            p5.bindNull(1);
        }
        if (p6.getImgPath() != null) {
            p5.bindString(2, p6.getImgPath());
        } else {
            p5.bindNull(2);
        }
        if (p6.getUrl() != null) {
            p5.bindString(3, p6.getUrl());
        } else {
            p5.bindNull(3);
        }
        int v0_6 = com.yunke.repository.db.dao.TokerTiktokAvatarDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_6 != 0) {
            p5.bindLong(4, v0_6.longValue());
        } else {
            p5.bindNull(4);
        }
        Long v6_2 = com.yunke.repository.db.dao.TokerTiktokAvatarDao_Impl.a(this.this$0).dateToTimestamp(p6.getUploadTime());
        if (v6_2 != null) {
            p5.bindLong(5, v6_2.longValue());
            return;
        } else {
            p5.bindNull(5);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.TokerTiktokAvatarModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `toker_tiktok_avatar_table` (`tiktokId`,`imgPath`,`url`,`createTime`,`uploadTime`) VALUES (?,?,?,?,?)";
    }
}
