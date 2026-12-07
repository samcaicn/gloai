package com.yunke.repository.db.dao;
 class AddressBookFriendDao_Impl$6 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.AddressBookFriendDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    AddressBookFriendDao_Impl$6(com.yunke.repository.db.dao.AddressBookFriendDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
    {
        this.this$0 = p1;
        this.val$_statement = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public java.util.List call()
    {
        android.database.Cursor v0_2 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.AddressBookFriendDao_Impl.a(this.this$0), this.val$_statement, 0, 0);
        try {
            Throwable v1_0 = new java.util.ArrayList(v0_2.getCount());
        } catch (Throwable v1_2) {
            v0_2.close();
            throw v1_2;
        }
        while (v0_2.moveToNext()) {
            String v5_2;
            com.yunke.repository.db.table.AddressBookFriendModel v4_3 = new com.yunke.repository.db.table.AddressBookFriendModel();
            v4_3.setId(v0_2.getInt(0));
            if (!v0_2.isNull(1)) {
                v5_2 = v0_2.getString(1);
            } else {
                v5_2 = 0;
            }
            String v5_4;
            v4_3.setFriendNickName(v5_2);
            if (!v0_2.isNull(2)) {
                v5_4 = v0_2.getString(2);
            } else {
                v5_4 = 0;
            }
            String v5_6;
            v4_3.setFriendArea(v5_4);
            if (!v0_2.isNull(3)) {
                v5_6 = v0_2.getString(3);
            } else {
                v5_6 = 0;
            }
            String v5_10;
            v4_3.setFriendRemark(v5_6);
            v4_3.setFriendSex(v0_2.getInt(4));
            if (!v0_2.isNull(5)) {
                v5_10 = v0_2.getString(5);
            } else {
                v5_10 = 0;
            }
            String v5_12;
            v4_3.setFriendPhoneRemark(v5_10);
            if (!v0_2.isNull(6)) {
                v5_12 = v0_2.getString(6);
            } else {
                v5_12 = 0;
            }
            v4_3.setAvatarLocalPath(v5_12);
            v1_0.add(v4_3);
        }
        v0_2.close();
        return v1_0;
    }

    protected void finalize()
    {
        this.val$_statement.release();
        return;
    }
}
