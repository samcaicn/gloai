package com.yunke.repository.db.dao;
 class ScriptLibraryDao_Impl$6 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.ScriptLibraryDao_Impl this$0;

    ScriptLibraryDao_Impl$6(com.yunke.repository.db.dao.ScriptLibraryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from script_library_keys where userId=? and groupId=?";
    }
}
