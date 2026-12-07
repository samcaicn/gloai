package com.yunke.common.net.entity;
public final class AiHomeIntelligentAssistantFunctionHistoryModel {
    private com.yunke.common.net.entity.FriendVerificationTemplateModel aIWeChatFriendVerificationLocalityEntity;
    private String content;
    private String createTime;
    private java.util.List customerList;
    private long duration;
    private int friendNumber;
    private boolean isMore;
    private boolean isShowEnd;
    private boolean isShowFirst;
    private String name;
    private int num;
    private java.util.List snsList;
    private String target;
    private String thirdUserId;
    private String thirdUserName;
    private String type;

    public AiHomeIntelligentAssistantFunctionHistoryModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        return;
    }

    public AiHomeIntelligentAssistantFunctionHistoryModel(String p8, String p9, long p10, int p12, int p13, String p14, String p15, boolean p16, boolean p17, boolean p18, java.util.List p19, java.util.List p20, String p21, com.yunke.common.net.entity.FriendVerificationTemplateModel p22, String p23, String p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "target");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "customerList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "snsList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "thirdUserName");
        this.type = p8;
        this.createTime = p9;
        this.duration = p10;
        this.friendNumber = p12;
        this.num = p13;
        this.name = p14;
        this.target = p15;
        this.isShowEnd = p16;
        this.isMore = p17;
        this.isShowFirst = p18;
        this.customerList = p19;
        this.snsList = p20;
        this.content = p21;
        this.aIWeChatFriendVerificationLocalityEntity = p22;
        this.thirdUserId = p23;
        this.thirdUserName = p24;
        return;
    }

    public synthetic AiHomeIntelligentAssistantFunctionHistoryModel(String p18, String p19, long p20, int p22, int p23, String p24, String p25, boolean p26, boolean p27, boolean p28, java.util.List p29, java.util.List p30, String p31, com.yunke.common.net.entity.FriendVerificationTemplateModel p32, String p33, String p34, int p35, kotlin.jvm.internal.DefaultConstructorMarker p36)
    {
        String v1_1;
        if ((p35 & 1) == 0) {
            v1_1 = p18;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p35 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = "";
        }
        long v4_1;
        if ((p35 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = 0;
        }
        int v6_1;
        boolean v7 = 0;
        if ((p35 & 8) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = 0;
        }
        int v8_1;
        if ((p35 & 16) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p35 & 32) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p35 & 64) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = "";
        }
        boolean v11_1;
        if ((p35 & 128) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = 0;
        }
        boolean v12_1;
        if ((p35 & 256) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = 0;
        }
        if ((p35 & 512) == 0) {
            v7 = p28;
        }
        java.util.List v13_2;
        if ((p35 & 1024) == 0) {
            v13_2 = p29;
        } else {
            v13_2 = new java.util.ArrayList();
        }
        java.util.List v14_1;
        if ((p35 & 2048) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = new java.util.ArrayList();
        }
        String v15_1;
        if ((p35 & 4096) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = "";
        }
        String v1_3;
        if ((p35 & 8192) == 0) {
            v1_3 = p32;
        } else {
            v1_3 = 0;
        }
        String v1_5;
        if ((p35 & 16384) == 0) {
            v1_5 = p33;
        } else {
            v1_5 = "";
        }
        String v35_1;
        if ((p35 & 32768) == 0) {
            v35_1 = p34;
        } else {
            v35_1 = "";
        }
        this(v1_1, v3_1, v4_1, v6_1, v8_1, v9_1, v10_1, v11_1, v12_1, v7, v13_2, v14_1, v15_1, v1_3, v1_5, v35_1);
        return;
    }

    public static synthetic com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel copy$default(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p17, String p18, String p19, long p20, int p22, int p23, String p24, String p25, boolean p26, boolean p27, boolean p28, java.util.List p29, java.util.List p30, String p31, com.yunke.common.net.entity.FriendVerificationTemplateModel p32, String p33, String p34, int p35, Object p36)
    {
        String v2_1;
        if ((p35 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.type;
        }
        String v3_1;
        if ((p35 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.createTime;
        }
        long v4_1;
        if ((p35 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.duration;
        }
        int v6_1;
        if ((p35 & 8) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.friendNumber;
        }
        int v7_1;
        if ((p35 & 16) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.num;
        }
        String v8_1;
        if ((p35 & 32) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.name;
        }
        String v9_1;
        if ((p35 & 64) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.target;
        }
        boolean v10_1;
        if ((p35 & 128) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.isShowEnd;
        }
        boolean v11_1;
        if ((p35 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.isMore;
        }
        boolean v12_1;
        if ((p35 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.isShowFirst;
        }
        java.util.List v13_1;
        if ((p35 & 1024) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.customerList;
        }
        java.util.List v14_1;
        if ((p35 & 2048) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.snsList;
        }
        String v15_1;
        if ((p35 & 4096) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.content;
        }
        String v2_3;
        if ((p35 & 8192) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.aIWeChatFriendVerificationLocalityEntity;
        }
        String v2_5;
        if ((p35 & 16384) == 0) {
            v2_5 = p33;
        } else {
            v2_5 = p17.thirdUserId;
        }
        String v35_1;
        if ((p35 & 32768) == 0) {
            v35_1 = p34;
        } else {
            v35_1 = p17.thirdUserName;
        }
        return p17.copy(v2_1, v3_1, v4_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v2_5, v35_1);
    }

    public final String component1()
    {
        return this.type;
    }

    public final boolean component10()
    {
        return this.isShowFirst;
    }

    public final java.util.List component11()
    {
        return this.customerList;
    }

    public final java.util.List component12()
    {
        return this.snsList;
    }

    public final String component13()
    {
        return this.content;
    }

    public final com.yunke.common.net.entity.FriendVerificationTemplateModel component14()
    {
        return this.aIWeChatFriendVerificationLocalityEntity;
    }

    public final String component15()
    {
        return this.thirdUserId;
    }

    public final String component16()
    {
        return this.thirdUserName;
    }

    public final String component2()
    {
        return this.createTime;
    }

    public final long component3()
    {
        return this.duration;
    }

    public final int component4()
    {
        return this.friendNumber;
    }

    public final int component5()
    {
        return this.num;
    }

    public final String component6()
    {
        return this.name;
    }

    public final String component7()
    {
        return this.target;
    }

    public final boolean component8()
    {
        return this.isShowEnd;
    }

    public final boolean component9()
    {
        return this.isMore;
    }

    public final com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel copy(String p20, String p21, long p22, int p24, int p25, String p26, String p27, boolean p28, boolean p29, boolean p30, java.util.List p31, java.util.List p32, String p33, com.yunke.common.net.entity.FriendVerificationTemplateModel p34, String p35, String p36)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "target");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "customerList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "snsList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "thirdUserName");
        return new com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel(p20, p21, p22, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).createTime)) {
                        if (this.duration == ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).duration) {
                            if (this.friendNumber == ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).friendNumber) {
                                if (this.num == ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).num) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).name)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.target, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).target)) {
                                            if (this.isShowEnd == ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).isShowEnd) {
                                                if (this.isMore == ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).isMore) {
                                                    if (this.isShowFirst == ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).isShowFirst) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerList, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).customerList)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.snsList, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).snsList)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).content)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.aIWeChatFriendVerificationLocalityEntity, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).aIWeChatFriendVerificationLocalityEntity)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).thirdUserId)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserName, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p8).thirdUserName)) {
                                                                                return 1;
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                return 0;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final com.yunke.common.net.entity.FriendVerificationTemplateModel getAIWeChatFriendVerificationLocalityEntity()
    {
        return this.aIWeChatFriendVerificationLocalityEntity;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final java.util.List getCustomerList()
    {
        return this.customerList;
    }

    public final long getDuration()
    {
        return this.duration;
    }

    public final int getFriendNumber()
    {
        return this.friendNumber;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getNum()
    {
        return this.num;
    }

    public final java.util.List getSnsList()
    {
        return this.snsList;
    }

    public final String getTarget()
    {
        return this.target;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public final String getThirdUserName()
    {
        return this.thirdUserName;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_11 = ((((((((((((this.type.hashCode() * 31) + this.createTime.hashCode()) * 31) + Long.hashCode(this.duration)) * 31) + Integer.hashCode(this.friendNumber)) * 31) + Integer.hashCode(this.num)) * 31) + this.name.hashCode()) * 31) + this.target.hashCode());
        int v1_9 = this.isShowEnd;
        boolean v2 = 1;
        if (v1_9 != 0) {
            v1_9 = 1;
        }
        int v1_11 = this.isMore;
        if (v1_11 != 0) {
            v1_11 = 1;
        }
        int v1_12 = this.isShowFirst;
        if (v1_12 == 0) {
            v2 = v1_12;
        }
        int v1_21;
        int v0_24 = (((((((((((((v0_11 * 31) + v1_9) * 31) + v1_11) * 31) + v2) * 31) + this.customerList.hashCode()) * 31) + this.snsList.hashCode()) * 31) + this.content.hashCode()) * 31);
        int v1_20 = this.aIWeChatFriendVerificationLocalityEntity;
        if (v1_20 != 0) {
            v1_21 = v1_20.hashCode();
        } else {
            v1_21 = 0;
        }
        return (((((v0_24 + v1_21) * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserName.hashCode());
    }

    public final boolean isMore()
    {
        return this.isMore;
    }

    public final boolean isShowEnd()
    {
        return this.isShowEnd;
    }

    public final boolean isShowFirst()
    {
        return this.isShowFirst;
    }

    public final void setAIWeChatFriendVerificationLocalityEntity(com.yunke.common.net.entity.FriendVerificationTemplateModel p1)
    {
        this.aIWeChatFriendVerificationLocalityEntity = p1;
        return;
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setCreateTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.createTime = p2;
        return;
    }

    public final void setCustomerList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.customerList = p2;
        return;
    }

    public final void setDuration(long p1)
    {
        this.duration = p1;
        return;
    }

    public final void setFriendNumber(int p1)
    {
        this.friendNumber = p1;
        return;
    }

    public final void setMore(boolean p1)
    {
        this.isMore = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setNum(int p1)
    {
        this.num = p1;
        return;
    }

    public final void setShowEnd(boolean p1)
    {
        this.isShowEnd = p1;
        return;
    }

    public final void setShowFirst(boolean p1)
    {
        this.isShowFirst = p1;
        return;
    }

    public final void setSnsList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.snsList = p2;
        return;
    }

    public final void setTarget(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.target = p2;
        return;
    }

    public final void setThirdUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserId = p2;
        return;
    }

    public final void setThirdUserName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserName = p2;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AiHomeIntelligentAssistantFunctionHistoryModel(type=");
        v0_1.append(this.type);
        v0_1.append(", createTime=");
        v0_1.append(this.createTime);
        v0_1.append(", duration=");
        v0_1.append(this.duration);
        v0_1.append(", friendNumber=");
        v0_1.append(this.friendNumber);
        v0_1.append(", num=");
        v0_1.append(this.num);
        v0_1.append(", name=");
        v0_1.append(this.name);
        v0_1.append(", target=");
        v0_1.append(this.target);
        v0_1.append(", isShowEnd=");
        v0_1.append(this.isShowEnd);
        v0_1.append(", isMore=");
        v0_1.append(this.isMore);
        v0_1.append(", isShowFirst=");
        v0_1.append(this.isShowFirst);
        v0_1.append(", customerList=");
        v0_1.append(this.customerList);
        v0_1.append(", snsList=");
        v0_1.append(this.snsList);
        v0_1.append(", content=");
        v0_1.append(this.content);
        v0_1.append(", aIWeChatFriendVerificationLocalityEntity=");
        v0_1.append(this.aIWeChatFriendVerificationLocalityEntity);
        v0_1.append(", thirdUserId=");
        v0_1.append(this.thirdUserId);
        v0_1.append(", thirdUserName=");
        v0_1.append(this.thirdUserName);
        v0_1.append(41);
        return v0_1.toString();
    }
}
