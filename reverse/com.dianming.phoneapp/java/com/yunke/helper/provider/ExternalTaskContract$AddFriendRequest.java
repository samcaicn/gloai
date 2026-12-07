package com.yunke.helper.provider;
public final class ExternalTaskContract$AddFriendRequest {
    public static final int h;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;

    static ExternalTaskContract$AddFriendRequest()
    {
        return;
    }

    public ExternalTaskContract$AddFriendRequest(String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "requestId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "cusId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "platformType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "wxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "tags");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "verificationMessage");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public static synthetic com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest i(com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8, Object p9)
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
            if ((p5 instanceof com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest) p5).g)) {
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

    public final String g()
    {
        return this.g;
    }

    public final com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest h(String p10, String p11, String p12, String p13, String p14, String p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "requestId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "cusId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "platformType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "wxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "tags");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "verificationMessage");
        return new com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest(p10, p11, p12, p13, p14, p15, p16);
    }

    public int hashCode()
    {
        return ((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode());
    }

    public final String j()
    {
        return this.b;
    }

    public final String k()
    {
        return this.c;
    }

    public final String l()
    {
        return this.e;
    }

    public final String m()
    {
        return this.a;
    }

    public final String n()
    {
        return this.f;
    }

    public final String o()
    {
        return this.g;
    }

    public final String p()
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
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("AddFriendRequest(requestId=");
        v7_1.append(v0_0);
        v7_1.append(", cusId=");
        v7_1.append(v1);
        v7_1.append(", platformType=");
        v7_1.append(v2);
        v7_1.append(", wxAlias=");
        v7_1.append(v3);
        v7_1.append(", remark=");
        v7_1.append(v4);
        v7_1.append(", tags=");
        v7_1.append(v5);
        v7_1.append(", verificationMessage=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
