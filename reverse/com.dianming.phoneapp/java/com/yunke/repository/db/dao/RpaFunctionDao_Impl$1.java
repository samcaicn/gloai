package com.yunke.repository.db.dao;
 class RpaFunctionDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.RpaFunctionDao_Impl this$0;

    RpaFunctionDao_Impl$1(com.yunke.repository.db.dao.RpaFunctionDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.RpaFunctionModel p5)
    {
        p4.bindLong(1, ((long) p5.getId()));
        p4.bindLong(2, ((long) p5.getValue()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.RpaFunctionModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `rpa_function_table` (`id`,`value`) VALUES (?,?)";
    }
}
