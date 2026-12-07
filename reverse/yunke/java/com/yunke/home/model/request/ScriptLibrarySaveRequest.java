package com.yunke.home.model.request;
public final class ScriptLibrarySaveRequest {
    private final Integer categoryId;
    private final String content;
    private final Long goodsId;
    private final Long id;
    private final String title;

    public ScriptLibrarySaveRequest(Long p2, String p3, Integer p4, String p5, Long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "content");
        this.id = p2;
        this.title = p3;
        this.categoryId = p4;
        this.content = p5;
        this.goodsId = p6;
        return;
    }

    public synthetic ScriptLibrarySaveRequest(Long p2, String p3, Integer p4, String p5, Long p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.home.model.request.ScriptLibrarySaveRequest copy$default(com.yunke.home.model.request.ScriptLibrarySaveRequest p0, Long p1, String p2, Integer p3, String p4, Long p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.title;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.categoryId;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.content;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.goodsId;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final Long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.title;
    }

    public final Integer component3()
    {
        return this.categoryId;
    }

    public final String component4()
    {
        return this.content;
    }

    public final Long component5()
    {
        return this.goodsId;
    }

    public final com.yunke.home.model.request.ScriptLibrarySaveRequest copy(Long p7, String p8, Integer p9, String p10, Long p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "content");
        return new com.yunke.home.model.request.ScriptLibrarySaveRequest(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.ScriptLibrarySaveRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.request.ScriptLibrarySaveRequest) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.home.model.request.ScriptLibrarySaveRequest) p5).title)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.categoryId, ((com.yunke.home.model.request.ScriptLibrarySaveRequest) p5).categoryId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.home.model.request.ScriptLibrarySaveRequest) p5).content)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.goodsId, ((com.yunke.home.model.request.ScriptLibrarySaveRequest) p5).goodsId)) {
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

    public final Integer getCategoryId()
    {
        return this.categoryId;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final Long getGoodsId()
    {
        return this.goodsId;
    }

    public final Long getId()
    {
        return this.id;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        int v2_1;
        int v0_2 = (((v0_8 * 31) + this.title.hashCode()) * 31);
        int v2_0 = this.categoryId;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v0_6 = ((((v0_2 + v2_1) * 31) + this.content.hashCode()) * 31);
        Long v3_1 = this.goodsId;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_6 + v1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.title;
        Integer v2 = this.categoryId;
        String v3 = this.content;
        String v6_3 = this.goodsId;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ScriptLibrarySaveRequest(id=");
        v4_1.append(v0_0);
        v4_1.append(", title=");
        v4_1.append(v1);
        v4_1.append(", categoryId=");
        v4_1.append(v2);
        v4_1.append(", content=");
        v4_1.append(v3);
        v4_1.append(", goodsId=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
