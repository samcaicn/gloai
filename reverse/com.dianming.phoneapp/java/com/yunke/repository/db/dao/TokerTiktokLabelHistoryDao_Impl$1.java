package com.yunke.repository.db.dao;
 class TokerTiktokLabelHistoryDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao_Impl this$0;

    TokerTiktokLabelHistoryDao_Impl$1(com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.TokerTiktokLabelModel p6)
    {
        p5.bindLong(1, ((long) p6.getId()));
        if (p6.getName() != null) {
            p5.bindString(2, p6.getName());
        } else {
            p5.bindNull(2);
        }
        p5.bindLong(3, ((long) p6.isAuth()));
        p5.bindLong(4, ((long) p6.isDefault()));
        p5.bindLong(5, ((long) p6.getType()));
        p5.bindLong(6, ((long) p6.isDelete()));
        p5.bindLong(7, ((long) p6.isSort()));
        p5.bindLong(8, ((long) p6.getMaterialCount()));
        p5.bindLong(9, ((long) p6.isChoose()));
        if (p6.getChooseType() != null) {
            p5.bindString(10, p6.getChooseType());
            return;
        } else {
            p5.bindNull(10);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.TokerTiktokLabelModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR ABORT INTO `toker_tiktok_label_history_table` (`id`,`name`,`isAuth`,`isDefault`,`type`,`isDelete`,`isSort`,`materialCount`,`isChoose`,`chooseType`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
    }
}
