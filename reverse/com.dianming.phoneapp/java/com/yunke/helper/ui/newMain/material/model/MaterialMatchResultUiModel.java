package com.yunke.helper.ui.newMain.material.model;
public final class MaterialMatchResultUiModel {
    public static final int h;
    private final String a;
    private final String b;
    private final Integer c;
    private final String d;
    private final int e;
    private final com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType f;
    private final java.util.List g;

    static MaterialMatchResultUiModel()
    {
        return;
    }

    public MaterialMatchResultUiModel(String p2, String p3, Integer p4, String p5, int p6, com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType p7, java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "matchedTexts");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public synthetic MaterialMatchResultUiModel(String p2, String p3, Integer p4, String p5, int p6, com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType p7, java.util.List p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel i(com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel p0, String p1, String p2, Integer p3, String p4, int p5, com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType p6, java.util.List p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.g;
        }
        return p0.h(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final Integer c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final int e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) p5).d)) {
                                if (this.e == ((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) p5).e) {
                                    if (this.f == ((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) p5).f) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) p5).g)) {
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

    public final com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType f()
    {
        return this.f;
    }

    public final java.util.List g()
    {
        return this.g;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel h(String p10, String p11, Integer p12, String p13, int p14, com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType p15, java.util.List p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "matchedTexts");
        return new com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel(p10, p11, p12, p13, p14, p15, p16);
    }

    public int hashCode()
    {
        int v1_0;
        int v0_13 = (((this.a.hashCode() * 31) + this.b.hashCode()) * 31);
        int v1_10 = this.c;
        int v2 = 0;
        if (v1_10 != 0) {
            v1_0 = v1_10.hashCode();
        } else {
            v1_0 = 0;
        }
        int v1_2;
        int v0_2 = ((v0_13 + v1_0) * 31);
        int v1_1 = this.d;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_7 = ((((v0_2 + v1_2) * 31) + Integer.hashCode(this.e)) * 31);
        int v1_5 = this.f;
        if (v1_5 != 0) {
            v2 = v1_5.hashCode();
        }
        return (((v0_7 + v2) * 31) + this.g.hashCode());
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType j()
    {
        return this.f;
    }

    public final Integer k()
    {
        return this.c;
    }

    public final String l()
    {
        return this.d;
    }

    public final java.util.List m()
    {
        return this.g;
    }

    public final String n()
    {
        return this.a;
    }

    public final int o()
    {
        return this.e;
    }

    public final String p()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        Integer v2 = this.c;
        String v3 = this.d;
        int v4 = this.e;
        com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType v5 = this.f;
        java.util.List v6 = this.g;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("MaterialMatchResultUiModel(materialId=");
        v7_1.append(v0_0);
        v7_1.append(", title=");
        v7_1.append(v1);
        v7_1.append(", groupId=");
        v7_1.append(v2);
        v7_1.append(", groupName=");
        v7_1.append(v3);
        v7_1.append(", score=");
        v7_1.append(v4);
        v7_1.append(", bestFieldType=");
        v7_1.append(v5);
        v7_1.append(", matchedTexts=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
