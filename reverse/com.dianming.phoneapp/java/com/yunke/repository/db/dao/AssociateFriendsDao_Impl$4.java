package com.yunke.repository.db.dao;
 class AssociateFriendsDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.AssociateFriendsDao_Impl this$0;

    AssociateFriendsDao_Impl$4(com.yunke.repository.db.dao.AssociateFriendsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM task_add_friend_table WHERE push_status==1";
    }
}
