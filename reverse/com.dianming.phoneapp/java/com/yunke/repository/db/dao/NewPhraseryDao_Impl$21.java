package com.yunke.repository.db.dao;
 class NewPhraseryDao_Impl$21 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NewPhraseryDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    NewPhraseryDao_Impl$21(com.yunke.repository.db.dao.NewPhraseryDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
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
        androidx.room.RoomSQLiteQuery v2_2 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0), this.val$_statement, 0, 0);
        try {
            androidx.room.RoomSQLiteQuery v0_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userId");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "title");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "groupId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "groupName");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "phraseryType");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "supportMoments");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "materialTimeEnabled");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "materialStartTime");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "materialEndTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "payload");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "updateTime");
            java.util.ArrayList v15_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (androidx.room.RoomSQLiteQuery v0_2) {
            v2_2.close();
            this.val$_statement.release();
            throw v0_2;
        }
        while (v2_2.moveToNext()) {
            String v17;
            if (!v2_2.isNull(v0_1)) {
                v17 = v2_2.getString(v0_1);
            } else {
                v17 = 0;
            }
            String v18;
            if (!v2_2.isNull(v3_1)) {
                v18 = v2_2.getString(v3_1);
            } else {
                v18 = 0;
            }
            String v19;
            if (!v2_2.isNull(v5_1)) {
                v19 = v2_2.getString(v5_1);
            } else {
                v19 = 0;
            }
            Integer v20;
            if (!v2_2.isNull(v6_1)) {
                v20 = Integer.valueOf(v2_2.getInt(v6_1));
            } else {
                v20 = 0;
            }
            String v21;
            if (!v2_2.isNull(v7_1)) {
                v21 = v2_2.getString(v7_1);
            } else {
                v21 = 0;
            }
            Integer v22;
            if (!v2_2.isNull(v8_1)) {
                v22 = Integer.valueOf(v2_2.getInt(v8_1));
            } else {
                v22 = 0;
            }
            Integer v23;
            if (!v2_2.isNull(v9_1)) {
                v23 = Integer.valueOf(v2_2.getInt(v9_1));
            } else {
                v23 = 0;
            }
            String v25;
            int v24 = v2_2.getInt(v10_1);
            if (!v2_2.isNull(v11_1)) {
                v25 = v2_2.getString(v11_1);
            } else {
                v25 = 0;
            }
            String v26;
            if (!v2_2.isNull(v12_1)) {
                v26 = v2_2.getString(v12_1);
            } else {
                v26 = 0;
            }
            String v27;
            if (!v2_2.isNull(v13_1)) {
                v27 = v2_2.getString(v13_1);
            } else {
                v27 = 0;
            }
            String v28;
            if (!v2_2.isNull(v14_1)) {
                v28 = v2_2.getString(v14_1);
            } else {
                v28 = 0;
            }
            v15_1.add(new com.yunke.repository.db.table.NewPhraseryMaterialModel(v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28));
        }
        v2_2.close();
        this.val$_statement.release();
        return v15_1;
    }
}
