package com.yunke.rpa.model;
public final class TaskReportRequest {
    private final String accountEachFollowCount;
    private final String accountFansCount;
    private final String accountFollowCount;
    private final String accountLikeCount;
    private final String accountNumber;
    private final String accountProfile;
    private final String id;
    private final String nickname;
    private final String statData;
    private final String statUrl;
    private final String streamerName;

    public TaskReportRequest(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        this.id = p2;
        this.statUrl = p3;
        this.statData = p4;
        this.nickname = p5;
        this.streamerName = p6;
        this.accountNumber = p7;
        this.accountProfile = p8;
        this.accountLikeCount = p9;
        this.accountEachFollowCount = p10;
        this.accountFansCount = p11;
        this.accountFollowCount = p12;
        return;
    }

    public synthetic TaskReportRequest(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 2) != 0) {
            p3 = 0;
        }
        if ((p13 & 4) != 0) {
            p4 = 0;
        }
        if ((p13 & 8) != 0) {
            p5 = 0;
        }
        if ((p13 & 16) != 0) {
            p6 = 0;
        }
        if ((p13 & 32) != 0) {
            p7 = 0;
        }
        if ((p13 & 64) != 0) {
            p8 = 0;
        }
        if ((p13 & 128) != 0) {
            p9 = 0;
        }
        if ((p13 & 256) != 0) {
            p10 = 0;
        }
        if ((p13 & 512) != 0) {
            p11 = 0;
        }
        if ((p13 & 1024) != 0) {
            p12 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.rpa.model.TaskReportRequest copy$default(com.yunke.rpa.model.TaskReportRequest p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.statUrl;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.statData;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.nickname;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.streamerName;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.accountNumber;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.accountProfile;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.accountLikeCount;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.accountEachFollowCount;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.accountFansCount;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.accountFollowCount;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.accountFansCount;
    }

    public final String component11()
    {
        return this.accountFollowCount;
    }

    public final String component2()
    {
        return this.statUrl;
    }

    public final String component3()
    {
        return this.statData;
    }

    public final String component4()
    {
        return this.nickname;
    }

    public final String component5()
    {
        return this.streamerName;
    }

    public final String component6()
    {
        return this.accountNumber;
    }

    public final String component7()
    {
        return this.accountProfile;
    }

    public final String component8()
    {
        return this.accountLikeCount;
    }

    public final String component9()
    {
        return this.accountEachFollowCount;
    }

    public final com.yunke.rpa.model.TaskReportRequest copy(String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "id");
        return new com.yunke.rpa.model.TaskReportRequest(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22, p23);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.TaskReportRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.rpa.model.TaskReportRequest) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.statUrl, ((com.yunke.rpa.model.TaskReportRequest) p5).statUrl)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.statData, ((com.yunke.rpa.model.TaskReportRequest) p5).statData)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.rpa.model.TaskReportRequest) p5).nickname)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.streamerName, ((com.yunke.rpa.model.TaskReportRequest) p5).streamerName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.accountNumber, ((com.yunke.rpa.model.TaskReportRequest) p5).accountNumber)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.accountProfile, ((com.yunke.rpa.model.TaskReportRequest) p5).accountProfile)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.accountLikeCount, ((com.yunke.rpa.model.TaskReportRequest) p5).accountLikeCount)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.accountEachFollowCount, ((com.yunke.rpa.model.TaskReportRequest) p5).accountEachFollowCount)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.accountFansCount, ((com.yunke.rpa.model.TaskReportRequest) p5).accountFansCount)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.accountFollowCount, ((com.yunke.rpa.model.TaskReportRequest) p5).accountFollowCount)) {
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
            return 1;
        }
    }

    public final String getAccountEachFollowCount()
    {
        return this.accountEachFollowCount;
    }

    public final String getAccountFansCount()
    {
        return this.accountFansCount;
    }

    public final String getAccountFollowCount()
    {
        return this.accountFollowCount;
    }

    public final String getAccountLikeCount()
    {
        return this.accountLikeCount;
    }

    public final String getAccountNumber()
    {
        return this.accountNumber;
    }

    public final String getAccountProfile()
    {
        return this.accountProfile;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getNickname()
    {
        return this.nickname;
    }

    public final String getStatData()
    {
        return this.statData;
    }

    public final String getStatUrl()
    {
        return this.statUrl;
    }

    public final String getStreamerName()
    {
        return this.streamerName;
    }

    public int hashCode()
    {
        int v1_17;
        int v0_8 = (this.id.hashCode() * 31);
        int v1_8 = this.statUrl;
        int v2 = 0;
        if (v1_8 != 0) {
            v1_17 = v1_8.hashCode();
        } else {
            v1_17 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_8 + v1_17) * 31);
        int v1_0 = this.statData;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        int v1_2 = this.nickname;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_5;
        int v0_7 = ((v0_4 + v1_3) * 31);
        int v1_4 = this.streamerName;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v1_7;
        int v0_10 = ((v0_7 + v1_5) * 31);
        int v1_6 = this.accountNumber;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        int v1_10;
        int v0_12 = ((v0_10 + v1_7) * 31);
        int v1_9 = this.accountProfile;
        if (v1_9 != 0) {
            v1_10 = v1_9.hashCode();
        } else {
            v1_10 = 0;
        }
        int v1_12;
        int v0_14 = ((v0_12 + v1_10) * 31);
        int v1_11 = this.accountLikeCount;
        if (v1_11 != 0) {
            v1_12 = v1_11.hashCode();
        } else {
            v1_12 = 0;
        }
        int v1_14;
        int v0_16 = ((v0_14 + v1_12) * 31);
        int v1_13 = this.accountEachFollowCount;
        if (v1_13 != 0) {
            v1_14 = v1_13.hashCode();
        } else {
            v1_14 = 0;
        }
        int v1_16;
        int v0_18 = ((v0_16 + v1_14) * 31);
        int v1_15 = this.accountFansCount;
        if (v1_15 != 0) {
            v1_16 = v1_15.hashCode();
        } else {
            v1_16 = 0;
        }
        int v0_20 = ((v0_18 + v1_16) * 31);
        String v3_1 = this.accountFollowCount;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_20 + v2);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.statUrl;
        String v2 = this.statData;
        String v3 = this.nickname;
        String v4 = this.streamerName;
        String v5 = this.accountNumber;
        String v6 = this.accountProfile;
        String v7 = this.accountLikeCount;
        String v8 = this.accountEachFollowCount;
        String v9 = this.accountFansCount;
        String v12_1 = this.accountFollowCount;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("TaskReportRequest(id=");
        v10_1.append(v0_0);
        v10_1.append(", statUrl=");
        v10_1.append(v1);
        v10_1.append(", statData=");
        v10_1.append(v2);
        v10_1.append(", nickname=");
        v10_1.append(v3);
        v10_1.append(", streamerName=");
        v10_1.append(v4);
        v10_1.append(", accountNumber=");
        v10_1.append(v5);
        v10_1.append(", accountProfile=");
        v10_1.append(v6);
        v10_1.append(", accountLikeCount=");
        v10_1.append(v7);
        v10_1.append(", accountEachFollowCount=");
        v10_1.append(v8);
        v10_1.append(", accountFansCount=");
        v10_1.append(v9);
        v10_1.append(", accountFollowCount=");
        v10_1.append(v12_1);
        v10_1.append(")");
        return v10_1.toString();
    }
}
