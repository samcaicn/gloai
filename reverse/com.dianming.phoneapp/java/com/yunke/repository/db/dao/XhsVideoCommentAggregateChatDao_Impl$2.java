package com.yunke.repository.db.dao;
 class XhsVideoCommentAggregateChatDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl this$0;

    XhsVideoCommentAggregateChatDao_Impl$2(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p6)
    {
        p5.bindLong(1, ((long) p6.getChatId()));
        if (p6.getUserId() != null) {
            p5.bindString(2, p6.getUserId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getId() != null) {
            p5.bindString(3, p6.getId());
        } else {
            p5.bindNull(3);
        }
        if (p6.getTaskKey() != null) {
            p5.bindString(4, p6.getTaskKey());
        } else {
            p5.bindNull(4);
        }
        if (p6.getMsgId() != null) {
            p5.bindString(5, p6.getMsgId());
        } else {
            p5.bindNull(5);
        }
        p5.bindLong(6, ((long) p6.getIndex()));
        p5.bindLong(7, ((long) p6.isSend()));
        p5.bindLong(8, ((long) p6.getSendStatus()));
        long v0_50 = com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl.b(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v0_50 != 0) {
            p5.bindLong(9, v0_50.longValue());
        } else {
            p5.bindNull(9);
        }
        if (p6.getVideoName() != null) {
            p5.bindString(10, p6.getVideoName());
        } else {
            p5.bindNull(10);
        }
        if (p6.getThirdUserId() != null) {
            p5.bindString(11, p6.getThirdUserId());
        } else {
            p5.bindNull(11);
        }
        if (p6.getThirdUserNickName() != null) {
            p5.bindString(12, p6.getThirdUserNickName());
        } else {
            p5.bindNull(12);
        }
        if (p6.getThirdFriendId() != null) {
            p5.bindString(13, p6.getThirdFriendId());
        } else {
            p5.bindNull(13);
        }
        if (p6.getThirdFriendNickName() != null) {
            p5.bindString(14, p6.getThirdFriendNickName());
        } else {
            p5.bindNull(14);
        }
        if (p6.getComment() != null) {
            p5.bindString(15, p6.getComment());
        } else {
            p5.bindNull(15);
        }
        if (p6.getPrivateReply() != null) {
            p5.bindString(16, p6.getPrivateReply());
        } else {
            p5.bindNull(16);
        }
        if (p6.getCommentReply() != null) {
            p5.bindString(17, p6.getCommentReply());
        } else {
            p5.bindNull(17);
        }
        p5.bindLong(18, ((long) p6.isLike()));
        p5.bindLong(19, ((long) p6.isFollow()));
        p5.bindLong(20, ((long) p6.getOneClickLeadStatus()));
        p5.bindLong(21, ((long) p6.getBusinessToolStatus()));
        if (p6.getBusinessToolName() != null) {
            p5.bindString(22, p6.getBusinessToolName());
        } else {
            p5.bindNull(22);
        }
        p5.bindLong(23, ((long) p6.getFailuresNumber()));
        p5.bindLong(24, ((long) p6.getLikeFrequency()));
        p5.bindLong(25, ((long) p6.getReplyFrequency()));
        p5.bindLong(26, ((long) p6.getFollowFrequency()));
        if (p6.getPlatform() != null) {
            p5.bindString(27, p6.getPlatform());
        } else {
            p5.bindNull(27);
        }
        p5.bindLong(28, ((long) p6.getReplyCommentPmEnabled()));
        p5.bindLong(29, ((long) p6.getReplyCommentPmType()));
        if (p6.getReplyCommentPmContent() != null) {
            p5.bindString(30, p6.getReplyCommentPmContent());
        } else {
            p5.bindNull(30);
        }
        p5.bindLong(31, ((long) p6.getChatId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE OR REPLACE `xhs_video_comment_aggregate_chat_table` SET `chatId` = ?,`userId` = ?,`id` = ?,`taskKey` = ?,`msgId` = ?,`index` = ?,`isSend` = ?,`sendStatus` = ?,`updateTime` = ?,`videoName` = ?,`thirdUserId` = ?,`thirdUserNickName` = ?,`thirdFriendId` = ?,`thirdFriendNickName` = ?,`comment` = ?,`privateReply` = ?,`commentReply` = ?,`isLike` = ?,`isFollow` = ?,`oneClickLeadStatus` = ?,`businessToolStatus` = ?,`businessToolName` = ?,`failuresNumber` = ?,`likeFrequency` = ?,`replyFrequency` = ?,`followFrequency` = ?,`platform` = ?,`replyCommentPmEnabled` = ?,`replyCommentPmType` = ?,`replyCommentPmContent` = ? WHERE `chatId` = ?";
    }
}
