package com.yunke.repository.model;
public final class ListChunksBodyModel implements java.io.Serializable {
    private String business_id;
    private String company_code;
    private String dataset_id;
    private String document_id;
    private Integer limit;
    private Integer offset;
    private Integer page;
    private Integer page_size;

    public ListChunksBodyModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public ListChunksBodyModel(String p1, String p2, String p3, String p4, Integer p5, Integer p6, Integer p7, Integer p8)
    {
        this.business_id = p1;
        this.document_id = p2;
        this.dataset_id = p3;
        this.company_code = p4;
        this.page = p5;
        this.limit = p6;
        this.page_size = p7;
        this.offset = p8;
        return;
    }

    public synthetic ListChunksBodyModel(String p2, String p3, String p4, String p5, Integer p6, Integer p7, Integer p8, Integer p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = 0;
        }
        if ((p10 & 2) != 0) {
            p3 = 0;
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
        Integer v10_2;
        if ((p10 & 128) == 0) {
            v10_2 = p9;
        } else {
            v10_2 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, v10_2);
        return;
    }

    public static synthetic com.yunke.repository.model.ListChunksBodyModel copy$default(com.yunke.repository.model.ListChunksBodyModel p0, String p1, String p2, String p3, String p4, Integer p5, Integer p6, Integer p7, Integer p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.business_id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.document_id;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.dataset_id;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.company_code;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.page;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.limit;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.page_size;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.offset;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.business_id;
    }

    public final String component2()
    {
        return this.document_id;
    }

    public final String component3()
    {
        return this.dataset_id;
    }

    public final String component4()
    {
        return this.company_code;
    }

    public final Integer component5()
    {
        return this.page;
    }

    public final Integer component6()
    {
        return this.limit;
    }

    public final Integer component7()
    {
        return this.page_size;
    }

    public final Integer component8()
    {
        return this.offset;
    }

    public final com.yunke.repository.model.ListChunksBodyModel copy(String p10, String p11, String p12, String p13, Integer p14, Integer p15, Integer p16, Integer p17)
    {
        return new com.yunke.repository.model.ListChunksBodyModel(p10, p11, p12, p13, p14, p15, p16, p17);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.ListChunksBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.business_id, ((com.yunke.repository.model.ListChunksBodyModel) p5).business_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.document_id, ((com.yunke.repository.model.ListChunksBodyModel) p5).document_id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_id, ((com.yunke.repository.model.ListChunksBodyModel) p5).dataset_id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.repository.model.ListChunksBodyModel) p5).company_code)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.page, ((com.yunke.repository.model.ListChunksBodyModel) p5).page)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.limit, ((com.yunke.repository.model.ListChunksBodyModel) p5).limit)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.page_size, ((com.yunke.repository.model.ListChunksBodyModel) p5).page_size)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.offset, ((com.yunke.repository.model.ListChunksBodyModel) p5).offset)) {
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

    public final String getDocument_id()
    {
        return this.document_id;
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
        int v0_15 = (v0_9 * 31);
        Integer v2_12 = this.document_id;
        if (v2_12 != null) {
            v2_0 = v2_12.hashCode();
        } else {
            v2_0 = 0;
        }
        Integer v2_2;
        int v0_2 = ((v0_15 + v2_0) * 31);
        Integer v2_1 = this.dataset_id;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        Integer v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        Integer v2_3 = this.company_code;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        Integer v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        Integer v2_5 = this.page;
        if (v2_5 != null) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        Integer v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        Integer v2_7 = this.limit;
        if (v2_7 != null) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        Integer v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        Integer v2_9 = this.page_size;
        if (v2_9 != null) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v0_13 = ((v0_11 + v2_10) * 31);
        Integer v2_11 = this.offset;
        if (v2_11 != null) {
            v1 = v2_11.hashCode();
        }
        return (v0_13 + v1);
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

    public final void setDocument_id(String p1)
    {
        this.document_id = p1;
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
        String v1 = this.document_id;
        String v2 = this.dataset_id;
        String v3 = this.company_code;
        Integer v4 = this.page;
        Integer v5 = this.limit;
        Integer v6 = this.page_size;
        Integer v7 = this.offset;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("ListChunksBodyModel(business_id=");
        v8_1.append(v0_0);
        v8_1.append(", document_id=");
        v8_1.append(v1);
        v8_1.append(", dataset_id=");
        v8_1.append(v2);
        v8_1.append(", company_code=");
        v8_1.append(v3);
        v8_1.append(", page=");
        v8_1.append(v4);
        v8_1.append(", limit=");
        v8_1.append(v5);
        v8_1.append(", page_size=");
        v8_1.append(v6);
        v8_1.append(", offset=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }
}
