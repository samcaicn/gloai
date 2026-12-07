package com.yunke.repository.model;
public final class GetChunkBodyModel implements java.io.Serializable {
    private String business_id;
    private String chunk_id;

    public GetChunkBodyModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public GetChunkBodyModel(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "chunk_id");
        this.business_id = p2;
        this.chunk_id = p3;
        return;
    }

    public synthetic GetChunkBodyModel(String p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.repository.model.GetChunkBodyModel copy$default(com.yunke.repository.model.GetChunkBodyModel p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.business_id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.chunk_id;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.business_id;
    }

    public final String component2()
    {
        return this.chunk_id;
    }

    public final com.yunke.repository.model.GetChunkBodyModel copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "chunk_id");
        return new com.yunke.repository.model.GetChunkBodyModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetChunkBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.business_id, ((com.yunke.repository.model.GetChunkBodyModel) p5).business_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.chunk_id, ((com.yunke.repository.model.GetChunkBodyModel) p5).chunk_id)) {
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

    public final String getBusiness_id()
    {
        return this.business_id;
    }

    public final String getChunk_id()
    {
        return this.chunk_id;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.business_id;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return ((v0_1 * 31) + this.chunk_id.hashCode());
    }

    public final void setBusiness_id(String p1)
    {
        this.business_id = p1;
        return;
    }

    public final void setChunk_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.chunk_id = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.business_id;
        String v1 = this.chunk_id;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("GetChunkBodyModel(business_id=");
        v2_1.append(v0_0);
        v2_1.append(", chunk_id=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
