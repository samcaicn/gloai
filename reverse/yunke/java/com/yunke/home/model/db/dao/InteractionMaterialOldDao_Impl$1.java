package com.yunke.home.model.db.dao;
 class InteractionMaterialOldDao_Impl$1 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl this$0;

    public InteractionMaterialOldDao_Impl$1(com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.home.model.db.table.InteractionMaterialOldEntity p6)
    {
        p5.bindLong(1, ((long) p6.getId()));
        p5.bindLong(2, ((long) p6.getGroupId()));
        p5.bindLong(3, ((long) p6.getType()));
        p5.bindLong(4, ((long) p6.getDuration()));
        p5.bindString(5, p6.getName());
        p5.bindString(6, p6.getUrl());
        long v0_10 = com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_10 != 0) {
            p5.bindLong(7, v0_10.longValue());
        } else {
            p5.bindNull(7);
        }
        int v4_3 = com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v4_3 != 0) {
            p5.bindLong(8, v4_3.longValue());
        } else {
            p5.bindNull(8);
        }
        p5.bindLong(9, p6.getSize());
        if (p6.getKeyword() != null) {
            p5.bindString(10, p6.getKeyword());
        } else {
            p5.bindNull(10);
        }
        if (p6.getFileName() != null) {
            p5.bindString(11, p6.getFileName());
        } else {
            p5.bindNull(11);
        }
        p5.bindLong(12, ((long) p6.getOrder()));
        if (p6.getReply() != null) {
            p5.bindString(13, p6.getReply());
        } else {
            p5.bindNull(13);
        }
        p5.bindLong(14, ((long) p6.getId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE OR ABORT `interaction_material_table` SET `id` = ?,`groupId` = ?,`type` = ?,`duration` = ?,`name` = ?,`url` = ?,`createTime` = ?,`updateTime` = ?,`size` = ?,`keyword` = ?,`fileName` = ?,`order` = ?,`reply` = ? WHERE `id` = ?";
    }
}
