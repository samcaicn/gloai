package com.yunke.home.model.db.dao;
 class CommentMaterialDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.CommentMaterialDao_Impl this$0;

    public CommentMaterialDao_Impl$4(com.yunke.home.model.db.dao.CommentMaterialDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE comment_material_table SET name=? where id=?";
    }
}
