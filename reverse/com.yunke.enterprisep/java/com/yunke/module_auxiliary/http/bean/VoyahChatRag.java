package com.yunke.module_auxiliary.http.bean;
public final class VoyahChatRag implements java.io.Serializable {
    private final boolean enable_rewrite;
    private final com.yunke.module_auxiliary.http.bean.VoyahChatFilterMetadata filter_metadata;

    public VoyahChatRag(boolean p2, com.yunke.module_auxiliary.http.bean.VoyahChatFilterMetadata p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "filter_metadata");
        this.enable_rewrite = p2;
        this.filter_metadata = p3;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.VoyahChatRag copy$default(com.yunke.module_auxiliary.http.bean.VoyahChatRag p0, boolean p1, com.yunke.module_auxiliary.http.bean.VoyahChatFilterMetadata p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.enable_rewrite;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.filter_metadata;
        }
        return p0.copy(p1, p2);
    }

    public final boolean component1()
    {
        return this.enable_rewrite;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahChatFilterMetadata component2()
    {
        return this.filter_metadata;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahChatRag copy(boolean p2, com.yunke.module_auxiliary.http.bean.VoyahChatFilterMetadata p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "filter_metadata");
        return new com.yunke.module_auxiliary.http.bean.VoyahChatRag(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.VoyahChatRag)) {
                if (this.enable_rewrite == ((com.yunke.module_auxiliary.http.bean.VoyahChatRag) p5).enable_rewrite) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.filter_metadata, ((com.yunke.module_auxiliary.http.bean.VoyahChatRag) p5).filter_metadata)) {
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

    public final boolean getEnable_rewrite()
    {
        return this.enable_rewrite;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahChatFilterMetadata getFilter_metadata()
    {
        return this.filter_metadata;
    }

    public int hashCode()
    {
        return (this.filter_metadata.hashCode() + (Boolean.hashCode(this.enable_rewrite) * 31));
    }

    public String toString()
    {
        String v0_0 = this.enable_rewrite;
        com.yunke.module_auxiliary.http.bean.VoyahChatFilterMetadata v1 = this.filter_metadata;
        StringBuilder v2_1 = new StringBuilder("VoyahChatRag(enable_rewrite=");
        v2_1.append(v0_0);
        v2_1.append(", filter_metadata=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
