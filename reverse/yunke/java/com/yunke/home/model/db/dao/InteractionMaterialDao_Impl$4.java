package com.yunke.home.model.db.dao;
 class InteractionMaterialDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.InteractionMaterialDao_Impl this$0;

    public InteractionMaterialDao_Impl$4(com.yunke.home.model.db.dao.InteractionMaterialDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE INTERACTION_TABLE SET name=? where id=?";
    }
}
