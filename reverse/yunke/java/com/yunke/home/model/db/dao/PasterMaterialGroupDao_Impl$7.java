package com.yunke.home.model.db.dao;
 class PasterMaterialGroupDao_Impl$7 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.home.model.db.dao.PasterMaterialGroupDao_Impl this$0;

    public PasterMaterialGroupDao_Impl$7(com.yunke.home.model.db.dao.PasterMaterialGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.home.model.db.table.PasterMaterialGroupEntity p6)
    {
        p5.bindLong(1, p6.getId());
        p5.bindString(2, p6.getGroupName());
        long v0_2 = com.yunke.home.model.db.dao.PasterMaterialGroupDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_2 != 0) {
            p5.bindLong(3, v0_2.longValue());
        } else {
            p5.bindNull(3);
        }
        int v4_3 = com.yunke.home.model.db.dao.PasterMaterialGroupDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v4_3 != 0) {
            p5.bindLong(4, v4_3.longValue());
        } else {
            p5.bindNull(4);
        }
        p5.bindLong(5, ((long) p6.getMaterialSceneCount()));
        p5.bindLong(6, ((long) p6.getMaterialPasterCount()));
        p5.bindLong(7, p6.getId());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE `paster_material_group_table` SET `id` = ?,`groupName` = ?,`createTime` = ?,`updateTime` = ?,`materialSceneCount` = ?,`materialPasterCount` = ? WHERE `id` = ?";
    }
}
