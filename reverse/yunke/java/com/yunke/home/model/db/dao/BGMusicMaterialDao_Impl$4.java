package com.yunke.home.model.db.dao;
 class BGMusicMaterialDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.BGMusicMaterialDao_Impl this$0;

    public BGMusicMaterialDao_Impl$4(com.yunke.home.model.db.dao.BGMusicMaterialDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update bgmusic_material_table set fileName=? where id=?";
    }
}
