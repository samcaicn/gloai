package com.yunke.home.model.db.dao;
 class VideoMaterialGroupDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.VideoMaterialGroupDao_Impl this$0;

    public VideoMaterialGroupDao_Impl$3(com.yunke.home.model.db.dao.VideoMaterialGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from video_material_group_table where id=?";
    }
}
