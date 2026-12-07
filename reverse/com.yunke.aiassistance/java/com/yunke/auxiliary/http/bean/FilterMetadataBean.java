package com.yunke.auxiliary.http.bean;
public final class FilterMetadataBean implements java.io.Serializable {
    private final com.google.gson.JsonElement dataset_id;

    public FilterMetadataBean(com.google.gson.JsonElement p1)
    {
        this.dataset_id = p1;
        return;
    }

    public static synthetic com.yunke.auxiliary.http.bean.FilterMetadataBean copy$default(com.yunke.auxiliary.http.bean.FilterMetadataBean p0, com.google.gson.JsonElement p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.dataset_id;
        }
        return p0.copy(p1);
    }

    public final com.google.gson.JsonElement component1()
    {
        return this.dataset_id;
    }

    public final com.yunke.auxiliary.http.bean.FilterMetadataBean copy(com.google.gson.JsonElement p2)
    {
        return new com.yunke.auxiliary.http.bean.FilterMetadataBean(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.auxiliary.http.bean.FilterMetadataBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_id, ((com.yunke.auxiliary.http.bean.FilterMetadataBean) p4).dataset_id)) {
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

    public final com.google.gson.JsonElement getDataset_id()
    {
        return this.dataset_id;
    }

    public int hashCode()
    {
        int v0_0 = this.dataset_id;
        if (v0_0 != 0) {
            return v0_0.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        return new StringBuilder("FilterMetadataBean(dataset_id=").append(this.dataset_id).append(")").toString();
    }
}
