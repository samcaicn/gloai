package com.yunke.helper.ui.wxMessageReceiver;
public final class ReferMsgParseResult {
    public static final int j = 8;
    private final String a;
    private final String b;
    private final long c;
    private final String d;
    private final String e;
    private final String f;
    private final int g;
    private final String h;
    private final com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult i;

    static ReferMsgParseResult()
    {
        return;
    }

    public ReferMsgParseResult(String p2, String p3, long p4, String p6, String p7, String p8, int p9, String p10, com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "referContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "referDisplayname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "referFromusr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "referSvrid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "referChatusr");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p6;
        this.e = p7;
        this.f = p8;
        this.g = p9;
        this.h = p10;
        this.i = p11;
        return;
    }

    public synthetic ReferMsgParseResult(String p13, String p14, long p15, String p17, String p18, String p19, int p20, String p21, com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult p22, int p23, kotlin.jvm.internal.DefaultConstructorMarker p24)
    {
        com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult v11;
        if ((p23 & 256) == 0) {
            v11 = p22;
        } else {
            v11 = 0;
        }
        this(p13, p14, p15, p17, p18, p19, p20, p21, v11);
        return;
    }

    public static synthetic com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult k(com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult p0, String p1, String p2, long p3, String p5, String p6, String p7, int p8, String p9, com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p11 & 8) != 0) {
            p5 = p0.d;
        }
        if ((p11 & 16) != 0) {
            p6 = p0.e;
        }
        if ((p11 & 32) != 0) {
            p7 = p0.f;
        }
        if ((p11 & 64) != 0) {
            p8 = p0.g;
        }
        if ((p11 & 128) != 0) {
            p9 = p0.h;
        }
        if ((p11 & 256) != 0) {
            p10 = p0.i;
        }
        return p0.j(p1, p2, p3, p5, p6, p7, p8, p9, p10);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final long c()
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

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult) p8).b)) {
                        if (this.c == ((com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult) p8).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult) p8).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult) p8).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult) p8).f)) {
                                        if (this.g == ((com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult) p8).g) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult) p8).h)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult) p8).i)) {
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

    public final int g()
    {
        return this.g;
    }

    public final String h()
    {
        return this.h;
    }

    public int hashCode()
    {
        int v1_13;
        int v0_14 = (((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Long.hashCode(this.c)) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + Integer.hashCode(this.g)) * 31) + this.h.hashCode()) * 31);
        int v1_11 = this.i;
        if (v1_11 != 0) {
            v1_13 = v1_11.hashCode();
        } else {
            v1_13 = 0;
        }
        return (v0_14 + v1_13);
    }

    public final com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult i()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult j(String p13, String p14, long p15, String p17, String p18, String p19, int p20, String p21, com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "referContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "referDisplayname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "referFromusr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "referSvrid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "referChatusr");
        return new com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult(p13, p14, p15, p17, p18, p19, p20, p21, p22);
    }

    public final String l()
    {
        String v0_0 = this.i;
        if (v0_0 != null) {
            String v0_1 = v0_0.l();
            if (v0_1 != null) {
                return v0_1;
            }
        }
        return this.b;
    }

    public final com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult m()
    {
        return this.i;
    }

    public final String n()
    {
        return this.h;
    }

    public final String o()
    {
        return this.b;
    }

    public final long p()
    {
        return this.c;
    }

    public final String q()
    {
        return this.d;
    }

    public final String r()
    {
        return this.e;
    }

    public final String s()
    {
        return this.f;
    }

    public final int t()
    {
        return this.g;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        long v2 = this.c;
        String v4 = this.d;
        String v5 = this.e;
        String v6 = this.f;
        int v7 = this.g;
        String v8 = this.h;
        com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult v9 = this.i;
        StringBuilder v10_0 = new StringBuilder();
        v10_0.append("ReferMsgParseResult(title=");
        v10_0.append(v0_0);
        v10_0.append(", referContent=");
        v10_0.append(v1);
        v10_0.append(", referCreatetime=");
        v10_0.append(v2);
        v10_0.append(", referDisplayname=");
        v10_0.append(v4);
        v10_0.append(", referFromusr=");
        v10_0.append(v5);
        v10_0.append(", referSvrid=");
        v10_0.append(v6);
        v10_0.append(", referType=");
        v10_0.append(v7);
        v10_0.append(", referChatusr=");
        v10_0.append(v8);
        v10_0.append(", nestedResult=");
        v10_0.append(v9);
        v10_0.append(")");
        return v10_0.toString();
    }

    public final String u()
    {
        return com.yunke.helper.ui.wxMessageReceiver.WxMessageKt.toWxMessageTypeLabel(this.g);
    }

    public final String v()
    {
        return this.a;
    }
}
