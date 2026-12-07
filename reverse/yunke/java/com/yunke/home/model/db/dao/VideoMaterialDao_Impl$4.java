package com.yunke.home.model.db.dao;
 class VideoMaterialDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.VideoMaterialDao_Impl this$0;

    public VideoMaterialDao_Impl$4(com.yunke.home.model.db.dao.VideoMaterialDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update video_material_table set fileAliasing=? where id=?";
    }
}
