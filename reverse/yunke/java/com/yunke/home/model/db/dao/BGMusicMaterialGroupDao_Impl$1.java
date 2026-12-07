package com.yunke.home.model.db.dao;
 class BGMusicMaterialGroupDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.home.model.db.dao.BGMusicMaterialGroupDao_Impl this$0;

    public BGMusicMaterialGroupDao_Impl$1(com.yunke.home.model.db.dao.BGMusicMaterialGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.home.model.db.table.BGMusicMaterialEntity p6)
    {
        p5.bindLong(1, p6.getId());
        p5.bindLong(2, p6.getGroupId());
        p5.bindString(3, p6.getFileName());
        p5.bindString(4, p6.getFilePath());
        long v0_4 = com.yunke.home.model.db.dao.BGMusicMaterialGroupDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_4 != 0) {
            p5.bindLong(5, v0_4.longValue());
        } else {
            p5.bindNull(5);
        }
        int v4_3 = com.yunke.home.model.db.dao.BGMusicMaterialGroupDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v4_3 != 0) {
            p5.bindLong(6, v4_3.longValue());
        } else {
            p5.bindNull(6);
        }
        p5.bindLong(7, p6.getVoiceDuration());
        p5.bindLong(8, ((long) p6.getOrder()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.table.BGMusicMaterialEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR ABORT INTO `bgmusic_material_table` (`id`,`groupId`,`fileName`,`filePath`,`createTime`,`updateTime`,`voiceDuration`,`order`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
    }
}
