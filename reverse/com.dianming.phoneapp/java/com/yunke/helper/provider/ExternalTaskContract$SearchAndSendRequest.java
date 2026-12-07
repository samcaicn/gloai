package com.yunke.helper.provider;
public final class ExternalTaskContract$SearchAndSendRequest {
    public static final int j = 8;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final boolean h;
    private final java.util.List i;

    static ExternalTaskContract$SearchAndSendRequest()
    {
        return;
    }

    public ExternalTaskContract$SearchAndSendRequest(String p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9, java.util.List p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "requestId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "cusId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "platformType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "wxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "tags");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "verificationMessage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "materials");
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

    public static synthetic com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest k(com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, boolean p8, java.util.List p9, int p10, Object p11)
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
            if ((p5 instanceof com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) p5).g)) {
                                            if (this.h == ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) p5).h) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) p5).i)) {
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

    public final String f()
    {
        return this.f;
    }

    public final String g()
    {
        return this.g;
    }

    public final boolean h()
    {
        return this.h;
    }

    public int hashCode()
    {
        int v0_11 = ((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode());
        int v1_9 = this.h;
        if (v1_9 != 0) {
            v1_9 = 1;
        }
        return ((((v0_11 * 31) + v1_9) * 31) + this.i.hashCode());
    }

    public final java.util.List i()
    {
        return this.i;
    }

    public final com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest j(String p12, String p13, String p14, String p15, String p16, String p17, String p18, boolean p19, java.util.List p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "requestId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "cusId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "platformType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "wxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "tags");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "verificationMessage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "materials");
        return new com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public final String l()
    {
        return this.b;
    }

    public final java.util.List m()
    {
        return this.i;
    }

    public final boolean n()
    {
        return this.h;
    }

    public final String o()
    {
        return this.c;
    }

    public final String p()
    {
        return this.e;
    }

    public final String q()
    {
        return this.a;
    }

    public final String r()
    {
        return this.f;
    }

    public final String s()
    {
        return this.g;
    }

    public final String t()
    {
        return this.d;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        String v5 = this.f;
        String v6 = this.g;
        boolean v7 = this.h;
        java.util.List v8 = this.i;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("SearchAndSendRequest(requestId=");
        v9_0.append(v0_0);
        v9_0.append(", cusId=");
        v9_0.append(v1);
        v9_0.append(", platformType=");
        v9_0.append(v2);
        v9_0.append(", wxAlias=");
        v9_0.append(v3);
        v9_0.append(", remark=");
        v9_0.append(v4);
        v9_0.append(", tags=");
        v9_0.append(v5);
        v9_0.append(", verificationMessage=");
        v9_0.append(v6);
        v9_0.append(", nonFriendAdd=");
        v9_0.append(v7);
        v9_0.append(", materials=");
        v9_0.append(v8);
        v9_0.append(")");
        return v9_0.toString();
    }
}
