package com.yunke.home.model.db.dao;
 class VideoMaterialGroupDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.VideoMaterialGroupDao_Impl this$0;

    public VideoMaterialGroupDao_Impl$2(com.yunke.home.model.db.dao.VideoMaterialGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update video_material_group_table set fileCount=? ,allVideoDuration=? where id=?";
    }
}
