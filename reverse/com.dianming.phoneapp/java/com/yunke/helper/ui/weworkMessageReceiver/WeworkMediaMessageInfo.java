package com.yunke.helper.ui.weworkMessageReceiver;
public final class WeworkMediaMessageInfo {
    public static final int I;
    private final String A;
    private final long B;
    private final boolean C;
    private final String D;
    private final long E;
    private final String F;
    private final boolean G;
    private final String H;
    private final String a;
    private final long b;
    private final int c;
    private final boolean d;
    private final String e;
    private final String f;
    private final int g;
    private final String h;
    private final String i;
    private final String j;
    private final int k;
    private final String l;
    private final String m;
    private final boolean n;
    private final String o;
    private final String p;
    private final long q;
    private final long r;
    private final String s;
    private final String t;
    private final String u;
    private final String v;
    private final boolean w;
    private final String x;
    private final int y;
    private final String z;

    static WeworkMediaMessageInfo()
    {
        return;
    }

    public WeworkMediaMessageInfo(String p17, long p18, int p20, boolean p21, String p22, String p23, int p24, String p25, String p26, String p27, int p28, String p29, String p30, boolean p31, String p32, String p33, long p34, long p36, String p38, String p39, String p40, String p41, boolean p42, String p43, int p44, String p45, String p46, long p47, boolean p49, String p50, long p51, String p53, boolean p54, String p55)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "mediaCategory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "messageCategory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "messageTypeDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "conversationId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "conversationName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "senderId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "groupSenderName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "localId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "remoteId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "pureMessageContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "mediaFailReason");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "imagePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "imageData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "imageType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p45, "filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p46, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "voiceText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "dedupKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p55, "istoSend");
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo v0_20 = ;
v0_20.a = p17;
        v0_20.b = p18;
        v0_20.c = p20;
        v0_20.d = p21;
        v0_20.e = p22;
        v0_20.f = p23;
        v0_20.g = p24;
        v0_20.h = p25;
        v0_20.i = p26;
        v0_20.j = p27;
        v0_20.k = p28;
        v0_20.l = p29;
        v0_20.m = p30;
        v0_20.n = p31;
        v0_20.o = p32;
        v0_20.p = p33;
        v0_20.q = p34;
        v0_20.r = p36;
        v0_20.s = p38;
        v0_20.t = p39;
        v0_20.u = p40;
        v0_20.v = p41;
        v0_20.w = p42;
        v0_20.x = p43;
        v0_20.y = p44;
        v0_20.z = p45;
        v0_20.A = p46;
        v0_20.B = p47;
        v0_20.C = p49;
        v0_20.D = p50;
        v0_20.E = p51;
        v0_20.F = p53;
        v0_20.G = p54;
        v0_20.H = p55;
        return;
    }

    public static synthetic com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo J(com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p17, String p18, long p19, int p21, boolean p22, String p23, String p24, int p25, String p26, String p27, String p28, int p29, String p30, String p31, boolean p32, String p33, String p34, long p35, long p37, String p39, String p40, String p41, String p42, boolean p43, String p44, int p45, String p46, String p47, long p48, boolean p50, String p51, long p52, String p54, boolean p55, String p56, int p57, int p58, Object p59)
    {
        boolean v2_6;
        if ((p57 & 1) == 0) {
            v2_6 = p18;
        } else {
            v2_6 = p17.a;
        }
        long v3_1;
        if ((p57 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.b;
        }
        int v5_1;
        if ((p57 & 4) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.c;
        }
        boolean v6_1;
        if ((p57 & 8) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.d;
        }
        String v7_1;
        if ((p57 & 16) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.e;
        }
        String v8_1;
        if ((p57 & 32) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.f;
        }
        int v9_1;
        if ((p57 & 64) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.g;
        }
        String v10_1;
        if ((p57 & 128) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.h;
        }
        String v11_1;
        if ((p57 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.i;
        }
        String v12_1;
        if ((p57 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.j;
        }
        int v13_1;
        if ((p57 & 1024) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.k;
        }
        String v14_1;
        if ((p57 & 2048) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.l;
        }
        String v15_1;
        if ((p57 & 4096) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.m;
        }
        boolean v2_8;
        if ((p57 & 8192) == 0) {
            v2_8 = p32;
        } else {
            v2_8 = p17.n;
        }
        boolean v2_10;
        String v19_2 = v2_8;
        if ((p57 & 16384) == 0) {
            v2_10 = p33;
        } else {
            v2_10 = p17.o;
        }
        String v1_12;
        if ((p57 & 32768) == 0) {
            v1_12 = p34;
        } else {
            v1_12 = p17.p;
        }
        String v1_13;
        String v21_1 = v1_12;
        long v20_1 = v2_10;
        if ((p57 & 65536) == 0) {
            v1_13 = p35;
        } else {
            v1_13 = p17.q;
        }
        String v1_14;
        int v22_2 = v1_13;
        if ((p57 & 131072) == 0) {
            v1_14 = p37;
        } else {
            v1_14 = p17.r;
        }
        String v1_15;
        String v24_2 = v1_14;
        if ((p57 & 262144) == 0) {
            v1_15 = p39;
        } else {
            v1_15 = p17.s;
        }
        boolean v2_13;
        if ((p57 & 524288) == 0) {
            v2_13 = p40;
        } else {
            v2_13 = p17.t;
        }
        String v1_16;
        int v26_2 = v1_15;
        if ((p57 & 1048576) == 0) {
            v1_16 = p41;
        } else {
            v1_16 = p17.u;
        }
        String v1_1;
        String v27_1 = v1_16;
        if ((p57 & 2097152) == 0) {
            v1_1 = p42;
        } else {
            v1_1 = p17.v;
        }
        String v1_2;
        String v28_1 = v1_1;
        if ((p57 & 4194304) == 0) {
            v1_2 = p43;
        } else {
            v1_2 = p17.w;
        }
        String v1_3;
        String v29_1 = v1_2;
        if ((p57 & 8388608) == 0) {
            v1_3 = p44;
        } else {
            v1_3 = p17.x;
        }
        String v1_4;
        int v30_1 = v1_3;
        if ((p57 & 16777216) == 0) {
            v1_4 = p45;
        } else {
            v1_4 = p17.y;
        }
        String v1_5;
        String v31_1 = v1_4;
        if ((p57 & 33554432) == 0) {
            v1_5 = p46;
        } else {
            v1_5 = p17.z;
        }
        String v1_6;
        String v32_1 = v1_5;
        if ((p57 & 67108864) == 0) {
            v1_6 = p47;
        } else {
            v1_6 = p17.A;
        }
        String v1_7;
        long v34_1 = v1_6;
        boolean v33_1 = v2_13;
        if ((p57 & 134217728) == 0) {
            v1_7 = p48;
        } else {
            v1_7 = p17.B;
        }
        String v1_8;
        String v35_1 = v1_7;
        if ((p57 & 268435456) == 0) {
            v1_8 = p50;
        } else {
            v1_8 = p17.C;
        }
        boolean v2_2;
        if ((p57 & 536870912) == 0) {
            v2_2 = p51;
        } else {
            v2_2 = p17.D;
        }
        String v1_9;
        boolean v37_1 = v1_8;
        String v38_0 = v2_2;
        if ((p57 & 1073741824) == 0) {
            v1_9 = p52;
        } else {
            v1_9 = p17.E;
        }
        String v1_10;
        long v39_1 = v1_9;
        if ((p57 & -2147483648) == 0) {
            v1_10 = p54;
        } else {
            v1_10 = p17.F;
        }
        boolean v2_4;
        if ((p58 & 1) == 0) {
            v2_4 = p55;
        } else {
            v2_4 = p17.G;
        }
        String v28_2;
        boolean v41_1;
        String v42_1;
        String v43_1;
        int v30_2;
        String v29_2;
        int v22_1;
        String v44_1;
        int v36;
        long v53;
        int v45_1;
        String v31_2;
        String v46_1;
        boolean v23_1;
        String v27_2;
        String v47_1;
        String v32_2;
        String v49;
        String v48_1;
        boolean v33_2;
        String v24_1;
        long v20_0;
        boolean v51_1;
        long v34_2;
        long v52_1;
        String v55_1;
        String v35_2;
        String v25_1;
        boolean v56_1;
        boolean v57_1;
        String v38_1;
        int v40_1;
        int v26_1;
        if ((p58 & 2) == 0) {
            v57_1 = p56;
            v55_1 = v1_10;
            v42_1 = v27_1;
            v43_1 = v28_1;
            v44_1 = v29_1;
            v45_1 = v30_1;
            v46_1 = v31_1;
            v47_1 = v32_1;
            v41_1 = v33_1;
            v48_1 = v34_1;
            v49 = v35_1;
            v51_1 = v37_1;
            v52_1 = v38_0;
            v53 = v39_1;
            v56_1 = v2_4;
            v27_2 = v10_1;
            v28_2 = v11_1;
            v29_2 = v12_1;
            v30_2 = v13_1;
            v31_2 = v14_1;
            v32_2 = v15_1;
            v33_2 = v19_2;
            v34_2 = v20_1;
            v35_2 = v21_1;
            v36 = v22_2;
            v38_1 = v24_2;
            v40_1 = v26_2;
            v20_0 = v3_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
        } else {
            v55_1 = v1_10;
            v57_1 = p17.H;
            v42_1 = v27_1;
            v43_1 = v28_1;
            v44_1 = v29_1;
            v45_1 = v30_1;
            v46_1 = v31_1;
            v47_1 = v32_1;
            v48_1 = v34_1;
            v49 = v35_1;
            v51_1 = v37_1;
            v52_1 = v38_0;
            v53 = v39_1;
            v56_1 = v2_4;
            v27_2 = v10_1;
            v28_2 = v11_1;
            v29_2 = v12_1;
            v30_2 = v13_1;
            v31_2 = v14_1;
            v32_2 = v15_1;
            v34_2 = v20_1;
            v35_2 = v21_1;
            v36 = v22_2;
            v38_1 = v24_2;
            v40_1 = v26_2;
            v41_1 = v33_1;
            v20_0 = v3_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v33_2 = v19_2;
        }
        return p17.I(v2_6, v20_0, v22_1, v23_1, v24_1, v25_1, v26_1, v27_2, v28_2, v29_2, v30_2, v31_2, v32_2, v33_2, v34_2, v35_2, v36, v38_1, v40_1, v41_1, v42_1, v43_1, v44_1, v45_1, v46_1, v47_1, v48_1, v49, v51_1, v52_1, v53, v55_1, v56_1, v57_1);
    }

    public final boolean A()
    {
        return this.G;
    }

    public final String B()
    {
        return this.H;
    }

    public final boolean C()
    {
        return this.d;
    }

    public final String D()
    {
        return this.e;
    }

    public final String E()
    {
        return this.f;
    }

    public final int F()
    {
        return this.g;
    }

    public final String G()
    {
        return this.h;
    }

    public final String H()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo I(String p42, long p43, int p45, boolean p46, String p47, String p48, int p49, String p50, String p51, String p52, int p53, String p54, String p55, boolean p56, String p57, String p58, long p59, long p61, String p63, String p64, String p65, String p66, boolean p67, String p68, int p69, String p70, String p71, long p72, boolean p74, String p75, long p76, String p78, boolean p79, String p80)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p47, "mediaCategory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p48, "messageCategory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "messageTypeDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p51, "conversationId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p52, "conversationName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p54, "senderId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p55, "groupSenderName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "localId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "remoteId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p63, "pureMessageContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p64, "mediaFailReason");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p65, "imagePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p66, "imageData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p68, "imageType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p70, "filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p71, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p75, "voiceText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p78, "dedupKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p80, "istoSend");
        return new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo(p42, p43, p45, p46, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56, p57, p58, p59, p61, p63, p64, p65, p66, p67, p68, p69, p70, p71, p72, p74, p75, p76, p78, p79, p80);
    }

    public final String K()
    {
        return this.i;
    }

    public final String L()
    {
        return this.j;
    }

    public final int M()
    {
        return this.k;
    }

    public final String N()
    {
        return this.F;
    }

    public final boolean O()
    {
        return this.d;
    }

    public final long P()
    {
        return this.B;
    }

    public final String Q()
    {
        return this.A;
    }

    public final String R()
    {
        return this.z;
    }

    public final String S()
    {
        return this.m;
    }

    public final String T()
    {
        return this.v;
    }

    public final String U()
    {
        return this.u;
    }

    public final int V()
    {
        return this.y;
    }

    public final String W()
    {
        return this.x;
    }

    public final String X()
    {
        return this.H;
    }

    public final String Y()
    {
        return this.o;
    }

    public final String Z()
    {
        return this.e;
    }

    public final String a()
    {
        return this.a;
    }

    public final String a0()
    {
        return this.t;
    }

    public final String b()
    {
        return this.j;
    }

    public final String b0()
    {
        return this.f;
    }

    public final int c()
    {
        return this.k;
    }

    public final long c0()
    {
        return this.q;
    }

    public final String d()
    {
        return this.l;
    }

    public final int d0()
    {
        return this.g;
    }

    public final String e()
    {
        return this.m;
    }

    public final String e0()
    {
        return this.h;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).a)) {
                    if (this.b == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).b) {
                        if (this.c == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).c) {
                            if (this.d == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).f)) {
                                        if (this.g == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).g) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).h)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).i)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).j)) {
                                                        if (this.k == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).k) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.l, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).l)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.m, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).m)) {
                                                                    if (this.n == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).n) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.o, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).o)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.p, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).p)) {
                                                                                if (this.q == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).q) {
                                                                                    if (this.r == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).r) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.s, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).s)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.t, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).t)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.u, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).u)) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.v, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).v)) {
                                                                                                        if (this.w == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).w) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.x, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).x)) {
                                                                                                                if (this.y == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).y) {
                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.z, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).z)) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.A, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).A)) {
                                                                                                                            if (this.B == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).B) {
                                                                                                                                if (this.C == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).C) {
                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.D, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).D)) {
                                                                                                                                        if (this.E == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).E) {
                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.F, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).F)) {
                                                                                                                                                if (this.G == ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).G) {
                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.H, ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) p8).H)) {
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

    public final String f0()
    {
        return this.s;
    }

    public final String g()
    {
        return this.o;
    }

    public final String g0()
    {
        return this.p;
    }

    public final String h()
    {
        return this.p;
    }

    public final String h0()
    {
        return this.l;
    }

    public int hashCode()
    {
        int v0_9 = ((((this.a.hashCode() * 31) + Long.hashCode(this.b)) * 31) + Integer.hashCode(this.c));
        int v1_15 = this.d;
        boolean v2 = 1;
        if (v1_15 != 0) {
            v1_15 = 1;
        }
        int v0_50 = ((((((((((((((((((((v0_9 * 31) + v1_15) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + Integer.hashCode(this.g)) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + Integer.hashCode(this.k)) * 31) + this.l.hashCode()) * 31) + this.m.hashCode());
        int v1_45 = this.n;
        if (v1_45 != 0) {
            v1_45 = 1;
        }
        int v0_3 = ((((((((((((((((((v0_50 * 31) + v1_45) * 31) + this.o.hashCode()) * 31) + this.p.hashCode()) * 31) + Long.hashCode(this.q)) * 31) + Long.hashCode(this.r)) * 31) + this.s.hashCode()) * 31) + this.t.hashCode()) * 31) + this.u.hashCode()) * 31) + this.v.hashCode());
        int v1_5 = this.w;
        if (v1_5 != 0) {
            v1_5 = 1;
        }
        int v0_17 = ((((((((((((v0_3 * 31) + v1_5) * 31) + this.x.hashCode()) * 31) + Integer.hashCode(this.y)) * 31) + this.z.hashCode()) * 31) + this.A.hashCode()) * 31) + Long.hashCode(this.B));
        int v1_16 = this.C;
        if (v1_16 != 0) {
            v1_16 = 1;
        }
        int v0_25 = ((((((((v0_17 * 31) + v1_16) * 31) + this.D.hashCode()) * 31) + Long.hashCode(this.E)) * 31) + this.F.hashCode());
        int v1_22 = this.G;
        if (v1_22 == 0) {
            v2 = v1_22;
        }
        return ((((v0_25 * 31) + v2) * 31) + this.H.hashCode());
    }

    public final long i()
    {
        return this.q;
    }

    public final long i0()
    {
        return this.r;
    }

    public final long j()
    {
        return this.r;
    }

    public final long j0()
    {
        return this.E;
    }

    public final String k()
    {
        return this.s;
    }

    public final String k0()
    {
        return this.a;
    }

    public final long l()
    {
        return this.b;
    }

    public final long l0()
    {
        return this.b;
    }

    public final String m()
    {
        return this.t;
    }

    public final int m0()
    {
        return this.c;
    }

    public final String n()
    {
        return this.u;
    }

    public final String n0()
    {
        return this.D;
    }

    public final String o()
    {
        return this.v;
    }

    public final boolean o0()
    {
        return this.n;
    }

    public final boolean p()
    {
        return this.w;
    }

    public final boolean p0()
    {
        return this.C;
    }

    public final String q()
    {
        return this.x;
    }

    public final boolean q0()
    {
        return this.G;
    }

    public final int r()
    {
        return this.y;
    }

    public final boolean r0()
    {
        return this.w;
    }

    public final String s()
    {
        return this.z;
    }

    public final String t()
    {
        return this.A;
    }

    public String toString()
    {
        String v1_0 = this.a;
        long v2 = this.b;
        int v4 = this.c;
        boolean v5 = this.d;
        String v6 = this.e;
        String v7 = this.f;
        int v8 = this.g;
        String v9 = this.h;
        String v10 = this.i;
        String v11 = this.j;
        int v12 = this.k;
        String v13 = this.l;
        boolean v16 = this.n;
        String v17 = this.o;
        String v18 = this.m;
        String v19 = this.p;
        long v20 = this.q;
        long v22 = this.r;
        String v24 = this.t;
        String v25 = this.u;
        String v26 = this.v;
        boolean v27 = this.w;
        String v28 = this.x;
        int v29 = this.y;
        String v30 = this.z;
        String v31 = this.s;
        String v32 = this.A;
        long v33 = this.B;
        boolean v35 = this.C;
        String v36 = this.D;
        long v37 = this.E;
        String v14_7 = this.F;
        boolean v39 = this.G;
        String v15_13 = this.H;
        String v0_3 = new StringBuilder();
        String v40 = v15_13;
        v0_3.append("WeworkMediaMessageInfo(source=");
        v0_3.append(v1_0);
        v0_3.append(", timestamp=");
        v0_3.append(v2);
        v0_3.append(", userIndex=");
        v0_3.append(v4);
        v0_3.append(", downloadSuccess=");
        v0_3.append(v5);
        v0_3.append(", mediaCategory=");
        v0_3.append(v6);
        v0_3.append(", messageCategory=");
        v0_3.append(v7);
        v0_3.append(", messageType=");
        v0_3.append(v8);
        v0_3.append(", messageTypeDesc=");
        v0_3.append(v9);
        v0_3.append(", conversationId=");
        v0_3.append(v10);
        v0_3.append(", conversationName=");
        v0_3.append(v11);
        v0_3.append(", conversationType=");
        v0_3.append(v12);
        v0_3.append(", senderId=");
        v0_3.append(v13);
        v0_3.append(", groupSenderName=");
        v0_3.append(v18);
        v0_3.append(", isAtMe=");
        v0_3.append(v16);
        v0_3.append(", localId=");
        v0_3.append(v17);
        v0_3.append(", remoteId=");
        v0_3.append(v19);
        v0_3.append(", messageTime=");
        v0_3.append(v20);
        v0_3.append(", sequence=");
        v0_3.append(v22);
        v0_3.append(", pureMessageContent=");
        v0_3.append(v31);
        v0_3.append(", mediaFailReason=");
        v0_3.append(v24);
        v0_3.append(", imagePath=");
        v0_3.append(v25);
        v0_3.append(", imageData=");
        v0_3.append(v26);
        v0_3.append(", isHdImage=");
        v0_3.append(v27);
        v0_3.append(", imageType=");
        v0_3.append(v28);
        v0_3.append(", imageSize=");
        v0_3.append(v29);
        v0_3.append(", filePath=");
        v0_3.append(v30);
        v0_3.append(", fileName=");
        v0_3.append(v32);
        v0_3.append(", fileLocalSize=");
        v0_3.append(v33);
        v0_3.append(", isFileDownloaded=");
        v0_3.append(v35);
        v0_3.append(", voiceText=");
        v0_3.append(v36);
        v0_3.append(", sortKey=");
        v0_3.append(v37);
        v0_3.append(", dedupKey=");
        v0_3.append(v14_7);
        v0_3.append(", isGroupChat=");
        v0_3.append(v39);
        v0_3.append(", istoSend=");
        v0_3.append(v40);
        v0_3.append(")");
        return v0_3.toString();
    }

    public final long u()
    {
        return this.B;
    }

    public final boolean v()
    {
        return this.C;
    }

    public final int w()
    {
        return this.c;
    }

    public final String x()
    {
        return this.D;
    }

    public final long y()
    {
        return this.E;
    }

    public final String z()
    {
        return this.F;
    }
}
