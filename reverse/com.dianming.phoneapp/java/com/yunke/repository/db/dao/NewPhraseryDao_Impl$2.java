package com.yunke.repository.db.dao;
 class NewPhraseryDao_Impl$2 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.NewPhraseryDao_Impl this$0;

    NewPhraseryDao_Impl$2(com.yunke.repository.db.dao.NewPhraseryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.NewPhraseryMatchTextModel p5)
    {
        p4.bindLong(1, ((long) p5.getId()));
        if (p5.getUserId() != null) {
            p4.bindString(2, p5.getUserId());
        } else {
            p4.bindNull(2);
        }
        if (p5.getMaterialId() != null) {
            p4.bindString(3, p5.getMaterialId());
        } else {
            p4.bindNull(3);
        }
        p4.bindLong(4, ((long) p5.getFieldType()));
        if (p5.getText() != null) {
            p4.bindString(5, p5.getText());
            return;
        } else {
            p4.bindNull(5);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.NewPhraseryMatchTextModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR ABORT INTO `new_phrasery_match_text_table` (`id`,`userId`,`materialId`,`fieldType`,`text`) VALUES (nullif(?, 0),?,?,?,?)";
    }
}
