package com.yunke.api.home.model;
 class ScriptDao_Impl$12 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.ScriptDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    public ScriptDao_Impl$12(com.yunke.api.home.model.ScriptDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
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
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(com.yunke.api.home.model.ScriptDao_Impl.a(this.this$0), this.val$_statement, 0, 0);
        try {
            androidx.room.RoomSQLiteQuery v0_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "id");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "goodsId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "roomScriptId");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "content");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "createTime");
            java.util.ArrayList v7_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (androidx.room.RoomSQLiteQuery v0_3) {
            v2_1.close();
            this.val$_statement.release();
            throw v0_3;
        }
        while (v2_1.moveToNext()) {
            v7_1.add(new com.yunke.api.home.model.ScriptEntity(v2_1.getLong(v0_1), v2_1.getLong(v3_1), v2_1.getLong(v4_1), v2_1.getString(v5_1), v2_1.getLong(v6_1)));
        }
        v2_1.close();
        this.val$_statement.release();
        return v7_1;
    }
}
