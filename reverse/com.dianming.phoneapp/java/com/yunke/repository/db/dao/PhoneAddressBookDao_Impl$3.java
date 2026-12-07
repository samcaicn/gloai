package com.yunke.repository.db.dao;
 class PhoneAddressBookDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.PhoneAddressBookDao_Impl this$0;

    PhoneAddressBookDao_Impl$3(com.yunke.repository.db.dao.PhoneAddressBookDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update phone_address_book_table set state=?, createTime=? where phone=?";
    }
}
