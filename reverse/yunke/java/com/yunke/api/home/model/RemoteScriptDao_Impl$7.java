package com.yunke.api.home.model;
 class RemoteScriptDao_Impl$7 implements java.util.concurrent.Callable {
    final synthetic com.yunke.api.home.model.RemoteScriptDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    public RemoteScriptDao_Impl$7(com.yunke.api.home.model.RemoteScriptDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
    {
        this.this$0 = p1;
        this.val$_statement = p2;
        return;
    }

    public com.yunke.api.home.model.RemoteScriptEntity call()
    {
        com.yunke.api.home.model.RemoteScriptDao_Impl$7 v1_0 = this;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(com.yunke.api.home.model.RemoteScriptDao_Impl.a(this.this$0), this.val$_statement, 0, 0);
        try {
            String v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "id");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "taskId");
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
            com.yunke.api.home.model.RemoteScriptEntity v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "order");
            try {
                com.yunke.api.home.model.RemoteScriptEntity v4_0;
                com.yunke.api.home.model.RemoteScriptDao_Impl$7 v1_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "createTime");
            } catch (String v0_6) {
                v1_0 = this;
                v2_1.close();
                v1_0.val$_statement.release();
                throw v0_6;
            }
            if (!v2_1.moveToFirst()) {
                v4_0 = 0;
            } else {
                String v25;
                long v18 = v2_1.getLong(v0_4);
                String v20 = v2_1.getString(v3_1);
                String v21 = v2_1.getString(v5_1);
                String v22 = v2_1.getString(v6_1);
                long v23 = v2_1.getLong(v7_1);
                if (!v2_1.isNull(v8_1)) {
                    v25 = v2_1.getString(v8_1);
                } else {
                    v25 = 0;
                }
                String v28;
                int v26 = v2_1.getInt(v9_1);
                int v27 = v2_1.getInt(v10_1);
                if (!v2_1.isNull(v11_1)) {
                    v28 = v2_1.getString(v11_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v2_1.isNull(v12_1)) {
                    v29 = v2_1.getString(v12_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v2_1.isNull(v13_1)) {
                    v30 = v2_1.getString(v13_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v2_1.isNull(v14_1)) {
                    v31 = v2_1.getString(v14_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v2_1.isNull(v15_1)) {
                    v32 = v2_1.getString(v15_1);
                } else {
                    v32 = 0;
                }
                v4_0 = new com.yunke.api.home.model.RemoteScriptEntity(v18, v20, v21, v22, v23, v25, v26, v27, v28, v29, v30, v31, v32, v2_1.getInt(v4_2), v2_1.getLong(v1_4));
            }
            v2_1.close();
            this.val$_statement.release();
            return v4_0;
        } catch (String v0_6) {
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
