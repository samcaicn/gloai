package com.yunke.api.home.model;
 class RemoteScriptDao_Impl$6 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.RemoteScriptDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    public RemoteScriptDao_Impl$6(com.yunke.api.home.model.RemoteScriptDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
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
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(com.yunke.api.home.model.RemoteScriptDao_Impl.a(this.this$0), this.val$_statement, 0, 0);
        try {
            androidx.room.RoomSQLiteQuery v0_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "id");
            com.yunke.api.home.model.RemoteScriptDao_Impl$6 v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "taskId");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "roomId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "content");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "goodsId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "goodsName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "goodsPrice");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "originPrice");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "firstCategory");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "secondCategory");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "saleTips");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "discounts");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "salesGuarantee");
            try {
                int v16 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "createTime");
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "order");
                androidx.room.RoomSQLiteQuery v1_5 = new java.util.ArrayList(v2_1.getCount());
            } catch (androidx.room.RoomSQLiteQuery v0_2) {
                com.yunke.api.home.model.RemoteScriptDao_Impl$6 v3_1 = this;
                v2_1.close();
                v3_1.val$_statement.release();
                throw v0_2;
            }
            while (v2_1.moveToNext()) {
                String v26;
                long v19 = v2_1.getLong(v0_1);
                String v21 = v2_1.getString(v3_2);
                String v22 = v2_1.getString(v5_1);
                String v23 = v2_1.getString(v6_1);
                long v24 = v2_1.getLong(v7_1);
                if (!v2_1.isNull(v8_1)) {
                    v26 = v2_1.getString(v8_1);
                } else {
                    v26 = 0;
                }
                String v29;
                int v27 = v2_1.getInt(v9_1);
                int v28 = v2_1.getInt(v10_1);
                if (!v2_1.isNull(v11_1)) {
                    v29 = v2_1.getString(v11_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v2_1.isNull(v12_1)) {
                    v30 = v2_1.getString(v12_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v2_1.isNull(v13_1)) {
                    v31 = v2_1.getString(v13_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v2_1.isNull(v14_1)) {
                    v32 = v2_1.getString(v14_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v2_1.isNull(v15_1)) {
                    v33 = v2_1.getString(v15_1);
                } else {
                    v33 = 0;
                }
                int v4_7 = v17_1;
                int v17_0 = v0_1;
                androidx.room.RoomSQLiteQuery v0_3 = v16;
                v16 = v0_3;
                v1_5.add(new com.yunke.api.home.model.RemoteScriptEntity(v19, v21, v22, v23, v24, v26, v27, v28, v29, v30, v31, v32, v33, v2_1.getInt(v4_7), v2_1.getLong(v0_3)));
                v0_1 = v17_0;
                v17_1 = v4_7;
            }
            v2_1.close();
            this.val$_statement.release();
            return v1_5;
        } catch (androidx.room.RoomSQLiteQuery v0_2) {
            v3_1 = this;
        }
    }
}
