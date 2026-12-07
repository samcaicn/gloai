package com.yunke.repository.db.dao;
 class InputAddPersonDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.InputAddPersonDao_Impl this$0;

    InputAddPersonDao_Impl$1(com.yunke.repository.db.dao.InputAddPersonDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.InputAddPersonModel p6)
    {
        if (p6.getUserId() != null) {
            p5.bindString(1, p6.getUserId());
        } else {
            p5.bindNull(1);
        }
        if (p6.getFriendKey() != null) {
            p5.bindString(2, p6.getFriendKey());
        } else {
            p5.bindNull(2);
        }
        long v0_4 = com.yunke.repository.db.dao.InputAddPersonDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_4 != 0) {
            p5.bindLong(3, v0_4.longValue());
        } else {
            p5.bindNull(3);
        }
        p5.bindLong(4, ((long) p6.getState()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.InputAddPersonModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `input_add_person_tab` (`userId`,`friendKey`,`createTime`,`state`) VALUES (?,?,?,?)";
    }
}
