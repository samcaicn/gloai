package com.yunke.api.home.model;
 class ScriptDao_Impl$17 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.ScriptDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    public ScriptDao_Impl$17(com.yunke.api.home.model.ScriptDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
    {
        this.this$0 = p1;
        this.val$_statement = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public java.util.List call()
    {
        android.database.Cursor v1_1 = androidx.room.util.DBUtil.query(com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0), this.val$_statement, 0, 0);
        try {
            Throwable v0_1 = new java.util.ArrayList(v1_1.getCount());
        } catch (Throwable v0_2) {
            v1_1.close();
            this.val$_statement.release();
            throw v0_2;
        }
        while (v1_1.moveToNext()) {
            v0_1.add(new com.yunke.api.home.model.ScriptEntity(v1_1.getLong(0), v1_1.getLong(1), v1_1.getLong(2), v1_1.getString(3), v1_1.getLong(4)));
        }
        v1_1.close();
        this.val$_statement.release();
        return v0_1;
    }
}
