package com.yunke.repository.db.dao;
 class WechatRoomMsgDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.WechatRoomMsgDao_Impl this$0;

    WechatRoomMsgDao_Impl$3(com.yunke.repository.db.dao.WechatRoomMsgDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM wechat_room_msg_all";
    }
}
