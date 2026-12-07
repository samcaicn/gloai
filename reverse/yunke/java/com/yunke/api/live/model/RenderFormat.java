package com.yunke.api.live.model;
public final class RenderFormat implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final int compHeight;
    private final int compWith;
    private final com.yunke.api.live.model.DataSizeType dataSizeType;
    private final com.yunke.api.live.model.FrameDataFormatType formatType;

    static RenderFormat()
    {
        com.yunke.api.live.model.RenderFormat.CREATOR = new com.yunke.api.live.model.RenderFormat$Creator();
        return;
    }

    public RenderFormat()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public RenderFormat(com.yunke.api.live.model.FrameDataFormatType p2, com.yunke.api.live.model.DataSizeType p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "formatType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "dataSizeType");
        this.formatType = p2;
        this.dataSizeType = p3;
        this.compWith = p4;
        this.compHeight = p5;
        return;
    }

    public synthetic RenderFormat(com.yunke.api.live.model.FrameDataFormatType p1, com.yunke.api.live.model.DataSizeType p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = com.yunke.api.live.model.FrameDataFormatType.NV12;
        }
        if ((p5 & 2) != 0) {
            p2 = com.yunke.api.live.model.DataSizeType.TYPE_1080P;
        }
        if ((p5 & 4) != 0) {
            p3 = 1920;
        }
        if ((p5 & 8) != 0) {
            p4 = 1080;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.api.live.model.RenderFormat copy$default(com.yunke.api.live.model.RenderFormat p0, com.yunke.api.live.model.FrameDataFormatType p1, com.yunke.api.live.model.DataSizeType p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.formatType;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.dataSizeType;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.compWith;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.compHeight;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final com.yunke.api.live.model.FrameDataFormatType component1()
    {
        return this.formatType;
    }

    public final com.yunke.api.live.model.DataSizeType component2()
    {
        return this.dataSizeType;
    }

    public final int component3()
    {
        return this.compWith;
    }

    public final int component4()
    {
        return this.compHeight;
    }

    public final com.yunke.api.live.model.RenderFormat copy(com.yunke.api.live.model.FrameDataFormatType p1, com.yunke.api.live.model.DataSizeType p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "formatType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dataSizeType");
        com.yunke.api.live.model.RenderFormat v0_2 = new com.yunke.api.live.model.RenderFormat;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.RenderFormat)) {
                if (this.formatType == ((com.yunke.api.live.model.RenderFormat) p5).formatType) {
                    if (this.dataSizeType == ((com.yunke.api.live.model.RenderFormat) p5).dataSizeType) {
                        if (this.compWith == ((com.yunke.api.live.model.RenderFormat) p5).compWith) {
                            if (this.compHeight == ((com.yunke.api.live.model.RenderFormat) p5).compHeight) {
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

    public final int getCompHeight()
    {
        return this.compHeight;
    }

    public final int getCompWith()
    {
        return this.compWith;
    }

    public final com.yunke.api.live.model.DataSizeType getDataSizeType()
    {
        return this.dataSizeType;
    }

    public final com.yunke.api.live.model.FrameDataFormatType getFormatType()
    {
        return this.formatType;
    }

    public int hashCode()
    {
        return ((((((this.formatType.hashCode() * 31) + this.dataSizeType.hashCode()) * 31) + Integer.hashCode(this.compWith)) * 31) + Integer.hashCode(this.compHeight));
    }

    public String toString()
    {
        String v0_0 = this.formatType;
        com.yunke.api.live.model.DataSizeType v1 = this.dataSizeType;
        int v2 = this.compWith;
        String v5_3 = this.compHeight;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("RenderFormat(formatType=");
        v3_1.append(v0_0);
        v3_1.append(", dataSizeType=");
        v3_1.append(v1);
        v3_1.append(", compWith=");
        v3_1.append(v2);
        v3_1.append(", compHeight=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.formatType.name());
        p1.writeString(this.dataSizeType.name());
        p1.writeInt(this.compWith);
        p1.writeInt(this.compHeight);
        return;
    }
}
