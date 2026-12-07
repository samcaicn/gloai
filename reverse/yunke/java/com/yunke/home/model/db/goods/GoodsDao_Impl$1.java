package com.yunke.home.model.db.goods;
 class GoodsDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.home.model.db.goods.GoodsDao_Impl this$0;

    public GoodsDao_Impl$1(com.yunke.home.model.db.goods.GoodsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.home.model.db.goods.GoodsEntity p5)
    {
        p4.bindLong(1, p5.getId());
        p4.bindString(2, p5.getName());
        p4.bindLong(3, ((long) p5.getPrice()));
        p4.bindLong(4, ((long) p5.getOriginPrice()));
        p4.bindString(5, com.yunke.home.model.db.goods.GoodsDao_Impl.b(this.this$0).toStringList(p5.getMainPicPaths()));
        p4.bindString(6, com.yunke.home.model.db.goods.GoodsDao_Impl.b(this.this$0).toStringList(p5.getDetailPicPaths()));
        p4.bindString(7, p5.getGoodsUrl());
        if (p5.getFirstCategory() != null) {
            p4.bindString(8, p5.getFirstCategory());
        } else {
            p4.bindNull(8);
        }
        if (p5.getSecondCategory() != null) {
            p4.bindString(9, p5.getSecondCategory());
        } else {
            p4.bindNull(9);
        }
        if (p5.getSaleTips() != null) {
            p4.bindString(10, p5.getSaleTips());
        } else {
            p4.bindNull(10);
        }
        if (p5.getDiscounts() != null) {
            p4.bindString(11, p5.getDiscounts());
        } else {
            p4.bindNull(11);
        }
        if (p5.getSalesGuarantee() != null) {
            p4.bindString(12, p5.getSalesGuarantee());
        } else {
            p4.bindNull(12);
        }
        p4.bindLong(13, p5.getCreateTime());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.goods.GoodsEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `goods_table` (`id`,`name`,`price`,`originPrice`,`mainPicPaths`,`detailPicPaths`,`goodsUrl`,`firstCategory`,`secondCategory`,`saleTips`,`discounts`,`salesGuarantee`,`createTime`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
