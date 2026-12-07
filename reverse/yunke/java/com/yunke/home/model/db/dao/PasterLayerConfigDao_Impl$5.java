package com.yunke.home.model.db.dao;
 class PasterLayerConfigDao_Impl$5 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl this$0;

    public PasterLayerConfigDao_Impl$5(com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE paster_layer_config_table SET pasterName = ? WHERE id = ?";
    }
}
