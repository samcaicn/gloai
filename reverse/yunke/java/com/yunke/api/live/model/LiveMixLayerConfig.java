package com.yunke.api.live.model;
public final class LiveMixLayerConfig implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private boolean cameraLayerIsFirstLayer;
    private com.yunke.api.live.model.LayerItemInfo cameraLayerItemInfo;
    private final java.util.Map keywordVideoIdMap;
    private final com.yunke.api.live.model.LayerItemInfo pasterLayerItemInfo;
    private com.yunke.api.live.model.LayerItemInfo videoLayerItemInfo;

    static LiveMixLayerConfig()
    {
        com.yunke.api.live.model.LiveMixLayerConfig.CREATOR = new com.yunke.api.live.model.LiveMixLayerConfig$Creator();
        return;
    }

    public LiveMixLayerConfig(com.yunke.api.live.model.LayerItemInfo p2, com.yunke.api.live.model.LayerItemInfo p3, boolean p4, com.yunke.api.live.model.LayerItemInfo p5, java.util.Map p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "cameraLayerItemInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "videoLayerItemInfo");
        this.cameraLayerItemInfo = p2;
        this.videoLayerItemInfo = p3;
        this.cameraLayerIsFirstLayer = p4;
        this.pasterLayerItemInfo = p5;
        this.keywordVideoIdMap = p6;
        return;
    }

    public synthetic LiveMixLayerConfig(com.yunke.api.live.model.LayerItemInfo p7, com.yunke.api.live.model.LayerItemInfo p8, boolean p9, com.yunke.api.live.model.LayerItemInfo p10, java.util.Map p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 4) != 0) {
            p9 = 1;
        }
        com.yunke.api.live.model.LayerItemInfo v4;
        if ((p12 & 8) == 0) {
            v4 = p10;
        } else {
            v4 = 0;
        }
        java.util.Map v5;
        if ((p12 & 16) == 0) {
            v5 = p11;
        } else {
            v5 = 0;
        }
        this(p7, p8, p9, v4, v5);
        return;
    }

    public static synthetic com.yunke.api.live.model.LiveMixLayerConfig copy$default(com.yunke.api.live.model.LiveMixLayerConfig p0, com.yunke.api.live.model.LayerItemInfo p1, com.yunke.api.live.model.LayerItemInfo p2, boolean p3, com.yunke.api.live.model.LayerItemInfo p4, java.util.Map p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.cameraLayerItemInfo;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.videoLayerItemInfo;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.cameraLayerIsFirstLayer;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.pasterLayerItemInfo;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.keywordVideoIdMap;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final com.yunke.api.live.model.LayerItemInfo component1()
    {
        return this.cameraLayerItemInfo;
    }

    public final com.yunke.api.live.model.LayerItemInfo component2()
    {
        return this.videoLayerItemInfo;
    }

    public final boolean component3()
    {
        return this.cameraLayerIsFirstLayer;
    }

    public final com.yunke.api.live.model.LayerItemInfo component4()
    {
        return this.pasterLayerItemInfo;
    }

    public final java.util.Map component5()
    {
        return this.keywordVideoIdMap;
    }

    public final com.yunke.api.live.model.LiveMixLayerConfig copy(com.yunke.api.live.model.LayerItemInfo p7, com.yunke.api.live.model.LayerItemInfo p8, boolean p9, com.yunke.api.live.model.LayerItemInfo p10, java.util.Map p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "cameraLayerItemInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "videoLayerItemInfo");
        return new com.yunke.api.live.model.LiveMixLayerConfig(p7, p8, p9, p10, p11);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.LiveMixLayerConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cameraLayerItemInfo, ((com.yunke.api.live.model.LiveMixLayerConfig) p5).cameraLayerItemInfo)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoLayerItemInfo, ((com.yunke.api.live.model.LiveMixLayerConfig) p5).videoLayerItemInfo)) {
                        if (this.cameraLayerIsFirstLayer == ((com.yunke.api.live.model.LiveMixLayerConfig) p5).cameraLayerIsFirstLayer) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterLayerItemInfo, ((com.yunke.api.live.model.LiveMixLayerConfig) p5).pasterLayerItemInfo)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.keywordVideoIdMap, ((com.yunke.api.live.model.LiveMixLayerConfig) p5).keywordVideoIdMap)) {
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
            return 1;
        }
    }

    public final boolean getCameraLayerIsFirstLayer()
    {
        return this.cameraLayerIsFirstLayer;
    }

    public final com.yunke.api.live.model.LayerItemInfo getCameraLayerItemInfo()
    {
        return this.cameraLayerItemInfo;
    }

    public final java.util.Map getKeywordVideoIdMap()
    {
        return this.keywordVideoIdMap;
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
        int v0_2 = (((((this.cameraLayerItemInfo.hashCode() * 31) + this.videoLayerItemInfo.hashCode()) * 31) + Boolean.hashCode(this.cameraLayerIsFirstLayer)) * 31);
        int v1_1 = this.pasterLayerItemInfo;
        int v2 = 0;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_5 = ((v0_2 + v1_2) * 31);
        java.util.Map v3_1 = this.keywordVideoIdMap;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_5 + v2);
    }

    public final void setCameraLayerIsFirstLayer(boolean p1)
    {
        this.cameraLayerIsFirstLayer = p1;
        return;
    }

    public final void setCameraLayerItemInfo(com.yunke.api.live.model.LayerItemInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.cameraLayerItemInfo = p2;
        return;
    }

    public final void setVideoLayerItemInfo(com.yunke.api.live.model.LayerItemInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.videoLayerItemInfo = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.cameraLayerItemInfo;
        com.yunke.api.live.model.LayerItemInfo v1 = this.videoLayerItemInfo;
        boolean v2 = this.cameraLayerIsFirstLayer;
        com.yunke.api.live.model.LayerItemInfo v3 = this.pasterLayerItemInfo;
        String v6_3 = this.keywordVideoIdMap;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("LiveMixLayerConfig(cameraLayerItemInfo=");
        v4_1.append(v0_0);
        v4_1.append(", videoLayerItemInfo=");
        v4_1.append(v1);
        v4_1.append(", cameraLayerIsFirstLayer=");
        v4_1.append(v2);
        v4_1.append(", pasterLayerItemInfo=");
        v4_1.append(v3);
        v4_1.append(", keywordVideoIdMap=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }

    public void writeToParcel(android.os.Parcel p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "out");
        this.cameraLayerItemInfo.writeToParcel(p4, p5);
        this.videoLayerItemInfo.writeToParcel(p4, p5);
        p4.writeInt(this.cameraLayerIsFirstLayer);
        com.yunke.api.live.model.VideoInfo v0_10 = this.pasterLayerItemInfo;
        if (v0_10 != null) {
            p4.writeInt(1);
            v0_10.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        java.util.Iterator v3_1 = this.keywordVideoIdMap;
        if (v3_1 != null) {
            p4.writeInt(1);
            p4.writeInt(v3_1.size());
            java.util.Iterator v3_3 = v3_1.entrySet().iterator();
            while (v3_3.hasNext()) {
                com.yunke.api.live.model.VideoInfo v0_5 = ((java.util.Map$Entry) v3_3.next());
                p4.writeString(((String) v0_5.getKey()));
                ((com.yunke.api.live.model.VideoInfo) v0_5.getValue()).writeToParcel(p4, p5);
            }
            return;
        } else {
            p4.writeInt(0);
            return;
        }
    }
}
