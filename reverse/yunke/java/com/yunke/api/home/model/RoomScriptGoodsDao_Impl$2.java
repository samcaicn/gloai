package com.yunke.api.home.model;
 class RoomScriptGoodsDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.api.home.model.RoomScriptGoodsDao_Impl this$0;

    public RoomScriptGoodsDao_Impl$2(com.yunke.api.home.model.RoomScriptGoodsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM room_script_goods_table WHERE roomScriptId = ? AND goodsId = ?";
    }
}
