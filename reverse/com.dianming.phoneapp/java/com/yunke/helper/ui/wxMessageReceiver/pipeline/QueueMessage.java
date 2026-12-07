package com.yunke.helper.ui.wxMessageReceiver.pipeline;
public final class QueueMessage {
    private final String a;
    private final String b;
    private String c;
    private final String d;
    private String e;
    private final long f;
    private String g;
    private String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final String n;
    private final String o;
    private int p;
    private final int q;
    private final String r;
    private final String s;
    private final String t;

    public QueueMessage(String p17, String p18, String p19, String p20, String p21, long p22, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, int p33, int p34, String p35, String p36, String p37)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "svrid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "quoteMsgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "groupMemberNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "groupFriendWxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "imageBase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "imagePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "imageType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "istoSend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "isSender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "effectiveId");
        com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage v0_17 = ;
v0_17.a = p17;
        v0_17.b = p18;
        v0_17.c = p19;
        v0_17.d = p20;
        v0_17.e = p21;
        v0_17.f = p22;
        v0_17.g = p24;
        v0_17.h = p25;
        v0_17.i = p26;
        v0_17.j = p27;
        v0_17.k = p28;
        v0_17.l = p29;
        v0_17.m = p30;
        v0_17.n = p31;
        v0_17.o = p32;
        v0_17.p = p33;
        v0_17.q = p34;
        v0_17.r = p35;
        v0_17.s = p36;
        v0_17.t = p37;
        return;
    }

    public synthetic QueueMessage(String p26, String p27, String p28, String p29, String p30, long p31, String p33, String p34, String p35, String p36, String p37, String p38, String p39, String p40, String p41, int p42, int p43, String p44, String p45, String p46, int p47, kotlin.jvm.internal.DefaultConstructorMarker p48)
    {
        String v6;
        if ((p47 & 4) == 0) {
            v6 = p28;
        } else {
            v6 = "";
        }
        String v11;
        if ((p47 & 64) == 0) {
            v11 = p33;
        } else {
            v11 = "";
        }
        String v12;
        if ((p47 & 128) == 0) {
            v12 = p34;
        } else {
            v12 = "";
        }
        String v13;
        if ((p47 & 256) == 0) {
            v13 = p35;
        } else {
            v13 = "";
        }
        String v16;
        if ((p47 & 2048) == 0) {
            v16 = p38;
        } else {
            v16 = "";
        }
        String v17;
        if ((p47 & 4096) == 0) {
            v17 = p39;
        } else {
            v17 = "";
        }
        String v18;
        if ((p47 & 8192) == 0) {
            v18 = p40;
        } else {
            v18 = "";
        }
        String v19;
        if ((p47 & 16384) == 0) {
            v19 = p41;
        } else {
            v19 = "";
        }
        int v20;
        if ((32768 & p47) == 0) {
            v20 = p42;
        } else {
            v20 = 0;
        }
        String v23;
        if ((262144 & p47) == 0) {
            v23 = p45;
        } else {
            v23 = "0";
        }
        String v24;
        if ((p47 & 524288) == 0) {
            v24 = p46;
        } else {
            v24 = p26;
        }
        this(p26, p27, v6, p29, p30, p31, v11, v12, v13, p36, p37, v16, v17, v18, v19, v20, p43, p44, v23, v24);
        return;
    }

    public static synthetic com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage v(com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage p17, String p18, String p19, String p20, String p21, String p22, long p23, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, int p34, int p35, String p36, String p37, String p38, int p39, Object p40)
    {
        String v2_1;
        if ((p39 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.a;
        }
        String v3_1;
        if ((p39 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.b;
        }
        String v4_1;
        if ((p39 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.c;
        }
        String v5_1;
        if ((p39 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.d;
        }
        String v6_1;
        if ((p39 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.e;
        }
        long v7_1;
        if ((p39 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.f;
        }
        String v9_1;
        if ((p39 & 64) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.g;
        }
        String v10_1;
        if ((p39 & 128) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.h;
        }
        String v11_1;
        if ((p39 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.i;
        }
        String v12_1;
        if ((p39 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.j;
        }
        String v13_1;
        if ((p39 & 1024) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.k;
        }
        String v14_1;
        if ((p39 & 2048) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.l;
        }
        String v15_1;
        if ((p39 & 4096) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.m;
        }
        String v2_3;
        if ((p39 & 8192) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.n;
        }
        String v2_5;
        if ((p39 & 16384) == 0) {
            v2_5 = p33;
        } else {
            v2_5 = p17.o;
        }
        String v1_1;
        if ((p39 & 32768) == 0) {
            v1_1 = p34;
        } else {
            v1_1 = p17.p;
        }
        String v1_2;
        if ((p39 & 65536) == 0) {
            v1_2 = p35;
        } else {
            v1_2 = p17.q;
        }
        String v1_3;
        if ((p39 & 131072) == 0) {
            v1_3 = p36;
        } else {
            v1_3 = p17.r;
        }
        String v1_4;
        if ((p39 & 262144) == 0) {
            v1_4 = p37;
        } else {
            v1_4 = p17.s;
        }
        String v38_1;
        String v39_1;
        if ((p39 & 524288) == 0) {
            v39_1 = p38;
            v38_1 = v1_4;
        } else {
            v38_1 = v1_4;
            v39_1 = p17.t;
        }
        return p17.u(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v2_5, v1_1, v1_2, v1_3, v38_1, v39_1);
    }

    public final String A()
    {
        return this.o;
    }

    public final String B()
    {
        return this.n;
    }

    public final String C()
    {
        return this.i;
    }

    public final String D()
    {
        return this.g;
    }

    public final String E()
    {
        return this.h;
    }

    public final String F()
    {
        return this.k;
    }

    public final String G()
    {
        return this.l;
    }

    public final String H()
    {
        return this.m;
    }

    public final String I()
    {
        return this.r;
    }

    public final String J()
    {
        return this.c;
    }

    public final int K()
    {
        return this.p;
    }

    public final String L()
    {
        return this.a;
    }

    public final String M()
    {
        return this.d;
    }

    public final String N()
    {
        return this.j;
    }

    public final String O()
    {
        return this.b;
    }

    public final String P()
    {
        return this.s;
    }

    public final void Q(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }

    public final void R(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.g = p2;
        return;
    }

    public final void S(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.h = p2;
        return;
    }

    public final void T(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public final void U(int p1)
    {
        this.p = p1;
        return;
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
            if ((p8 instanceof com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).e)) {
                                    if (this.f == ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).f) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).h)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).i)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).j)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).k)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.l, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).l)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.m, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).m)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.n, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).n)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.o, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).o)) {
                                                                            if (this.p == ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).p) {
                                                                                if (this.q == ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).q) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.r, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).r)) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.s, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).s)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.t, ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) p8).t)) {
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

    public final int h()
    {
        return this.p;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + Long.hashCode(this.f)) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + this.m.hashCode()) * 31) + this.n.hashCode()) * 31) + this.o.hashCode()) * 31) + Integer.hashCode(this.p)) * 31) + Integer.hashCode(this.q)) * 31) + this.r.hashCode()) * 31) + this.s.hashCode()) * 31) + this.t.hashCode());
    }

    public final int i()
    {
        return this.q;
    }

    public final String j()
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

    public final String n()
    {
        return this.c;
    }

    public final String o()
    {
        return this.d;
    }

    public final String p()
    {
        return this.e;
    }

    public final long q()
    {
        return this.f;
    }

    public final String r()
    {
        return this.g;
    }

    public final String s()
    {
        return this.h;
    }

    public final String t()
    {
        return this.i;
    }

    public String toString()
    {
        String v1_0 = this.a;
        String v2 = this.b;
        String v3 = this.c;
        String v4 = this.d;
        String v5 = this.e;
        long v6 = this.f;
        String v8 = this.g;
        String v9 = this.h;
        String v10 = this.i;
        String v11 = this.j;
        String v12 = this.k;
        String v13 = this.l;
        String v14 = this.m;
        String v16 = this.n;
        String v17 = this.o;
        int v18 = this.p;
        int v19 = this.q;
        String v20 = this.r;
        String v21 = this.s;
        String v15_6 = this.t;
        String v0_3 = new StringBuilder();
        String v22 = v15_6;
        v0_3.append("QueueMessage(svrid=");
        v0_3.append(v1_0);
        v0_3.append(", wxid=");
        v0_3.append(v2);
        v0_3.append(", quoteMsgId=");
        v0_3.append(v3);
        v0_3.append(", talker=");
        v0_3.append(v4);
        v0_3.append(", content=");
        v0_3.append(v5);
        v0_3.append(", createTime=");
        v0_3.append(v6);
        v0_3.append(", groupMemberNickName=");
        v0_3.append(v8);
        v0_3.append(", groupName=");
        v0_3.append(v9);
        v0_3.append(", groupFriendWxid=");
        v0_3.append(v10);
        v0_3.append(", type=");
        v0_3.append(v11);
        v0_3.append(", imageBase=");
        v0_3.append(v12);
        v0_3.append(", imagePath=");
        v0_3.append(v13);
        v0_3.append(", imageType=");
        v0_3.append(v14);
        v0_3.append(", filePath=");
        v0_3.append(v16);
        v0_3.append(", fileName=");
        v0_3.append(v17);
        v0_3.append(", retryCount=");
        v0_3.append(v18);
        v0_3.append(", dialogType=");
        v0_3.append(v19);
        v0_3.append(", istoSend=");
        v0_3.append(v20);
        v0_3.append(", isSender=");
        v0_3.append(v21);
        v0_3.append(", effectiveId=");
        v0_3.append(v22);
        v0_3.append(")");
        return v0_3.toString();
    }

    public final com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage u(String p24, String p25, String p26, String p27, String p28, long p29, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, int p40, int p41, String p42, String p43, String p44)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "svrid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "quoteMsgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "groupMemberNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "groupFriendWxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "imageBase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "imagePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "imageType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "istoSend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "isSender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "effectiveId");
        return new com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage(p24, p25, p26, p27, p28, p29, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44);
    }

    public final String w()
    {
        return this.e;
    }

    public final long x()
    {
        return this.f;
    }

    public final int y()
    {
        return this.q;
    }

    public final String z()
    {
        return this.t;
    }
}
