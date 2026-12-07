package com.yunke.api.home.model;
 class RoomScriptGoodsDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.api.home.model.RoomScriptGoodsDao_Impl this$0;

    public RoomScriptGoodsDao_Impl$1(com.yunke.api.home.model.RoomScriptGoodsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.api.home.model.RoomScriptGoodsEntity p4)
    {
        p3.bindLong(1, p4.getRoomScriptId());
        p3.bindLong(2, p4.getGoodsId());
        p3.bindLong(3, ((long) p4.getSortOrder()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.api.home.model.RoomScriptGoodsEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `room_script_goods_table` (`roomScriptId`,`goodsId`,`sortOrder`) VALUES (?,?,?)";
    }
}
