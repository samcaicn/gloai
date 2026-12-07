package com.yunke.helper.provider;
public final class ExternalTaskContract$MaterialModel {
    public static final int d;
    private final String a;
    private final String b;
    private final String c;

    static ExternalTaskContract$MaterialModel()
    {
        return;
    }

    public ExternalTaskContract$MaterialModel(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "fileName");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic ExternalTaskContract$MaterialModel(String p1, String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.helper.provider.ExternalTaskContract$MaterialModel e(com.yunke.helper.provider.ExternalTaskContract$MaterialModel p0, String p1, String p2, String p3, int p4, Object p5)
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

    public final String b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final com.yunke.helper.provider.ExternalTaskContract$MaterialModel d(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "fileName");
        return new com.yunke.helper.provider.ExternalTaskContract$MaterialModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.provider.ExternalTaskContract$MaterialModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) p5).c)) {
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

    public final String f()
    {
        return this.b;
    }

    public final String g()
    {
        return this.c;
    }

    public final String h()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("MaterialModel(type=");
        v3_1.append(v0_0);
        v3_1.append(", content=");
        v3_1.append(v1);
        v3_1.append(", fileName=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
