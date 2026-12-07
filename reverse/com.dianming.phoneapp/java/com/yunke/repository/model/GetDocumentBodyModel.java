package com.yunke.repository.model;
public final class GetDocumentBodyModel implements java.io.Serializable {
    private String business_id;
    private String company_code;
    private String dataset_id;
    private String id;

    public GetDocumentBodyModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public GetDocumentBodyModel(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "dataset_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "id");
        this.business_id = p2;
        this.company_code = p3;
        this.dataset_id = p4;
        this.id = p5;
        return;
    }

    public synthetic GetDocumentBodyModel(String p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = "";
        }
        if ((p6 & 8) != 0) {
            p5 = "";
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.repository.model.GetDocumentBodyModel copy$default(com.yunke.repository.model.GetDocumentBodyModel p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.business_id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.company_code;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.dataset_id;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.id;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.business_id;
    }

    public final String component2()
    {
        return this.company_code;
    }

    public final String component3()
    {
        return this.dataset_id;
    }

    public final String component4()
    {
        return this.id;
    }

    public final com.yunke.repository.model.GetDocumentBodyModel copy(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "dataset_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "id");
        return new com.yunke.repository.model.GetDocumentBodyModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetDocumentBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.business_id, ((com.yunke.repository.model.GetDocumentBodyModel) p5).business_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.repository.model.GetDocumentBodyModel) p5).company_code)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_id, ((com.yunke.repository.model.GetDocumentBodyModel) p5).dataset_id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.GetDocumentBodyModel) p5).id)) {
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

    public final String getId()
    {
        return this.id;
    }

    public int hashCode()
    {
        int v0_5;
        int v0_0 = this.business_id;
        if (v0_0 != 0) {
            v0_5 = v0_0.hashCode();
        } else {
            v0_5 = 0;
        }
        return ((((((v0_5 * 31) + this.company_code.hashCode()) * 31) + this.dataset_id.hashCode()) * 31) + this.id.hashCode());
    }

    public final void setBusiness_id(String p1)
    {
        this.business_id = p1;
        return;
    }

    public final void setCompany_code(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.company_code = p2;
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

    public String toString()
    {
        String v0_0 = this.business_id;
        String v1 = this.company_code;
        String v2 = this.dataset_id;
        String v3 = this.id;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("GetDocumentBodyModel(business_id=");
        v4_1.append(v0_0);
        v4_1.append(", company_code=");
        v4_1.append(v1);
        v4_1.append(", dataset_id=");
        v4_1.append(v2);
        v4_1.append(", id=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
