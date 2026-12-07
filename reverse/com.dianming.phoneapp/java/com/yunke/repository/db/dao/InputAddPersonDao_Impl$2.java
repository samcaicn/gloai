package com.yunke.repository.db.dao;
 class InputAddPersonDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.InputAddPersonDao_Impl this$0;

    InputAddPersonDao_Impl$2(com.yunke.repository.db.dao.InputAddPersonDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update input_add_person_tab set state=? , createTime=? where userId=? and friendKey=?";
    }
}
