package com.yunke.repository.model;
public final class ChunksListEntity implements java.io.Serializable {
    private java.util.List document_chunks;
    private java.util.List items;
    private int page;
    private int page_size;
    private int total;
    private int total_pages;

    public ChunksListEntity()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public ChunksListEntity(java.util.List p2, java.util.List p3, int p4, int p5, int p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "items");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "document_chunks");
        this.items = p2;
        this.document_chunks = p3;
        this.total = p4;
        this.page = p5;
        this.page_size = p6;
        this.total_pages = p7;
        return;
    }

    public synthetic ChunksListEntity(java.util.List p2, java.util.List p3, int p4, int p5, int p6, int p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = new java.util.ArrayList();
        }
        if ((p8 & 2) != 0) {
            p3 = new java.util.ArrayList();
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 1;
        }
        if ((p8 & 16) != 0) {
            p6 = 10;
        }
        java.util.ArrayList v4_1;
        java.util.ArrayList v6_1;
        int v9_3;
        com.yunke.repository.model.ChunksListEntity v5_1;
        int v8_2;
        java.util.ArrayList v7_1;
        com.yunke.repository.model.ChunksListEntity v3_1;
        if ((p8 & 32) == 0) {
            v9_3 = p7;
            v8_2 = p6;
            v6_1 = p4;
            v7_1 = p5;
            v4_1 = p2;
            v5_1 = p3;
            v3_1 = this;
        } else {
            v9_3 = 0;
            v7_1 = p5;
            v8_2 = p6;
            v5_1 = p3;
            v6_1 = p4;
            v3_1 = this;
            v4_1 = p2;
        }
        v3_1(v4_1, v5_1, v6_1, v7_1, v8_2, v9_3);
        return;
    }

    public static synthetic com.yunke.repository.model.ChunksListEntity copy$default(com.yunke.repository.model.ChunksListEntity p0, java.util.List p1, java.util.List p2, int p3, int p4, int p5, int p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.items;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.document_chunks;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.total;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.page;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.page_size;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.total_pages;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final java.util.List component1()
    {
        return this.items;
    }

    public final java.util.List component2()
    {
        return this.document_chunks;
    }

    public final int component3()
    {
        return this.total;
    }

    public final int component4()
    {
        return this.page;
    }

    public final int component5()
    {
        return this.page_size;
    }

    public final int component6()
    {
        return this.total_pages;
    }

    public final com.yunke.repository.model.ChunksListEntity copy(java.util.List p9, java.util.List p10, int p11, int p12, int p13, int p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "items");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "document_chunks");
        return new com.yunke.repository.model.ChunksListEntity(p9, p10, p11, p12, p13, p14);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.ChunksListEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.items, ((com.yunke.repository.model.ChunksListEntity) p5).items)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.document_chunks, ((com.yunke.repository.model.ChunksListEntity) p5).document_chunks)) {
                        if (this.total == ((com.yunke.repository.model.ChunksListEntity) p5).total) {
                            if (this.page == ((com.yunke.repository.model.ChunksListEntity) p5).page) {
                                if (this.page_size == ((com.yunke.repository.model.ChunksListEntity) p5).page_size) {
                                    if (this.total_pages == ((com.yunke.repository.model.ChunksListEntity) p5).total_pages) {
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

    public final java.util.List getDocument_chunks()
    {
        return this.document_chunks;
    }

    public final java.util.List getItems()
    {
        return this.items;
    }

    public final int getPage()
    {
        return this.page;
    }

    public final int getPage_size()
    {
        return this.page_size;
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
        return ((((((((((this.items.hashCode() * 31) + this.document_chunks.hashCode()) * 31) + Integer.hashCode(this.total)) * 31) + Integer.hashCode(this.page)) * 31) + Integer.hashCode(this.page_size)) * 31) + Integer.hashCode(this.total_pages));
    }

    public final void setDocument_chunks(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.document_chunks = p2;
        return;
    }

    public final void setItems(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.items = p2;
        return;
    }

    public final void setPage(int p1)
    {
        this.page = p1;
        return;
    }

    public final void setPage_size(int p1)
    {
        this.page_size = p1;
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
        String v0_0 = this.items;
        java.util.List v1 = this.document_chunks;
        int v2 = this.total;
        int v3 = this.page;
        int v4 = this.page_size;
        int v5 = this.total_pages;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("ChunksListEntity(items=");
        v6_1.append(v0_0);
        v6_1.append(", document_chunks=");
        v6_1.append(v1);
        v6_1.append(", total=");
        v6_1.append(v2);
        v6_1.append(", page=");
        v6_1.append(v3);
        v6_1.append(", page_size=");
        v6_1.append(v4);
        v6_1.append(", total_pages=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
