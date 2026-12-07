package com.yunke.module_api.bean;
public final class UploadCustomFileData implements java.io.Serializable {
    private final java.util.List successList;

    public UploadCustomFileData()
    {
        this(0, 1, 0);
        return;
    }

    public UploadCustomFileData(java.util.List p1)
    {
        this.successList = p1;
        return;
    }

    public synthetic UploadCustomFileData(java.util.List p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.UploadCustomFileData copy$default(com.yunke.module_api.bean.UploadCustomFileData p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.successList;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.successList;
    }

    public final com.yunke.module_api.bean.UploadCustomFileData copy(java.util.List p1)
    {
        this = new com.yunke.module_api.bean.UploadCustomFileData;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.UploadCustomFileData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.successList, ((com.yunke.module_api.bean.UploadCustomFileData) p4).successList)) {
                    return 1;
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

    public final java.util.List getSuccessList()
    {
        return this.successList;
    }

    public int hashCode()
    {
        int v0_1 = this.successList;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.successList;
        StringBuilder v0_1 = new StringBuilder("UploadCustomFileData(successList=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
