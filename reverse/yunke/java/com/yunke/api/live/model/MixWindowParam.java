package com.yunke.api.live.model;
public final class MixWindowParam implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final boolean cameraInBackground;
    private final com.yunke.api.live.model.GreenMattingType greenMattingType;
    private final float height;
    private final float posX;
    private final float posY;
    private final float rotation;
    private final boolean useVideoMask;
    private final float width;

    static MixWindowParam()
    {
        com.yunke.api.live.model.MixWindowParam.CREATOR = new com.yunke.api.live.model.MixWindowParam$Creator();
        return;
    }

    public MixWindowParam(float p2, float p3, float p4, float p5, float p6, com.yunke.api.live.model.GreenMattingType p7, boolean p8, boolean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "greenMattingType");
        this.width = p2;
        this.height = p3;
        this.posX = p4;
        this.posY = p5;
        this.rotation = p6;
        this.greenMattingType = p7;
        this.cameraInBackground = p8;
        this.useVideoMask = p9;
        return;
    }

    public synthetic MixWindowParam(float p10, float p11, float p12, float p13, float p14, com.yunke.api.live.model.GreenMattingType p15, boolean p16, boolean p17, int p18, kotlin.jvm.internal.DefaultConstructorMarker p19)
    {
        if ((p18 & 16) != 0) {
            p14 = 0;
        }
        com.yunke.api.live.model.GreenMattingType v6;
        if ((p18 & 32) == 0) {
            v6 = p15;
        } else {
            v6 = com.yunke.api.live.model.GreenMattingType.NONE;
        }
        boolean v7;
        if ((p18 & 64) == 0) {
            v7 = p16;
        } else {
            v7 = 1;
        }
        this(p10, p11, p12, p13, p14, v6, v7, p17);
        return;
    }

    public static synthetic com.yunke.api.live.model.MixWindowParam copy$default(com.yunke.api.live.model.MixWindowParam p0, float p1, float p2, float p3, float p4, float p5, com.yunke.api.live.model.GreenMattingType p6, boolean p7, boolean p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.width;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.height;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.posX;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.posY;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.rotation;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.greenMattingType;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.cameraInBackground;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.useVideoMask;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final float component1()
    {
        return this.width;
    }

    public final float component2()
    {
        return this.height;
    }

    public final float component3()
    {
        return this.posX;
    }

    public final float component4()
    {
        return this.posY;
    }

    public final float component5()
    {
        return this.rotation;
    }

    public final com.yunke.api.live.model.GreenMattingType component6()
    {
        return this.greenMattingType;
    }

    public final boolean component7()
    {
        return this.cameraInBackground;
    }

    public final boolean component8()
    {
        return this.useVideoMask;
    }

    public final com.yunke.api.live.model.MixWindowParam copy(float p10, float p11, float p12, float p13, float p14, com.yunke.api.live.model.GreenMattingType p15, boolean p16, boolean p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "greenMattingType");
        return new com.yunke.api.live.model.MixWindowParam(p10, p11, p12, p13, p14, p15, p16, p17);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.MixWindowParam)) {
                if (Float.compare(this.width, ((com.yunke.api.live.model.MixWindowParam) p5).width) == 0) {
                    if (Float.compare(this.height, ((com.yunke.api.live.model.MixWindowParam) p5).height) == 0) {
                        if (Float.compare(this.posX, ((com.yunke.api.live.model.MixWindowParam) p5).posX) == 0) {
                            if (Float.compare(this.posY, ((com.yunke.api.live.model.MixWindowParam) p5).posY) == 0) {
                                if (Float.compare(this.rotation, ((com.yunke.api.live.model.MixWindowParam) p5).rotation) == 0) {
                                    if (this.greenMattingType == ((com.yunke.api.live.model.MixWindowParam) p5).greenMattingType) {
                                        if (this.cameraInBackground == ((com.yunke.api.live.model.MixWindowParam) p5).cameraInBackground) {
                                            if (this.useVideoMask == ((com.yunke.api.live.model.MixWindowParam) p5).useVideoMask) {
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

    public final boolean getCameraInBackground()
    {
        return this.cameraInBackground;
    }

    public final com.yunke.api.live.model.GreenMattingType getGreenMattingType()
    {
        return this.greenMattingType;
    }

    public final float getHeight()
    {
        return this.height;
    }

    public final float getPosX()
    {
        return this.posX;
    }

    public final float getPosY()
    {
        return this.posY;
    }

    public final float getRotation()
    {
        return this.rotation;
    }

    public final boolean getUseVideoMask()
    {
        return this.useVideoMask;
    }

    public final float getWidth()
    {
        return this.width;
    }

    public int hashCode()
    {
        return ((((((((((((((Float.hashCode(this.width) * 31) + Float.hashCode(this.height)) * 31) + Float.hashCode(this.posX)) * 31) + Float.hashCode(this.posY)) * 31) + Float.hashCode(this.rotation)) * 31) + this.greenMattingType.hashCode()) * 31) + Boolean.hashCode(this.cameraInBackground)) * 31) + Boolean.hashCode(this.useVideoMask));
    }

    public String toString()
    {
        String v0_0 = this.width;
        float v1 = this.height;
        float v2 = this.posX;
        float v3 = this.posY;
        float v4 = this.rotation;
        com.yunke.api.live.model.GreenMattingType v5 = this.greenMattingType;
        boolean v6 = this.cameraInBackground;
        String v9_3 = this.useVideoMask;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("MixWindowParam(width=");
        v7_1.append(v0_0);
        v7_1.append(", height=");
        v7_1.append(v1);
        v7_1.append(", posX=");
        v7_1.append(v2);
        v7_1.append(", posY=");
        v7_1.append(v3);
        v7_1.append(", rotation=");
        v7_1.append(v4);
        v7_1.append(", greenMattingType=");
        v7_1.append(v5);
        v7_1.append(", cameraInBackground=");
        v7_1.append(v6);
        v7_1.append(", useVideoMask=");
        v7_1.append(v9_3);
        v7_1.append(")");
        return v7_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeFloat(this.width);
        p1.writeFloat(this.height);
        p1.writeFloat(this.posX);
        p1.writeFloat(this.posY);
        p1.writeFloat(this.rotation);
        p1.writeString(this.greenMattingType.name());
        p1.writeInt(this.cameraInBackground);
        p1.writeInt(this.useVideoMask);
        return;
    }
}
