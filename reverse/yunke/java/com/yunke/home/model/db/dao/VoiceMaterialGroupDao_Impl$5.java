package com.yunke.home.model.db.dao;
 class VoiceMaterialGroupDao_Impl$5 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.VoiceMaterialGroupDao_Impl this$0;

    public VoiceMaterialGroupDao_Impl$5(com.yunke.home.model.db.dao.VoiceMaterialGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from voice_material_group_table where id=?";
    }
}
