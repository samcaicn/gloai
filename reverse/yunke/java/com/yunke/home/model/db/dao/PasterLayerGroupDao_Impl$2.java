package com.yunke.home.model.db.dao;
 class PasterLayerGroupDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.PasterLayerGroupDao_Impl this$0;

    public PasterLayerGroupDao_Impl$2(com.yunke.home.model.db.dao.PasterLayerGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from paster_layer_group_table where id=?";
    }
}
