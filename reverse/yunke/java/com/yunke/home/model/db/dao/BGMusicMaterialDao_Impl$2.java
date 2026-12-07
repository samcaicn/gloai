package com.yunke.home.model.db.dao;
 class BGMusicMaterialDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.BGMusicMaterialDao_Impl this$0;

    public BGMusicMaterialDao_Impl$2(com.yunke.home.model.db.dao.BGMusicMaterialDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from bgmusic_material_table where groupId=?";
    }
}
