package com.yunke.repository.model;
public final class CompanyDatasetsListEntity implements java.io.Serializable {
    private java.util.List documents;
    private int limit;
    private int offset;
    private int total;
    private int total_pages;

    public CompanyDatasetsListEntity()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public CompanyDatasetsListEntity(java.util.List p2, int p3, int p4, int p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "documents");
        this.documents = p2;
        this.total = p3;
        this.offset = p4;
        this.limit = p5;
        this.total_pages = p6;
        return;
    }

    public synthetic CompanyDatasetsListEntity(java.util.List p2, int p3, int p4, int p5, int p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = new java.util.ArrayList();
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 1;
        }
        if ((p7 & 8) != 0) {
            p5 = 10;
        }
        com.yunke.repository.model.CompanyDatasetsListEntity v5_1;
        com.yunke.repository.model.CompanyDatasetsListEntity v3_1;
        int v8_2;
        java.util.ArrayList v6_1;
        int v7_2;
        java.util.ArrayList v4_1;
        if ((p7 & 16) == 0) {
            v8_2 = p6;
            v7_2 = p5;
            v5_1 = p3;
            v6_1 = p4;
            v3_1 = this;
            v4_1 = p2;
        } else {
            v8_2 = 0;
            v6_1 = p4;
            v7_2 = p5;
            v4_1 = p2;
            v5_1 = p3;
            v3_1 = this;
        }
        v3_1(v4_1, v5_1, v6_1, v7_2, v8_2);
        return;
    }

    public static synthetic com.yunke.repository.model.CompanyDatasetsListEntity copy$default(com.yunke.repository.model.CompanyDatasetsListEntity p0, java.util.List p1, int p2, int p3, int p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.documents;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.total;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.offset;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.limit;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.total_pages;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final java.util.List component1()
    {
        return this.documents;
    }

    public final int component2()
    {
        return this.total;
    }

    public final int component3()
    {
        return this.offset;
    }

    public final int component4()
    {
        return this.limit;
    }

    public final int component5()
    {
        return this.total_pages;
    }

    public final com.yunke.repository.model.CompanyDatasetsListEntity copy(java.util.List p8, int p9, int p10, int p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "documents");
        return new com.yunke.repository.model.CompanyDatasetsListEntity(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.CompanyDatasetsListEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.documents, ((com.yunke.repository.model.CompanyDatasetsListEntity) p5).documents)) {
                    if (this.total == ((com.yunke.repository.model.CompanyDatasetsListEntity) p5).total) {
                        if (this.offset == ((com.yunke.repository.model.CompanyDatasetsListEntity) p5).offset) {
                            if (this.limit == ((com.yunke.repository.model.CompanyDatasetsListEntity) p5).limit) {
                                if (this.total_pages == ((com.yunke.repository.model.CompanyDatasetsListEntity) p5).total_pages) {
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

    public final java.util.List getDocuments()
    {
        return this.documents;
    }

    public final int getLimit()
    {
        return this.limit;
    }

    public final int getOffset()
    {
        return this.offset;
    }

    public final int getTotal()
    {
        return this.total;
    }

    public final int getTotal_pages()
    {
        return this.total_pages;
    }

    public int hashCode()
    {
        return ((((((((this.documents.hashCode() * 31) + Integer.hashCode(this.total)) * 31) + Integer.hashCode(this.offset)) * 31) + Integer.hashCode(this.limit)) * 31) + Integer.hashCode(this.total_pages));
    }

    public final void setDocuments(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.documents = p2;
        return;
    }

    public final void setLimit(int p1)
    {
        this.limit = p1;
        return;
    }

    public final void setOffset(int p1)
    {
        this.offset = p1;
        return;
    }

    public final void setTotal(int p1)
    {
        this.total = p1;
        return;
    }

    public final void setTotal_pages(int p1)
    {
        this.total_pages = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.documents;
        int v1 = this.total;
        int v2 = this.offset;
        int v3 = this.limit;
        int v4 = this.total_pages;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("CompanyDatasetsListEntity(documents=");
        v5_1.append(v0_0);
        v5_1.append(", total=");
        v5_1.append(v1);
        v5_1.append(", offset=");
        v5_1.append(v2);
        v5_1.append(", limit=");
        v5_1.append(v3);
        v5_1.append(", total_pages=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
