package com.yunke.home.model.db.dao;
 class PasterLayerGroupDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.PasterLayerGroupDao_Impl this$0;

    public PasterLayerGroupDao_Impl$3(com.yunke.home.model.db.dao.PasterLayerGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update paster_layer_group_table set groupName=? where id=?";
    }
}
