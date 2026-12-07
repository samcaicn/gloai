package com.yunke.common.net.entity;
public final class PostAutoTaskLogModel {
    private String assId;
    private String content;
    private java.util.List customers;
    private long duration;
    private String endTime;
    private String id;
    private String startTime;
    private String target;
    private String thirdUserId;
    private String thirdUserName;
    private String type;

    public PostAutoTaskLogModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        return;
    }

    public PostAutoTaskLogModel(String p2, long p3, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, java.util.List p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "target");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "assId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "endTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "thirdUserName");
        this.type = p2;
        this.duration = p3;
        this.target = p5;
        this.content = p6;
        this.assId = p7;
        this.id = p8;
        this.startTime = p9;
        this.endTime = p10;
        this.thirdUserId = p11;
        this.thirdUserName = p12;
        this.customers = p13;
        return;
    }

    public synthetic PostAutoTaskLogModel(String p2, long p3, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, java.util.List p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p2 = "";
        }
        if ((p14 & 2) != 0) {
            p3 = 0;
        }
        if ((p14 & 4) != 0) {
            p5 = "";
        }
        if ((p14 & 8) != 0) {
            p6 = "";
        }
        if ((p14 & 16) != 0) {
            p7 = "";
        }
        if ((p14 & 32) != 0) {
            p8 = "";
        }
        if ((p14 & 64) != 0) {
            p9 = "";
        }
        if ((p14 & 128) != 0) {
            p10 = "";
        }
        if ((p14 & 256) != 0) {
            p11 = "";
        }
        if ((p14 & 512) != 0) {
            p12 = "";
        }
        if ((p14 & 1024) != 0) {
            p13 = 0;
        }
        this(p2, p3, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.common.net.entity.PostAutoTaskLogModel copy$default(com.yunke.common.net.entity.PostAutoTaskLogModel p0, String p1, long p2, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, java.util.List p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.duration;
        }
        if ((p13 & 4) != 0) {
            p4 = p0.target;
        }
        if ((p13 & 8) != 0) {
            p5 = p0.content;
        }
        if ((p13 & 16) != 0) {
            p6 = p0.assId;
        }
        if ((p13 & 32) != 0) {
            p7 = p0.id;
        }
        if ((p13 & 64) != 0) {
            p8 = p0.startTime;
        }
        if ((p13 & 128) != 0) {
            p9 = p0.endTime;
        }
        if ((p13 & 256) != 0) {
            p10 = p0.thirdUserId;
        }
        if ((p13 & 512) != 0) {
            p11 = p0.thirdUserName;
        }
        if ((p13 & 1024) != 0) {
            p12 = p0.customers;
        }
        return p0.copy(p1, p2, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final String component1()
    {
        return this.type;
    }

    public final String component10()
    {
        return this.thirdUserName;
    }

    public final java.util.List component11()
    {
        return this.customers;
    }

    public final long component2()
    {
        return this.duration;
    }

    public final String component3()
    {
        return this.target;
    }

    public final String component4()
    {
        return this.content;
    }

    public final String component5()
    {
        return this.assId;
    }

    public final String component6()
    {
        return this.id;
    }

    public final String component7()
    {
        return this.startTime;
    }

    public final String component8()
    {
        return this.endTime;
    }

    public final String component9()
    {
        return this.thirdUserId;
    }

    public final com.yunke.common.net.entity.PostAutoTaskLogModel copy(String p15, long p16, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, java.util.List p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "target");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "assId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "endTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "thirdUserName");
        return new com.yunke.common.net.entity.PostAutoTaskLogModel(p15, p16, p18, p19, p20, p21, p22, p23, p24, p25, p26);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.common.net.entity.PostAutoTaskLogModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.common.net.entity.PostAutoTaskLogModel) p8).type)) {
                    if (this.duration == ((com.yunke.common.net.entity.PostAutoTaskLogModel) p8).duration) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.target, ((com.yunke.common.net.entity.PostAutoTaskLogModel) p8).target)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.common.net.entity.PostAutoTaskLogModel) p8).content)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.assId, ((com.yunke.common.net.entity.PostAutoTaskLogModel) p8).assId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.entity.PostAutoTaskLogModel) p8).id)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.startTime, ((com.yunke.common.net.entity.PostAutoTaskLogModel) p8).startTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.endTime, ((com.yunke.common.net.entity.PostAutoTaskLogModel) p8).endTime)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.common.net.entity.PostAutoTaskLogModel) p8).thirdUserId)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserName, ((com.yunke.common.net.entity.PostAutoTaskLogModel) p8).thirdUserName)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customers, ((com.yunke.common.net.entity.PostAutoTaskLogModel) p8).customers)) {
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

    public final String getAssId()
    {
        return this.assId;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final java.util.List getCustomers()
    {
        return this.customers;
    }

    public final long getDuration()
    {
        return this.duration;
    }

    public final String getEndTime()
    {
        return this.endTime;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getStartTime()
    {
        return this.startTime;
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
        int v1_17;
        int v0_18 = (((((((((((((((((((this.type.hashCode() * 31) + Long.hashCode(this.duration)) * 31) + this.target.hashCode()) * 31) + this.content.hashCode()) * 31) + this.assId.hashCode()) * 31) + this.id.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserName.hashCode()) * 31);
        int v1_16 = this.customers;
        if (v1_16 != 0) {
            v1_17 = v1_16.hashCode();
        } else {
            v1_17 = 0;
        }
        return (v0_18 + v1_17);
    }

    public final void setAssId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.assId = p2;
        return;
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setCustomers(java.util.List p1)
    {
        this.customers = p1;
        return;
    }

    public final void setDuration(long p1)
    {
        this.duration = p1;
        return;
    }

    public final void setEndTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.endTime = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setStartTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.startTime = p2;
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
        v0_1.append("PostAutoTaskLogModel(type=");
        v0_1.append(this.type);
        v0_1.append(", duration=");
        v0_1.append(this.duration);
        v0_1.append(", target=");
        v0_1.append(this.target);
        v0_1.append(", content=");
        v0_1.append(this.content);
        v0_1.append(", assId=");
        v0_1.append(this.assId);
        v0_1.append(", id=");
        v0_1.append(this.id);
        v0_1.append(", startTime=");
        v0_1.append(this.startTime);
        v0_1.append(", endTime=");
        v0_1.append(this.endTime);
        v0_1.append(", thirdUserId=");
        v0_1.append(this.thirdUserId);
        v0_1.append(", thirdUserName=");
        v0_1.append(this.thirdUserName);
        v0_1.append(", customers=");
        v0_1.append(this.customers);
        v0_1.append(41);
        return v0_1.toString();
    }
}
