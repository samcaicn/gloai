package com.yunke.home.model.db.dao;
 class PasterMaterialDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.PasterMaterialDao_Impl this$0;

    public PasterMaterialDao_Impl$3(com.yunke.home.model.db.dao.PasterMaterialDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from paster_material_table where groupId=?";
    }
}
