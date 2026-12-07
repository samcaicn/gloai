package com.yunke.module_api.bean;
public final class UploadCustomFileItem implements java.io.Serializable {
    private final String url;

    public UploadCustomFileItem()
    {
        this(0, 1, 0);
        return;
    }

    public UploadCustomFileItem(String p1)
    {
        this.url = p1;
        return;
    }

    public synthetic UploadCustomFileItem(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.UploadCustomFileItem copy$default(com.yunke.module_api.bean.UploadCustomFileItem p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.url;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.url;
    }

    public final com.yunke.module_api.bean.UploadCustomFileItem copy(String p1)
    {
        this = new com.yunke.module_api.bean.UploadCustomFileItem;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.UploadCustomFileItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.module_api.bean.UploadCustomFileItem) p4).url)) {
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

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        int v0_1 = this.url;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        return ee.i("UploadCustomFileItem(url=", this.url, ")");
    }
}
