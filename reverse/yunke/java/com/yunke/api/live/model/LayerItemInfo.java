package com.yunke.api.live.model;
public final class LayerItemInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    public static final com.yunke.api.live.model.LayerItemInfo$Companion Companion;
    private java.util.List audioInfos;
    private java.util.List bgAudioInfos;
    private final boolean flipHorizontal;
    private final boolean flipVertical;
    private final com.yunke.api.live.model.GreenMattingType greenMattingType;
    private final java.util.List imgPathList;
    private final int layerId;
    private final int layerIndex;
    private final com.yunke.api.live.model.LayerType layerType;
    private final float opacityPercent;
    private final int originalHeight;
    private final int originalWidth;
    private java.util.List pasterSceneDetails;
    private final float rotation;
    private final float scaleHeight;
    private final com.yunke.api.live.model.ScaleType scaleType;
    private final float scaleWidth;
    private final boolean useVideoMask;
    private java.util.List videoInfos;
    private final float xPos;
    private final float yPos;

    static LayerItemInfo()
    {
        com.yunke.api.live.model.LayerItemInfo.Companion = new com.yunke.api.live.model.LayerItemInfo$Companion(0);
        com.yunke.api.live.model.LayerItemInfo.CREATOR = new com.yunke.api.live.model.LayerItemInfo$Creator();
        return;
    }

    public LayerItemInfo(int p4, int p5, com.yunke.api.live.model.ScaleType p6, float p7, float p8, float p9, boolean p10, boolean p11, float p12, float p13, float p14, int p15, int p16, com.yunke.api.live.model.LayerType p17, java.util.List p18, java.util.List p19, java.util.List p20, java.util.List p21, java.util.List p22, com.yunke.api.live.model.GreenMattingType p23, boolean p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "scaleType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "layerType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "greenMattingType");
        this.originalWidth = p4;
        this.originalHeight = p5;
        this.scaleType = p6;
        this.scaleWidth = p7;
        this.scaleHeight = p8;
        this.rotation = p9;
        this.flipHorizontal = p10;
        this.flipVertical = p11;
        this.xPos = p12;
        this.yPos = p13;
        this.opacityPercent = p14;
        this.layerId = p15;
        this.layerIndex = p16;
        this.layerType = p17;
        this.videoInfos = p18;
        this.audioInfos = p19;
        this.bgAudioInfos = p20;
        this.imgPathList = p21;
        this.pasterSceneDetails = p22;
        this.greenMattingType = p23;
        this.useVideoMask = p24;
        return;
    }

    public synthetic LayerItemInfo(int p26, int p27, com.yunke.api.live.model.ScaleType p28, float p29, float p30, float p31, boolean p32, boolean p33, float p34, float p35, float p36, int p37, int p38, com.yunke.api.live.model.LayerType p39, java.util.List p40, java.util.List p41, java.util.List p42, java.util.List p43, java.util.List p44, com.yunke.api.live.model.GreenMattingType p45, boolean p46, int p47, kotlin.jvm.internal.DefaultConstructorMarker p48)
    {
        boolean v10;
        if ((p47 & 64) == 0) {
            v10 = p32;
        } else {
            v10 = 0;
        }
        boolean v11;
        if ((p47 & 128) == 0) {
            v11 = p33;
        } else {
            v11 = 0;
        }
        float v14;
        if ((p47 & 1024) == 0) {
            v14 = p36;
        } else {
            v14 = 1065353216;
        }
        java.util.List v18;
        if ((p47 & 16384) == 0) {
            v18 = p40;
        } else {
            v18 = 0;
        }
        java.util.List v19;
        if ((32768 & p47) == 0) {
            v19 = p41;
        } else {
            v19 = 0;
        }
        java.util.List v20;
        if ((65536 & p47) == 0) {
            v20 = p42;
        } else {
            v20 = 0;
        }
        java.util.List v21;
        if ((131072 & p47) == 0) {
            v21 = p43;
        } else {
            v21 = 0;
        }
        java.util.List v22;
        if ((262144 & p47) == 0) {
            v22 = p44;
        } else {
            v22 = 0;
        }
        com.yunke.api.live.model.GreenMattingType v23;
        if ((524288 & p47) == 0) {
            v23 = p45;
        } else {
            v23 = com.yunke.api.live.model.GreenMattingType.NONE;
        }
        boolean v24;
        if ((p47 & 1048576) == 0) {
            v24 = p46;
        } else {
            v24 = 0;
        }
        this(p26, p27, p28, p29, p30, p31, v10, v11, p34, p35, v14, p37, p38, p39, v18, v19, v20, v21, v22, v23, v24);
        return;
    }

    public static synthetic com.yunke.api.live.model.LayerItemInfo copy$default(com.yunke.api.live.model.LayerItemInfo p17, int p18, int p19, com.yunke.api.live.model.ScaleType p20, float p21, float p22, float p23, boolean p24, boolean p25, float p26, float p27, float p28, int p29, int p30, com.yunke.api.live.model.LayerType p31, java.util.List p32, java.util.List p33, java.util.List p34, java.util.List p35, java.util.List p36, com.yunke.api.live.model.GreenMattingType p37, boolean p38, int p39, Object p40)
    {
        java.util.List v2_1;
        if ((p39 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.originalWidth;
        }
        int v3_1;
        if ((p39 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.originalHeight;
        }
        com.yunke.api.live.model.ScaleType v4_1;
        if ((p39 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.scaleType;
        }
        float v5_1;
        if ((p39 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.scaleWidth;
        }
        float v6_1;
        if ((p39 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.scaleHeight;
        }
        float v7_1;
        if ((p39 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.rotation;
        }
        boolean v8_1;
        if ((p39 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.flipHorizontal;
        }
        boolean v9_1;
        if ((p39 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.flipVertical;
        }
        float v10_1;
        if ((p39 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.xPos;
        }
        float v11_1;
        if ((p39 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.yPos;
        }
        float v12_1;
        if ((p39 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.opacityPercent;
        }
        int v13_1;
        if ((p39 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.layerId;
        }
        int v14_1;
        if ((p39 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.layerIndex;
        }
        com.yunke.api.live.model.LayerType v15_1;
        if ((p39 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.layerType;
        }
        java.util.List v2_3;
        if ((p39 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.videoInfos;
        }
        boolean v1_1;
        if ((p39 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.audioInfos;
        }
        boolean v1_2;
        if ((p39 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.bgAudioInfos;
        }
        boolean v1_3;
        if ((p39 & 131072) == 0) {
            v1_3 = p35;
        } else {
            v1_3 = p17.imgPathList;
        }
        boolean v1_4;
        if ((p39 & 262144) == 0) {
            v1_4 = p36;
        } else {
            v1_4 = p17.pasterSceneDetails;
        }
        boolean v1_5;
        if ((p39 & 524288) == 0) {
            v1_5 = p37;
        } else {
            v1_5 = p17.greenMattingType;
        }
        com.yunke.api.live.model.GreenMattingType v39_1;
        boolean v38_1;
        if ((p39 & 1048576) == 0) {
            v39_1 = p38;
            v38_1 = v1_5;
        } else {
            v38_1 = v1_5;
            v39_1 = p17.useVideoMask;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v1_2, v1_3, v1_4, v38_1, v39_1);
    }

    public static synthetic void getImgPathList$annotations()
    {
        return;
    }

    public final int component1()
    {
        return this.originalWidth;
    }

    public final float component10()
    {
        return this.yPos;
    }

    public final float component11()
    {
        return this.opacityPercent;
    }

    public final int component12()
    {
        return this.layerId;
    }

    public final int component13()
    {
        return this.layerIndex;
    }

    public final com.yunke.api.live.model.LayerType component14()
    {
        return this.layerType;
    }

    public final java.util.List component15()
    {
        return this.videoInfos;
    }

    public final java.util.List component16()
    {
        return this.audioInfos;
    }

    public final java.util.List component17()
    {
        return this.bgAudioInfos;
    }

    public final java.util.List component18()
    {
        return this.imgPathList;
    }

    public final java.util.List component19()
    {
        return this.pasterSceneDetails;
    }

    public final int component2()
    {
        return this.originalHeight;
    }

    public final com.yunke.api.live.model.GreenMattingType component20()
    {
        return this.greenMattingType;
    }

    public final boolean component21()
    {
        return this.useVideoMask;
    }

    public final com.yunke.api.live.model.ScaleType component3()
    {
        return this.scaleType;
    }

    public final float component4()
    {
        return this.scaleWidth;
    }

    public final float component5()
    {
        return this.scaleHeight;
    }

    public final float component6()
    {
        return this.rotation;
    }

    public final boolean component7()
    {
        return this.flipHorizontal;
    }

    public final boolean component8()
    {
        return this.flipVertical;
    }

    public final float component9()
    {
        return this.xPos;
    }

    public final com.yunke.api.live.model.LayerItemInfo copy(int p24, int p25, com.yunke.api.live.model.ScaleType p26, float p27, float p28, float p29, boolean p30, boolean p31, float p32, float p33, float p34, int p35, int p36, com.yunke.api.live.model.LayerType p37, java.util.List p38, java.util.List p39, java.util.List p40, java.util.List p41, java.util.List p42, com.yunke.api.live.model.GreenMattingType p43, boolean p44)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "scaleType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "layerType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "greenMattingType");
        return new com.yunke.api.live.model.LayerItemInfo(p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.LayerItemInfo)) {
                if (this.originalWidth == ((com.yunke.api.live.model.LayerItemInfo) p5).originalWidth) {
                    if (this.originalHeight == ((com.yunke.api.live.model.LayerItemInfo) p5).originalHeight) {
                        if (this.scaleType == ((com.yunke.api.live.model.LayerItemInfo) p5).scaleType) {
                            if (Float.compare(this.scaleWidth, ((com.yunke.api.live.model.LayerItemInfo) p5).scaleWidth) == 0) {
                                if (Float.compare(this.scaleHeight, ((com.yunke.api.live.model.LayerItemInfo) p5).scaleHeight) == 0) {
                                    if (Float.compare(this.rotation, ((com.yunke.api.live.model.LayerItemInfo) p5).rotation) == 0) {
                                        if (this.flipHorizontal == ((com.yunke.api.live.model.LayerItemInfo) p5).flipHorizontal) {
                                            if (this.flipVertical == ((com.yunke.api.live.model.LayerItemInfo) p5).flipVertical) {
                                                if (Float.compare(this.xPos, ((com.yunke.api.live.model.LayerItemInfo) p5).xPos) == 0) {
                                                    if (Float.compare(this.yPos, ((com.yunke.api.live.model.LayerItemInfo) p5).yPos) == 0) {
                                                        if (Float.compare(this.opacityPercent, ((com.yunke.api.live.model.LayerItemInfo) p5).opacityPercent) == 0) {
                                                            if (this.layerId == ((com.yunke.api.live.model.LayerItemInfo) p5).layerId) {
                                                                if (this.layerIndex == ((com.yunke.api.live.model.LayerItemInfo) p5).layerIndex) {
                                                                    if (this.layerType == ((com.yunke.api.live.model.LayerItemInfo) p5).layerType) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoInfos, ((com.yunke.api.live.model.LayerItemInfo) p5).videoInfos)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.audioInfos, ((com.yunke.api.live.model.LayerItemInfo) p5).audioInfos)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.bgAudioInfos, ((com.yunke.api.live.model.LayerItemInfo) p5).bgAudioInfos)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.imgPathList, ((com.yunke.api.live.model.LayerItemInfo) p5).imgPathList)) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterSceneDetails, ((com.yunke.api.live.model.LayerItemInfo) p5).pasterSceneDetails)) {
                                                                                            if (this.greenMattingType == ((com.yunke.api.live.model.LayerItemInfo) p5).greenMattingType) {
                                                                                                if (this.useVideoMask == ((com.yunke.api.live.model.LayerItemInfo) p5).useVideoMask) {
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

    public final java.util.List getAudioInfos()
    {
        return this.audioInfos;
    }

    public final java.util.List getBgAudioInfos()
    {
        return this.bgAudioInfos;
    }

    public final boolean getFlipHorizontal()
    {
        return this.flipHorizontal;
    }

    public final boolean getFlipVertical()
    {
        return this.flipVertical;
    }

    public final com.yunke.api.live.model.GreenMattingType getGreenMattingType()
    {
        return this.greenMattingType;
    }

    public final java.util.List getImgPathList()
    {
        return this.imgPathList;
    }

    public final int getLayerId()
    {
        return this.layerId;
    }

    public final int getLayerIndex()
    {
        return this.layerIndex;
    }

    public final com.yunke.api.live.model.LayerType getLayerType()
    {
        return this.layerType;
    }

    public final float getOpacityPercent()
    {
        return this.opacityPercent;
    }

    public final int getOriginalHeight()
    {
        return this.originalHeight;
    }

    public final int getOriginalWidth()
    {
        return this.originalWidth;
    }

    public final java.util.List getPasterSceneDetails()
    {
        return this.pasterSceneDetails;
    }

    public final float getRotation()
    {
        return this.rotation;
    }

    public final float getScaleHeight()
    {
        return this.scaleHeight;
    }

    public final com.yunke.api.live.model.ScaleType getScaleType()
    {
        return this.scaleType;
    }

    public final float getScaleWidth()
    {
        return this.scaleWidth;
    }

    public final boolean getUseVideoMask()
    {
        return this.useVideoMask;
    }

    public final java.util.List getVideoInfos()
    {
        return this.videoInfos;
    }

    public final float getXPos()
    {
        return this.xPos;
    }

    public final float getYPos()
    {
        return this.yPos;
    }

    public int hashCode()
    {
        int v1_28;
        int v0_31 = (((((((((((((((((((((((((((Integer.hashCode(this.originalWidth) * 31) + Integer.hashCode(this.originalHeight)) * 31) + this.scaleType.hashCode()) * 31) + Float.hashCode(this.scaleWidth)) * 31) + Float.hashCode(this.scaleHeight)) * 31) + Float.hashCode(this.rotation)) * 31) + Boolean.hashCode(this.flipHorizontal)) * 31) + Boolean.hashCode(this.flipVertical)) * 31) + Float.hashCode(this.xPos)) * 31) + Float.hashCode(this.yPos)) * 31) + Float.hashCode(this.opacityPercent)) * 31) + Integer.hashCode(this.layerId)) * 31) + Integer.hashCode(this.layerIndex)) * 31) + this.layerType.hashCode()) * 31);
        int v1_27 = this.videoInfos;
        int v2 = 0;
        if (v1_27 != 0) {
            v1_28 = v1_27.hashCode();
        } else {
            v1_28 = 0;
        }
        int v1_30;
        int v0_34 = ((v0_31 + v1_28) * 31);
        int v1_29 = this.audioInfos;
        if (v1_29 != 0) {
            v1_30 = v1_29.hashCode();
        } else {
            v1_30 = 0;
        }
        int v1_32;
        int v0_37 = ((v0_34 + v1_30) * 31);
        int v1_31 = this.bgAudioInfos;
        if (v1_31 != 0) {
            v1_32 = v1_31.hashCode();
        } else {
            v1_32 = 0;
        }
        int v1_35;
        int v0_39 = ((v0_37 + v1_32) * 31);
        int v1_34 = this.imgPathList;
        if (v1_34 != 0) {
            v1_35 = v1_34.hashCode();
        } else {
            v1_35 = 0;
        }
        int v0_41 = ((v0_39 + v1_35) * 31);
        int v1_36 = this.pasterSceneDetails;
        if (v1_36 != 0) {
            v2 = v1_36.hashCode();
        }
        return (((((v0_41 + v2) * 31) + this.greenMattingType.hashCode()) * 31) + Boolean.hashCode(this.useVideoMask));
    }

    public final void setAudioInfos(java.util.List p1)
    {
        this.audioInfos = p1;
        return;
    }

    public final void setBgAudioInfos(java.util.List p1)
    {
        this.bgAudioInfos = p1;
        return;
    }

    public final void setPasterSceneDetails(java.util.List p1)
    {
        this.pasterSceneDetails = p1;
        return;
    }

    public final void setVideoInfos(java.util.List p1)
    {
        this.videoInfos = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.originalWidth;
        int v2 = this.originalHeight;
        com.yunke.api.live.model.ScaleType v3 = this.scaleType;
        float v4 = this.scaleWidth;
        float v5 = this.scaleHeight;
        float v6 = this.rotation;
        boolean v7 = this.flipHorizontal;
        boolean v8 = this.flipVertical;
        float v9 = this.xPos;
        float v10 = this.yPos;
        float v11 = this.opacityPercent;
        int v12 = this.layerId;
        int v13 = this.layerIndex;
        com.yunke.api.live.model.LayerType v14 = this.layerType;
        java.util.List v16 = this.videoInfos;
        java.util.List v17 = this.audioInfos;
        java.util.List v18 = this.bgAudioInfos;
        java.util.List v19 = this.imgPathList;
        java.util.List v20 = this.pasterSceneDetails;
        String v15_5 = this.greenMattingType;
        boolean v22_1 = this.useVideoMask;
        String v0_4 = new StringBuilder();
        com.yunke.api.live.model.GreenMattingType v21 = v15_5;
        v0_4.append("LayerItemInfo(originalWidth=");
        v0_4.append(v1_0);
        v0_4.append(", originalHeight=");
        v0_4.append(v2);
        v0_4.append(", scaleType=");
        v0_4.append(v3);
        v0_4.append(", scaleWidth=");
        v0_4.append(v4);
        v0_4.append(", scaleHeight=");
        v0_4.append(v5);
        v0_4.append(", rotation=");
        v0_4.append(v6);
        v0_4.append(", flipHorizontal=");
        v0_4.append(v7);
        v0_4.append(", flipVertical=");
        v0_4.append(v8);
        v0_4.append(", xPos=");
        v0_4.append(v9);
        v0_4.append(", yPos=");
        v0_4.append(v10);
        v0_4.append(", opacityPercent=");
        v0_4.append(v11);
        v0_4.append(", layerId=");
        v0_4.append(v12);
        v0_4.append(", layerIndex=");
        v0_4.append(v13);
        v0_4.append(", layerType=");
        v0_4.append(v14);
        v0_4.append(", videoInfos=");
        v0_4.append(v16);
        v0_4.append(", audioInfos=");
        v0_4.append(v17);
        v0_4.append(", bgAudioInfos=");
        v0_4.append(v18);
        v0_4.append(", imgPathList=");
        v0_4.append(v19);
        v0_4.append(", pasterSceneDetails=");
        v0_4.append(v20);
        v0_4.append(", greenMattingType=");
        v0_4.append(v21);
        v0_4.append(", useVideoMask=");
        v0_4.append(v22_1);
        v0_4.append(")");
        return v0_4.toString();
    }

    public void writeToParcel(android.os.Parcel p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "out");
        p5.writeInt(this.originalWidth);
        p5.writeInt(this.originalHeight);
        p5.writeString(this.scaleType.name());
        p5.writeFloat(this.scaleWidth);
        p5.writeFloat(this.scaleHeight);
        p5.writeFloat(this.rotation);
        p5.writeInt(this.flipHorizontal);
        p5.writeInt(this.flipVertical);
        p5.writeFloat(this.xPos);
        p5.writeFloat(this.yPos);
        p5.writeFloat(this.opacityPercent);
        p5.writeInt(this.layerId);
        p5.writeInt(this.layerIndex);
        p5.writeString(this.layerType.name());
        java.util.Iterator v0_14 = this.videoInfos;
        if (v0_14 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_14.size());
            java.util.Iterator v0_16 = v0_14.iterator();
            while (v0_16.hasNext()) {
                ((com.yunke.api.live.model.VideoInfo) v0_16.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_17 = this.audioInfos;
        if (v0_17 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_17.size());
            java.util.Iterator v0_18 = v0_17.iterator();
            while (v0_18.hasNext()) {
                ((com.yunke.api.live.model.AudioInfo) v0_18.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_20 = this.bgAudioInfos;
        if (v0_20 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_20.size());
            java.util.Iterator v0_21 = v0_20.iterator();
            while (v0_21.hasNext()) {
                ((com.yunke.api.live.model.AudioInfo) v0_21.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeStringList(this.imgPathList);
        java.util.Iterator v0_24 = this.pasterSceneDetails;
        if (v0_24 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_24.size());
            java.util.Iterator v0_25 = v0_24.iterator();
            while (v0_25.hasNext()) {
                ((com.yunke.api.live.model.PasterSceneDetail) v0_25.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeString(this.greenMattingType.name());
        p5.writeInt(this.useVideoMask);
        return;
    }
}
