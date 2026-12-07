package com.yunke.repository.model;
public final class CreateDocumentByUrlBodyModel implements java.io.Serializable {
    private String business_id;
    private String company_code;
    private String dataset_id;
    private String description;
    private String name;
    private String url;

    public CreateDocumentByUrlBodyModel()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public CreateDocumentByUrlBodyModel(String p2, String p3, String p4, String p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        this.business_id = p2;
        this.url = p3;
        this.dataset_id = p4;
        this.company_code = p5;
        this.name = p6;
        this.description = p7;
        return;
    }

    public synthetic CreateDocumentByUrlBodyModel(String p2, String p3, String p4, String p5, String p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = "";
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        String v8_2;
        if ((p8 & 32) == 0) {
            v8_2 = p7;
        } else {
            v8_2 = 0;
        }
        this(p2, p3, p4, p5, p6, v8_2);
        return;
    }

    public static synthetic com.yunke.repository.model.CreateDocumentByUrlBodyModel copy$default(com.yunke.repository.model.CreateDocumentByUrlBodyModel p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.business_id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.url;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.dataset_id;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.company_code;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.name;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.description;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.business_id;
    }

    public final String component2()
    {
        return this.url;
    }

    public final String component3()
    {
        return this.dataset_id;
    }

    public final String component4()
    {
        return this.company_code;
    }

    public final String component5()
    {
        return this.name;
    }

    public final String component6()
    {
        return this.description;
    }

    public final com.yunke.repository.model.CreateDocumentByUrlBodyModel copy(String p9, String p10, String p11, String p12, String p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "url");
        return new com.yunke.repository.model.CreateDocumentByUrlBodyModel(p9, p10, p11, p12, p13, p14);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.CreateDocumentByUrlBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.business_id, ((com.yunke.repository.model.CreateDocumentByUrlBodyModel) p5).business_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.repository.model.CreateDocumentByUrlBodyModel) p5).url)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_id, ((com.yunke.repository.model.CreateDocumentByUrlBodyModel) p5).dataset_id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.repository.model.CreateDocumentByUrlBodyModel) p5).company_code)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.CreateDocumentByUrlBodyModel) p5).name)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.repository.model.CreateDocumentByUrlBodyModel) p5).description)) {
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
            return 1;
        }
    }

    public final String getBusiness_id()
    {
        return this.business_id;
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getDataset_id()
    {
        return this.dataset_id;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.business_id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        String v2_1;
        int v0_2 = (((v0_10 * 31) + this.url.hashCode()) * 31);
        String v2_0 = this.dataset_id;
        if (v2_0 != null) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        String v2_3;
        int v0_4 = ((v0_2 + v2_1) * 31);
        String v2_2 = this.company_code;
        if (v2_2 != null) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        String v2_5;
        int v0_6 = ((v0_4 + v2_3) * 31);
        String v2_4 = this.name;
        if (v2_4 != null) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v0_8 = ((v0_6 + v2_5) * 31);
        String v2_6 = this.description;
        if (v2_6 != null) {
            v1 = v2_6.hashCode();
        }
        return (v0_8 + v1);
    }

    public final void setBusiness_id(String p1)
    {
        this.business_id = p1;
        return;
    }

    public final void setCompany_code(String p1)
    {
        this.company_code = p1;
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

    public final void setName(String p1)
    {
        this.name = p1;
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
        String v0_0 = this.business_id;
        String v1 = this.url;
        String v2 = this.dataset_id;
        String v3 = this.company_code;
        String v4 = this.name;
        String v5 = this.description;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("CreateDocumentByUrlBodyModel(business_id=");
        v6_1.append(v0_0);
        v6_1.append(", url=");
        v6_1.append(v1);
        v6_1.append(", dataset_id=");
        v6_1.append(v2);
        v6_1.append(", company_code=");
        v6_1.append(v3);
        v6_1.append(", name=");
        v6_1.append(v4);
        v6_1.append(", description=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
