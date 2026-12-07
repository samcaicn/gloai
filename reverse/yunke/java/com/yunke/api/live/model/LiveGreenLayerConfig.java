package com.yunke.api.live.model;
public final class LiveGreenLayerConfig implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String backgroundImg;
    private com.yunke.api.live.model.LayerItemInfo backgroundLayerItemInfo;
    private com.yunke.api.live.model.LayerItemInfo frontVideoLayerItemInfo;
    private final com.yunke.api.live.model.LayerItemInfo pasterLayerItemInfo;

    static LiveGreenLayerConfig()
    {
        com.yunke.api.live.model.LiveGreenLayerConfig.CREATOR = new com.yunke.api.live.model.LiveGreenLayerConfig$Creator();
        return;
    }

    public LiveGreenLayerConfig(com.yunke.api.live.model.LayerItemInfo p2, com.yunke.api.live.model.LayerItemInfo p3, com.yunke.api.live.model.LayerItemInfo p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "frontVideoLayerItemInfo");
        this.backgroundLayerItemInfo = p2;
        this.frontVideoLayerItemInfo = p3;
        this.pasterLayerItemInfo = p4;
        this.backgroundImg = p5;
        return;
    }

    public synthetic LiveGreenLayerConfig(com.yunke.api.live.model.LayerItemInfo p2, com.yunke.api.live.model.LayerItemInfo p3, com.yunke.api.live.model.LayerItemInfo p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.api.live.model.LiveGreenLayerConfig copy$default(com.yunke.api.live.model.LiveGreenLayerConfig p0, com.yunke.api.live.model.LayerItemInfo p1, com.yunke.api.live.model.LayerItemInfo p2, com.yunke.api.live.model.LayerItemInfo p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.backgroundLayerItemInfo;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.frontVideoLayerItemInfo;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.pasterLayerItemInfo;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.backgroundImg;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final com.yunke.api.live.model.LayerItemInfo component1()
    {
        return this.backgroundLayerItemInfo;
    }

    public final com.yunke.api.live.model.LayerItemInfo component2()
    {
        return this.frontVideoLayerItemInfo;
    }

    public final com.yunke.api.live.model.LayerItemInfo component3()
    {
        return this.pasterLayerItemInfo;
    }

    public final String component4()
    {
        return this.backgroundImg;
    }

    public final com.yunke.api.live.model.LiveGreenLayerConfig copy(com.yunke.api.live.model.LayerItemInfo p1, com.yunke.api.live.model.LayerItemInfo p2, com.yunke.api.live.model.LayerItemInfo p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "frontVideoLayerItemInfo");
        com.yunke.api.live.model.LiveGreenLayerConfig v0_1 = new com.yunke.api.live.model.LiveGreenLayerConfig;
        v0_1(p1, p2, p3, p4);
        return v0_1;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.LiveGreenLayerConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.backgroundLayerItemInfo, ((com.yunke.api.live.model.LiveGreenLayerConfig) p5).backgroundLayerItemInfo)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.frontVideoLayerItemInfo, ((com.yunke.api.live.model.LiveGreenLayerConfig) p5).frontVideoLayerItemInfo)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterLayerItemInfo, ((com.yunke.api.live.model.LiveGreenLayerConfig) p5).pasterLayerItemInfo)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.backgroundImg, ((com.yunke.api.live.model.LiveGreenLayerConfig) p5).backgroundImg)) {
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

    public final String getBackgroundImg()
    {
        return this.backgroundImg;
    }

    public final com.yunke.api.live.model.LayerItemInfo getBackgroundLayerItemInfo()
    {
        return this.backgroundLayerItemInfo;
    }

    public final com.yunke.api.live.model.LayerItemInfo getFrontVideoLayerItemInfo()
    {
        return this.frontVideoLayerItemInfo;
    }

    public final com.yunke.api.live.model.LayerItemInfo getPasterLayerItemInfo()
    {
        return this.pasterLayerItemInfo;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.backgroundLayerItemInfo;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_1;
        int v0_2 = (((v0_6 * 31) + this.frontVideoLayerItemInfo.hashCode()) * 31);
        int v2_0 = this.pasterLayerItemInfo;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v0_4 = ((v0_2 + v2_1) * 31);
        String v3_1 = this.backgroundImg;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public final void setBackgroundImg(String p1)
    {
        this.backgroundImg = p1;
        return;
    }

    public final void setBackgroundLayerItemInfo(com.yunke.api.live.model.LayerItemInfo p1)
    {
        this.backgroundLayerItemInfo = p1;
        return;
    }

    public final void setFrontVideoLayerItemInfo(com.yunke.api.live.model.LayerItemInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.frontVideoLayerItemInfo = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.backgroundLayerItemInfo;
        com.yunke.api.live.model.LayerItemInfo v1 = this.frontVideoLayerItemInfo;
        com.yunke.api.live.model.LayerItemInfo v2 = this.pasterLayerItemInfo;
        String v5_3 = this.backgroundImg;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("LiveGreenLayerConfig(backgroundLayerItemInfo=");
        v3_1.append(v0_0);
        v3_1.append(", frontVideoLayerItemInfo=");
        v3_1.append(v1);
        v3_1.append(", pasterLayerItemInfo=");
        v3_1.append(v2);
        v3_1.append(", backgroundImg=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }

    public void writeToParcel(android.os.Parcel p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "out");
        com.yunke.api.live.model.LayerItemInfo v0_2 = this.backgroundLayerItemInfo;
        if (v0_2 != null) {
            p4.writeInt(1);
            v0_2.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        this.frontVideoLayerItemInfo.writeToParcel(p4, p5);
        com.yunke.api.live.model.LayerItemInfo v0_1 = this.pasterLayerItemInfo;
        if (v0_1 != null) {
            p4.writeInt(1);
            v0_1.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        p4.writeString(this.backgroundImg);
        return;
    }
}
