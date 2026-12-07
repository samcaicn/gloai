package com.yunke.home.model.db.dao;
 class CommentMaterialDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.home.model.db.dao.CommentMaterialDao_Impl this$0;

    public CommentMaterialDao_Impl$1(com.yunke.home.model.db.dao.CommentMaterialDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.home.model.db.table.CommentMaterialEntity p6)
    {
        p5.bindLong(1, ((long) p6.getId()));
        p5.bindString(2, p6.getName());
        p5.bindString(3, p6.getFileName());
        p5.bindString(4, p6.getUrl());
        p5.bindString(5, p6.getKeyword());
        p5.bindLong(6, p6.getDuration());
        p5.bindLong(7, p6.getSize());
        long v0_8 = com.yunke.home.model.db.dao.CommentMaterialDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_8 != 0) {
            p5.bindLong(8, v0_8.longValue());
        } else {
            p5.bindNull(8);
        }
        Long v4_3 = com.yunke.home.model.db.dao.CommentMaterialDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v4_3 != null) {
            p5.bindLong(9, v4_3.longValue());
            return;
        } else {
            p5.bindNull(9);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.table.CommentMaterialEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `comment_material_table` (`id`,`name`,`fileName`,`url`,`keyword`,`duration`,`size`,`createTime`,`updateTime`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
    }
}
