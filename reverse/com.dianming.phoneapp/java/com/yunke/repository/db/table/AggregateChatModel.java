package com.yunke.repository.db.table;
public final class AggregateChatModel {
    private final int chatId;
    private String cusNickName;
    private String cusPhone;
    private String cusRemark;
    private String cusWxAlias;
    private String cusWxId;
    private int failuresNumber;
    private Integer friendType;
    private String id;
    private int index;
    private int isOnlyAuto;
    private boolean isSend;
    private String logId;
    private java.util.List msgContentList;
    private String msgId;
    private String pushType;
    private String quoteInfo;
    private String quoteMessageCompanyNickName;
    private String quoteMessageNickName;
    private String sendCompanyName;
    private String sendName;
    private int sendStatus;
    private java.util.Date updateTime;
    private String userId;
    private String userWxAlias;
    private String userWxId;
    private String userWxName;
    private Integer wechatType;

    public AggregateChatModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435455, 0);
        return;
    }

    public AggregateChatModel(int p8, String p9, String p10, String p11, Integer p12, Integer p13, String p14, String p15, boolean p16, int p17, java.util.Date p18, int p19, int p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, java.util.List p34, int p35)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "pushType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "logId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "msgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "quoteMessageNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "quoteMessageCompanyNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "quoteInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "sendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "sendCompanyName");
        this.chatId = p8;
        this.userId = p9;
        this.id = p10;
        this.pushType = p11;
        this.friendType = p12;
        this.wechatType = p13;
        this.logId = p14;
        this.msgId = p15;
        this.isSend = p16;
        this.sendStatus = p17;
        this.updateTime = p18;
        this.failuresNumber = p19;
        this.isOnlyAuto = p20;
        this.cusWxId = p21;
        this.cusWxAlias = p22;
        this.cusPhone = p23;
        this.cusRemark = p24;
        this.cusNickName = p25;
        this.userWxId = p26;
        this.userWxAlias = p27;
        this.userWxName = p28;
        this.quoteMessageNickName = p29;
        this.quoteMessageCompanyNickName = p30;
        this.quoteInfo = p31;
        this.sendName = p32;
        this.sendCompanyName = p33;
        this.msgContentList = p34;
        this.index = p35;
        return;
    }

    public synthetic AggregateChatModel(int p29, String p30, String p31, String p32, Integer p33, Integer p34, String p35, String p36, boolean p37, int p38, java.util.Date p39, int p40, int p41, String p42, String p43, String p44, String p45, String p46, String p47, String p48, String p49, String p50, String p51, String p52, String p53, String p54, java.util.List p55, int p56, int p57, kotlin.jvm.internal.DefaultConstructorMarker p58)
    {
        String v1_1;
        if ((p57 & 1) == 0) {
            v1_1 = p29;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        String v4 = "";
        if ((p57 & 2) == 0) {
            v3_1 = p30;
        } else {
            v3_1 = "";
        }
        String v5_1;
        if ((p57 & 4) == 0) {
            v5_1 = p31;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p57 & 8) == 0) {
            v6_1 = p32;
        } else {
            v6_1 = "";
        }
        Integer v7_1;
        if ((p57 & 16) == 0) {
            v7_1 = p33;
        } else {
            v7_1 = Integer.valueOf(1);
        }
        Integer v8_1;
        if ((p57 & 32) == 0) {
            v8_1 = p34;
        } else {
            v8_1 = Integer.valueOf(1);
        }
        String v9_2;
        if ((p57 & 64) == 0) {
            v9_2 = p35;
        } else {
            v9_2 = "";
        }
        String v10_1;
        if ((p57 & 128) == 0) {
            v10_1 = p36;
        } else {
            v10_1 = "";
        }
        boolean v11_1;
        if ((p57 & 256) == 0) {
            v11_1 = p37;
        } else {
            v11_1 = 0;
        }
        int v12_1;
        if ((p57 & 512) == 0) {
            v12_1 = p38;
        } else {
            v12_1 = 0;
        }
        java.util.Date v13_1;
        if ((p57 & 1024) == 0) {
            v13_1 = p39;
        } else {
            v13_1 = new java.util.Date();
        }
        int v14_1;
        if ((p57 & 2048) == 0) {
            v14_1 = p40;
        } else {
            v14_1 = 0;
        }
        int v15_1;
        if ((p57 & 4096) == 0) {
            v15_1 = p41;
        } else {
            v15_1 = -1;
        }
        String v2_1;
        if ((p57 & 8192) == 0) {
            v2_1 = p42;
        } else {
            v2_1 = "";
        }
        String v1_3;
        if ((p57 & 16384) == 0) {
            v1_3 = p43;
        } else {
            v1_3 = "";
        }
        String v16_2;
        if ((p57 & 32768) == 0) {
            v16_2 = p44;
        } else {
            v16_2 = "";
        }
        String v17_2;
        if ((p57 & 65536) == 0) {
            v17_2 = p45;
        } else {
            v17_2 = "";
        }
        String v18_2;
        if ((p57 & 131072) == 0) {
            v18_2 = p46;
        } else {
            v18_2 = "";
        }
        String v19_2;
        if ((p57 & 262144) == 0) {
            v19_2 = p47;
        } else {
            v19_2 = "";
        }
        String v20_2;
        if ((p57 & 524288) == 0) {
            v20_2 = p48;
        } else {
            v20_2 = "";
        }
        String v21_2;
        if ((p57 & 1048576) == 0) {
            v21_2 = p49;
        } else {
            v21_2 = "";
        }
        String v22_0;
        if ((p57 & 2097152) == 0) {
            v22_0 = p50;
        } else {
            v22_0 = "";
        }
        String v23_2;
        if ((p57 & 4194304) == 0) {
            v23_2 = p51;
        } else {
            v23_2 = "";
        }
        String v24_2;
        if ((p57 & 8388608) == 0) {
            v24_2 = p52;
        } else {
            v24_2 = "";
        }
        String v25_2;
        if ((p57 & 16777216) == 0) {
            v25_2 = p53;
        } else {
            v25_2 = "";
        }
        if ((p57 & 33554432) == 0) {
            v4 = p54;
        }
        java.util.List v26_4;
        if ((p57 & 67108864) == 0) {
            v26_4 = p55;
        } else {
            v26_4 = 0;
        }
        int v57_1;
        if ((p57 & 134217728) == 0) {
            v57_1 = p56;
        } else {
            v57_1 = 0;
        }
        this(v1_1, v3_1, v5_1, v6_1, v7_1, v8_1, v9_2, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v1_3, v16_2, v17_2, v18_2, v19_2, v20_2, v21_2, v22_0, v23_2, v24_2, v25_2, v4, v26_4, v57_1);
        return;
    }

    public final int getChatId()
    {
        return this.chatId;
    }

    public final String getCusNickName()
    {
        return this.cusNickName;
    }

    public final String getCusPhone()
    {
        return this.cusPhone;
    }

    public final String getCusRemark()
    {
        return this.cusRemark;
    }

    public final String getCusWxAlias()
    {
        return this.cusWxAlias;
    }

    public final String getCusWxId()
    {
        return this.cusWxId;
    }

    public final int getFailuresNumber()
    {
        return this.failuresNumber;
    }

    public final Integer getFriendType()
    {
        return this.friendType;
    }

    public final String getId()
    {
        return this.id;
    }

    public final int getIndex()
    {
        return this.index;
    }

    public final String getLogId()
    {
        return this.logId;
    }

    public final java.util.List getMsgContentList()
    {
        return this.msgContentList;
    }

    public final String getMsgId()
    {
        return this.msgId;
    }

    public final String getPushType()
    {
        return this.pushType;
    }

    public final String getQuoteInfo()
    {
        return this.quoteInfo;
    }

    public final String getQuoteMessageCompanyNickName()
    {
        return this.quoteMessageCompanyNickName;
    }

    public final String getQuoteMessageNickName()
    {
        return this.quoteMessageNickName;
    }

    public final String getSendCompanyName()
    {
        return this.sendCompanyName;
    }

    public final String getSendName()
    {
        return this.sendName;
    }

    public final int getSendStatus()
    {
        return this.sendStatus;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getUserWxAlias()
    {
        return this.userWxAlias;
    }

    public final String getUserWxId()
    {
        return this.userWxId;
    }

    public final String getUserWxName()
    {
        return this.userWxName;
    }

    public final Integer getWechatType()
    {
        return this.wechatType;
    }

    public final int isOnlyAuto()
    {
        return this.isOnlyAuto;
    }

    public final boolean isSend()
    {
        return this.isSend;
    }

    public final void setCusNickName(String p1)
    {
        this.cusNickName = p1;
        return;
    }

    public final void setCusPhone(String p1)
    {
        this.cusPhone = p1;
        return;
    }

    public final void setCusRemark(String p1)
    {
        this.cusRemark = p1;
        return;
    }

    public final void setCusWxAlias(String p1)
    {
        this.cusWxAlias = p1;
        return;
    }

    public final void setCusWxId(String p1)
    {
        this.cusWxId = p1;
        return;
    }

    public final void setFailuresNumber(int p1)
    {
        this.failuresNumber = p1;
        return;
    }

    public final void setFriendType(Integer p1)
    {
        this.friendType = p1;
        return;
    }

    public final void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public final void setIndex(int p1)
    {
        this.index = p1;
        return;
    }

    public final void setLogId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.logId = p2;
        return;
    }

    public final void setMsgContentList(java.util.List p1)
    {
        this.msgContentList = p1;
        return;
    }

    public final void setMsgId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgId = p2;
        return;
    }

    public final void setOnlyAuto(int p1)
    {
        this.isOnlyAuto = p1;
        return;
    }

    public final void setPushType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.pushType = p2;
        return;
    }

    public final void setQuoteInfo(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.quoteInfo = p2;
        return;
    }

    public final void setQuoteMessageCompanyNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.quoteMessageCompanyNickName = p2;
        return;
    }

    public final void setQuoteMessageNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.quoteMessageNickName = p2;
        return;
    }

    public final void setSend(boolean p1)
    {
        this.isSend = p1;
        return;
    }

    public final void setSendCompanyName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendCompanyName = p2;
        return;
    }

    public final void setSendName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendName = p2;
        return;
    }

    public final void setSendStatus(int p1)
    {
        this.sendStatus = p1;
        return;
    }

    public final void setUpdateTime(java.util.Date p1)
    {
        this.updateTime = p1;
        return;
    }

    public final void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public final void setUserWxAlias(String p1)
    {
        this.userWxAlias = p1;
        return;
    }

    public final void setUserWxId(String p1)
    {
        this.userWxId = p1;
        return;
    }

    public final void setUserWxName(String p1)
    {
        this.userWxName = p1;
        return;
    }

    public final void setWechatType(Integer p1)
    {
        this.wechatType = p1;
        return;
    }
}
