package com.yunke.helper.ui.newMain.material.model;
public final class MaterialRecommendRowUiModel {
    public static final int g;
    private final String a;
    private final String b;
    private final com.yunke.helper.ui.newMain.material.model.MaterialChgTag c;
    private final java.util.List d;
    private final com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel e;
    private final java.util.List f;

    static MaterialRecommendRowUiModel()
    {
        return;
    }

    public MaterialRecommendRowUiModel(String p2, String p3, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p4, java.util.List p5, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p6, java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "messages");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public synthetic MaterialRecommendRowUiModel(String p8, String p9, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p10, java.util.List p11, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p12, java.util.List p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 8) != 0) {
            p11 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p14 & 16) != 0) {
            p12 = 0;
        }
        if ((p14 & 32) != 0) {
            p13 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel h(com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel p0, String p1, String p2, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p3, java.util.List p4, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p5, java.util.List p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.f;
        }
        return p0.g(p1, p2, p3, p4, p5, p6);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialChgTag c()
    {
        return this.c;
    }

    public final java.util.List d()
    {
        return this.d;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel) p5).b)) {
                        if (this.c == ((com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel) p5).f)) {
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

    public final java.util.List f()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel g(String p9, String p10, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p11, java.util.List p12, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p13, java.util.List p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "messages");
        return new com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel(p9, p10, p11, p12, p13, p14);
    }

    public int hashCode()
    {
        int v1_0;
        int v0_11 = (((this.a.hashCode() * 31) + this.b.hashCode()) * 31);
        int v1_8 = this.c;
        int v2 = 0;
        if (v1_8 != 0) {
            v1_0 = v1_8.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_5 = ((((v0_11 + v1_0) * 31) + this.d.hashCode()) * 31);
        int v1_3 = this.e;
        if (v1_3 != 0) {
            v2 = v1_3.hashCode();
        }
        return (((v0_5 + v2) * 31) + this.f.hashCode());
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialChgTag i()
    {
        return this.c;
    }

    public final String j()
    {
        return this.a;
    }

    public final java.util.List k()
    {
        return this.d;
    }

    public final java.util.List l()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel m()
    {
        return this.e;
    }

    public final String n()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        com.yunke.helper.ui.newMain.material.model.MaterialChgTag v2 = this.c;
        java.util.List v3 = this.d;
        com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel v4 = this.e;
        java.util.List v5 = this.f;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("MaterialRecommendRowUiModel(id=");
        v6_1.append(v0_0);
        v6_1.append(", title=");
        v6_1.append(v1);
        v6_1.append(", chgTag=");
        v6_1.append(v2);
        v6_1.append(", keywords=");
        v6_1.append(v3);
        v6_1.append(", moments=");
        v6_1.append(v4);
        v6_1.append(", messages=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
