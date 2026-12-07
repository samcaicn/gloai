package com.yunke.repository.model;
public final class ListDocumentsBodyModel implements java.io.Serializable {
    private String business_id;
    private String company_code;
    private String dataset_id;
    private Integer limit;
    private Integer offset;
    private Integer page;
    private Integer page_size;

    public ListDocumentsBodyModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public ListDocumentsBodyModel(String p1, String p2, String p3, Integer p4, Integer p5, Integer p6, Integer p7)
    {
        this.business_id = p1;
        this.dataset_id = p2;
        this.company_code = p3;
        this.page = p4;
        this.limit = p5;
        this.page_size = p6;
        this.offset = p7;
        return;
    }

    public synthetic ListDocumentsBodyModel(String p2, String p3, String p4, Integer p5, Integer p6, Integer p7, Integer p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p2 = 0;
        }
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        Integer v9_2;
        if ((p9 & 64) == 0) {
            v9_2 = p8;
        } else {
            v9_2 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, v9_2);
        return;
    }

    public static synthetic com.yunke.repository.model.ListDocumentsBodyModel copy$default(com.yunke.repository.model.ListDocumentsBodyModel p0, String p1, String p2, String p3, Integer p4, Integer p5, Integer p6, Integer p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.business_id;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.dataset_id;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.company_code;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.page;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.limit;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.page_size;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.offset;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.business_id;
    }

    public final String component2()
    {
        return this.dataset_id;
    }

    public final String component3()
    {
        return this.company_code;
    }

    public final Integer component4()
    {
        return this.page;
    }

    public final Integer component5()
    {
        return this.limit;
    }

    public final Integer component6()
    {
        return this.page_size;
    }

    public final Integer component7()
    {
        return this.offset;
    }

    public final com.yunke.repository.model.ListDocumentsBodyModel copy(String p9, String p10, String p11, Integer p12, Integer p13, Integer p14, Integer p15)
    {
        return new com.yunke.repository.model.ListDocumentsBodyModel(p9, p10, p11, p12, p13, p14, p15);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.ListDocumentsBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.business_id, ((com.yunke.repository.model.ListDocumentsBodyModel) p5).business_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_id, ((com.yunke.repository.model.ListDocumentsBodyModel) p5).dataset_id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.repository.model.ListDocumentsBodyModel) p5).company_code)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.page, ((com.yunke.repository.model.ListDocumentsBodyModel) p5).page)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.limit, ((com.yunke.repository.model.ListDocumentsBodyModel) p5).limit)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.page_size, ((com.yunke.repository.model.ListDocumentsBodyModel) p5).page_size)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.offset, ((com.yunke.repository.model.ListDocumentsBodyModel) p5).offset)) {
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

    public final Integer getLimit()
    {
        return this.limit;
    }

    public final Integer getOffset()
    {
        return this.offset;
    }

    public final Integer getPage()
    {
        return this.page;
    }

    public final Integer getPage_size()
    {
        return this.page_size;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.business_id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        Integer v2_0;
        int v0_13 = (v0_9 * 31);
        Integer v2_10 = this.dataset_id;
        if (v2_10 != null) {
            v2_0 = v2_10.hashCode();
        } else {
            v2_0 = 0;
        }
        Integer v2_2;
        int v0_2 = ((v0_13 + v2_0) * 31);
        Integer v2_1 = this.company_code;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        Integer v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        Integer v2_3 = this.page;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        Integer v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        Integer v2_5 = this.limit;
        if (v2_5 != null) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        Integer v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        Integer v2_7 = this.page_size;
        if (v2_7 != null) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v0_11 = ((v0_8 + v2_8) * 31);
        Integer v2_9 = this.offset;
        if (v2_9 != null) {
            v1 = v2_9.hashCode();
        }
        return (v0_11 + v1);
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

    public final void setLimit(Integer p1)
    {
        this.limit = p1;
        return;
    }

    public final void setOffset(Integer p1)
    {
        this.offset = p1;
        return;
    }

    public final void setPage(Integer p1)
    {
        this.page = p1;
        return;
    }

    public final void setPage_size(Integer p1)
    {
        this.page_size = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.business_id;
        String v1 = this.dataset_id;
        String v2 = this.company_code;
        Integer v3 = this.page;
        Integer v4 = this.limit;
        Integer v5 = this.page_size;
        Integer v6 = this.offset;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("ListDocumentsBodyModel(business_id=");
        v7_1.append(v0_0);
        v7_1.append(", dataset_id=");
        v7_1.append(v1);
        v7_1.append(", company_code=");
        v7_1.append(v2);
        v7_1.append(", page=");
        v7_1.append(v3);
        v7_1.append(", limit=");
        v7_1.append(v4);
        v7_1.append(", page_size=");
        v7_1.append(v5);
        v7_1.append(", offset=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
