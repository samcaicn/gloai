package com.yunke.module_api.bean;
public final class BaiRongSupportCacheEntry {
    private final com.yunke.lib_http.bean.ResultBean result;
    private final long timestamp;

    public BaiRongSupportCacheEntry(com.yunke.lib_http.bean.ResultBean p1, long p2)
    {
        p1.getClass();
        this.result = p1;
        this.timestamp = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.BaiRongSupportCacheEntry copy$default(com.yunke.module_api.bean.BaiRongSupportCacheEntry p0, com.yunke.lib_http.bean.ResultBean p1, long p2, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.result;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.timestamp;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.lib_http.bean.ResultBean component1()
    {
        return this.result;
    }

    public final long component2()
    {
        return this.timestamp;
    }

    public final com.yunke.module_api.bean.BaiRongSupportCacheEntry copy(com.yunke.lib_http.bean.ResultBean p1, long p2)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.BaiRongSupportCacheEntry;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.module_api.bean.BaiRongSupportCacheEntry)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.result, ((com.yunke.module_api.bean.BaiRongSupportCacheEntry) p6).result)) {
                    if (this.timestamp == ((com.yunke.module_api.bean.BaiRongSupportCacheEntry) p6).timestamp) {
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

    public final com.yunke.lib_http.bean.ResultBean getResult()
    {
        return this.result;
    }

    public final long getTimestamp()
    {
        return this.timestamp;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.timestamp) + (this.result.hashCode() * 31));
    }

    public String toString()
    {
        String v0_0 = this.result;
        long v1 = this.timestamp;
        String v4_2 = new StringBuilder;
        v4_2("BaiRongSupportCacheEntry(result=");
        v4_2.append(v0_0);
        v4_2.append(", timestamp=");
        v4_2.append(v1);
        v4_2.append(")");
        return v4_2.toString();
    }
}
