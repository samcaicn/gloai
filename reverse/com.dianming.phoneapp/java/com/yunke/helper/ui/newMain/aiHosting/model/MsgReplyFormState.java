package com.yunke.helper.ui.newMain.aiHosting.model;
public final class MsgReplyFormState {
    public static final int A = 10;
    public static final com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState$Companion q = None;
    public static final int r = 0;
    public static final int s = 1000;
    public static final int t = 0;
    public static final int u = 1000;
    public static final int v = 100;
    public static final int w = 1;
    public static final int x = 0;
    public static final int y = 0;
    public static final int z = 100;
    private final String a;
    private final boolean b;
    private final boolean c;
    private final boolean d;
    private final boolean e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final int n;
    private final int o;
    private final int p;

    static MsgReplyFormState()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.q = new com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState$Companion(0);
        return;
    }

    public MsgReplyFormState(String p2, boolean p3, boolean p4, boolean p5, boolean p6, boolean p7, boolean p8, boolean p9, boolean p10, boolean p11, boolean p12, boolean p13, boolean p14, int p15, int p16, int p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platformType");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        this.j = p11;
        this.k = p12;
        this.l = p13;
        this.m = p14;
        this.n = p15;
        this.o = p16;
        this.p = p17;
        return;
    }

    private final boolean Q()
    {
        if (this.b) {
            if ((!this.e) && (!this.f)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            if ((!this.e) && ((!this.f) && ((!this.g) && (!this.h)))) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState r(com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p17, String p18, boolean p19, boolean p20, boolean p21, boolean p22, boolean p23, boolean p24, boolean p25, boolean p26, boolean p27, boolean p28, boolean p29, boolean p30, int p31, int p32, int p33, int p34, Object p35)
    {
        int v2_1;
        if ((p34 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.a;
        }
        boolean v3_1;
        if ((p34 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.b;
        }
        boolean v4_1;
        if ((p34 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.c;
        }
        boolean v5_1;
        if ((p34 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.d;
        }
        boolean v6_1;
        if ((p34 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.e;
        }
        boolean v7_1;
        if ((p34 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.f;
        }
        boolean v8_1;
        if ((p34 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.g;
        }
        boolean v9_1;
        if ((p34 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.h;
        }
        boolean v10_1;
        if ((p34 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.i;
        }
        boolean v11_1;
        if ((p34 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.j;
        }
        boolean v12_1;
        if ((p34 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.k;
        }
        boolean v13_1;
        if ((p34 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.l;
        }
        boolean v14_1;
        if ((p34 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.m;
        }
        int v15_1;
        if ((p34 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.n;
        }
        int v2_3;
        if ((p34 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.o;
        }
        int v34_1;
        if ((p34 & 32768) == 0) {
            v34_1 = p33;
        } else {
            v34_1 = p17.p;
        }
        return p17.q(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v34_1);
    }

    public final int A()
    {
        return this.p;
    }

    public final String B()
    {
        return this.a;
    }

    public final boolean C()
    {
        return (this.b ^ 1);
    }

    public final boolean D()
    {
        return this.m;
    }

    public final boolean E()
    {
        return this.b;
    }

    public final boolean F()
    {
        return this.j;
    }

    public final boolean G()
    {
        return 1;
    }

    public final boolean H()
    {
        return this.i;
    }

    public final boolean I()
    {
        return this.l;
    }

    public final boolean J()
    {
        if ((!this.b) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.a, "qw"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean K()
    {
        return this.k;
    }

    public final boolean L()
    {
        return this.b;
    }

    public final int M()
    {
        boolean v1_0;
        java.util.Iterator v0_1 = Boolean.valueOf(this.i);
        Boolean v2_0 = 1;
        int v3 = 0;
        if ((!this.j) || (!this.G())) {
            v1_0 = 0;
        } else {
            v1_0 = 1;
        }
        Boolean v4_2;
        boolean v1_1 = Boolean.valueOf(v1_0);
        if ((!this.k) || (!this.L())) {
            v4_2 = 0;
        } else {
            v4_2 = 1;
        }
        Boolean v5_2;
        Boolean v4_3 = Boolean.valueOf(v4_2);
        if ((!this.l) || (!this.J())) {
            v5_2 = 0;
        } else {
            v5_2 = 1;
        }
        Boolean v5_3 = Boolean.valueOf(v5_2);
        if ((!this.m) || (!this.E())) {
            v2_0 = 0;
        }
        java.util.Iterator v0_3 = kotlin.collections.CollectionsKt.listOf(new Boolean[] {v0_1, v1_1, v4_3, v5_3, Boolean.valueOf(v2_0)}));
        if ((v0_3 == null) || (!v0_3.isEmpty())) {
            java.util.Iterator v0_4 = v0_3.iterator();
            while (v0_4.hasNext()) {
                if (((Boolean) v0_4.next()).booleanValue()) {
                    v3++;
                    if (v3 < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
            return v3;
        } else {
            return 0;
        }
    }

    public final boolean N()
    {
        return this.b;
    }

    public final boolean O()
    {
        return this.c;
    }

    public final boolean P()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.a, "wechat");
    }

    public final boolean R()
    {
        return this.b;
    }

    public final com.yunke.repository.model.MsgReplyConfigsEntity S()
    {
        String v1_1 = kotlin.collections.CollectionsKt.createListBuilder();
        if (this.c) {
            v1_1.add("1");
        }
        if (this.d) {
            v1_1.add("2");
        }
        String v5_0 = kotlin.collections.CollectionsKt.build(v1_1);
        String v1_0 = kotlin.collections.CollectionsKt.createListBuilder();
        if (this.e) {
            v1_0.add("1");
        }
        if (this.f) {
            v1_0.add("2");
        }
        if (this.g) {
            v1_0.add("3");
        }
        if (this.h) {
            v1_0.add("4");
        }
        String v1_2 = kotlin.collections.CollectionsKt.build(v1_0);
        int v2_6 = kotlin.collections.CollectionsKt.createListBuilder();
        if (this.i) {
            v2_6.add("1");
        }
        if (this.j) {
            v2_6.add("3");
        }
        if (this.k) {
            v2_6.add("34");
        }
        if (this.l) {
            v2_6.add("43");
        }
        if (this.m) {
            v2_6.add("49");
        }
        return new com.yunke.repository.model.MsgReplyConfigsEntity(com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.q.b(this.a), kotlin.collections.CollectionsKt.joinToString$default(v5_0, ",", 0, 0, 0, 0, 0, 62, 0), kotlin.collections.CollectionsKt.joinToString$default(v1_2, ",", 0, 0, 0, 0, 0, 62, 0), kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.build(v2_6), ",", 0, 0, 0, 0, 0, 62, 0), 0, String.valueOf(this.p), "0", String.valueOf(this.n), String.valueOf(this.o), 16, 0);
    }

    public final String T()
    {
        if ((this.c) || (this.d)) {
            if ((!this.d) || (this.Q())) {
                if (this.M() != 0) {
                    return 0;
                } else {
                    return "请至少选择一种接收类型";
                }
            } else {
                return "请至少选择一种群聊设置";
            }
        } else {
            return "请至少选择一种消息类型";
        }
    }

    public final String a()
    {
        return this.a;
    }

    public final boolean b()
    {
        return this.j;
    }

    public final boolean c()
    {
        return this.k;
    }

    public final boolean d()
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
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).b) {
                        if (this.c == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).c) {
                            if (this.d == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).d) {
                                if (this.e == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).e) {
                                    if (this.f == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).f) {
                                        if (this.g == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).g) {
                                            if (this.h == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).h) {
                                                if (this.i == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).i) {
                                                    if (this.j == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).j) {
                                                        if (this.k == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).k) {
                                                            if (this.l == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).l) {
                                                                if (this.m == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).m) {
                                                                    if (this.n == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).n) {
                                                                        if (this.o == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).o) {
                                                                            if (this.p == ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p5).p) {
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
            return 1;
        }
    }

    public final int f()
    {
        return this.n;
    }

    public final int g()
    {
        return this.o;
    }

    public final int h()
    {
        return this.p;
    }

    public int hashCode()
    {
        int vtmp1 = this.a.hashCode();
        int v1_6 = this.b;
        boolean v2 = 1;
        if (v1_6 != 0) {
            v1_6 = 1;
        }
        int v1_0 = this.c;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        int v1_1 = this.d;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        int v1_2 = this.e;
        if (v1_2 != 0) {
            v1_2 = 1;
        }
        int v1_3 = this.f;
        if (v1_3 != 0) {
            v1_3 = 1;
        }
        int v1_4 = this.g;
        if (v1_4 != 0) {
            v1_4 = 1;
        }
        int v1_5 = this.h;
        if (v1_5 != 0) {
            v1_5 = 1;
        }
        int v1_7 = this.i;
        if (v1_7 != 0) {
            v1_7 = 1;
        }
        int v1_8 = this.j;
        if (v1_8 != 0) {
            v1_8 = 1;
        }
        int v1_9 = this.k;
        if (v1_9 != 0) {
            v1_9 = 1;
        }
        int v1_10 = this.l;
        if (v1_10 != 0) {
            v1_10 = 1;
        }
        int v1_11 = this.m;
        if (v1_11 == 0) {
            v2 = v1_11;
        }
        return ((((((((((((((((((((((((((((((vtmp1 * 31) + v1_6) * 31) + v1_0) * 31) + v1_1) * 31) + v1_2) * 31) + v1_3) * 31) + v1_4) * 31) + v1_5) * 31) + v1_7) * 31) + v1_8) * 31) + v1_9) * 31) + v1_10) * 31) + v2) * 31) + Integer.hashCode(this.n)) * 31) + Integer.hashCode(this.o)) * 31) + Integer.hashCode(this.p));
    }

    public final boolean i()
    {
        return this.b;
    }

    public final boolean j()
    {
        return this.c;
    }

    public final boolean k()
    {
        return this.d;
    }

    public final boolean l()
    {
        return this.e;
    }

    public final boolean m()
    {
        return this.f;
    }

    public final boolean n()
    {
        return this.g;
    }

    public final boolean o()
    {
        return this.h;
    }

    public final boolean p()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState q(String p19, boolean p20, boolean p21, boolean p22, boolean p23, boolean p24, boolean p25, boolean p26, boolean p27, boolean p28, boolean p29, boolean p30, boolean p31, int p32, int p33, int p34)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "platformType");
        return new com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState(p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34);
    }

    public final int s()
    {
        return this.n;
    }

    public final int t()
    {
        return this.o;
    }

    public String toString()
    {
        String v1_0 = this.a;
        boolean v2 = this.b;
        boolean v3 = this.c;
        boolean v4 = this.d;
        boolean v5 = this.e;
        boolean v6 = this.f;
        boolean v7 = this.g;
        boolean v8 = this.h;
        boolean v9 = this.i;
        boolean v10 = this.j;
        boolean v11 = this.k;
        boolean v12 = this.l;
        boolean v13 = this.m;
        int v14 = this.n;
        int v16 = this.o;
        String v15_1 = this.p;
        String v0_2 = new StringBuilder();
        int v17 = v15_1;
        v0_2.append("MsgReplyFormState(platformType=");
        v0_2.append(v1_0);
        v0_2.append(", isMotoType=");
        v0_2.append(v2);
        v0_2.append(", singleSelected=");
        v0_2.append(v3);
        v0_2.append(", groupSelected=");
        v0_2.append(v4);
        v0_2.append(", groupAllSelected=");
        v0_2.append(v5);
        v0_2.append(", groupAtSelected=");
        v0_2.append(v6);
        v0_2.append(", groupQuoteReplySelected=");
        v0_2.append(v7);
        v0_2.append(", groupQuoteAtReplySelected=");
        v0_2.append(v8);
        v0_2.append(", receiveTextSelected=");
        v0_2.append(v9);
        v0_2.append(", receiveImageSelected=");
        v0_2.append(v10);
        v0_2.append(", receiveVoiceTextSelected=");
        v0_2.append(v11);
        v0_2.append(", receiveVideoSelected=");
        v0_2.append(v12);
        v0_2.append(", receiveFileSelected=");
        v0_2.append(v13);
        v0_2.append(", chatSplitMode=");
        v0_2.append(v14);
        v0_2.append(", contextCount=");
        v0_2.append(v16);
        v0_2.append(", intervalMs=");
        v0_2.append(v17);
        v0_2.append(")");
        return v0_2.toString();
    }

    public final boolean u()
    {
        return this.e;
    }

    public final boolean v()
    {
        return this.f;
    }

    public final boolean w()
    {
        return this.h;
    }

    public final boolean x()
    {
        return this.g;
    }

    public final boolean y()
    {
        return this.d;
    }

    public final boolean z()
    {
        if ((!this.b) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.a, "wechat"))) {
            return 0;
        } else {
            return 1;
        }
    }
}
