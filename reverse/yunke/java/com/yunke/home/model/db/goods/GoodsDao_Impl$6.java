package com.yunke.home.model.db.goods;
 class GoodsDao_Impl$6 implements java.util.concurrent.Callable {
    final synthetic com.yunke.home.model.db.goods.GoodsDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    public GoodsDao_Impl$6(com.yunke.home.model.db.goods.GoodsDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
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
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(com.yunke.home.model.db.goods.GoodsDao_Impl.a(this.this$0), this.val$_statement, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "id");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "name");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "price");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "originPrice");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "mainPicPaths");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "detailPicPaths");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "goodsUrl");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "firstCategory");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "secondCategory");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "saleTips");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "discounts");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "salesGuarantee");
            int v16 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "createTime");
            java.util.ArrayList v4_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (Throwable v0_9) {
            v2_1.close();
            this.val$_statement.release();
            throw v0_9;
        }
        while (v2_1.moveToNext()) {
            String v26;
            long v18 = v2_1.getLong(v0_4);
            String v20 = v2_1.getString(v3_1);
            int v21 = v2_1.getInt(v5_1);
            int v22 = v2_1.getInt(v6_1);
            Throwable v33 = v0_4;
            java.util.List v23 = com.yunke.home.model.db.goods.GoodsDao_Impl.b(this.this$0).fromStringList(v2_1.getString(v7_1));
            java.util.List v24 = com.yunke.home.model.db.goods.GoodsDao_Impl.b(this.this$0).fromStringList(v2_1.getString(v8_1));
            String v25 = v2_1.getString(v9_1);
            if (!v2_1.isNull(v10_1)) {
                v26 = v2_1.getString(v10_1);
            } else {
                v26 = 0;
            }
            String v27;
            if (!v2_1.isNull(v11_1)) {
                v27 = v2_1.getString(v11_1);
            } else {
                v27 = 0;
            }
            String v28;
            if (!v2_1.isNull(v12_1)) {
                v28 = v2_1.getString(v12_1);
            } else {
                v28 = 0;
            }
            String v29;
            if (!v2_1.isNull(v13_1)) {
                v29 = v2_1.getString(v13_1);
            } else {
                v29 = 0;
            }
            String v30;
            if (!v2_1.isNull(v14_1)) {
                v30 = v2_1.getString(v14_1);
            } else {
                v30 = 0;
            }
            Throwable v0_8 = v16;
            v4_1.add(new com.yunke.home.model.db.goods.GoodsEntity(v18, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v2_1.getLong(v0_8)));
            v16 = v0_8;
            v0_4 = v33;
        }
        v2_1.close();
        this.val$_statement.release();
        return v4_1;
    }
}
