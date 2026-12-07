package com.yunke.helper.ui.newMain.aiHosting.model;
public final class MultiOpenPlatformUiModel {
    public static final int e;
    private final String a;
    private final String b;
    private final int c;
    private final java.util.List d;

    static MultiOpenPlatformUiModel()
    {
        return;
    }

    public MultiOpenPlatformUiModel(String p2, String p3, int p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "avatarUrls");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel f(com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel p0, String p1, String p2, int p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.d;
        }
        return p0.e(p1, p2, p3, p4);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final int c()
    {
        return this.c;
    }

    public final java.util.List d()
    {
        return this.d;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel e(String p2, String p3, int p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "avatarUrls");
        return new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel) p5).b)) {
                        if (this.c == ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel) p5).d)) {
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
            return 1;
        }
    }

    public final java.util.List g()
    {
        return this.d;
    }

    public final int h()
    {
        return this.c;
    }

    public int hashCode()
    {
        return ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Integer.hashCode(this.c)) * 31) + this.d.hashCode());
    }

    public final String i()
    {
        return this.a;
    }

    public final String j()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        int v2 = this.c;
        java.util.List v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("MultiOpenPlatformUiModel(id=");
        v4_1.append(v0_0);
        v4_1.append(", name=");
        v4_1.append(v1);
        v4_1.append(", iconRes=");
        v4_1.append(v2);
        v4_1.append(", avatarUrls=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
