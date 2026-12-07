package com.yunke.home.model.db.dao;
 class InteractionMaterialGroupDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.InteractionMaterialGroupDao_Impl this$0;

    public InteractionMaterialGroupDao_Impl$2(com.yunke.home.model.db.dao.InteractionMaterialGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from interaction_material_group_table where id=?";
    }
}
