package com.yunke.helper.ui.newMain.material.model;
public final class MaterialMomentsUiModel {
    public static final int g;
    private final String a;
    private final com.yunke.helper.ui.newMain.material.model.MaterialChgTag b;
    private final String c;
    private final String d;
    private final java.util.List e;
    private final com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel f;

    static MaterialMomentsUiModel()
    {
        return;
    }

    public MaterialMomentsUiModel(String p2, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p3, String p4, String p5, java.util.List p6, com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "images");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public synthetic MaterialMomentsUiModel(String p2, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p3, String p4, String p5, java.util.List p6, com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = kotlin.collections.CollectionsKt.emptyList();
        }
        com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v8_2;
        if ((p8 & 32) == 0) {
            v8_2 = p7;
        } else {
            v8_2 = 0;
        }
        this(p2, p3, p4, p5, p6, v8_2);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel h(com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p0, String p1, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p2, String p3, String p4, java.util.List p5, com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p6, int p7, Object p8)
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

    public final com.yunke.helper.ui.newMain.material.model.MaterialChgTag b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final java.util.List e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel) p5).f)) {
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

    public final com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel f()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel g(String p9, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p10, String p11, String p12, java.util.List p13, com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "images");
        return new com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel(p9, p10, p11, p12, p13, p14);
    }

    public int hashCode()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v1_8;
        int v0_10 = (this.a.hashCode() * 31);
        com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v1_7 = this.b;
        int v2 = 0;
        if (v1_7 != null) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v1_1;
        int v0_2 = ((v0_10 + v1_8) * 31);
        com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v1_0 = this.c;
        if (v1_0 != null) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_9 = ((((((v0_2 + v1_1) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31);
        com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v1_6 = this.f;
        if (v1_6 != null) {
            v2 = v1_6.hashCode();
        }
        return (v0_9 + v2);
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialChgTag i()
    {
        return this.b;
    }

    public final java.util.List j()
    {
        return this.e;
    }

    public final String k()
    {
        return this.c;
    }

    public final String l()
    {
        return this.d;
    }

    public final String m()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel n()
    {
        return this.f;
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.helper.ui.newMain.material.model.MaterialChgTag v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        java.util.List v4 = this.e;
        com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v5 = this.f;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("MaterialMomentsUiModel(title=");
        v6_1.append(v0_0);
        v6_1.append(", chgTag=");
        v6_1.append(v1);
        v6_1.append(", postedDate=");
        v6_1.append(v2);
        v6_1.append(", text=");
        v6_1.append(v3);
        v6_1.append(", images=");
        v6_1.append(v4);
        v6_1.append(", video=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
