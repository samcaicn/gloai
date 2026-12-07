package com.yunke.repository.model;
public final class DocumentEntity implements java.io.Serializable {
    private String created_at;
    private String dataset_id;
    private String description;
    private String id;
    private String status;
    private String title;
    private String updated_at;
    private String url;

    public DocumentEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public DocumentEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        this.id = p2;
        this.title = p3;
        this.description = p4;
        this.url = p5;
        this.dataset_id = p6;
        this.status = p7;
        this.created_at = p8;
        this.updated_at = p9;
        return;
    }

    public synthetic DocumentEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = "";
        }
        if ((p10 & 2) != 0) {
            p3 = "";
        }
        if ((p10 & 4) != 0) {
            p4 = 0;
        }
        if ((p10 & 8) != 0) {
            p5 = 0;
        }
        if ((p10 & 16) != 0) {
            p6 = 0;
        }
        if ((p10 & 32) != 0) {
            p7 = 0;
        }
        if ((p10 & 64) != 0) {
            p8 = 0;
        }
        String v10_2;
        if ((p10 & 128) == 0) {
            v10_2 = p9;
        } else {
            v10_2 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, v10_2);
        return;
    }

    public static synthetic com.yunke.repository.model.DocumentEntity copy$default(com.yunke.repository.model.DocumentEntity p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.title;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.description;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.url;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.dataset_id;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.status;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.created_at;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.updated_at;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.title;
    }

    public final String component3()
    {
        return this.description;
    }

    public final String component4()
    {
        return this.url;
    }

    public final String component5()
    {
        return this.dataset_id;
    }

    public final String component6()
    {
        return this.status;
    }

    public final String component7()
    {
        return this.created_at;
    }

    public final String component8()
    {
        return this.updated_at;
    }

    public final com.yunke.repository.model.DocumentEntity copy(String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "title");
        return new com.yunke.repository.model.DocumentEntity(p11, p12, p13, p14, p15, p16, p17, p18);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.DocumentEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.DocumentEntity) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.DocumentEntity) p5).title)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.repository.model.DocumentEntity) p5).description)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.repository.model.DocumentEntity) p5).url)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_id, ((com.yunke.repository.model.DocumentEntity) p5).dataset_id)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.repository.model.DocumentEntity) p5).status)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.created_at, ((com.yunke.repository.model.DocumentEntity) p5).created_at)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updated_at, ((com.yunke.repository.model.DocumentEntity) p5).updated_at)) {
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
            return 1;
        }
    }

    public final String getCreated_at()
    {
        return this.created_at;
    }

    public final String getDataset_id()
    {
        return this.dataset_id;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final String getUpdated_at()
    {
        return this.updated_at;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        String v1_0;
        int v0_15 = (((this.id.hashCode() * 31) + this.title.hashCode()) * 31);
        String v1_12 = this.description;
        int v2 = 0;
        if (v1_12 != null) {
            v1_0 = v1_12.hashCode();
        } else {
            v1_0 = 0;
        }
        String v1_2;
        int v0_2 = ((v0_15 + v1_0) * 31);
        String v1_1 = this.url;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        String v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        String v1_3 = this.dataset_id;
        if (v1_3 != null) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        String v1_6;
        int v0_8 = ((v0_5 + v1_4) * 31);
        String v1_5 = this.status;
        if (v1_5 != null) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        String v1_9;
        int v0_10 = ((v0_8 + v1_6) * 31);
        String v1_7 = this.created_at;
        if (v1_7 != null) {
            v1_9 = v1_7.hashCode();
        } else {
            v1_9 = 0;
        }
        int v0_12 = ((v0_10 + v1_9) * 31);
        String v1_10 = this.updated_at;
        if (v1_10 != null) {
            v2 = v1_10.hashCode();
        }
        return (v0_12 + v2);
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

    public final void setDescription(String p1)
    {
        this.description = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setStatus(String p1)
    {
        this.status = p1;
        return;
    }

    public final void setTitle(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.title = p2;
        return;
    }

    public final void setUpdated_at(String p1)
    {
        this.updated_at = p1;
        return;
    }

    public final void setUrl(String p1)
    {
        this.url = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.title;
        String v2 = this.description;
        String v3 = this.url;
        String v4 = this.dataset_id;
        String v5 = this.status;
        String v6 = this.created_at;
        String v7 = this.updated_at;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("DocumentEntity(id=");
        v8_1.append(v0_0);
        v8_1.append(", title=");
        v8_1.append(v1);
        v8_1.append(", description=");
        v8_1.append(v2);
        v8_1.append(", url=");
        v8_1.append(v3);
        v8_1.append(", dataset_id=");
        v8_1.append(v4);
        v8_1.append(", status=");
        v8_1.append(v5);
        v8_1.append(", created_at=");
        v8_1.append(v6);
        v8_1.append(", updated_at=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }
}
