package com.yunke.api.home.model;
 class LiveScriptDao_Impl$9 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.LiveScriptDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    public LiveScriptDao_Impl$9(com.yunke.api.home.model.LiveScriptDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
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
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(com.yunke.api.home.model.LiveScriptDao_Impl.a(this.this$0), this.val$_statement, 0, 0);
        try {
            androidx.room.RoomSQLiteQuery v0_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "id");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "name");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "speakerId");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "speakerName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "speakerVersion");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "speakerResourceId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "updateTime");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (androidx.room.RoomSQLiteQuery v0_3) {
            v2_1.close();
            this.val$_statement.release();
            throw v0_3;
        }
        while (v2_1.moveToNext()) {
            v10_1.add(new com.yunke.api.home.model.LiveScriptEntity(v2_1.getLong(v0_1), v2_1.getString(v3_1), v2_1.getString(v4_1), v2_1.getString(v5_1), v2_1.getString(v6_1), v2_1.getString(v7_1), v2_1.getLong(v8_1), v2_1.getLong(v9_1)));
        }
        v2_1.close();
        this.val$_statement.release();
        return v10_1;
    }
}
