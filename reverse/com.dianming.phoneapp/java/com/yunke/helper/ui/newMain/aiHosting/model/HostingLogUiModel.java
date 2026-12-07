package com.yunke.helper.ui.newMain.aiHosting.model;
public final class HostingLogUiModel {
    public static final int C;
    private final String A;
    private final String B;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind h;
    private final boolean i;
    private final boolean j;
    private final java.util.List k;
    private final String l;
    private final String m;
    private final String n;
    private final String o;
    private final int p;
    private final String q;
    private final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile r;
    private final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns s;
    private final java.util.List t;
    private final String u;
    private final String v;
    private final java.util.List w;
    private final java.util.List x;
    private final String y;
    private final java.util.List z;

    static HostingLogUiModel()
    {
        return;
    }

    public HostingLogUiModel(String p17, String p18, String p19, String p20, String p21, String p22, String p23, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind p24, boolean p25, boolean p26, java.util.List p27, String p28, String p29, String p30, String p31, int p32, String p33, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile p34, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns p35, java.util.List p36, String p37, String p38, java.util.List p39, java.util.List p40, String p41, java.util.List p42, String p43, String p44)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "timeText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "dateKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "dateText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "dateYear");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "dateMonth");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "dateDay");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "kind");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "contentTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "contentText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "imageUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "videoUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "replyLine");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "messageLines");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "findFriendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "videoActions");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "videoLines");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "videoCommentText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "avatars");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "browseLine");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "platformTag");
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v0_23 = ;
v0_23.a = p17;
        v0_23.b = p18;
        v0_23.c = p19;
        v0_23.d = p20;
        v0_23.e = p21;
        v0_23.f = p22;
        v0_23.g = p23;
        v0_23.h = p24;
        v0_23.i = p25;
        v0_23.j = p26;
        v0_23.k = p27;
        v0_23.l = p28;
        v0_23.m = p29;
        v0_23.n = p30;
        v0_23.o = p31;
        v0_23.p = p32;
        v0_23.q = p33;
        v0_23.r = p34;
        v0_23.s = p35;
        v0_23.t = p36;
        v0_23.u = p37;
        v0_23.v = p38;
        v0_23.w = p39;
        v0_23.x = p40;
        v0_23.y = p41;
        v0_23.z = p42;
        v0_23.A = p43;
        v0_23.B = p44;
        return;
    }

    public synthetic HostingLogUiModel(String p33, String p34, String p35, String p36, String p37, String p38, String p39, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind p40, boolean p41, boolean p42, java.util.List p43, String p44, String p45, String p46, String p47, int p48, String p49, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile p50, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns p51, java.util.List p52, String p53, String p54, java.util.List p55, java.util.List p56, String p57, java.util.List p58, String p59, String p60, int p61, kotlin.jvm.internal.DefaultConstructorMarker p62)
    {
        String v8;
        if ((p61 & 16) == 0) {
            v8 = p37;
        } else {
            v8 = "";
        }
        String v9;
        if ((p61 & 32) == 0) {
            v9 = p38;
        } else {
            v9 = "";
        }
        String v10;
        if ((p61 & 64) == 0) {
            v10 = p39;
        } else {
            v10 = "";
        }
        boolean v12;
        if ((p61 & 256) == 0) {
            v12 = p41;
        } else {
            v12 = 1;
        }
        boolean v13;
        if ((p61 & 512) == 0) {
            v13 = p42;
        } else {
            v13 = 0;
        }
        java.util.List v14;
        if ((p61 & 1024) == 0) {
            v14 = p43;
        } else {
            v14 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v15;
        if ((p61 & 2048) == 0) {
            v15 = p44;
        } else {
            v15 = "";
        }
        String v16;
        if ((p61 & 4096) == 0) {
            v16 = p45;
        } else {
            v16 = "";
        }
        String v17;
        if ((p61 & 8192) == 0) {
            v17 = p46;
        } else {
            v17 = "";
        }
        String v18;
        if ((p61 & 16384) == 0) {
            v18 = p47;
        } else {
            v18 = "";
        }
        int v19;
        if ((32768 & p61) == 0) {
            v19 = p48;
        } else {
            v19 = 0;
        }
        String v20;
        if ((65536 & p61) == 0) {
            v20 = p49;
        } else {
            v20 = "";
        }
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile v21;
        if ((131072 & p61) == 0) {
            v21 = p50;
        } else {
            v21 = 0;
        }
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns v22;
        if ((262144 & p61) == 0) {
            v22 = p51;
        } else {
            v22 = 0;
        }
        java.util.List v23;
        if ((524288 & p61) == 0) {
            v23 = p52;
        } else {
            v23 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v24;
        if ((1048576 & p61) == 0) {
            v24 = p53;
        } else {
            v24 = "";
        }
        String v25;
        if ((2097152 & p61) == 0) {
            v25 = p54;
        } else {
            v25 = "";
        }
        java.util.List v26;
        if ((4194304 & p61) == 0) {
            v26 = p55;
        } else {
            v26 = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.List v27;
        if ((8388608 & p61) == 0) {
            v27 = p56;
        } else {
            v27 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v28;
        if ((16777216 & p61) == 0) {
            v28 = p57;
        } else {
            v28 = "";
        }
        java.util.List v29;
        if ((33554432 & p61) == 0) {
            v29 = p58;
        } else {
            v29 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v30;
        if ((67108864 & p61) == 0) {
            v30 = p59;
        } else {
            v30 = "";
        }
        String v31;
        if ((p61 & 134217728) == 0) {
            v31 = p60;
        } else {
            v31 = "";
        }
        this(p33, p34, p35, p36, v8, v9, v10, p40, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel D(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind p25, boolean p26, boolean p27, java.util.List p28, String p29, String p30, String p31, String p32, int p33, String p34, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile p35, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns p36, java.util.List p37, String p38, String p39, java.util.List p40, java.util.List p41, String p42, java.util.List p43, String p44, String p45, int p46, Object p47)
    {
        String v2_1;
        if ((p46 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.a;
        }
        String v3_1;
        if ((p46 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.b;
        }
        String v4_1;
        if ((p46 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.c;
        }
        String v5_1;
        if ((p46 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.d;
        }
        String v6_1;
        if ((p46 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.e;
        }
        String v7_1;
        if ((p46 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.f;
        }
        String v8_1;
        if ((p46 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.g;
        }
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind v9_1;
        if ((p46 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.h;
        }
        boolean v10_1;
        if ((p46 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.i;
        }
        boolean v11_1;
        if ((p46 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.j;
        }
        java.util.List v12_1;
        if ((p46 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.k;
        }
        String v13_1;
        if ((p46 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.l;
        }
        String v14_1;
        if ((p46 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.m;
        }
        String v15_1;
        if ((p46 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.n;
        }
        String v2_3;
        if ((p46 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.o;
        }
        String v1_8;
        if ((p46 & 32768) == 0) {
            v1_8 = p33;
        } else {
            v1_8 = p17.p;
        }
        String v1_9;
        if ((p46 & 65536) == 0) {
            v1_9 = p34;
        } else {
            v1_9 = p17.q;
        }
        String v1_10;
        if ((p46 & 131072) == 0) {
            v1_10 = p35;
        } else {
            v1_10 = p17.r;
        }
        String v1_11;
        if ((p46 & 262144) == 0) {
            v1_11 = p36;
        } else {
            v1_11 = p17.s;
        }
        String v1_12;
        if ((p46 & 524288) == 0) {
            v1_12 = p37;
        } else {
            v1_12 = p17.t;
        }
        String v1_13;
        if ((p46 & 1048576) == 0) {
            v1_13 = p38;
        } else {
            v1_13 = p17.u;
        }
        String v1_1;
        if ((p46 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.v;
        }
        String v1_2;
        if ((p46 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.w;
        }
        String v1_3;
        if ((p46 & 8388608) == 0) {
            v1_3 = p41;
        } else {
            v1_3 = p17.x;
        }
        String v1_4;
        if ((p46 & 16777216) == 0) {
            v1_4 = p42;
        } else {
            v1_4 = p17.y;
        }
        String v1_5;
        if ((p46 & 33554432) == 0) {
            v1_5 = p43;
        } else {
            v1_5 = p17.z;
        }
        String v1_6;
        if ((p46 & 67108864) == 0) {
            v1_6 = p44;
        } else {
            v1_6 = p17.A;
        }
        String v46_1;
        String v45_1;
        if ((p46 & 134217728) == 0) {
            v46_1 = p45;
            v45_1 = v1_6;
        } else {
            v45_1 = v1_6;
            v46_1 = p17.B;
        }
        return p17.C(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_8, v1_9, v1_10, v1_11, v1_12, v1_13, v1_1, v1_2, v1_3, v1_4, v1_5, v45_1, v46_1);
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind A()
    {
        return this.h;
    }

    public final boolean B()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel C(String p31, String p32, String p33, String p34, String p35, String p36, String p37, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind p38, boolean p39, boolean p40, java.util.List p41, String p42, String p43, String p44, String p45, int p46, String p47, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile p48, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns p49, java.util.List p50, String p51, String p52, java.util.List p53, java.util.List p54, String p55, java.util.List p56, String p57, String p58)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "timeText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "dateKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "dateText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "dateYear");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "dateMonth");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "dateDay");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "kind");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "contentTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "contentText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "imageUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p45, "videoUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p47, "replyLine");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "messageLines");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p51, "findFriendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p52, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "videoActions");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p54, "videoLines");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p55, "videoCommentText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p56, "avatars");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "browseLine");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "platformTag");
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel(p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56, p57, p58);
    }

    public final java.util.List E()
    {
        return this.z;
    }

    public final String F()
    {
        return this.A;
    }

    public final String G()
    {
        return this.m;
    }

    public final String H()
    {
        return this.l;
    }

    public final String I()
    {
        return this.g;
    }

    public final String J()
    {
        return this.c;
    }

    public final String K()
    {
        return this.f;
    }

    public final String L()
    {
        return this.d;
    }

    public final String M()
    {
        return this.e;
    }

    public final String N()
    {
        return this.u;
    }

    public final int O()
    {
        return this.p;
    }

    public final String P()
    {
        return this.n;
    }

    public final String Q()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind R()
    {
        return this.h;
    }

    public final java.util.List S()
    {
        return this.t;
    }

    public final String T()
    {
        return this.B;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile U()
    {
        return this.r;
    }

    public final String V()
    {
        return this.q;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns W()
    {
        return this.s;
    }

    public final String X()
    {
        return this.v;
    }

    public final String Y()
    {
        return this.b;
    }

    public final java.util.List Z()
    {
        return this.k;
    }

    public final String a()
    {
        return this.a;
    }

    public final java.util.List a0()
    {
        return this.w;
    }

    public final boolean b()
    {
        return this.j;
    }

    public final String b0()
    {
        return this.y;
    }

    public final java.util.List c()
    {
        return this.k;
    }

    public final java.util.List c0()
    {
        return this.x;
    }

    public final String d()
    {
        return this.l;
    }

    public final String d0()
    {
        return this.o;
    }

    public final String e()
    {
        return this.m;
    }

    public final boolean e0()
    {
        return this.j;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).g)) {
                                            if (this.h == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).h) {
                                                if (this.i == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).i) {
                                                    if (this.j == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).j) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).k)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.l, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).l)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.m, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).m)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.n, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).n)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.o, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).o)) {
                                                                            if (this.p == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).p) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.q, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).q)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.r, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).r)) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.s, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).s)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.t, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).t)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.u, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).u)) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.v, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).v)) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.w, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).w)) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.x, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).x)) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.y, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).y)) {
                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.z, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).z)) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.A, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).A)) {
                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.B, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p5).B)) {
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
            return 1;
        }
    }

    public final String f()
    {
        return this.n;
    }

    public final boolean f0()
    {
        return this.i;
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
        int v0_30 = ((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode());
        int v1_28 = this.i;
        int v2_0 = 1;
        if (v1_28 != 0) {
            v1_28 = 1;
        }
        int v1_30 = this.j;
        if (v1_30 == 0) {
            v2_0 = v1_30;
        }
        int v1_47;
        int v0_51 = (((((((((((((((((((v0_30 * 31) + v1_28) * 31) + v2_0) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + this.m.hashCode()) * 31) + this.n.hashCode()) * 31) + this.o.hashCode()) * 31) + Integer.hashCode(this.p)) * 31) + this.q.hashCode()) * 31);
        int v1_46 = this.r;
        int v2_1 = 0;
        if (v1_46 != 0) {
            v1_47 = v1_46.hashCode();
        } else {
            v1_47 = 0;
        }
        int v0_53 = ((v0_51 + v1_47) * 31);
        int v1_49 = this.s;
        if (v1_49 != 0) {
            v2_1 = v1_49.hashCode();
        }
        return (((((((((((((((((((v0_53 + v2_1) * 31) + this.t.hashCode()) * 31) + this.u.hashCode()) * 31) + this.v.hashCode()) * 31) + this.w.hashCode()) * 31) + this.x.hashCode()) * 31) + this.y.hashCode()) * 31) + this.z.hashCode()) * 31) + this.A.hashCode()) * 31) + this.B.hashCode());
    }

    public final String i()
    {
        return this.q;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile j()
    {
        return this.r;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns k()
    {
        return this.s;
    }

    public final String l()
    {
        return this.b;
    }

    public final java.util.List m()
    {
        return this.t;
    }

    public final String n()
    {
        return this.u;
    }

    public final String o()
    {
        return this.v;
    }

    public final java.util.List p()
    {
        return this.w;
    }

    public final java.util.List q()
    {
        return this.x;
    }

    public final String r()
    {
        return this.y;
    }

    public final java.util.List s()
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
        String v2 = this.b;
        String v3 = this.c;
        String v4 = this.d;
        String v5 = this.e;
        String v6 = this.f;
        String v7 = this.g;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind v8 = this.h;
        boolean v9 = this.i;
        boolean v10 = this.j;
        java.util.List v11 = this.k;
        String v12 = this.l;
        String v13 = this.m;
        String v14 = this.n;
        String v16 = this.o;
        int v17 = this.p;
        String v18 = this.q;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile v19 = this.r;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns v20 = this.s;
        java.util.List v21 = this.t;
        String v22 = this.u;
        String v23 = this.v;
        java.util.List v24 = this.w;
        java.util.List v25 = this.x;
        String v26 = this.y;
        java.util.List v27 = this.z;
        String v28 = this.A;
        String v15_13 = this.B;
        String v0_3 = new StringBuilder();
        String v29 = v15_13;
        v0_3.append("HostingLogUiModel(key=");
        v0_3.append(v1_0);
        v0_3.append(", timeText=");
        v0_3.append(v2);
        v0_3.append(", dateKey=");
        v0_3.append(v3);
        v0_3.append(", dateText=");
        v0_3.append(v4);
        v0_3.append(", dateYear=");
        v0_3.append(v5);
        v0_3.append(", dateMonth=");
        v0_3.append(v6);
        v0_3.append(", dateDay=");
        v0_3.append(v7);
        v0_3.append(", kind=");
        v0_3.append(v8);
        v0_3.append(", isShowFirst=");
        v0_3.append(v9);
        v0_3.append(", isShowEnd=");
        v0_3.append(v10);
        v0_3.append(", title=");
        v0_3.append(v11);
        v0_3.append(", contentTitle=");
        v0_3.append(v12);
        v0_3.append(", contentText=");
        v0_3.append(v13);
        v0_3.append(", imageUrl=");
        v0_3.append(v14);
        v0_3.append(", videoUrl=");
        v0_3.append(v16);
        v0_3.append(", imageCount=");
        v0_3.append(v17);
        v0_3.append(", replyLine=");
        v0_3.append(v18);
        v0_3.append(", profile=");
        v0_3.append(v19);
        v0_3.append(", sns=");
        v0_3.append(v20);
        v0_3.append(", messageLines=");
        v0_3.append(v21);
        v0_3.append(", findFriendName=");
        v0_3.append(v22);
        v0_3.append(", thirdUserId=");
        v0_3.append(v23);
        v0_3.append(", videoActions=");
        v0_3.append(v24);
        v0_3.append(", videoLines=");
        v0_3.append(v25);
        v0_3.append(", videoCommentText=");
        v0_3.append(v26);
        v0_3.append(", avatars=");
        v0_3.append(v27);
        v0_3.append(", browseLine=");
        v0_3.append(v28);
        v0_3.append(", platformTag=");
        v0_3.append(v29);
        v0_3.append(")");
        return v0_3.toString();
    }

    public final String u()
    {
        return this.B;
    }

    public final String v()
    {
        return this.c;
    }

    public final String w()
    {
        return this.d;
    }

    public final String x()
    {
        return this.e;
    }

    public final String y()
    {
        return this.f;
    }

    public final String z()
    {
        return this.g;
    }
}
