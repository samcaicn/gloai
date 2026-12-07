package com.yunke.home.model.db.dao;
 class CommentMaterialDao_Impl$5 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.CommentMaterialDao_Impl this$0;

    public CommentMaterialDao_Impl$5(com.yunke.home.model.db.dao.CommentMaterialDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from comment_material_table";
    }
}
