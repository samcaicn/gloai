package com.yunke.home.model.db.dao;
 class PasterMaterialDao_Impl$6 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.home.model.db.dao.PasterMaterialDao_Impl this$0;

    public PasterMaterialDao_Impl$6(com.yunke.home.model.db.dao.PasterMaterialDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.home.model.db.table.PasterMaterialEntity p6)
    {
        p5.bindLong(1, p6.getId());
        p5.bindLong(2, p6.getGroupId());
        p5.bindString(3, p6.getPasterName());
        p5.bindString(4, p6.getEndShowFilePath());
        p5.bindString(5, p6.getEndShowFileName());
        p5.bindString(6, p6.getFileName());
        p5.bindString(7, p6.getFilePath());
        p5.bindString(8, p6.getFileContentName());
        p5.bindString(9, p6.getFileContentPath());
        p5.bindString(10, p6.getFileContentJson());
        p5.bindString(11, p6.getFileBgName());
        p5.bindString(12, p6.getFileBgPath());
        long v0_13 = com.yunke.home.model.db.dao.PasterMaterialDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_13 != 0) {
            p5.bindLong(13, v0_13.longValue());
        } else {
            p5.bindNull(13);
        }
        int v4_3 = com.yunke.home.model.db.dao.PasterMaterialDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v4_3 != 0) {
            p5.bindLong(14, v4_3.longValue());
        } else {
            p5.bindNull(14);
        }
        p5.bindLong(15, ((long) p6.getMaterialPasterCount()));
        p5.bindString(16, p6.getMaterialJson());
        p5.bindLong(17, ((long) p6.getOrder()));
        p5.bindLong(18, ((long) p6.getChangeId()));
        p5.bindLong(19, p6.getId());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.table.PasterMaterialEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE `paster_material_table` SET `id` = ?,`groupId` = ?,`pasterName` = ?,`endShowFilePath` = ?,`endShowFileName` = ?,`fileName` = ?,`filePath` = ?,`fileContentName` = ?,`fileContentPath` = ?,`fileContentJson` = ?,`fileBgName` = ?,`fileBgPath` = ?,`createTime` = ?,`updateTime` = ?,`materialPasterCount` = ?,`materialJson` = ?,`order` = ?,`changeId` = ? WHERE `id` = ?";
    }
}
