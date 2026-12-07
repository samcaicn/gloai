package com.yunke.api.live.model;
public final class LayerConfigInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String filePath;
    private boolean forceInBackground;
    private final boolean isBackground;
    private final boolean isGreenMattingOn;
    private final boolean isVisible;
    private final String layerId;
    private final String layerName;
    private final String layerType;
    private final int order;
    private final int originalHeight;
    private final int originalWidth;
    private final float positionX;
    private final float positionY;
    private final float rotation;
    private final float scaleHeight;
    private final String scaleType;
    private final float scaleWidth;

    static LayerConfigInfo()
    {
        com.yunke.api.live.model.LayerConfigInfo.CREATOR = new com.yunke.api.live.model.LayerConfigInfo$Creator();
        return;
    }

    public LayerConfigInfo(String p3, String p4, String p5, String p6, int p7, int p8, float p9, float p10, float p11, float p12, float p13, boolean p14, boolean p15, int p16, boolean p17, String p18, boolean p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "layerName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "layerType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "scaleType");
        this.layerId = p3;
        this.layerName = p4;
        this.layerType = p5;
        this.filePath = p6;
        this.originalWidth = p7;
        this.originalHeight = p8;
        this.positionX = p9;
        this.positionY = p10;
        this.scaleWidth = p11;
        this.scaleHeight = p12;
        this.rotation = p13;
        this.isVisible = p14;
        this.isBackground = p15;
        this.order = p16;
        this.isGreenMattingOn = p17;
        this.scaleType = p18;
        this.forceInBackground = p19;
        return;
    }

    public synthetic LayerConfigInfo(String p21, String p22, String p23, String p24, int p25, int p26, float p27, float p28, float p29, float p30, float p31, boolean p32, boolean p33, int p34, boolean p35, String p36, boolean p37, int p38, kotlin.jvm.internal.DefaultConstructorMarker p39)
    {
        String v6;
        if ((p38 & 8) == 0) {
            v6 = p24;
        } else {
            v6 = 0;
        }
        int v7;
        if ((p38 & 16) == 0) {
            v7 = p25;
        } else {
            v7 = 0;
        }
        int v8;
        if ((p38 & 32) == 0) {
            v8 = p26;
        } else {
            v8 = 0;
        }
        float v9;
        if ((p38 & 64) == 0) {
            v9 = p27;
        } else {
            v9 = 0;
        }
        float v10;
        if ((p38 & 128) == 0) {
            v10 = p28;
        } else {
            v10 = 0;
        }
        float v11;
        if ((p38 & 256) == 0) {
            v11 = p29;
        } else {
            v11 = 1065353216;
        }
        float v12;
        if ((p38 & 512) == 0) {
            v12 = p30;
        } else {
            v12 = 1065353216;
        }
        float v13;
        if ((p38 & 1024) == 0) {
            v13 = p31;
        } else {
            v13 = 0;
        }
        boolean v14;
        if ((p38 & 2048) == 0) {
            v14 = p32;
        } else {
            v14 = 1;
        }
        boolean v15;
        if ((p38 & 4096) == 0) {
            v15 = p33;
        } else {
            v15 = 0;
        }
        int v16;
        if ((p38 & 8192) == 0) {
            v16 = p34;
        } else {
            v16 = 0;
        }
        boolean v17;
        if ((p38 & 16384) == 0) {
            v17 = p35;
        } else {
            v17 = 0;
        }
        String v18;
        if ((32768 & p38) == 0) {
            v18 = p36;
        } else {
            v18 = "NORMAL";
        }
        com.yunke.api.live.model.LayerConfigInfo v2_0;
        String v5;
        String v4_1;
        String v3_1;
        boolean v19;
        if ((p38 & 65536) == 0) {
            v19 = p37;
            v2_0 = this;
            v3_1 = p21;
            v4_1 = p22;
            v5 = p23;
        } else {
            v19 = 0;
            v3_1 = p21;
            v4_1 = p22;
            v5 = p23;
            v2_0 = this;
        }
        v2_0(v3_1, v4_1, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19);
        return;
    }

    public static synthetic com.yunke.api.live.model.LayerConfigInfo copy$default(com.yunke.api.live.model.LayerConfigInfo p17, String p18, String p19, String p20, String p21, int p22, int p23, float p24, float p25, float p26, float p27, float p28, boolean p29, boolean p30, int p31, boolean p32, String p33, boolean p34, int p35, Object p36)
    {
        boolean v2_1;
        if ((p35 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.layerId;
        }
        String v3_1;
        if ((p35 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.layerName;
        }
        String v4_1;
        if ((p35 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.layerType;
        }
        String v5_1;
        if ((p35 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.filePath;
        }
        int v6_1;
        if ((p35 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.originalWidth;
        }
        int v7_1;
        if ((p35 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.originalHeight;
        }
        float v8_1;
        if ((p35 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.positionX;
        }
        float v9_1;
        if ((p35 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.positionY;
        }
        float v10_1;
        if ((p35 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.scaleWidth;
        }
        float v11_1;
        if ((p35 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.scaleHeight;
        }
        float v12_1;
        if ((p35 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.rotation;
        }
        boolean v13_1;
        if ((p35 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.isVisible;
        }
        boolean v14_1;
        if ((p35 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.isBackground;
        }
        int v15_1;
        if ((p35 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.order;
        }
        boolean v2_3;
        com.yunke.api.live.model.LayerConfigInfo v18_2 = v2_1;
        if ((p35 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.isGreenMattingOn;
        }
        boolean v1_1;
        if ((p35 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.scaleType;
        }
        boolean v30_1;
        int v23_1;
        com.yunke.api.live.model.LayerConfigInfo v19_1;
        String v35_1;
        float v28_1;
        boolean v31_1;
        int v24_1;
        float v29_1;
        String v20_1;
        int v32_1;
        float v25_1;
        String v21_1;
        com.yunke.api.live.model.LayerConfigInfo v18_1;
        boolean v33_1;
        float v26_1;
        String v22_1;
        boolean v34_1;
        float v27_1;
        if ((p35 & 65536) == 0) {
            v35_1 = p34;
            v34_1 = v1_1;
            v19_1 = v18_2;
            v18_1 = p17;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
        } else {
            v34_1 = v1_1;
            v35_1 = p17.forceInBackground;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
            v19_1 = v18_2;
            v18_1 = p17;
        }
        return v18_1.copy(v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1);
    }

    public final String component1()
    {
        return this.layerId;
    }

    public final float component10()
    {
        return this.scaleHeight;
    }

    public final float component11()
    {
        return this.rotation;
    }

    public final boolean component12()
    {
        return this.isVisible;
    }

    public final boolean component13()
    {
        return this.isBackground;
    }

    public final int component14()
    {
        return this.order;
    }

    public final boolean component15()
    {
        return this.isGreenMattingOn;
    }

    public final String component16()
    {
        return this.scaleType;
    }

    public final boolean component17()
    {
        return this.forceInBackground;
    }

    public final String component2()
    {
        return this.layerName;
    }

    public final String component3()
    {
        return this.layerType;
    }

    public final String component4()
    {
        return this.filePath;
    }

    public final int component5()
    {
        return this.originalWidth;
    }

    public final int component6()
    {
        return this.originalHeight;
    }

    public final float component7()
    {
        return this.positionX;
    }

    public final float component8()
    {
        return this.positionY;
    }

    public final float component9()
    {
        return this.scaleWidth;
    }

    public final com.yunke.api.live.model.LayerConfigInfo copy(String p20, String p21, String p22, String p23, int p24, int p25, float p26, float p27, float p28, float p29, float p30, boolean p31, boolean p32, int p33, boolean p34, String p35, boolean p36)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "layerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "layerName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "layerType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "scaleType");
        return new com.yunke.api.live.model.LayerConfigInfo(p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.LayerConfigInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.layerId, ((com.yunke.api.live.model.LayerConfigInfo) p5).layerId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.layerName, ((com.yunke.api.live.model.LayerConfigInfo) p5).layerName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.layerType, ((com.yunke.api.live.model.LayerConfigInfo) p5).layerType)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.filePath, ((com.yunke.api.live.model.LayerConfigInfo) p5).filePath)) {
                                if (this.originalWidth == ((com.yunke.api.live.model.LayerConfigInfo) p5).originalWidth) {
                                    if (this.originalHeight == ((com.yunke.api.live.model.LayerConfigInfo) p5).originalHeight) {
                                        if (Float.compare(this.positionX, ((com.yunke.api.live.model.LayerConfigInfo) p5).positionX) == 0) {
                                            if (Float.compare(this.positionY, ((com.yunke.api.live.model.LayerConfigInfo) p5).positionY) == 0) {
                                                if (Float.compare(this.scaleWidth, ((com.yunke.api.live.model.LayerConfigInfo) p5).scaleWidth) == 0) {
                                                    if (Float.compare(this.scaleHeight, ((com.yunke.api.live.model.LayerConfigInfo) p5).scaleHeight) == 0) {
                                                        if (Float.compare(this.rotation, ((com.yunke.api.live.model.LayerConfigInfo) p5).rotation) == 0) {
                                                            if (this.isVisible == ((com.yunke.api.live.model.LayerConfigInfo) p5).isVisible) {
                                                                if (this.isBackground == ((com.yunke.api.live.model.LayerConfigInfo) p5).isBackground) {
                                                                    if (this.order == ((com.yunke.api.live.model.LayerConfigInfo) p5).order) {
                                                                        if (this.isGreenMattingOn == ((com.yunke.api.live.model.LayerConfigInfo) p5).isGreenMattingOn) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.scaleType, ((com.yunke.api.live.model.LayerConfigInfo) p5).scaleType)) {
                                                                                if (this.forceInBackground == ((com.yunke.api.live.model.LayerConfigInfo) p5).forceInBackground) {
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
            return 1;
        }
    }

    public final String getFilePath()
    {
        return this.filePath;
    }

    public final boolean getForceInBackground()
    {
        return this.forceInBackground;
    }

    public final String getLayerId()
    {
        return this.layerId;
    }

    public final String getLayerName()
    {
        return this.layerName;
    }

    public final String getLayerType()
    {
        return this.layerType;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final int getOriginalHeight()
    {
        return this.originalHeight;
    }

    public final int getOriginalWidth()
    {
        return this.originalWidth;
    }

    public final float getPositionX()
    {
        return this.positionX;
    }

    public final float getPositionY()
    {
        return this.positionY;
    }

    public final float getRotation()
    {
        return this.rotation;
    }

    public final float getScaleHeight()
    {
        return this.scaleHeight;
    }

    public final String getScaleType()
    {
        return this.scaleType;
    }

    public final float getScaleWidth()
    {
        return this.scaleWidth;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((this.layerId.hashCode() * 31) + this.layerName.hashCode()) * 31) + this.layerType.hashCode()) * 31);
        int v1_1 = this.filePath;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (((((((((((((((((((((((((((v0_2 + v1_2) * 31) + Integer.hashCode(this.originalWidth)) * 31) + Integer.hashCode(this.originalHeight)) * 31) + Float.hashCode(this.positionX)) * 31) + Float.hashCode(this.positionY)) * 31) + Float.hashCode(this.scaleWidth)) * 31) + Float.hashCode(this.scaleHeight)) * 31) + Float.hashCode(this.rotation)) * 31) + Boolean.hashCode(this.isVisible)) * 31) + Boolean.hashCode(this.isBackground)) * 31) + Integer.hashCode(this.order)) * 31) + Boolean.hashCode(this.isGreenMattingOn)) * 31) + this.scaleType.hashCode()) * 31) + Boolean.hashCode(this.forceInBackground));
    }

    public final boolean isBackground()
    {
        return this.isBackground;
    }

    public final boolean isCamera()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.layerType, "camera");
    }

    public final boolean isGif()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.layerType, "gif");
    }

    public final boolean isGreenMattingOn()
    {
        return this.isGreenMattingOn;
    }

    public final boolean isVisible()
    {
        return this.isVisible;
    }

    public final void setForceInBackground(boolean p1)
    {
        this.forceInBackground = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.layerId;
        String v2 = this.layerName;
        String v3 = this.layerType;
        String v4 = this.filePath;
        int v5 = this.originalWidth;
        int v6 = this.originalHeight;
        float v7 = this.positionX;
        float v8 = this.positionY;
        float v9 = this.scaleWidth;
        float v10 = this.scaleHeight;
        float v11 = this.rotation;
        boolean v12 = this.isVisible;
        boolean v13 = this.isBackground;
        int v14 = this.order;
        boolean v16 = this.isGreenMattingOn;
        String v15_1 = this.scaleType;
        boolean v18_1 = this.forceInBackground;
        String v0_3 = new StringBuilder();
        String v17 = v15_1;
        v0_3.append("LayerConfigInfo(layerId=");
        v0_3.append(v1_0);
        v0_3.append(", layerName=");
        v0_3.append(v2);
        v0_3.append(", layerType=");
        v0_3.append(v3);
        v0_3.append(", filePath=");
        v0_3.append(v4);
        v0_3.append(", originalWidth=");
        v0_3.append(v5);
        v0_3.append(", originalHeight=");
        v0_3.append(v6);
        v0_3.append(", positionX=");
        v0_3.append(v7);
        v0_3.append(", positionY=");
        v0_3.append(v8);
        v0_3.append(", scaleWidth=");
        v0_3.append(v9);
        v0_3.append(", scaleHeight=");
        v0_3.append(v10);
        v0_3.append(", rotation=");
        v0_3.append(v11);
        v0_3.append(", isVisible=");
        v0_3.append(v12);
        v0_3.append(", isBackground=");
        v0_3.append(v13);
        v0_3.append(", order=");
        v0_3.append(v14);
        v0_3.append(", isGreenMattingOn=");
        v0_3.append(v16);
        v0_3.append(", scaleType=");
        v0_3.append(v17);
        v0_3.append(", forceInBackground=");
        v0_3.append(v18_1);
        v0_3.append(")");
        return v0_3.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.layerId);
        p1.writeString(this.layerName);
        p1.writeString(this.layerType);
        p1.writeString(this.filePath);
        p1.writeInt(this.originalWidth);
        p1.writeInt(this.originalHeight);
        p1.writeFloat(this.positionX);
        p1.writeFloat(this.positionY);
        p1.writeFloat(this.scaleWidth);
        p1.writeFloat(this.scaleHeight);
        p1.writeFloat(this.rotation);
        p1.writeInt(this.isVisible);
        p1.writeInt(this.isBackground);
        p1.writeInt(this.order);
        p1.writeInt(this.isGreenMattingOn);
        p1.writeString(this.scaleType);
        p1.writeInt(this.forceInBackground);
        return;
    }
}
