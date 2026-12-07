package com.yunke.repository.db.dao;
 class WechatRoomMsgDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.WechatRoomMsgDao_Impl this$0;

    WechatRoomMsgDao_Impl$1(com.yunke.repository.db.dao.WechatRoomMsgDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.WechatRoomMsgModel p6)
    {
        p5.bindLong(1, ((long) p6.getId()));
        if (p6.getMsgId() != null) {
            p5.bindString(2, p6.getMsgId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getRoomId() != null) {
            p5.bindString(3, p6.getRoomId());
        } else {
            p5.bindNull(3);
        }
        if (p6.getRoomName() != null) {
            p5.bindString(4, p6.getRoomName());
        } else {
            p5.bindNull(4);
        }
        if (p6.getSendId() != null) {
            p5.bindString(5, p6.getSendId());
        } else {
            p5.bindNull(5);
        }
        if (p6.getSendName() != null) {
            p5.bindString(6, p6.getSendName());
        } else {
            p5.bindNull(6);
        }
        if (p6.getContent() != null) {
            p5.bindString(7, p6.getContent());
        } else {
            p5.bindNull(7);
        }
        if (p6.getContentReply() != null) {
            p5.bindString(8, p6.getContentReply());
        } else {
            p5.bindNull(8);
        }
        p5.bindLong(9, ((long) p6.isSend()));
        p5.bindLong(10, p6.getTime());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.WechatRoomMsgModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `wechat_room_msg_all` (`id`,`msgId`,`roomId`,`roomName`,`sendId`,`sendName`,`content`,`contentReply`,`isSend`,`time`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
    }
}
