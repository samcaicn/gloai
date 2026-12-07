package com.yunke.helper.utils;
public final class RootDetectionUtil$RootDetectionInfo {
    public static final int f = 8;
    private final boolean a;
    private final java.util.List b;
    private final java.util.List c;
    private final boolean d;
    private final java.util.List e;

    static RootDetectionUtil$RootDetectionInfo()
    {
        return;
    }

    public RootDetectionUtil$RootDetectionInfo(boolean p2, java.util.List p3, java.util.List p4, boolean p5, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "existingPaths");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "checkedPaths");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "magiskPackages");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public synthetic RootDetectionUtil$RootDetectionInfo(boolean p7, java.util.List p8, java.util.List p9, boolean p10, java.util.List p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        if ((p12 & 16) != 0) {
            p11 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo g(com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo p0, boolean p1, java.util.List p2, java.util.List p3, boolean p4, java.util.List p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.e;
        }
        return p0.f(p1, p2, p3, p4, p5);
    }

    public final boolean a()
    {
        return this.a;
    }

    public final java.util.List b()
    {
        return this.b;
    }

    public final java.util.List c()
    {
        return this.c;
    }

    public final boolean d()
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
            if ((p5 instanceof com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo)) {
                if (this.a == ((com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo) p5).c)) {
                            if (this.d == ((com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo) p5).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo) p5).e)) {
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

    public final com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo f(boolean p8, java.util.List p9, java.util.List p10, boolean p11, java.util.List p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "existingPaths");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "checkedPaths");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "magiskPackages");
        return new com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo(p8, p9, p10, p11, p12);
    }

    public final java.util.List h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int v0_0 = this.a;
        int v1_0 = 1;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        int v0_1 = ((((v0_0 * 31) + this.b.hashCode()) * 31) + this.c.hashCode());
        boolean v2_2 = this.d;
        if (!v2_2) {
            v1_0 = v2_2;
        }
        return ((((v0_1 * 31) + v1_0) * 31) + this.e.hashCode());
    }

    public final String i()
    {
        String v0_1 = new java.util.ArrayList();
        if (!this.b.isEmpty()) {
            String v1_12 = this.b.size();
            int v2_0 = kotlin.collections.CollectionsKt.joinToString$default(this.b, ", ", 0, 0, 0, 0, 0, 62, 0);
            int v3_2 = new StringBuilder();
            v3_2.append("检测到");
            v3_2.append(v1_12);
            v3_2.append("个Root相关文件：");
            v3_2.append(v2_0);
            v0_1.add(v3_2.toString());
        }
        if ((this.d) && (!this.e.isEmpty())) {
            String v1_7 = kotlin.collections.CollectionsKt.joinToString$default(this.e, ", ", 0, 0, 0, 0, 0, 62, 0);
            int v2_3 = new StringBuilder();
            v2_3.append("检测到Magisk应用：");
            v2_3.append(v1_7);
            v0_1.add(v2_3.toString());
        }
        if (v0_1.isEmpty()) {
            return "未检测到Root权限相关文件或应用";
        } else {
            return kotlin.collections.CollectionsKt.joinToString$default(v0_1, "\n", 0, 0, 0, 0, 0, 62, 0);
        }
    }

    public final java.util.List j()
    {
        return this.b;
    }

    public final boolean k()
    {
        return this.d;
    }

    public final java.util.List l()
    {
        return this.e;
    }

    public final boolean m()
    {
        return this.a;
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.List v1 = this.b;
        java.util.List v2 = this.c;
        boolean v3 = this.d;
        java.util.List v4 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("RootDetectionInfo(isRooted=");
        v5_1.append(v0_0);
        v5_1.append(", existingPaths=");
        v5_1.append(v1);
        v5_1.append(", checkedPaths=");
        v5_1.append(v2);
        v5_1.append(", hasMagisk=");
        v5_1.append(v3);
        v5_1.append(", magiskPackages=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
