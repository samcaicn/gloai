package com.yunke.repository.db.dao;
 class AddressBookFriendDao_Impl$5 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.AddressBookFriendDao_Impl this$0;

    AddressBookFriendDao_Impl$5(com.yunke.repository.db.dao.AddressBookFriendDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update address_book_friend_table set avatarLocalPath=? where friendPhoneRemark=? and friendNickName=?";
    }
}
