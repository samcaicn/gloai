package com.yunke.home.model.db.dao;
 class InteractionMaterialDao_Impl$1 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.home.model.db.dao.InteractionMaterialDao_Impl this$0;

    public InteractionMaterialDao_Impl$1(com.yunke.home.model.db.dao.InteractionMaterialDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.home.model.db.table.InteractionMaterialEntity p6)
    {
        p5.bindLong(1, p6.getId());
        p5.bindLong(2, ((long) p6.getGroupId()));
        p5.bindLong(3, ((long) p6.getType()));
        p5.bindString(4, p6.getName());
        long v0_6 = com.yunke.home.model.db.dao.InteractionMaterialDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_6 != 0) {
            p5.bindLong(5, v0_6.longValue());
        } else {
            p5.bindNull(5);
        }
        int v4_3 = com.yunke.home.model.db.dao.InteractionMaterialDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v4_3 != 0) {
            p5.bindLong(6, v4_3.longValue());
        } else {
            p5.bindNull(6);
        }
        if (p6.getKeyword() != null) {
            p5.bindString(7, p6.getKeyword());
        } else {
            p5.bindNull(7);
        }
        p5.bindLong(8, ((long) p6.getOrder()));
        if (p6.getReply() != null) {
            p5.bindString(9, p6.getReply());
        } else {
            p5.bindNull(9);
        }
        p5.bindLong(10, ((long) p6.getLivePlatform()));
        p5.bindLong(11, p6.getId());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.table.InteractionMaterialEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE OR ABORT `interaction_table` SET `id` = ?,`groupId` = ?,`type` = ?,`name` = ?,`createTime` = ?,`updateTime` = ?,`keyword` = ?,`order` = ?,`reply` = ?,`livePlatform` = ? WHERE `id` = ?";
    }
}
