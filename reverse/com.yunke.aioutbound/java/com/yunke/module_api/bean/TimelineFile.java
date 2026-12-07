package com.yunke.module_api.bean;
public final class TimelineFile implements java.io.Serializable {
    private final String extension;
    private final String fileType;
    private final String value;

    public TimelineFile()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public TimelineFile(String p1, String p2, String p3)
    {
        this.value = p1;
        this.extension = p2;
        this.fileType = p3;
        return;
    }

    public synthetic TimelineFile(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.module_api.bean.TimelineFile copy$default(com.yunke.module_api.bean.TimelineFile p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.value;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.extension;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.fileType;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.value;
    }

    public final String component2()
    {
        return this.extension;
    }

    public final String component3()
    {
        return this.fileType;
    }

    public final com.yunke.module_api.bean.TimelineFile copy(String p1, String p2, String p3)
    {
        this = new com.yunke.module_api.bean.TimelineFile;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TimelineFile)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.yunke.module_api.bean.TimelineFile) p5).value)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.extension, ((com.yunke.module_api.bean.TimelineFile) p5).extension)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileType, ((com.yunke.module_api.bean.TimelineFile) p5).fileType)) {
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
            return 1;
        }
    }

    public final String getExtension()
    {
        return this.extension;
    }

    public final String getFileType()
    {
        return this.fileType;
    }

    public final String getValue()
    {
        return this.value;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.value;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.extension;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v3_1 = this.fileType;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        return ee.k(qq0.m("TimelineFile(value=", this.value, ", extension=", this.extension, ", fileType="), this.fileType, ")");
    }
}
