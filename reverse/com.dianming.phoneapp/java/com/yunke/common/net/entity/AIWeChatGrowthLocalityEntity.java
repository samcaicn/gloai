package com.yunke.common.net.entity;
public final class AIWeChatGrowthLocalityEntity {
    private String cusWxLabel;
    private long endTime;
    private String friendMsg;
    private String friendName;
    private int friendNumber;
    private String id;
    private int lookNumber;
    private String lookTypeName;
    private String nameList;
    private long startTime;

    public AIWeChatGrowthLocalityEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public AIWeChatGrowthLocalityEntity(String p2, int p3, long p4, long p6, String p8, String p9, String p10, String p11, int p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "cusWxLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "lookTypeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "nameList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "friendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "friendMsg");
        this.id = p2;
        this.lookNumber = p3;
        this.startTime = p4;
        this.endTime = p6;
        this.cusWxLabel = p8;
        this.lookTypeName = p9;
        this.nameList = p10;
        this.friendName = p11;
        this.friendNumber = p12;
        this.friendMsg = p13;
        return;
    }

    public synthetic AIWeChatGrowthLocalityEntity(String p14, int p15, long p16, long p18, String p20, String p21, String p22, String p23, int p24, String p25, int p26, kotlin.jvm.internal.DefaultConstructorMarker p27)
    {
        if ((p26 & 1) != 0) {
            p14 = "";
        }
        int v1_2;
        int v3 = 0;
        if ((p26 & 2) == 0) {
            v1_2 = p15;
        } else {
            v1_2 = 0;
        }
        long v7;
        long v5 = 0;
        if ((p26 & 4) == 0) {
            v7 = p16;
        } else {
            v7 = 0;
        }
        if ((p26 & 8) == 0) {
            v5 = p18;
        }
        String v4_3;
        if ((p26 & 16) == 0) {
            v4_3 = p20;
        } else {
            v4_3 = "";
        }
        String v9_1;
        if ((p26 & 32) == 0) {
            v9_1 = p21;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p26 & 64) == 0) {
            v10_1 = p22;
        } else {
            v10_1 = "";
        }
        String v11_1;
        if ((p26 & 128) == 0) {
            v11_1 = p23;
        } else {
            v11_1 = "";
        }
        if ((p26 & 256) == 0) {
            v3 = p24;
        }
        String v26_1;
        if ((p26 & 512) == 0) {
            v26_1 = p25;
        } else {
            v26_1 = "";
        }
        this(p14, v1_2, v7, v5, v4_3, v9_1, v10_1, v11_1, v3, v26_1);
        return;
    }

    public static synthetic com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity copy$default(com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity p0, String p1, int p2, long p3, long p5, String p7, String p8, String p9, String p10, int p11, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.lookNumber;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.startTime;
        }
        if ((p13 & 8) != 0) {
            p5 = p0.endTime;
        }
        if ((p13 & 16) != 0) {
            p7 = p0.cusWxLabel;
        }
        if ((p13 & 32) != 0) {
            p8 = p0.lookTypeName;
        }
        if ((p13 & 64) != 0) {
            p9 = p0.nameList;
        }
        if ((p13 & 128) != 0) {
            p10 = p0.friendName;
        }
        if ((p13 & 256) != 0) {
            p11 = p0.friendNumber;
        }
        if ((p13 & 512) != 0) {
            p12 = p0.friendMsg;
        }
        return p0.copy(p1, p2, p3, p5, p7, p8, p9, p10, p11, p12);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.friendMsg;
    }

    public final int component2()
    {
        return this.lookNumber;
    }

    public final long component3()
    {
        return this.startTime;
    }

    public final long component4()
    {
        return this.endTime;
    }

    public final String component5()
    {
        return this.cusWxLabel;
    }

    public final String component6()
    {
        return this.lookTypeName;
    }

    public final String component7()
    {
        return this.nameList;
    }

    public final String component8()
    {
        return this.friendName;
    }

    public final int component9()
    {
        return this.friendNumber;
    }

    public final com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity copy(String p15, int p16, long p17, long p19, String p21, String p22, String p23, String p24, int p25, String p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "cusWxLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "lookTypeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "nameList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "friendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "friendMsg");
        return new com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity(p15, p16, p17, p19, p21, p22, p23, p24, p25, p26);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) p8).id)) {
                    if (this.lookNumber == ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) p8).lookNumber) {
                        if (this.startTime == ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) p8).startTime) {
                            if (this.endTime == ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) p8).endTime) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cusWxLabel, ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) p8).cusWxLabel)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.lookTypeName, ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) p8).lookTypeName)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nameList, ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) p8).nameList)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendName, ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) p8).friendName)) {
                                                if (this.friendNumber == ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) p8).friendNumber) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendMsg, ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) p8).friendMsg)) {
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
            return 1;
        }
    }

    public final String getCusWxLabel()
    {
        return this.cusWxLabel;
    }

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final String getFriendMsg()
    {
        return this.friendMsg;
    }

    public final String getFriendName()
    {
        return this.friendName;
    }

    public final int getFriendNumber()
    {
        return this.friendNumber;
    }

    public final String getId()
    {
        return this.id;
    }

    public final int getLookNumber()
    {
        return this.lookNumber;
    }

    public final String getLookTypeName()
    {
        return this.lookTypeName;
    }

    public final String getNameList()
    {
        return this.nameList;
    }

    public final long getStartTime()
    {
        return this.startTime;
    }

    public int hashCode()
    {
        return ((((((((((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.lookNumber)) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + this.cusWxLabel.hashCode()) * 31) + this.lookTypeName.hashCode()) * 31) + this.nameList.hashCode()) * 31) + this.friendName.hashCode()) * 31) + Integer.hashCode(this.friendNumber)) * 31) + this.friendMsg.hashCode());
    }

    public final void setCusWxLabel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.cusWxLabel = p2;
        return;
    }

    public final void setEndTime(long p1)
    {
        this.endTime = p1;
        return;
    }

    public final void setFriendMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendMsg = p2;
        return;
    }

    public final void setFriendName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendName = p2;
        return;
    }

    public final void setFriendNumber(int p1)
    {
        this.friendNumber = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setLookNumber(int p1)
    {
        this.lookNumber = p1;
        return;
    }

    public final void setLookTypeName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.lookTypeName = p2;
        return;
    }

    public final void setNameList(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.nameList = p2;
        return;
    }

    public final void setStartTime(long p1)
    {
        this.startTime = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AIWeChatGrowthLocalityEntity(id=");
        v0_1.append(this.id);
        v0_1.append(", lookNumber=");
        v0_1.append(this.lookNumber);
        v0_1.append(", startTime=");
        v0_1.append(this.startTime);
        v0_1.append(", endTime=");
        v0_1.append(this.endTime);
        v0_1.append(", cusWxLabel=");
        v0_1.append(this.cusWxLabel);
        v0_1.append(", lookTypeName=");
        v0_1.append(this.lookTypeName);
        v0_1.append(", nameList=");
        v0_1.append(this.nameList);
        v0_1.append(", friendName=");
        v0_1.append(this.friendName);
        v0_1.append(", friendNumber=");
        v0_1.append(this.friendNumber);
        v0_1.append(", friendMsg=");
        v0_1.append(this.friendMsg);
        v0_1.append(41);
        return v0_1.toString();
    }
}
