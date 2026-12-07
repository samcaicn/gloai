package com.yunke.helper.ui.wxMessageReceiver;
public final class WxMessage {
    public static final int y = 8;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final boolean h;
    private final boolean i;
    private final String j;
    private final String k;
    private final String l;
    private final boolean m;
    private final String n;
    private final String o;
    private final String p;
    private final int q;
    private final boolean r;
    private final String s;
    private final String t;
    private final com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult u;
    private final boolean v;
    private final boolean w;
    private final boolean x;

    static WxMessage()
    {
        return;
    }

    public WxMessage(String p10, String p11, String p12, String p13, String p14, String p15, String p16, boolean p17, boolean p18, String p19, String p20, String p21, boolean p22, String p23, String p24, String p25, int p26, boolean p27, String p28, String p29, com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult p30, boolean p31, boolean p32, boolean p33)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "svrid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "isSend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "imageBase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "imagePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "imageType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "fileName");
        this.a = p10;
        this.b = p11;
        this.c = p12;
        this.d = p13;
        this.e = p14;
        this.f = p15;
        this.g = p16;
        this.h = p17;
        this.i = p18;
        this.j = p19;
        this.k = p20;
        this.l = p21;
        this.m = p22;
        this.n = p23;
        this.o = p24;
        this.p = p25;
        this.q = p26;
        this.r = p27;
        this.s = p28;
        this.t = p29;
        this.u = p30;
        this.v = p31;
        this.w = p32;
        this.x = p33;
        return;
    }

    public synthetic WxMessage(String p27, String p28, String p29, String p30, String p31, String p32, String p33, boolean p34, boolean p35, String p36, String p37, String p38, boolean p39, String p40, String p41, String p42, int p43, boolean p44, String p45, String p46, com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult p47, boolean p48, boolean p49, boolean p50, int p51, kotlin.jvm.internal.DefaultConstructorMarker p52)
    {
        com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult v22;
        if ((p51 & 1048576) == 0) {
            v22 = p47;
        } else {
            v22 = 0;
        }
        this(p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, v22, p48, p49, p50);
        return;
    }

    public static synthetic com.yunke.helper.ui.wxMessageReceiver.WxMessage z(com.yunke.helper.ui.wxMessageReceiver.WxMessage p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, boolean p25, boolean p26, String p27, String p28, String p29, boolean p30, String p31, String p32, String p33, int p34, boolean p35, String p36, String p37, com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult p38, boolean p39, boolean p40, boolean p41, int p42, Object p43)
    {
        String v2_1;
        if ((p42 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.a;
        }
        String v3_1;
        if ((p42 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.b;
        }
        String v4_1;
        if ((p42 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.c;
        }
        String v5_1;
        if ((p42 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.d;
        }
        String v6_1;
        if ((p42 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.e;
        }
        String v7_1;
        if ((p42 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.f;
        }
        String v8_1;
        if ((p42 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.g;
        }
        boolean v9_1;
        if ((p42 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.h;
        }
        boolean v10_1;
        if ((p42 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.i;
        }
        String v11_1;
        if ((p42 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.j;
        }
        String v12_1;
        if ((p42 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.k;
        }
        String v13_1;
        if ((p42 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.l;
        }
        boolean v14_1;
        if ((p42 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.m;
        }
        String v15_1;
        if ((p42 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.n;
        }
        String v2_3;
        if ((p42 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.o;
        }
        boolean v1_4;
        if ((p42 & 32768) == 0) {
            v1_4 = p33;
        } else {
            v1_4 = p17.p;
        }
        boolean v1_5;
        if ((p42 & 65536) == 0) {
            v1_5 = p34;
        } else {
            v1_5 = p17.q;
        }
        boolean v1_6;
        if ((p42 & 131072) == 0) {
            v1_6 = p35;
        } else {
            v1_6 = p17.r;
        }
        boolean v1_7;
        if ((p42 & 262144) == 0) {
            v1_7 = p36;
        } else {
            v1_7 = p17.s;
        }
        boolean v1_8;
        if ((p42 & 524288) == 0) {
            v1_8 = p37;
        } else {
            v1_8 = p17.t;
        }
        boolean v1_9;
        if ((p42 & 1048576) == 0) {
            v1_9 = p38;
        } else {
            v1_9 = p17.u;
        }
        boolean v1_1;
        if ((p42 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.v;
        }
        boolean v1_2;
        if ((p42 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.w;
        }
        boolean v41_1;
        boolean v42_1;
        if ((p42 & 8388608) == 0) {
            v42_1 = p41;
            v41_1 = v1_2;
        } else {
            v41_1 = v1_2;
            v42_1 = p17.x;
        }
        return p17.y(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_4, v1_5, v1_6, v1_7, v1_8, v1_9, v1_1, v41_1, v42_1);
    }

    public final String A()
    {
        return this.j;
    }

    public final String B()
    {
        return this.d;
    }

    public final String C()
    {
        return this.g;
    }

    public final String D()
    {
        return this.t;
    }

    public final String E()
    {
        return this.s;
    }

    public final String F()
    {
        return this.n;
    }

    public final String G()
    {
        return this.o;
    }

    public final int H()
    {
        return this.q;
    }

    public final String I()
    {
        return this.p;
    }

    public final com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult J()
    {
        return this.u;
    }

    public final String K()
    {
        return this.l;
    }

    public final boolean L()
    {
        return this.w;
    }

    public final String M()
    {
        return this.b;
    }

    public final String N()
    {
        return this.c;
    }

    public final String O()
    {
        return this.k;
    }

    public final String P()
    {
        return this.e;
    }

    public final String Q()
    {
        return this.a;
    }

    public final boolean R()
    {
        return this.i;
    }

    public final boolean S()
    {
        return this.h;
    }

    public final boolean T()
    {
        return this.v;
    }

    public final boolean U()
    {
        return this.r;
    }

    public final boolean V()
    {
        return this.m;
    }

    public final boolean W()
    {
        return this.x;
    }

    public final String X()
    {
        return this.f;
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

    public final boolean e()
    {
        return this.m;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.wxMessageReceiver.WxMessage)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).g)) {
                                            if (this.h == ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).h) {
                                                if (this.i == ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).i) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).j)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).k)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.l, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).l)) {
                                                                if (this.m == ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).m) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.n, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).n)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.o, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).o)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.p, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).p)) {
                                                                                if (this.q == ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).q) {
                                                                                    if (this.r == ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).r) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.s, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).s)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.t, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).t)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.u, ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).u)) {
                                                                                                    if (this.v == ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).v) {
                                                                                                        if (this.w == ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).w) {
                                                                                                            if (this.x == ((com.yunke.helper.ui.wxMessageReceiver.WxMessage) p5).x) {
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
        return this.n;
    }

    public final String g()
    {
        return this.o;
    }

    public final String h()
    {
        return this.p;
    }

    public int hashCode()
    {
        int v0_22 = ((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode());
        boolean v1_15 = this.h;
        boolean v2 = 1;
        if (v1_15) {
            v1_15 = 1;
        }
        boolean v1_17 = this.i;
        if (v1_17) {
            v1_17 = 1;
        }
        boolean v1_19;
        int v0_27 = (((((v0_22 * 31) + v1_15) * 31) + v1_17) * 31);
        boolean v1_18 = this.j;
        int v3 = 0;
        if (v1_18) {
            v1_19 = v1_18.hashCode();
        } else {
            v1_19 = 0;
        }
        boolean v1_21;
        int v0_29 = ((v0_27 + v1_19) * 31);
        boolean v1_20 = this.k;
        if (v1_20) {
            v1_21 = v1_20.hashCode();
        } else {
            v1_21 = 0;
        }
        boolean v1_24;
        int v0_31 = ((v0_29 + v1_21) * 31);
        boolean v1_23 = this.l;
        if (v1_23) {
            v1_24 = v1_23.hashCode();
        } else {
            v1_24 = 0;
        }
        boolean v1_25 = this.m;
        if (v1_25) {
            v1_25 = 1;
        }
        int v0_44 = (((((((((((v0_31 + v1_24) * 31) + v1_25) * 31) + this.n.hashCode()) * 31) + this.o.hashCode()) * 31) + this.p.hashCode()) * 31) + Integer.hashCode(this.q));
        boolean v1_35 = this.r;
        if (v1_35) {
            v1_35 = 1;
        }
        int v0_4 = (((((((v0_44 * 31) + v1_35) * 31) + this.s.hashCode()) * 31) + this.t.hashCode()) * 31);
        boolean v1_2 = this.u;
        if (v1_2) {
            v3 = v1_2.hashCode();
        }
        boolean v1_4 = this.v;
        if (v1_4) {
            v1_4 = 1;
        }
        boolean v1_5 = this.w;
        if (v1_5) {
            v1_5 = 1;
        }
        boolean v1_6 = this.x;
        if (!v1_6) {
            v2 = v1_6;
        }
        return (((((((v0_4 + v3) * 31) + v1_4) * 31) + v1_5) * 31) + v2);
    }

    public final int i()
    {
        return this.q;
    }

    public final boolean j()
    {
        return this.r;
    }

    public final String k()
    {
        return this.s;
    }

    public final String l()
    {
        return this.b;
    }

    public final String m()
    {
        return this.t;
    }

    public final com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult n()
    {
        return this.u;
    }

    public final boolean o()
    {
        return this.v;
    }

    public final boolean p()
    {
        return this.w;
    }

    public final boolean q()
    {
        return this.x;
    }

    public final String r()
    {
        return this.c;
    }

    public final String s()
    {
        return this.d;
    }

    public final String t()
    {
        return this.e;
    }

    public String toString()
    {
        String v1_0 = this.a;
        String v2 = this.b;
        String v3 = this.c;
        String v4 = this.d;
        String v5 = this.e;
        String v6 = this.f;
        String v7 = this.g;
        boolean v8 = this.h;
        boolean v9 = this.i;
        String v10 = this.j;
        String v11 = this.k;
        String v12 = this.l;
        boolean v13 = this.m;
        String v14 = this.n;
        String v16 = this.o;
        String v17 = this.p;
        int v18 = this.q;
        boolean v19 = this.r;
        String v20 = this.s;
        String v21 = this.t;
        com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult v22 = this.u;
        boolean v23 = this.v;
        boolean v24 = this.w;
        String v15_9 = this.x;
        String v0_3 = new StringBuilder();
        boolean v25 = v15_9;
        v0_3.append("WxMessage(wxid=");
        v0_3.append(v1_0);
        v0_3.append(", svrid=");
        v0_3.append(v2);
        v0_3.append(", talker=");
        v0_3.append(v3);
        v0_3.append(", content=");
        v0_3.append(v4);
        v0_3.append(", type=");
        v0_3.append(v5);
        v0_3.append(", isSend=");
        v0_3.append(v6);
        v0_3.append(", createTime=");
        v0_3.append(v7);
        v0_3.append(", isAtMe=");
        v0_3.append(v8);
        v0_3.append(", isAtAll=");
        v0_3.append(v9);
        v0_3.append(", atUserList=");
        v0_3.append(v10);
        v0_3.append(", talkerDisplayName=");
        v0_3.append(v11);
        v0_3.append(", senderDisplayName=");
        v0_3.append(v12);
        v0_3.append(", isHdImage=");
        v0_3.append(v13);
        v0_3.append(", imageBase=");
        v0_3.append(v14);
        v0_3.append(", imagePath=");
        v0_3.append(v16);
        v0_3.append(", imageType=");
        v0_3.append(v17);
        v0_3.append(", imageSize=");
        v0_3.append(v18);
        v0_3.append(", isFileDownloaded=");
        v0_3.append(v19);
        v0_3.append(", filePath=");
        v0_3.append(v20);
        v0_3.append(", fileName=");
        v0_3.append(v21);
        v0_3.append(", referMessage=");
        v0_3.append(v22);
        v0_3.append(", isChatRoom=");
        v0_3.append(v23);
        v0_3.append(", shouldReply=");
        v0_3.append(v24);
        v0_3.append(", isReferMessage=");
        v0_3.append(v25);
        v0_3.append(")");
        return v0_3.toString();
    }

    public final String u()
    {
        return this.f;
    }

    public final String v()
    {
        return this.g;
    }

    public final boolean w()
    {
        return this.h;
    }

    public final boolean x()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.wxMessageReceiver.WxMessage y(String p27, String p28, String p29, String p30, String p31, String p32, String p33, boolean p34, boolean p35, String p36, String p37, String p38, boolean p39, String p40, String p41, String p42, int p43, boolean p44, String p45, String p46, com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult p47, boolean p48, boolean p49, boolean p50)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "svrid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "isSend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "imageBase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "imagePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "imageType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p45, "filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p46, "fileName");
        return new com.yunke.helper.ui.wxMessageReceiver.WxMessage(p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50);
    }
}
