package com.yunke.helper.ui.function;
public final class SendMessageMaterialEntity {
    public static final int d = 8;
    private String a;
    private java.util.List b;
    private java.util.List c;

    static SendMessageMaterialEntity()
    {
        return;
    }

    public SendMessageMaterialEntity()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public SendMessageMaterialEntity(String p2, java.util.List p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "photoList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "videoList");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic SendMessageMaterialEntity(String p1, java.util.List p2, java.util.List p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = "left";
        }
        if ((p4 & 2) != 0) {
            p2 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p4 & 4) != 0) {
            p3 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.helper.ui.function.SendMessageMaterialEntity e(com.yunke.helper.ui.function.SendMessageMaterialEntity p0, String p1, java.util.List p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.c;
        }
        return p0.d(p1, p2, p3);
    }

    public final String a()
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

    public final com.yunke.helper.ui.function.SendMessageMaterialEntity d(String p2, java.util.List p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "photoList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "videoList");
        return new com.yunke.helper.ui.function.SendMessageMaterialEntity(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.function.SendMessageMaterialEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.function.SendMessageMaterialEntity) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.function.SendMessageMaterialEntity) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.function.SendMessageMaterialEntity) p5).c)) {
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
            return 1;
        }
    }

    public final java.util.List f()
    {
        return this.b;
    }

    public final String g()
    {
        return this.a;
    }

    public final java.util.List h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        return ((((v0_3 * 31) + this.b.hashCode()) * 31) + this.c.hashCode());
    }

    public final void i(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void j(String p1)
    {
        this.a = p1;
        return;
    }

    public final void k(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.List v1 = this.b;
        java.util.List v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("SendMessageMaterialEntity(type=");
        v3_1.append(v0_0);
        v3_1.append(", photoList=");
        v3_1.append(v1);
        v3_1.append(", videoList=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
