package com.yunke.repository.model;
public final class CompanyDatasetsListItemEntity implements java.io.Serializable {
    private String content_type;
    private String dataset_id;
    private String id;
    private String title;
    private String url;

    public CompanyDatasetsListItemEntity()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public CompanyDatasetsListItemEntity(String p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content_type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "dataset_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "url");
        this.content_type = p2;
        this.id = p3;
        this.dataset_id = p4;
        this.title = p5;
        this.url = p6;
        return;
    }

    public synthetic CompanyDatasetsListItemEntity(String p2, String p3, String p4, String p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = "";
        }
        if ((p7 & 2) != 0) {
            p3 = "";
        }
        if ((p7 & 4) != 0) {
            p4 = "";
        }
        if ((p7 & 8) != 0) {
            p5 = "";
        }
        String v7_2;
        if ((p7 & 16) == 0) {
            v7_2 = p6;
        } else {
            v7_2 = "";
        }
        this(p2, p3, p4, p5, v7_2);
        return;
    }

    public static synthetic com.yunke.repository.model.CompanyDatasetsListItemEntity copy$default(com.yunke.repository.model.CompanyDatasetsListItemEntity p0, String p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.content_type;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.id;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.dataset_id;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.title;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.url;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.content_type;
    }

    public final String component2()
    {
        return this.id;
    }

    public final String component3()
    {
        return this.dataset_id;
    }

    public final String component4()
    {
        return this.title;
    }

    public final String component5()
    {
        return this.url;
    }

    public final com.yunke.repository.model.CompanyDatasetsListItemEntity copy(String p8, String p9, String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "content_type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "dataset_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "url");
        return new com.yunke.repository.model.CompanyDatasetsListItemEntity(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.CompanyDatasetsListItemEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content_type, ((com.yunke.repository.model.CompanyDatasetsListItemEntity) p5).content_type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.CompanyDatasetsListItemEntity) p5).id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_id, ((com.yunke.repository.model.CompanyDatasetsListItemEntity) p5).dataset_id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.CompanyDatasetsListItemEntity) p5).title)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.repository.model.CompanyDatasetsListItemEntity) p5).url)) {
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
            return 1;
        }
    }

    public final String getContent_type()
    {
        return this.content_type;
    }

    public final String getDataset_id()
    {
        return this.dataset_id;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        return ((((((((this.content_type.hashCode() * 31) + this.id.hashCode()) * 31) + this.dataset_id.hashCode()) * 31) + this.title.hashCode()) * 31) + this.url.hashCode());
    }

    public final void setContent_type(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content_type = p2;
        return;
    }

    public final void setDataset_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.dataset_id = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setTitle(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.title = p2;
        return;
    }

    public final void setUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.url = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.content_type;
        String v1 = this.id;
        String v2 = this.dataset_id;
        String v3 = this.title;
        String v4 = this.url;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("CompanyDatasetsListItemEntity(content_type=");
        v5_1.append(v0_0);
        v5_1.append(", id=");
        v5_1.append(v1);
        v5_1.append(", dataset_id=");
        v5_1.append(v2);
        v5_1.append(", title=");
        v5_1.append(v3);
        v5_1.append(", url=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
