package com.yunke.repository.db.dao;
 class PhoneAddressBookDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.PhoneAddressBookDao_Impl this$0;

    PhoneAddressBookDao_Impl$2(com.yunke.repository.db.dao.PhoneAddressBookDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from phone_address_book_table where phone=?";
    }
}
