package com.yunke.api.live.model;
public final class LiveLoginInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String beFollowCount;
    private String beLikeCount;
    private String followEachCount;
    private String followOtherCount;
    private String headUrl;
    private String id;
    private String liveId;
    private String name;

    static LiveLoginInfo()
    {
        com.yunke.api.live.model.LiveLoginInfo.CREATOR = new com.yunke.api.live.model.LiveLoginInfo$Creator();
        return;
    }

    public LiveLoginInfo()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public LiveLoginInfo(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        this.name = p1;
        this.id = p2;
        this.headUrl = p3;
        this.liveId = p4;
        this.beLikeCount = p5;
        this.followEachCount = p6;
        this.followOtherCount = p7;
        this.beFollowCount = p8;
        return;
    }

    public synthetic LiveLoginInfo(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = "";
        }
        if ((p10 & 2) != 0) {
            p3 = "";
        }
        if ((p10 & 4) != 0) {
            p4 = "";
        }
        if ((p10 & 8) != 0) {
            p5 = "";
        }
        if ((p10 & 16) != 0) {
            p6 = "";
        }
        if ((p10 & 32) != 0) {
            p7 = "";
        }
        if ((p10 & 64) != 0) {
            p8 = "";
        }
        if ((p10 & 128) != 0) {
            p9 = "";
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.api.live.model.LiveLoginInfo copy$default(com.yunke.api.live.model.LiveLoginInfo p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.id;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.headUrl;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.liveId;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.beLikeCount;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.followEachCount;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.followOtherCount;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.beFollowCount;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.id;
    }

    public final String component3()
    {
        return this.headUrl;
    }

    public final String component4()
    {
        return this.liveId;
    }

    public final String component5()
    {
        return this.beLikeCount;
    }

    public final String component6()
    {
        return this.followEachCount;
    }

    public final String component7()
    {
        return this.followOtherCount;
    }

    public final String component8()
    {
        return this.beFollowCount;
    }

    public final com.yunke.api.live.model.LiveLoginInfo copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        return new com.yunke.api.live.model.LiveLoginInfo(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.LiveLoginInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.live.model.LiveLoginInfo) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.api.live.model.LiveLoginInfo) p5).id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.headUrl, ((com.yunke.api.live.model.LiveLoginInfo) p5).headUrl)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveId, ((com.yunke.api.live.model.LiveLoginInfo) p5).liveId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.beLikeCount, ((com.yunke.api.live.model.LiveLoginInfo) p5).beLikeCount)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.followEachCount, ((com.yunke.api.live.model.LiveLoginInfo) p5).followEachCount)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.followOtherCount, ((com.yunke.api.live.model.LiveLoginInfo) p5).followOtherCount)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.beFollowCount, ((com.yunke.api.live.model.LiveLoginInfo) p5).beFollowCount)) {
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
            return 1;
        }
    }

    public final String getBeFollowCount()
    {
        return this.beFollowCount;
    }

    public final String getBeLikeCount()
    {
        return this.beLikeCount;
    }

    public final String getFollowEachCount()
    {
        return this.followEachCount;
    }

    public final String getFollowOtherCount()
    {
        return this.followOtherCount;
    }

    public final String getHeadUrl()
    {
        return this.headUrl;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getLiveId()
    {
        return this.liveId;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.name;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_15 = (v0_9 * 31);
        int v2_11 = this.id;
        if (v2_11 != 0) {
            v2_0 = v2_11.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_15 + v2_0) * 31);
        int v2_1 = this.headUrl;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.liveId;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.beLikeCount;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.followEachCount;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.followOtherCount;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v0_13 = ((v0_11 + v2_10) * 31);
        String v3_1 = this.beFollowCount;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_13 + v1);
    }

    public final void setBeFollowCount(String p1)
    {
        this.beFollowCount = p1;
        return;
    }

    public final void setBeLikeCount(String p1)
    {
        this.beLikeCount = p1;
        return;
    }

    public final void setFollowEachCount(String p1)
    {
        this.followEachCount = p1;
        return;
    }

    public final void setFollowOtherCount(String p1)
    {
        this.followOtherCount = p1;
        return;
    }

    public final void setHeadUrl(String p1)
    {
        this.headUrl = p1;
        return;
    }

    public final void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public final void setLiveId(String p1)
    {
        this.liveId = p1;
        return;
    }

    public final void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v1 = this.id;
        String v2 = this.headUrl;
        String v3 = this.liveId;
        String v4 = this.beLikeCount;
        String v5 = this.followEachCount;
        String v6 = this.followOtherCount;
        String v9_3 = this.beFollowCount;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("LiveLoginInfo(name=");
        v7_1.append(v0_0);
        v7_1.append(", id=");
        v7_1.append(v1);
        v7_1.append(", headUrl=");
        v7_1.append(v2);
        v7_1.append(", liveId=");
        v7_1.append(v3);
        v7_1.append(", beLikeCount=");
        v7_1.append(v4);
        v7_1.append(", followEachCount=");
        v7_1.append(v5);
        v7_1.append(", followOtherCount=");
        v7_1.append(v6);
        v7_1.append(", beFollowCount=");
        v7_1.append(v9_3);
        v7_1.append(")");
        return v7_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.name);
        p1.writeString(this.id);
        p1.writeString(this.headUrl);
        p1.writeString(this.liveId);
        p1.writeString(this.beLikeCount);
        p1.writeString(this.followEachCount);
        p1.writeString(this.followOtherCount);
        p1.writeString(this.beFollowCount);
        return;
    }
}
