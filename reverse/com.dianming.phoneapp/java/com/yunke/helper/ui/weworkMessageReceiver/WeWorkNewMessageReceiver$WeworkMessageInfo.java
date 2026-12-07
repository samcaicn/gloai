package com.yunke.helper.ui.weworkMessageReceiver;
final class WeWorkNewMessageReceiver$WeworkMessageInfo {
    private final String a;
    private final String b;
    private final String c;
    private final int d;
    private final long e;
    private final String f;
    private final int g;
    private final String h;
    private final boolean i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final boolean n;
    private final boolean o;
    private final String p;
    private final long q;
    private final String r;

    public WeWorkNewMessageReceiver$WeworkMessageInfo(String p10, String p11, String p12, int p13, long p14, String p16, int p17, String p18, boolean p19, String p20, String p21, String p22, String p23, boolean p24, boolean p25, String p26, long p27, String p29)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "conversationId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "senderId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "conversationTypeDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "messageTypeDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "groupSenderName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "pureMessageContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "conversationName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "detail2");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "parsedContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "dedupKey");
        this.a = p10;
        this.b = p11;
        this.c = p12;
        this.d = p13;
        this.e = p14;
        this.f = p16;
        this.g = p17;
        this.h = p18;
        this.i = p19;
        this.j = p20;
        this.k = p21;
        this.l = p22;
        this.m = p23;
        this.n = p24;
        this.o = p25;
        this.p = p26;
        this.q = p27;
        this.r = p29;
        return;
    }

    public synthetic WeWorkNewMessageReceiver$WeworkMessageInfo(String p25, String p26, String p27, int p28, long p29, String p31, int p32, String p33, boolean p34, String p35, String p36, String p37, String p38, boolean p39, boolean p40, String p41, long p42, String p44, int p45, kotlin.jvm.internal.DefaultConstructorMarker p46)
    {
        boolean v13;
        if ((p45 & 256) == 0) {
            v13 = p34;
        } else {
            v13 = 0;
        }
        String v14;
        if ((p45 & 512) == 0) {
            v14 = p35;
        } else {
            v14 = "";
        }
        String v15;
        if ((p45 & 1024) == 0) {
            v15 = p36;
        } else {
            v15 = "";
        }
        String v16;
        if ((p45 & 2048) == 0) {
            v16 = p37;
        } else {
            v16 = "";
        }
        String v17;
        if ((p45 & 4096) == 0) {
            v17 = p38;
        } else {
            v17 = "";
        }
        boolean v18;
        if ((p45 & 8192) == 0) {
            v18 = p39;
        } else {
            v18 = 0;
        }
        boolean v19;
        if ((p45 & 16384) == 0) {
            v19 = p40;
        } else {
            v19 = 0;
        }
        String v20;
        if ((32768 & p45) == 0) {
            v20 = p41;
        } else {
            v20 = "";
        }
        long v21;
        if ((65536 & p45) == 0) {
            v21 = p42;
        } else {
            v21 = 0;
        }
        com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo v3_0;
        int v7;
        String v12;
        String v23;
        int v11;
        String v6;
        String v4;
        String v10;
        String v5;
        long v8;
        if ((p45 & 131072) == 0) {
            v23 = p44;
            v3_0 = this;
            v4 = p25;
            v5 = p26;
            v6 = p27;
            v7 = p28;
            v8 = p29;
            v10 = p31;
            v11 = p32;
            v12 = p33;
        } else {
            v23 = "";
            v4 = p25;
            v5 = p26;
            v6 = p27;
            v7 = p28;
            v8 = p29;
            v10 = p31;
            v11 = p32;
            v12 = p33;
            v3_0 = this;
        }
        v3_0(v4, v5, v6, v7, v8, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v23);
        return;
    }

    public static synthetic com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo t(com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo p17, String p18, String p19, String p20, int p21, long p22, String p24, int p25, String p26, boolean p27, String p28, String p29, String p30, String p31, boolean p32, boolean p33, String p34, long p35, String p37, int p38, Object p39)
    {
        boolean v2_1;
        if ((p38 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.a;
        }
        String v3_1;
        if ((p38 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.b;
        }
        String v4_1;
        if ((p38 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.c;
        }
        int v5_1;
        if ((p38 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.d;
        }
        long v6_1;
        if ((p38 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.e;
        }
        String v8_1;
        if ((p38 & 32) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.f;
        }
        int v9_1;
        if ((p38 & 64) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.g;
        }
        String v10_1;
        if ((p38 & 128) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.h;
        }
        boolean v11_1;
        if ((p38 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.i;
        }
        String v12_1;
        if ((p38 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.j;
        }
        String v13_1;
        if ((p38 & 1024) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.k;
        }
        String v14_1;
        if ((p38 & 2048) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.l;
        }
        String v15_1;
        if ((p38 & 4096) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.m;
        }
        boolean v2_3;
        if ((p38 & 8192) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.n;
        }
        boolean v2_5;
        if ((p38 & 16384) == 0) {
            v2_5 = p33;
        } else {
            v2_5 = p17.o;
        }
        String v1_1;
        if ((p38 & 32768) == 0) {
            v1_1 = p34;
        } else {
            v1_1 = p17.p;
        }
        String v1_2;
        if ((p38 & 65536) == 0) {
            v1_2 = p35;
        } else {
            v1_2 = p17.q;
        }
        String v38_1;
        String v36;
        if ((p38 & 131072) == 0) {
            v38_1 = p37;
            v36 = v1_2;
        } else {
            v36 = v1_2;
            v38_1 = p17.r;
        }
        return p17.s(v2_1, v3_1, v4_1, v5_1, v6_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v2_5, v1_1, v36, v38_1);
    }

    public final String A()
    {
        return this.m;
    }

    public final String B()
    {
        return this.j;
    }

    public final int C()
    {
        return this.d;
    }

    public final String D()
    {
        return this.h;
    }

    public final String E()
    {
        return this.p;
    }

    public final String F()
    {
        return this.k;
    }

    public final String G()
    {
        return this.b;
    }

    public final long H()
    {
        return this.q;
    }

    public final long I()
    {
        return this.e;
    }

    public final boolean J()
    {
        return this.o;
    }

    public final boolean K()
    {
        return this.i;
    }

    public final boolean L()
    {
        return this.n;
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.j;
    }

    public final String c()
    {
        return this.k;
    }

    public final String d()
    {
        return this.l;
    }

    public final String e()
    {
        return this.m;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).c)) {
                            if (this.d == ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).d) {
                                if (this.e == ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).e) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).f)) {
                                        if (this.g == ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).g) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).h)) {
                                                if (this.i == ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).i) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).j)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).k)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.l, ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).l)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.m, ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).m)) {
                                                                    if (this.n == ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).n) {
                                                                        if (this.o == ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).o) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.p, ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).p)) {
                                                                                if (this.q == ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).q) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.r, ((com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo) p8).r)) {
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

    public final boolean f()
    {
        return this.n;
    }

    public final boolean g()
    {
        return this.o;
    }

    public final String h()
    {
        return this.p;
    }

    public int hashCode()
    {
        int v0_13 = ((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d)) * 31) + Long.hashCode(this.e)) * 31) + this.f.hashCode()) * 31) + Integer.hashCode(this.g)) * 31) + this.h.hashCode());
        int v1_11 = this.i;
        boolean v2 = 1;
        if (v1_11 != 0) {
            v1_11 = 1;
        }
        int v0_23 = ((((((((((v0_13 * 31) + v1_11) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + this.m.hashCode());
        int v1_22 = this.n;
        if (v1_22 != 0) {
            v1_22 = 1;
        }
        int v1_23 = this.o;
        if (v1_23 == 0) {
            v2 = v1_23;
        }
        return ((((((((((v0_23 * 31) + v1_22) * 31) + v2) * 31) + this.p.hashCode()) * 31) + Long.hashCode(this.q)) * 31) + this.r.hashCode());
    }

    public final long i()
    {
        return this.q;
    }

    public final String j()
    {
        return this.r;
    }

    public final String k()
    {
        return this.b;
    }

    public final String l()
    {
        return this.c;
    }

    public final int m()
    {
        return this.d;
    }

    public final long n()
    {
        return this.e;
    }

    public final String o()
    {
        return this.f;
    }

    public final int p()
    {
        return this.g;
    }

    public final String q()
    {
        return this.h;
    }

    public final boolean r()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo s(String p23, String p24, String p25, int p26, long p27, String p29, int p30, String p31, boolean p32, String p33, String p34, String p35, String p36, boolean p37, boolean p38, String p39, long p40, String p42)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "conversationId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "senderId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "conversationTypeDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "messageTypeDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "groupSenderName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "pureMessageContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "conversationName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "detail2");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "parsedContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "dedupKey");
        return new com.yunke.helper.ui.weworkMessageReceiver.WeWorkNewMessageReceiver$WeworkMessageInfo(p23, p24, p25, p26, p27, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p42);
    }

    public String toString()
    {
        String v1 = this.a;
        String v2 = this.b;
        String v3 = this.c;
        int v4 = this.d;
        long v5 = this.e;
        String v7 = this.f;
        int v8 = this.g;
        String v9 = this.h;
        boolean v10 = this.i;
        String v11 = this.j;
        String v12 = this.k;
        String v13 = this.l;
        boolean v16 = this.n;
        boolean v17 = this.o;
        String v18 = this.m;
        String v19 = this.p;
        long v20 = this.q;
        String v14_2 = this.r;
        StringBuilder v15_4 = new StringBuilder();
        v15_4.append("WeworkMessageInfo(conversationId=");
        v15_4.append(v1);
        v15_4.append(", senderId=");
        v15_4.append(v2);
        v15_4.append(", content=");
        v15_4.append(v3);
        v15_4.append(", messageType=");
        v15_4.append(v4);
        v15_4.append(", timestamp=");
        v15_4.append(v5);
        v15_4.append(", conversationTypeDesc=");
        v15_4.append(v7);
        v15_4.append(", conversationTypeFromIntent=");
        v15_4.append(v8);
        v15_4.append(", messageTypeDesc=");
        v15_4.append(v9);
        v15_4.append(", isAtMe=");
        v15_4.append(v10);
        v15_4.append(", groupSenderName=");
        v15_4.append(v11);
        v15_4.append(", pureMessageContent=");
        v15_4.append(v12);
        v15_4.append(", conversationName=");
        v15_4.append(v13);
        v15_4.append(", detail2=");
        v15_4.append(v18);
        v15_4.append(", isGroupChat=");
        v15_4.append(v16);
        v15_4.append(", isAtAll=");
        v15_4.append(v17);
        v15_4.append(", parsedContent=");
        v15_4.append(v19);
        v15_4.append(", sortKey=");
        v15_4.append(v20);
        v15_4.append(", dedupKey=");
        v15_4.append(v14_2);
        v15_4.append(")");
        return v15_4.toString();
    }

    public final String u()
    {
        return this.c;
    }

    public final String v()
    {
        return this.a;
    }

    public final String w()
    {
        return this.l;
    }

    public final String x()
    {
        return this.f;
    }

    public final int y()
    {
        return this.g;
    }

    public final String z()
    {
        return this.r;
    }
}
