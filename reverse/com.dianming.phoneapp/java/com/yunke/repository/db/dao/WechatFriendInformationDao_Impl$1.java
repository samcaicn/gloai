package com.yunke.repository.db.dao;
 class WechatFriendInformationDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.WechatFriendInformationDao_Impl this$0;

    WechatFriendInformationDao_Impl$1(com.yunke.repository.db.dao.WechatFriendInformationDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.WechatFriendInformationModel p6)
    {
        if (p6.getId() != null) {
            p5.bindString(1, p6.getId());
        } else {
            p5.bindNull(1);
        }
        if (p6.getUserId() != null) {
            p5.bindString(2, p6.getUserId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getUserWxId() != null) {
            p5.bindString(3, p6.getUserWxId());
        } else {
            p5.bindNull(3);
        }
        if (p6.getFriendWxId() != null) {
            p5.bindString(4, p6.getFriendWxId());
        } else {
            p5.bindNull(4);
        }
        if (p6.getFriendPhone() != null) {
            p5.bindString(5, p6.getFriendPhone());
        } else {
            p5.bindNull(5);
        }
        if (p6.getFriendHeaderUrl() != null) {
            p5.bindString(6, p6.getFriendHeaderUrl());
        } else {
            p5.bindNull(6);
        }
        if (p6.getAvatarLocalPath() != null) {
            p5.bindString(7, p6.getAvatarLocalPath());
        } else {
            p5.bindNull(7);
        }
        long v0_68 = com.yunke.repository.db.dao.WechatFriendInformationDao_Impl.a(this.this$0).dateToTimestamp(p6.getAvatarUpdateTime());
        if (v0_68 != 0) {
            p5.bindLong(8, v0_68.longValue());
        } else {
            p5.bindNull(8);
        }
        long v0_71 = com.yunke.repository.db.dao.WechatFriendInformationDao_Impl.a(this.this$0).dateToTimestamp(p6.getAvatarSyncTime());
        if (v0_71 != 0) {
            p5.bindLong(9, v0_71.longValue());
        } else {
            p5.bindNull(9);
        }
        if (p6.getFriendNickName() != null) {
            p5.bindString(10, p6.getFriendNickName());
        } else {
            p5.bindNull(10);
        }
        if (p6.getFriendRemark() != null) {
            p5.bindString(11, p6.getFriendRemark());
        } else {
            p5.bindNull(11);
        }
        if (p6.getFriendPhoneRemark() != null) {
            p5.bindString(12, p6.getFriendPhoneRemark());
        } else {
            p5.bindNull(12);
        }
        if (p6.getFriendSex() != null) {
            p5.bindLong(13, ((long) p6.getFriendSex().intValue()));
        } else {
            p5.bindNull(13);
        }
        if (p6.getFriendArea() != null) {
            p5.bindString(14, p6.getFriendArea());
        } else {
            p5.bindNull(14);
        }
        if (p6.getFriendDesc() != null) {
            p5.bindString(15, p6.getFriendDesc());
        } else {
            p5.bindNull(15);
        }
        if (p6.getSource() != null) {
            p5.bindLong(16, ((long) p6.getSource().intValue()));
        } else {
            p5.bindNull(16);
        }
        if (p6.getChannel() != null) {
            p5.bindLong(17, ((long) p6.getChannel().intValue()));
        } else {
            p5.bindNull(17);
        }
        if (p6.getRemark() != null) {
            p5.bindString(18, p6.getRemark());
        } else {
            p5.bindNull(18);
        }
        if (p6.getLabelNames() != null) {
            p5.bindString(19, p6.getLabelNames());
        } else {
            p5.bindNull(19);
        }
        long v0_23 = com.yunke.repository.db.dao.WechatFriendInformationDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_23 != 0) {
            p5.bindLong(20, v0_23.longValue());
        } else {
            p5.bindNull(20);
        }
        long v0_26 = com.yunke.repository.db.dao.WechatFriendInformationDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v0_26 != 0) {
            p5.bindLong(21, v0_26.longValue());
        } else {
            p5.bindNull(21);
        }
        long v0_29 = com.yunke.repository.db.dao.WechatFriendInformationDao_Impl.a(this.this$0).dateToTimestamp(p6.getSyncTime());
        if (v0_29 != 0) {
            p5.bindLong(22, v0_29.longValue());
        } else {
            p5.bindNull(22);
        }
        long v0_33 = com.yunke.repository.db.dao.WechatFriendInformationDao_Impl.a(this.this$0).dateToTimestamp(p6.getLocalCommunicationTime());
        if (v0_33 != 0) {
            p5.bindLong(23, v0_33.longValue());
        } else {
            p5.bindNull(23);
        }
        if (p6.getCompanyWechat() != null) {
            p5.bindLong(24, ((long) p6.getCompanyWechat().intValue()));
        } else {
            p5.bindNull(24);
        }
        if (p6.getCommunicationStatus() != null) {
            p5.bindLong(25, ((long) p6.getCommunicationStatus().intValue()));
        } else {
            p5.bindNull(25);
        }
        if (p6.getSalesProgressStr() != null) {
            p5.bindString(26, p6.getSalesProgressStr());
        } else {
            p5.bindNull(26);
        }
        if (p6.getContactResultsStr() != null) {
            p5.bindString(27, p6.getContactResultsStr());
        } else {
            p5.bindNull(27);
        }
        if (p6.getPersonalWechat() != null) {
            p5.bindString(28, p6.getPersonalWechat());
        } else {
            p5.bindNull(28);
        }
        p5.bindLong(29, ((long) p6.getTop()));
        if (p6.getStar() != null) {
            p5.bindLong(30, ((long) p6.getStar().intValue()));
            return;
        } else {
            p5.bindNull(30);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.WechatFriendInformationModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `wechat_friend_information_table` (`id`,`userId`,`userWxId`,`friendWxId`,`friendPhone`,`friendHeaderUrl`,`avatarLocalPath`,`avatarUpdateTime`,`avatarSyncTime`,`friendNickName`,`friendRemark`,`friendPhoneRemark`,`friendSex`,`friendArea`,`friendDesc`,`source`,`channel`,`remark`,`labelNames`,`createTime`,`updateTime`,`syncTime`,`localCommunicationTime`,`companyWechat`,`communicationStatus`,`salesProgressStr`,`contactResultsStr`,`personalWechat`,`top`,`star`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
