package com.yunke.api.home.model;
 class RemoteScriptDao_Impl$9 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.RemoteScriptDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    public RemoteScriptDao_Impl$9(com.yunke.api.home.model.RemoteScriptDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
    {
        this.this$0 = p1;
        this.val$_statement = p2;
        return;
    }

    public Integer call()
    {
        android.database.Cursor v0_2 = androidx.room.util.DBUtil.query(com.yunke.api.home.model.RemoteScriptDao_Impl.a(this.this$0), this.val$_statement, 0, 0);
        Integer v1_0;
        if (!v0_2.moveToFirst()) {
            v1_0 = Integer.valueOf(0);
        } else {
            v1_0 = Integer.valueOf(v0_2.getInt(0));
        }
        v0_2.close();
        this.val$_statement.release();
        return v1_0;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
