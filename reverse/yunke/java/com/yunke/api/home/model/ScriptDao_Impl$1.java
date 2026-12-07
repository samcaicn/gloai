package com.yunke.api.home.model;
 class ScriptDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.api.home.model.ScriptDao_Impl this$0;

    public ScriptDao_Impl$1(com.yunke.api.home.model.ScriptDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.api.home.model.ScriptEntity p4)
    {
        p3.bindLong(1, p4.getId());
        p3.bindLong(2, p4.getGoodsId());
        p3.bindLong(3, p4.getRoomScriptId());
        p3.bindString(4, p4.getContent());
        p3.bindLong(5, p4.getCreateTime());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.api.home.model.ScriptEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `script_table` (`id`,`goodsId`,`roomScriptId`,`content`,`createTime`) VALUES (nullif(?, 0),?,?,?,?)";
    }
}
