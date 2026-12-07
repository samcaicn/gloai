package com.yunke.repository.db.dao;
 class PhoneAddressBookDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.PhoneAddressBookDao_Impl this$0;

    PhoneAddressBookDao_Impl$1(com.yunke.repository.db.dao.PhoneAddressBookDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.PhoneAddressBookModel p5)
    {
        if (p5.getPhone() != null) {
            p4.bindString(1, p5.getPhone());
        } else {
            p4.bindNull(1);
        }
        if (p5.getName() != null) {
            p4.bindString(2, p5.getName());
        } else {
            p4.bindNull(2);
        }
        p4.bindLong(3, ((long) p5.getState()));
        Long v5_2 = com.yunke.repository.db.dao.PhoneAddressBookDao_Impl.a(this.this$0).dateToTimestamp(p5.getCreateTime());
        if (v5_2 != null) {
            p4.bindLong(4, v5_2.longValue());
            return;
        } else {
            p4.bindNull(4);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.PhoneAddressBookModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `phone_address_book_table` (`phone`,`name`,`state`,`createTime`) VALUES (?,?,?,?)";
    }
}
