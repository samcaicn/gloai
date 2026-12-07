package com.yunke.api.live.model;
public final class LiveVideoLayerConfig implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final com.yunke.api.live.model.LayerItemInfo pasterLayerItemInfo;
    private com.yunke.api.live.model.LayerItemInfo videoLayerItemInfo;

    static LiveVideoLayerConfig()
    {
        com.yunke.api.live.model.LiveVideoLayerConfig.CREATOR = new com.yunke.api.live.model.LiveVideoLayerConfig$Creator();
        return;
    }

    public LiveVideoLayerConfig(com.yunke.api.live.model.LayerItemInfo p2, com.yunke.api.live.model.LayerItemInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "videoLayerItemInfo");
        this.videoLayerItemInfo = p2;
        this.pasterLayerItemInfo = p3;
        return;
    }

    public synthetic LiveVideoLayerConfig(com.yunke.api.live.model.LayerItemInfo p1, com.yunke.api.live.model.LayerItemInfo p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.api.live.model.LiveVideoLayerConfig copy$default(com.yunke.api.live.model.LiveVideoLayerConfig p0, com.yunke.api.live.model.LayerItemInfo p1, com.yunke.api.live.model.LayerItemInfo p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.videoLayerItemInfo;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.pasterLayerItemInfo;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.api.live.model.LayerItemInfo component1()
    {
        return this.videoLayerItemInfo;
    }

    public final com.yunke.api.live.model.LayerItemInfo component2()
    {
        return this.pasterLayerItemInfo;
    }

    public final com.yunke.api.live.model.LiveVideoLayerConfig copy(com.yunke.api.live.model.LayerItemInfo p1, com.yunke.api.live.model.LayerItemInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "videoLayerItemInfo");
        com.yunke.api.live.model.LiveVideoLayerConfig v0_1 = new com.yunke.api.live.model.LiveVideoLayerConfig;
        v0_1(p1, p2);
        return v0_1;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.LiveVideoLayerConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoLayerItemInfo, ((com.yunke.api.live.model.LiveVideoLayerConfig) p5).videoLayerItemInfo)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterLayerItemInfo, ((com.yunke.api.live.model.LiveVideoLayerConfig) p5).pasterLayerItemInfo)) {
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
            return 1;
        }
    }

    public final com.yunke.api.live.model.LayerItemInfo getPasterLayerItemInfo()
    {
        return this.pasterLayerItemInfo;
    }

    public final com.yunke.api.live.model.LayerItemInfo getVideoLayerItemInfo()
    {
        return this.videoLayerItemInfo;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (this.videoLayerItemInfo.hashCode() * 31);
        int v1_1 = this.pasterLayerItemInfo;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public final void setVideoLayerItemInfo(com.yunke.api.live.model.LayerItemInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.videoLayerItemInfo = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.videoLayerItemInfo;
        String v3_1 = this.pasterLayerItemInfo;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("LiveVideoLayerConfig(videoLayerItemInfo=");
        v1_1.append(v0_0);
        v1_1.append(", pasterLayerItemInfo=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "out");
        this.videoLayerItemInfo.writeToParcel(p2, p3);
        int v1_2 = this.pasterLayerItemInfo;
        if (v1_2 != 0) {
            p2.writeInt(1);
            v1_2.writeToParcel(p2, p3);
            return;
        } else {
            p2.writeInt(0);
            return;
        }
    }
}
