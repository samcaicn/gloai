package com.yunke.home.model.db.dao;
 class InteractionMaterialOldDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl this$0;

    public InteractionMaterialOldDao_Impl$2(com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM INTERACTION_MATERIAL_TABLE";
    }
}
