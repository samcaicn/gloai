package com.yunke.helper.ui.newMain.material.model;
public final class MaterialMsgUiModel {
    public static final int h;
    private final com.yunke.helper.ui.newMain.material.model.MaterialMsgType a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final int g;

    static MaterialMsgUiModel()
    {
        return;
    }

    public MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType p2, String p3, String p4, String p5, String p6, String p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "mediaUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "fileSize");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "duration");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public synthetic MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType p2, String p3, String p4, String p5, String p6, String p7, int p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 2) != 0) {
            p3 = "";
        }
        if ((p9 & 4) != 0) {
            p4 = "";
        }
        if ((p9 & 8) != 0) {
            p5 = "";
        }
        if ((p9 & 16) != 0) {
            p6 = "";
        }
        if ((p9 & 32) != 0) {
            p7 = "";
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel i(com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel p0, com.yunke.helper.ui.newMain.material.model.MaterialMsgType p1, String p2, String p3, String p4, String p5, String p6, int p7, int p8, Object p9)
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

    public final com.yunke.helper.ui.newMain.material.model.MaterialMsgType a()
    {
        return this.a;
    }

    public final String b()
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

    public final String e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel)) {
                if (this.a == ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) p5).f)) {
                                        if (this.g == ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) p5).g) {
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

    public final String f()
    {
        return this.f;
    }

    public final int g()
    {
        return this.g;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel h(com.yunke.helper.ui.newMain.material.model.MaterialMsgType p10, String p11, String p12, String p13, String p14, String p15, int p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "mediaUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "fileSize");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "duration");
        return new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(p10, p11, p12, p13, p14, p15, p16);
    }

    public int hashCode()
    {
        return ((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + Integer.hashCode(this.g));
    }

    public final String j()
    {
        return this.f;
    }

    public final String k()
    {
        return this.d;
    }

    public final String l()
    {
        return this.e;
    }

    public final String m()
    {
        return this.c;
    }

    public final int n()
    {
        return this.g;
    }

    public final String o()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMsgType p()
    {
        return this.a;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        String v5 = this.f;
        int v6 = this.g;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("MaterialMsgUiModel(type=");
        v7_1.append(v0_0);
        v7_1.append(", text=");
        v7_1.append(v1);
        v7_1.append(", mediaUrl=");
        v7_1.append(v2);
        v7_1.append(", fileName=");
        v7_1.append(v3);
        v7_1.append(", fileSize=");
        v7_1.append(v4);
        v7_1.append(", duration=");
        v7_1.append(v5);
        v7_1.append(", serverMsgId=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
