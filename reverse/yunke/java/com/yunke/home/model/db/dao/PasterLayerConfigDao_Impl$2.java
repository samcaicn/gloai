package com.yunke.home.model.db.dao;
 class PasterLayerConfigDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl this$0;

    public PasterLayerConfigDao_Impl$2(com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.home.model.db.table.PasterLayerConfigEntity p6)
    {
        p5.bindLong(1, p6.getId());
        p5.bindString(2, p6.getPasterName());
        p5.bindLong(3, p6.getGroupId());
        p5.bindString(4, p6.getConfigJson());
        p5.bindLong(5, ((long) p6.getLayerCount()));
        p5.bindLong(6, ((long) p6.getCanvasWidth()));
        p5.bindLong(7, ((long) p6.getCanvasHeight()));
        p5.bindLong(8, ((long) p6.getRatioType()));
        p5.bindString(9, p6.getThumbnailPath());
        long v0_14 = com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_14 != 0) {
            p5.bindLong(10, v0_14.longValue());
        } else {
            p5.bindNull(10);
        }
        int v4_3 = com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v4_3 != 0) {
            p5.bindLong(11, v4_3.longValue());
        } else {
            p5.bindNull(11);
        }
        p5.bindLong(12, p6.getId());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE OR ABORT `paster_layer_config_table` SET `id` = ?,`pasterName` = ?,`groupId` = ?,`configJson` = ?,`layerCount` = ?,`canvasWidth` = ?,`canvasHeight` = ?,`ratioType` = ?,`thumbnailPath` = ?,`createTime` = ?,`updateTime` = ? WHERE `id` = ?";
    }
}
