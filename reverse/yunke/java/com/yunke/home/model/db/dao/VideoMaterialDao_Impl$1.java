package com.yunke.home.model.db.dao;
 class VideoMaterialDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.home.model.db.dao.VideoMaterialDao_Impl this$0;

    public VideoMaterialDao_Impl$1(com.yunke.home.model.db.dao.VideoMaterialDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.home.model.db.table.VideoMaterialEntity p6)
    {
        p5.bindLong(1, ((long) p6.getId()));
        p5.bindLong(2, ((long) p6.getGroupId()));
        p5.bindString(3, p6.getFileName());
        p5.bindString(4, p6.getFilePath());
        long v0_6 = com.yunke.home.model.db.dao.VideoMaterialDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_6 != 0) {
            p5.bindLong(5, v0_6.longValue());
        } else {
            p5.bindNull(5);
        }
        int v4_3 = com.yunke.home.model.db.dao.VideoMaterialDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v4_3 != 0) {
            p5.bindLong(6, v4_3.longValue());
        } else {
            p5.bindNull(6);
        }
        p5.bindLong(7, p6.getVideoDuration());
        p5.bindString(8, p6.getFileAliasing());
        p5.bindLong(9, ((long) p6.getOrder()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.table.VideoMaterialEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `video_material_table` (`id`,`groupId`,`fileName`,`filePath`,`createTime`,`updateTime`,`videoDuration`,`fileAliasing`,`order`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
    }
}
