package com.yunke.common.net.entity;
public final class TodayAccountEntity implements x2.b {
    private long communicateCount;
    private String headUrl;
    private long newFriendCount;
    private long pendingReachCount;
    private String phone;
    private int totalFriends;
    private String wxAlias;
    private String wxId;
    private String wxNickname;

    public TodayAccountEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public TodayAccountEntity(String p1, String p2, String p3, String p4, String p5, int p6, long p7, long p9, long p11)
    {
        this.wxId = p1;
        this.wxAlias = p2;
        this.wxNickname = p3;
        this.headUrl = p4;
        this.phone = p5;
        this.totalFriends = p6;
        this.newFriendCount = p7;
        this.pendingReachCount = p9;
        this.communicateCount = p11;
        return;
    }

    public synthetic TodayAccountEntity(String p14, String p15, String p16, String p17, String p18, int p19, long p20, long p22, long p24, int p26, kotlin.jvm.internal.DefaultConstructorMarker p27)
    {
        String v2 = 0;
        if ((p26 & 1) != 0) {
            p14 = 0;
        }
        String v1_2;
        if ((p26 & 2) == 0) {
            v1_2 = p15;
        } else {
            v1_2 = 0;
        }
        String v3_0;
        if ((p26 & 4) == 0) {
            v3_0 = p16;
        } else {
            v3_0 = 0;
        }
        String v4_1;
        if ((p26 & 8) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = 0;
        }
        if ((p26 & 16) == 0) {
            v2 = p18;
        }
        int v5_2;
        if ((p26 & 32) == 0) {
            v5_2 = p19;
        } else {
            v5_2 = 0;
        }
        long v9;
        if ((p26 & 64) == 0) {
            v9 = p20;
        } else {
            v9 = 0;
        }
        long v11;
        if ((p26 & 128) == 0) {
            v11 = p22;
        } else {
            v11 = 0;
        }
        long v25;
        if ((p26 & 256) == 0) {
            v25 = p24;
        } else {
            v25 = 0;
        }
        this(p14, v1_2, v3_0, v4_1, v2, v5_2, v9, v11, v25);
        return;
    }

    public static synthetic com.yunke.common.net.entity.TodayAccountEntity copy$default(com.yunke.common.net.entity.TodayAccountEntity p0, String p1, String p2, String p3, String p4, String p5, int p6, long p7, long p9, long p11, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.wxId;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.wxAlias;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.wxNickname;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.headUrl;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.phone;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.totalFriends;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.newFriendCount;
        }
        if ((p13 & 128) != 0) {
            p9 = p0.pendingReachCount;
        }
        if ((p13 & 256) != 0) {
            p11 = p0.communicateCount;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p9, p11);
    }

    public final String component1()
    {
        return this.wxId;
    }

    public final String component2()
    {
        return this.wxAlias;
    }

    public final String component3()
    {
        return this.wxNickname;
    }

    public final String component4()
    {
        return this.headUrl;
    }

    public final String component5()
    {
        return this.phone;
    }

    public final int component6()
    {
        return this.totalFriends;
    }

    public final long component7()
    {
        return this.newFriendCount;
    }

    public final long component8()
    {
        return this.pendingReachCount;
    }

    public final long component9()
    {
        return this.communicateCount;
    }

    public final com.yunke.common.net.entity.TodayAccountEntity copy(String p14, String p15, String p16, String p17, String p18, int p19, long p20, long p22, long p24)
    {
        return new com.yunke.common.net.entity.TodayAccountEntity(p14, p15, p16, p17, p18, p19, p20, p22, p24);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.common.net.entity.TodayAccountEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxId, ((com.yunke.common.net.entity.TodayAccountEntity) p8).wxId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxAlias, ((com.yunke.common.net.entity.TodayAccountEntity) p8).wxAlias)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxNickname, ((com.yunke.common.net.entity.TodayAccountEntity) p8).wxNickname)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.headUrl, ((com.yunke.common.net.entity.TodayAccountEntity) p8).headUrl)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.common.net.entity.TodayAccountEntity) p8).phone)) {
                                    if (this.totalFriends == ((com.yunke.common.net.entity.TodayAccountEntity) p8).totalFriends) {
                                        if (this.newFriendCount == ((com.yunke.common.net.entity.TodayAccountEntity) p8).newFriendCount) {
                                            if (this.pendingReachCount == ((com.yunke.common.net.entity.TodayAccountEntity) p8).pendingReachCount) {
                                                if (this.communicateCount == ((com.yunke.common.net.entity.TodayAccountEntity) p8).communicateCount) {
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
            return 1;
        }
    }

    public final long getCommunicateCount()
    {
        return this.communicateCount;
    }

    public final String getHeadUrl()
    {
        return this.headUrl;
    }

    public final long getNewFriendCount()
    {
        return this.newFriendCount;
    }

    public final long getPendingReachCount()
    {
        return this.pendingReachCount;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final int getTotalFriends()
    {
        return this.totalFriends;
    }

    public final String getWxAlias()
    {
        return this.wxAlias;
    }

    public final String getWxId()
    {
        return this.wxId;
    }

    public final String getWxNickname()
    {
        return this.wxNickname;
    }

    public int hashCode()
    {
        int v0_11;
        int v0_0 = this.wxId;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_11 = v0_0.hashCode();
        } else {
            v0_11 = 0;
        }
        String v2_0;
        int v0_17 = (v0_11 * 31);
        String v2_6 = this.wxAlias;
        if (v2_6 != null) {
            v2_0 = v2_6.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_2;
        int v0_2 = ((v0_17 + v2_0) * 31);
        String v2_1 = this.wxNickname;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        String v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v2_3 = this.headUrl;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v2_5 = this.phone;
        if (v2_5 != null) {
            v1_0 = v2_5.hashCode();
        }
        return (((((((((v0_6 + v1_0) * 31) + Integer.hashCode(this.totalFriends)) * 31) + Long.hashCode(this.newFriendCount)) * 31) + Long.hashCode(this.pendingReachCount)) * 31) + Long.hashCode(this.communicateCount));
    }

    public final void setCommunicateCount(long p1)
    {
        this.communicateCount = p1;
        return;
    }

    public final void setHeadUrl(String p1)
    {
        this.headUrl = p1;
        return;
    }

    public final void setNewFriendCount(long p1)
    {
        this.newFriendCount = p1;
        return;
    }

    public final void setPendingReachCount(long p1)
    {
        this.pendingReachCount = p1;
        return;
    }

    public final void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }

    public final void setTotalFriends(int p1)
    {
        this.totalFriends = p1;
        return;
    }

    public final void setWxAlias(String p1)
    {
        this.wxAlias = p1;
        return;
    }

    public final void setWxId(String p1)
    {
        this.wxId = p1;
        return;
    }

    public final void setWxNickname(String p1)
    {
        this.wxNickname = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TodayAccountEntity(wxId=");
        v0_1.append(this.wxId);
        v0_1.append(", wxAlias=");
        v0_1.append(this.wxAlias);
        v0_1.append(", wxNickname=");
        v0_1.append(this.wxNickname);
        v0_1.append(", headUrl=");
        v0_1.append(this.headUrl);
        v0_1.append(", phone=");
        v0_1.append(this.phone);
        v0_1.append(", totalFriends=");
        v0_1.append(this.totalFriends);
        v0_1.append(", newFriendCount=");
        v0_1.append(this.newFriendCount);
        v0_1.append(", pendingReachCount=");
        v0_1.append(this.pendingReachCount);
        v0_1.append(", communicateCount=");
        v0_1.append(this.communicateCount);
        v0_1.append(41);
        return v0_1.toString();
    }
}
