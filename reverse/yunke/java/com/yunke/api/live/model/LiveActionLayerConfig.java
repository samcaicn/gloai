package com.yunke.api.live.model;
public final class LiveActionLayerConfig implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.List audioInfoList;
    private java.util.List bgAudioLibraries;
    private com.yunke.api.live.model.LayerItemInfo cameraLayerItemInfo;
    private final com.yunke.api.live.model.LayerItemInfo pasterLayerItemInfo;

    static LiveActionLayerConfig()
    {
        com.yunke.api.live.model.LiveActionLayerConfig.CREATOR = new com.yunke.api.live.model.LiveActionLayerConfig$Creator();
        return;
    }

    public LiveActionLayerConfig(com.yunke.api.live.model.LayerItemInfo p2, java.util.List p3, java.util.List p4, com.yunke.api.live.model.LayerItemInfo p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "cameraLayerItemInfo");
        this.cameraLayerItemInfo = p2;
        this.audioInfoList = p3;
        this.bgAudioLibraries = p4;
        this.pasterLayerItemInfo = p5;
        return;
    }

    public synthetic LiveActionLayerConfig(com.yunke.api.live.model.LayerItemInfo p2, java.util.List p3, java.util.List p4, com.yunke.api.live.model.LayerItemInfo p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.api.live.model.LiveActionLayerConfig copy$default(com.yunke.api.live.model.LiveActionLayerConfig p0, com.yunke.api.live.model.LayerItemInfo p1, java.util.List p2, java.util.List p3, com.yunke.api.live.model.LayerItemInfo p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.cameraLayerItemInfo;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.audioInfoList;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.bgAudioLibraries;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.pasterLayerItemInfo;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final com.yunke.api.live.model.LayerItemInfo component1()
    {
        return this.cameraLayerItemInfo;
    }

    public final java.util.List component2()
    {
        return this.audioInfoList;
    }

    public final java.util.List component3()
    {
        return this.bgAudioLibraries;
    }

    public final com.yunke.api.live.model.LayerItemInfo component4()
    {
        return this.pasterLayerItemInfo;
    }

    public final com.yunke.api.live.model.LiveActionLayerConfig copy(com.yunke.api.live.model.LayerItemInfo p1, java.util.List p2, java.util.List p3, com.yunke.api.live.model.LayerItemInfo p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "cameraLayerItemInfo");
        com.yunke.api.live.model.LiveActionLayerConfig v0_1 = new com.yunke.api.live.model.LiveActionLayerConfig;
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
            if ((p5 instanceof com.yunke.api.live.model.LiveActionLayerConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cameraLayerItemInfo, ((com.yunke.api.live.model.LiveActionLayerConfig) p5).cameraLayerItemInfo)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.audioInfoList, ((com.yunke.api.live.model.LiveActionLayerConfig) p5).audioInfoList)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.bgAudioLibraries, ((com.yunke.api.live.model.LiveActionLayerConfig) p5).bgAudioLibraries)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterLayerItemInfo, ((com.yunke.api.live.model.LiveActionLayerConfig) p5).pasterLayerItemInfo)) {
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

    public final java.util.List getAudioInfoList()
    {
        return this.audioInfoList;
    }

    public final java.util.List getBgAudioLibraries()
    {
        return this.bgAudioLibraries;
    }

    public final com.yunke.api.live.model.LayerItemInfo getCameraLayerItemInfo()
    {
        return this.cameraLayerItemInfo;
    }

    public final com.yunke.api.live.model.LayerItemInfo getPasterLayerItemInfo()
    {
        return this.pasterLayerItemInfo;
    }

    public final boolean hasPaster()
    {
        int v0_0 = this.pasterLayerItemInfo;
        if (v0_0 == 0) {
            int v2_1 = this.pasterLayerItemInfo;
            if (v2_1 != 0) {
                int v2_2 = v2_1.getPasterSceneDetails();
                if ((v2_2 != 0) && ((v2_2.isEmpty() ^ int v1) == 1)) {
                    return 1;
                }
            }
            return 0;
        } else {
            int v0_1 = v0_0.getImgPathList();
            if ((v0_1 == 0) || ((v0_1.isEmpty() ^ v1) != 1)) {
            }
        }
        return 1;
    }

    public int hashCode()
    {
        int v1_3;
        int v0_7 = (this.cameraLayerItemInfo.hashCode() * 31);
        int v1_2 = this.audioInfoList;
        int v2 = 0;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_7 + v1_3) * 31);
        int v1_0 = this.bgAudioLibraries;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_4 = ((v0_2 + v1_1) * 31);
        com.yunke.api.live.model.LayerItemInfo v3_1 = this.pasterLayerItemInfo;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_4 + v2);
    }

    public final void setAudioInfoList(java.util.List p1)
    {
        this.audioInfoList = p1;
        return;
    }

    public final void setBgAudioLibraries(java.util.List p1)
    {
        this.bgAudioLibraries = p1;
        return;
    }

    public final void setCameraLayerItemInfo(com.yunke.api.live.model.LayerItemInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.cameraLayerItemInfo = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.cameraLayerItemInfo;
        java.util.List v1 = this.audioInfoList;
        java.util.List v2 = this.bgAudioLibraries;
        String v5_3 = this.pasterLayerItemInfo;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("LiveActionLayerConfig(cameraLayerItemInfo=");
        v3_1.append(v0_0);
        v3_1.append(", audioInfoList=");
        v3_1.append(v1);
        v3_1.append(", bgAudioLibraries=");
        v3_1.append(v2);
        v3_1.append(", pasterLayerItemInfo=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }

    public void writeToParcel(android.os.Parcel p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "out");
        this.cameraLayerItemInfo.writeToParcel(p5, p6);
        java.util.Iterator v0_5 = this.audioInfoList;
        if (v0_5 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_5.size());
            java.util.Iterator v0_1 = v0_5.iterator();
            while (v0_1.hasNext()) {
                ((com.yunke.api.live.model.AudioInfo) v0_1.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_3 = this.bgAudioLibraries;
        if (v0_3 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_3.size());
            java.util.Iterator v0_4 = v0_3.iterator();
            while (v0_4.hasNext()) {
                ((com.yunke.api.live.model.AudioInfo) v0_4.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        com.yunke.api.live.model.LayerItemInfo v4_1 = this.pasterLayerItemInfo;
        if (v4_1 != null) {
            p5.writeInt(1);
            v4_1.writeToParcel(p5, p6);
            return;
        } else {
            p5.writeInt(0);
            return;
        }
    }
}
