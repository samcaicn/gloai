package com.yunke.home.model.db.dao;
 class VoiceMaterialDao_Impl$1 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.VoiceMaterialDao_Impl this$0;

    public VoiceMaterialDao_Impl$1(com.yunke.home.model.db.dao.VoiceMaterialDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update voice_material_table set fileName=? where id=?";
    }
}
