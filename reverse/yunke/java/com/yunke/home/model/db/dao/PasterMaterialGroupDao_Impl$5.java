package com.yunke.home.model.db.dao;
 class PasterMaterialGroupDao_Impl$5 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.PasterMaterialGroupDao_Impl this$0;

    public PasterMaterialGroupDao_Impl$5(com.yunke.home.model.db.dao.PasterMaterialGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from paster_material_group_table where id=?";
    }
}
