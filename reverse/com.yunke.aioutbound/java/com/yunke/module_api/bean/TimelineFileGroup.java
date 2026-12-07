package com.yunke.module_api.bean;
public final class TimelineFileGroup implements java.io.Serializable {
    private final String fieldName;
    private final java.util.List file;

    public TimelineFileGroup()
    {
        this(0, 0, 3, 0);
        return;
    }

    public TimelineFileGroup(String p1, java.util.List p2)
    {
        this.fieldName = p1;
        this.file = p2;
        return;
    }

    public synthetic TimelineFileGroup(String p2, java.util.List p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.module_api.bean.TimelineFileGroup copy$default(com.yunke.module_api.bean.TimelineFileGroup p0, String p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.fieldName;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.file;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.fieldName;
    }

    public final java.util.List component2()
    {
        return this.file;
    }

    public final com.yunke.module_api.bean.TimelineFileGroup copy(String p1, java.util.List p2)
    {
        this = new com.yunke.module_api.bean.TimelineFileGroup;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TimelineFileGroup)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.fieldName, ((com.yunke.module_api.bean.TimelineFileGroup) p5).fieldName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.file, ((com.yunke.module_api.bean.TimelineFileGroup) p5).file)) {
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

    public final String getFieldName()
    {
        return this.fieldName;
    }

    public final java.util.List getFile()
    {
        return this.file;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.fieldName;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        java.util.List v2_1 = this.file;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.fieldName;
        String v3_1 = this.file;
        StringBuilder v1_1 = new StringBuilder("TimelineFileGroup(fieldName=");
        v1_1.append(v0_0);
        v1_1.append(", file=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
