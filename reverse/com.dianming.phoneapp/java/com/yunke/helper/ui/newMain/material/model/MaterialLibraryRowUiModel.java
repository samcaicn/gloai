package com.yunke.helper.ui.newMain.material.model;
public final class MaterialLibraryRowUiModel {
    public static final int j;
    private final String a;
    private final String b;
    private final com.yunke.helper.ui.newMain.material.model.MaterialChgTag c;
    private final java.util.List d;
    private final String e;
    private final com.yunke.helper.ui.newMain.material.model.MaterialSource f;
    private final com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel g;
    private final java.util.List h;
    private final String i;

    static MaterialLibraryRowUiModel()
    {
        return;
    }

    public MaterialLibraryRowUiModel(String p2, String p3, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p4, java.util.List p5, String p6, com.yunke.helper.ui.newMain.material.model.MaterialSource p7, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p8, java.util.List p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "keywordsText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "summary");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        return;
    }

    public synthetic MaterialLibraryRowUiModel(String p13, String p14, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p15, java.util.List p16, String p17, com.yunke.helper.ui.newMain.material.model.MaterialSource p18, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p19, java.util.List p20, String p21, int p22, kotlin.jvm.internal.DefaultConstructorMarker p23)
    {
        java.util.List v6;
        if ((p22 & 8) == 0) {
            v6 = p16;
        } else {
            v6 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v7;
        if ((p22 & 16) == 0) {
            v7 = p17;
        } else {
            v7 = "";
        }
        com.yunke.helper.ui.newMain.material.model.MaterialSource v8;
        if ((p22 & 32) == 0) {
            v8 = p18;
        } else {
            v8 = 0;
        }
        com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel v9;
        if ((p22 & 64) == 0) {
            v9 = p19;
        } else {
            v9 = 0;
        }
        java.util.List v10;
        if ((p22 & 128) == 0) {
            v10 = p20;
        } else {
            v10 = kotlin.collections.CollectionsKt.emptyList();
        }
        com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v2_0;
        com.yunke.helper.ui.newMain.material.model.MaterialChgTag v5;
        String v3_1;
        String v11;
        String v4;
        if ((p22 & 256) == 0) {
            v11 = p21;
            v2_0 = this;
            v3_1 = p13;
            v4 = p14;
            v5 = p15;
        } else {
            v11 = "";
            v3_1 = p13;
            v4 = p14;
            v5 = p15;
            v2_0 = this;
        }
        v2_0(v3_1, v4, v5, v6, v7, v8, v9, v10, v11);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel k(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p0, String p1, String p2, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p3, java.util.List p4, String p5, com.yunke.helper.ui.newMain.material.model.MaterialSource p6, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p7, java.util.List p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.h;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.i;
        }
        return p0.j(p1, p2, p3, p4, p5, p6, p7, p8, p9);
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

    public final String e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p5).b)) {
                        if (this.c == ((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p5).e)) {
                                    if (this.f == ((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p5).f) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p5).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p5).h)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p5).i)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialSource f()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel g()
    {
        return this.g;
    }

    public final java.util.List h()
    {
        return this.h;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_17 = (((this.a.hashCode() * 31) + this.b.hashCode()) * 31);
        int v1_14 = this.c;
        int v2 = 0;
        if (v1_14 != 0) {
            v1_0 = v1_14.hashCode();
        } else {
            v1_0 = 0;
        }
        int v1_6;
        int v0_7 = ((((((v0_17 + v1_0) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31);
        int v1_5 = this.f;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v0_10 = ((v0_7 + v1_6) * 31);
        int v1_7 = this.g;
        if (v1_7 != 0) {
            v2 = v1_7.hashCode();
        }
        return (((((v0_10 + v2) * 31) + this.h.hashCode()) * 31) + this.i.hashCode());
    }

    public final String i()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel j(String p12, String p13, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p14, java.util.List p15, String p16, com.yunke.helper.ui.newMain.material.model.MaterialSource p17, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p18, java.util.List p19, String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "keywordsText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "summary");
        return new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialChgTag l()
    {
        return this.c;
    }

    public final String m()
    {
        return this.a;
    }

    public final java.util.List n()
    {
        return this.d;
    }

    public final String o()
    {
        return this.e;
    }

    public final java.util.List p()
    {
        return this.h;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel q()
    {
        return this.g;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialSource r()
    {
        return this.f;
    }

    public final String s()
    {
        return this.i;
    }

    public final String t()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        com.yunke.helper.ui.newMain.material.model.MaterialChgTag v2 = this.c;
        java.util.List v3 = this.d;
        String v4 = this.e;
        com.yunke.helper.ui.newMain.material.model.MaterialSource v5 = this.f;
        com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel v6 = this.g;
        java.util.List v7 = this.h;
        String v8 = this.i;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("MaterialLibraryRowUiModel(id=");
        v9_0.append(v0_0);
        v9_0.append(", title=");
        v9_0.append(v1);
        v9_0.append(", chgTag=");
        v9_0.append(v2);
        v9_0.append(", keywords=");
        v9_0.append(v3);
        v9_0.append(", keywordsText=");
        v9_0.append(v4);
        v9_0.append(", source=");
        v9_0.append(v5);
        v9_0.append(", moments=");
        v9_0.append(v6);
        v9_0.append(", messages=");
        v9_0.append(v7);
        v9_0.append(", summary=");
        v9_0.append(v8);
        v9_0.append(")");
        return v9_0.toString();
    }
}
