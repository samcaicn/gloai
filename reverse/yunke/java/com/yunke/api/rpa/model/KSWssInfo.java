package com.yunke.api.rpa.model;
public final class KSWssInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String liveStreamId;
    private final String pageId;
    private final String token;
    private final String wss;

    static KSWssInfo()
    {
        com.yunke.api.rpa.model.KSWssInfo.CREATOR = new com.yunke.api.rpa.model.KSWssInfo$Creator();
        return;
    }

    public KSWssInfo(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wss");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pageId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "liveStreamId");
        this.wss = p2;
        this.token = p3;
        this.pageId = p4;
        this.liveStreamId = p5;
        return;
    }

    public static synthetic com.yunke.api.rpa.model.KSWssInfo copy$default(com.yunke.api.rpa.model.KSWssInfo p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.wss;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.token;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.pageId;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.liveStreamId;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.wss;
    }

    public final String component2()
    {
        return this.token;
    }

    public final String component3()
    {
        return this.pageId;
    }

    public final String component4()
    {
        return this.liveStreamId;
    }

    public final com.yunke.api.rpa.model.KSWssInfo copy(String p1, String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "wss");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "pageId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveStreamId");
        com.yunke.api.rpa.model.KSWssInfo v0_4 = new com.yunke.api.rpa.model.KSWssInfo;
        v0_4(p1, p2, p3, p4);
        return v0_4;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.rpa.model.KSWssInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wss, ((com.yunke.api.rpa.model.KSWssInfo) p5).wss)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.api.rpa.model.KSWssInfo) p5).token)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.pageId, ((com.yunke.api.rpa.model.KSWssInfo) p5).pageId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveStreamId, ((com.yunke.api.rpa.model.KSWssInfo) p5).liveStreamId)) {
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
            return 1;
        }
    }

    public final String getLiveStreamId()
    {
        return this.liveStreamId;
    }

    public final String getPageId()
    {
        return this.pageId;
    }

    public final String getToken()
    {
        return this.token;
    }

    public final String getWss()
    {
        return this.wss;
    }

    public int hashCode()
    {
        return ((((((this.wss.hashCode() * 31) + this.token.hashCode()) * 31) + this.pageId.hashCode()) * 31) + this.liveStreamId.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.wss;
        String v1 = this.token;
        String v2 = this.pageId;
        String v5_3 = this.liveStreamId;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("KSWssInfo(wss=");
        v3_1.append(v0_0);
        v3_1.append(", token=");
        v3_1.append(v1);
        v3_1.append(", pageId=");
        v3_1.append(v2);
        v3_1.append(", liveStreamId=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.wss);
        p1.writeString(this.token);
        p1.writeString(this.pageId);
        p1.writeString(this.liveStreamId);
        return;
    }
}
