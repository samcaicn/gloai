package com.yunke.api.home.model;
 class RemoteScriptDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.api.home.model.RemoteScriptDao_Impl this$0;

    public RemoteScriptDao_Impl$1(com.yunke.api.home.model.RemoteScriptDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.api.home.model.RemoteScriptEntity p4)
    {
        p3.bindLong(1, p4.getId());
        p3.bindString(2, p4.getTaskId());
        p3.bindString(3, p4.getRoomId());
        p3.bindString(4, p4.getContent());
        p3.bindLong(5, p4.getGoodsId());
        if (p4.getGoodsName() != null) {
            p3.bindString(6, p4.getGoodsName());
        } else {
            p3.bindNull(6);
        }
        p3.bindLong(7, ((long) p4.getGoodsPrice()));
        p3.bindLong(8, ((long) p4.getOriginPrice()));
        if (p4.getFirstCategory() != null) {
            p3.bindString(9, p4.getFirstCategory());
        } else {
            p3.bindNull(9);
        }
        if (p4.getSecondCategory() != null) {
            p3.bindString(10, p4.getSecondCategory());
        } else {
            p3.bindNull(10);
        }
        if (p4.getSaleTips() != null) {
            p3.bindString(11, p4.getSaleTips());
        } else {
            p3.bindNull(11);
        }
        if (p4.getDiscounts() != null) {
            p3.bindString(12, p4.getDiscounts());
        } else {
            p3.bindNull(12);
        }
        if (p4.getSalesGuarantee() != null) {
            p3.bindString(13, p4.getSalesGuarantee());
        } else {
            p3.bindNull(13);
        }
        p3.bindLong(14, ((long) p4.getOrder()));
        p3.bindLong(15, p4.getCreateTime());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.api.home.model.RemoteScriptEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `remote_script_table` (`id`,`taskId`,`roomId`,`content`,`goodsId`,`goodsName`,`goodsPrice`,`originPrice`,`firstCategory`,`secondCategory`,`saleTips`,`discounts`,`salesGuarantee`,`order`,`createTime`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
