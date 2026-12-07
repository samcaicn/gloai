package com.yunke.api.home.model;
 class RoomScriptGoodsDao_Impl$7 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.RoomScriptGoodsDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    public RoomScriptGoodsDao_Impl$7(com.yunke.api.home.model.RoomScriptGoodsDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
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
        android.database.Cursor v0_2 = androidx.room.util.DBUtil.query(com.yunke.api.home.model.RoomScriptGoodsDao_Impl.a(this.this$0), this.val$_statement, 0, 0);
        try {
            Throwable v1_0 = new java.util.ArrayList(v0_2.getCount());
        } catch (Throwable v1_1) {
            v0_2.close();
            this.val$_statement.release();
            throw v1_1;
        }
        while (v0_2.moveToNext()) {
            v1_0.add(Long.valueOf(v0_2.getLong(0)));
        }
        v0_2.close();
        this.val$_statement.release();
        return v1_0;
    }
}
