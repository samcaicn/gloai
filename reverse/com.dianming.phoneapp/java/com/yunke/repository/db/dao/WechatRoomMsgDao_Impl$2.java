package com.yunke.repository.db.dao;
 class WechatRoomMsgDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.WechatRoomMsgDao_Impl this$0;

    WechatRoomMsgDao_Impl$2(com.yunke.repository.db.dao.WechatRoomMsgDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE wechat_room_msg_all SET `isSend` = ? WHERE msgId = ?";
    }
}
