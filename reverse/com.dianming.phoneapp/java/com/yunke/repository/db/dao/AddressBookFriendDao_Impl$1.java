package com.yunke.repository.db.dao;
 class AddressBookFriendDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.AddressBookFriendDao_Impl this$0;

    AddressBookFriendDao_Impl$1(com.yunke.repository.db.dao.AddressBookFriendDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.AddressBookFriendModel p5)
    {
        p4.bindLong(1, ((long) p5.getId()));
        if (p5.getFriendNickName() != null) {
            p4.bindString(2, p5.getFriendNickName());
        } else {
            p4.bindNull(2);
        }
        if (p5.getFriendArea() != null) {
            p4.bindString(3, p5.getFriendArea());
        } else {
            p4.bindNull(3);
        }
        if (p5.getFriendRemark() != null) {
            p4.bindString(4, p5.getFriendRemark());
        } else {
            p4.bindNull(4);
        }
        p4.bindLong(5, ((long) p5.getFriendSex()));
        if (p5.getFriendPhoneRemark() != null) {
            p4.bindString(6, p5.getFriendPhoneRemark());
        } else {
            p4.bindNull(6);
        }
        if (p5.getAvatarLocalPath() != null) {
            p4.bindString(7, p5.getAvatarLocalPath());
            return;
        } else {
            p4.bindNull(7);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.AddressBookFriendModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `address_book_friend_table` (`id`,`friendNickName`,`friendArea`,`friendRemark`,`friendSex`,`friendPhoneRemark`,`avatarLocalPath`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
    }
}
