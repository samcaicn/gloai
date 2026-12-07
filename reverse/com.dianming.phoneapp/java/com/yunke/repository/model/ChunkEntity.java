package com.yunke.repository.model;
public final class ChunkEntity implements java.io.Serializable {
    private String chunk_index;
    private String content;
    private String created_at;
    private String dataset_id;
    private String document_id;
    private String id;
    private java.util.Map metadata;
    private String updated_at;
    private java.util.List vector;

    public ChunkEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public ChunkEntity(String p2, String p3, String p4, String p5, String p6, java.util.Map p7, java.util.List p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        this.id = p2;
        this.document_id = p3;
        this.chunk_index = p4;
        this.dataset_id = p5;
        this.content = p6;
        this.metadata = p7;
        this.vector = p8;
        this.created_at = p9;
        this.updated_at = p10;
        return;
    }

    public synthetic ChunkEntity(String p2, String p3, String p4, String p5, String p6, java.util.Map p7, java.util.List p8, String p9, String p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p2 = "";
        }
        if ((p11 & 2) != 0) {
            p3 = 0;
        }
        if ((p11 & 4) != 0) {
            p4 = 0;
        }
        if ((p11 & 8) != 0) {
            p5 = 0;
        }
        if ((p11 & 16) != 0) {
            p6 = 0;
        }
        if ((p11 & 32) != 0) {
            p7 = 0;
        }
        if ((p11 & 64) != 0) {
            p8 = 0;
        }
        if ((p11 & 128) != 0) {
            p9 = 0;
        }
        int v10_1;
        String v4_1;
        String v6_1;
        int v7_1;
        com.yunke.repository.model.ChunkEntity v3_1;
        int v8_1;
        int v9_1;
        int v12_6;
        com.yunke.repository.model.ChunkEntity v5_1;
        int v11_2;
        if ((p11 & 256) == 0) {
            v12_6 = p10;
            v11_2 = p9;
            v9_1 = p7;
            v10_1 = p8;
            v7_1 = p5;
            v8_1 = p6;
            v5_1 = p3;
            v6_1 = p4;
            v3_1 = this;
            v4_1 = p2;
        } else {
            v12_6 = 0;
            v10_1 = p8;
            v11_2 = p9;
            v8_1 = p6;
            v9_1 = p7;
            v6_1 = p4;
            v7_1 = p5;
            v4_1 = p2;
            v5_1 = p3;
            v3_1 = this;
        }
        v3_1(v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_2, v12_6);
        return;
    }

    public static synthetic com.yunke.repository.model.ChunkEntity copy$default(com.yunke.repository.model.ChunkEntity p0, String p1, String p2, String p3, String p4, String p5, java.util.Map p6, java.util.List p7, String p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.document_id;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.chunk_index;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.dataset_id;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.content;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.metadata;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.vector;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.created_at;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.updated_at;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.document_id;
    }

    public final String component3()
    {
        return this.chunk_index;
    }

    public final String component4()
    {
        return this.dataset_id;
    }

    public final String component5()
    {
        return this.content;
    }

    public final java.util.Map component6()
    {
        return this.metadata;
    }

    public final java.util.List component7()
    {
        return this.vector;
    }

    public final String component8()
    {
        return this.created_at;
    }

    public final String component9()
    {
        return this.updated_at;
    }

    public final com.yunke.repository.model.ChunkEntity copy(String p12, String p13, String p14, String p15, String p16, java.util.Map p17, java.util.List p18, String p19, String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "id");
        return new com.yunke.repository.model.ChunkEntity(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.ChunkEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.ChunkEntity) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.document_id, ((com.yunke.repository.model.ChunkEntity) p5).document_id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.chunk_index, ((com.yunke.repository.model.ChunkEntity) p5).chunk_index)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_id, ((com.yunke.repository.model.ChunkEntity) p5).dataset_id)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.ChunkEntity) p5).content)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((com.yunke.repository.model.ChunkEntity) p5).metadata)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.vector, ((com.yunke.repository.model.ChunkEntity) p5).vector)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.created_at, ((com.yunke.repository.model.ChunkEntity) p5).created_at)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.updated_at, ((com.yunke.repository.model.ChunkEntity) p5).updated_at)) {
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

    public final String getChunk_index()
    {
        return this.chunk_index;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getCreated_at()
    {
        return this.created_at;
    }

    public final String getDataset_id()
    {
        return this.dataset_id;
    }

    public final String getDocument_id()
    {
        return this.document_id;
    }

    public final String getId()
    {
        return this.id;
    }

    public final java.util.Map getMetadata()
    {
        return this.metadata;
    }

    public final String getUpdated_at()
    {
        return this.updated_at;
    }

    public final java.util.List getVector()
    {
        return this.vector;
    }

    public int hashCode()
    {
        String v1_14;
        int v0_8 = (this.id.hashCode() * 31);
        String v1_8 = this.document_id;
        int v2 = 0;
        if (v1_8 != null) {
            v1_14 = v1_8.hashCode();
        } else {
            v1_14 = 0;
        }
        String v1_1;
        int v0_2 = ((v0_8 + v1_14) * 31);
        String v1_0 = this.chunk_index;
        if (v1_0 != null) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        String v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        String v1_2 = this.dataset_id;
        if (v1_2 != null) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        String v1_5;
        int v0_7 = ((v0_4 + v1_3) * 31);
        String v1_4 = this.content;
        if (v1_4 != null) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        String v1_7;
        int v0_10 = ((v0_7 + v1_5) * 31);
        String v1_6 = this.metadata;
        if (v1_6 != null) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        String v1_10;
        int v0_12 = ((v0_10 + v1_7) * 31);
        String v1_9 = this.vector;
        if (v1_9 != null) {
            v1_10 = v1_9.hashCode();
        } else {
            v1_10 = 0;
        }
        String v1_12;
        int v0_14 = ((v0_12 + v1_10) * 31);
        String v1_11 = this.created_at;
        if (v1_11 != null) {
            v1_12 = v1_11.hashCode();
        } else {
            v1_12 = 0;
        }
        int v0_16 = ((v0_14 + v1_12) * 31);
        String v1_13 = this.updated_at;
        if (v1_13 != null) {
            v2 = v1_13.hashCode();
        }
        return (v0_16 + v2);
    }

    public final void setChunk_index(String p1)
    {
        this.chunk_index = p1;
        return;
    }

    public final void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public final void setCreated_at(String p1)
    {
        this.created_at = p1;
        return;
    }

    public final void setDataset_id(String p1)
    {
        this.dataset_id = p1;
        return;
    }

    public final void setDocument_id(String p1)
    {
        this.document_id = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setMetadata(java.util.Map p1)
    {
        this.metadata = p1;
        return;
    }

    public final void setUpdated_at(String p1)
    {
        this.updated_at = p1;
        return;
    }

    public final void setVector(java.util.List p1)
    {
        this.vector = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.document_id;
        String v2 = this.chunk_index;
        String v3 = this.dataset_id;
        String v4 = this.content;
        java.util.Map v5 = this.metadata;
        java.util.List v6 = this.vector;
        String v7 = this.created_at;
        String v8 = this.updated_at;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("ChunkEntity(id=");
        v9_0.append(v0_0);
        v9_0.append(", document_id=");
        v9_0.append(v1);
        v9_0.append(", chunk_index=");
        v9_0.append(v2);
        v9_0.append(", dataset_id=");
        v9_0.append(v3);
        v9_0.append(", content=");
        v9_0.append(v4);
        v9_0.append(", metadata=");
        v9_0.append(v5);
        v9_0.append(", vector=");
        v9_0.append(v6);
        v9_0.append(", created_at=");
        v9_0.append(v7);
        v9_0.append(", updated_at=");
        v9_0.append(v8);
        v9_0.append(")");
        return v9_0.toString();
    }
}
