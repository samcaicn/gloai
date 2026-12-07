package com.yunke.home.model.db.goods;
 class GoodsDao_Impl$5 implements java.util.concurrent.Callable {
    final synthetic com.yunke.home.model.db.goods.GoodsDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    public GoodsDao_Impl$5(com.yunke.home.model.db.goods.GoodsDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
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
            Throwable v0_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (Throwable v0_4) {
            v2_1.close();
            this.val$_statement.release();
            throw v0_4;
        }
        while (v2_1.moveToNext()) {
            String v15;
            long v7 = v2_1.getLong(0);
            String v9 = v2_1.getString(1);
            int v10 = v2_1.getInt(2);
            int v11 = v2_1.getInt(3);
            java.util.List v12 = com.yunke.home.model.db.goods.GoodsDao_Impl.b(this.this$0).fromStringList(v2_1.getString(4));
            java.util.List v13 = com.yunke.home.model.db.goods.GoodsDao_Impl.b(this.this$0).fromStringList(v2_1.getString(5));
            String v14 = v2_1.getString(6);
            if (!v2_1.isNull(7)) {
                v15 = v2_1.getString(7);
            } else {
                v15 = 0;
            }
            String v16;
            if (!v2_1.isNull(8)) {
                v16 = v2_1.getString(8);
            } else {
                v16 = 0;
            }
            String v17;
            if (!v2_1.isNull(9)) {
                v17 = v2_1.getString(9);
            } else {
                v17 = 0;
            }
            String v18;
            if (!v2_1.isNull(10)) {
                v18 = v2_1.getString(10);
            } else {
                v18 = 0;
            }
            String v19;
            if (!v2_1.isNull(11)) {
                v19 = v2_1.getString(11);
            } else {
                v19 = 0;
            }
            v0_1.add(new com.yunke.home.model.db.goods.GoodsEntity(v7, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v2_1.getLong(12)));
        }
        v2_1.close();
        this.val$_statement.release();
        return v0_1;
    }
}
