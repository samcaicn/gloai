package com.yunke.repository.db.dao;
 class ScriptLibraryDao_Impl$2 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.ScriptLibraryDao_Impl this$0;

    ScriptLibraryDao_Impl$2(com.yunke.repository.db.dao.ScriptLibraryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.ScriptLibraryContentModel p6)
    {
        p5.bindLong(1, ((long) p6.getId()));
        if (p6.getUserId() != null) {
            p5.bindString(2, p6.getUserId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getGroupId() != null) {
            p5.bindString(3, p6.getGroupId());
        } else {
            p5.bindNull(3);
        }
        if (p6.getContent() != null) {
            p5.bindString(4, p6.getContent());
        } else {
            p5.bindNull(4);
        }
        int v0_9 = com.yunke.repository.db.dao.ScriptLibraryDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_9 != 0) {
            p5.bindLong(5, v0_9.longValue());
        } else {
            p5.bindNull(5);
        }
        Long v6_2 = com.yunke.repository.db.dao.ScriptLibraryDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v6_2 != null) {
            p5.bindLong(6, v6_2.longValue());
            return;
        } else {
            p5.bindNull(6);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.ScriptLibraryContentModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `script_library_content` (`id`,`userId`,`groupId`,`content`,`createTime`,`updateTime`) VALUES (nullif(?, 0),?,?,?,?,?)";
    }
}
