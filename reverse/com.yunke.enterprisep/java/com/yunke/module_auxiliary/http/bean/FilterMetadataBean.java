package com.yunke.module_auxiliary.http.bean;
public final class FilterMetadataBean implements java.io.Serializable {
    private final String dataset_id;

    public FilterMetadataBean(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dataset_id");
        this.dataset_id = p2;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.FilterMetadataBean copy$default(com.yunke.module_auxiliary.http.bean.FilterMetadataBean p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.dataset_id;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.dataset_id;
    }

    public final com.yunke.module_auxiliary.http.bean.FilterMetadataBean copy(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dataset_id");
        return new com.yunke.module_auxiliary.http.bean.FilterMetadataBean(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_auxiliary.http.bean.FilterMetadataBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_id, ((com.yunke.module_auxiliary.http.bean.FilterMetadataBean) p4).dataset_id)) {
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

    public final String getDataset_id()
    {
        return this.dataset_id;
    }

    public int hashCode()
    {
        return this.dataset_id.hashCode();
    }

    public String toString()
    {
        return g.k("FilterMetadataBean(dataset_id=", this.dataset_id, ")");
    }
}
