package com.yunke.home.model.db.goods;
 class GoodsDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.goods.GoodsDao_Impl this$0;

    public GoodsDao_Impl$2(com.yunke.home.model.db.goods.GoodsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM goods_table WHERE id = ?";
    }
}
