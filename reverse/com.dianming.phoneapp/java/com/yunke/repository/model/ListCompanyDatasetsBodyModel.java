package com.yunke.repository.model;
public final class ListCompanyDatasetsBodyModel implements java.io.Serializable {
    private String business_id;
    private String company_code;
    private Integer limit;
    private Integer offset;
    private Integer page;
    private Integer page_size;

    public ListCompanyDatasetsBodyModel()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public ListCompanyDatasetsBodyModel(String p1, String p2, Integer p3, Integer p4, Integer p5, Integer p6)
    {
        this.business_id = p1;
        this.company_code = p2;
        this.page = p3;
        this.page_size = p4;
        this.limit = p5;
        this.offset = p6;
        return;
    }

    public synthetic ListCompanyDatasetsBodyModel(String p2, String p3, Integer p4, Integer p5, Integer p6, Integer p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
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
        Integer v8_2;
        if ((p8 & 32) == 0) {
            v8_2 = p7;
        } else {
            v8_2 = 0;
        }
        this(p2, p3, p4, p5, p6, v8_2);
        return;
    }

    public static synthetic com.yunke.repository.model.ListCompanyDatasetsBodyModel copy$default(com.yunke.repository.model.ListCompanyDatasetsBodyModel p0, String p1, String p2, Integer p3, Integer p4, Integer p5, Integer p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.business_id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.company_code;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.page;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.page_size;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.limit;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.offset;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.business_id;
    }

    public final String component2()
    {
        return this.company_code;
    }

    public final Integer component3()
    {
        return this.page;
    }

    public final Integer component4()
    {
        return this.page_size;
    }

    public final Integer component5()
    {
        return this.limit;
    }

    public final Integer component6()
    {
        return this.offset;
    }

    public final com.yunke.repository.model.ListCompanyDatasetsBodyModel copy(String p8, String p9, Integer p10, Integer p11, Integer p12, Integer p13)
    {
        return new com.yunke.repository.model.ListCompanyDatasetsBodyModel(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.ListCompanyDatasetsBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.business_id, ((com.yunke.repository.model.ListCompanyDatasetsBodyModel) p5).business_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.repository.model.ListCompanyDatasetsBodyModel) p5).company_code)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.page, ((com.yunke.repository.model.ListCompanyDatasetsBodyModel) p5).page)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.page_size, ((com.yunke.repository.model.ListCompanyDatasetsBodyModel) p5).page_size)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.limit, ((com.yunke.repository.model.ListCompanyDatasetsBodyModel) p5).limit)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.offset, ((com.yunke.repository.model.ListCompanyDatasetsBodyModel) p5).offset)) {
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
        int v0_10;
        int v0_0 = this.business_id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        Integer v2_0;
        int v0_11 = (v0_10 * 31);
        Integer v2_8 = this.company_code;
        if (v2_8 != null) {
            v2_0 = v2_8.hashCode();
        } else {
            v2_0 = 0;
        }
        Integer v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        Integer v2_1 = this.page;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        Integer v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        Integer v2_3 = this.page_size;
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
        int v0_8 = ((v0_6 + v2_6) * 31);
        Integer v2_7 = this.offset;
        if (v2_7 != null) {
            v1 = v2_7.hashCode();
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
        String v1 = this.company_code;
        Integer v2 = this.page;
        Integer v3 = this.page_size;
        Integer v4 = this.limit;
        Integer v5 = this.offset;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("ListCompanyDatasetsBodyModel(business_id=");
        v6_1.append(v0_0);
        v6_1.append(", company_code=");
        v6_1.append(v1);
        v6_1.append(", page=");
        v6_1.append(v2);
        v6_1.append(", page_size=");
        v6_1.append(v3);
        v6_1.append(", limit=");
        v6_1.append(v4);
        v6_1.append(", offset=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
