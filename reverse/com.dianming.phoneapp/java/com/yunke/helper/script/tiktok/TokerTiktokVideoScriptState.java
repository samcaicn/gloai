package com.yunke.helper.script.tiktok;
public final class TokerTiktokVideoScriptState {
    public static final int L = 8;
    private boolean A;
    private boolean B;
    private int C;
    private String D;
    private float E;
    private boolean F;
    private long G;
    private final com.yunke.repository.model.TokerLogModel H;
    private com.yunke.repository.model.TokerExecuteUserModel I;
    private com.yunke.repository.model.TokerExecuteVideoModel J;
    private com.yunke.repository.model.TokerContactsModel K;
    private com.yunke.repository.model.TiktokTaskConfigModel a;
    private String b;
    private boolean c;
    private long d;
    private boolean e;
    private int f;
    private int g;
    private int h;
    private int i;
    private final java.util.List j;
    private final java.util.List k;
    private final java.util.List l;
    private final java.util.List m;
    private final java.util.List n;
    private boolean o;
    private long p;
    private String q;
    private int r;
    private String s;
    private final java.util.List t;
    private final java.util.List u;
    private String v;
    private boolean w;
    private boolean x;
    private String y;
    private boolean z;

    static TokerTiktokVideoScriptState()
    {
        return;
    }

    public TokerTiktokVideoScriptState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 31, 0);
        return;
    }

    public TokerTiktokVideoScriptState(com.yunke.repository.model.TiktokTaskConfigModel p17, String p18, boolean p19, long p20, boolean p22, int p23, int p24, int p25, int p26, java.util.List p27, java.util.List p28, java.util.List p29, java.util.List p30, java.util.List p31, boolean p32, long p33, String p35, int p36, String p37, java.util.List p38, java.util.List p39, String p40, boolean p41, boolean p42, String p43, boolean p44, boolean p45, boolean p46, int p47, String p48, float p49, boolean p50, long p51, com.yunke.repository.model.TokerLogModel p53, com.yunke.repository.model.TokerExecuteUserModel p54, com.yunke.repository.model.TokerExecuteVideoModel p55, com.yunke.repository.model.TokerContactsModel p56)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "saveSendPrivateList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "showVideoList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "lookPersonList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "saveCommentLook");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "saveTiktokAvatar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "oldVideoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "showVideoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "aiTextList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "saveAiTextList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "replyBackContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "notAiMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p48, "oldCommentMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "tokerModel");
        com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v0_1 = ;
v0_1.a = p17;
        v0_1.b = p18;
        v0_1.c = p19;
        v0_1.d = p20;
        v0_1.e = p22;
        v0_1.f = p23;
        v0_1.g = p24;
        v0_1.h = p25;
        v0_1.i = p26;
        v0_1.j = p27;
        v0_1.k = p28;
        v0_1.l = p29;
        v0_1.m = p30;
        v0_1.n = p31;
        v0_1.o = p32;
        v0_1.p = p33;
        v0_1.q = p35;
        v0_1.r = p36;
        v0_1.s = p37;
        v0_1.t = p38;
        v0_1.u = p39;
        v0_1.v = p40;
        v0_1.w = p41;
        v0_1.x = p42;
        v0_1.y = p43;
        v0_1.z = p44;
        v0_1.A = p45;
        v0_1.B = p46;
        v0_1.C = p47;
        v0_1.D = p48;
        v0_1.E = p49;
        v0_1.F = p50;
        v0_1.G = p51;
        v0_1.H = p53;
        v0_1.I = p54;
        v0_1.J = p55;
        v0_1.K = p56;
        return;
    }

    public synthetic TokerTiktokVideoScriptState(com.yunke.repository.model.TiktokTaskConfigModel p43, String p44, boolean p45, long p46, boolean p48, int p49, int p50, int p51, int p52, java.util.List p53, java.util.List p54, java.util.List p55, java.util.List p56, java.util.List p57, boolean p58, long p59, String p61, int p62, String p63, java.util.List p64, java.util.List p65, String p66, boolean p67, boolean p68, String p69, boolean p70, boolean p71, boolean p72, int p73, String p74, float p75, boolean p76, long p77, com.yunke.repository.model.TokerLogModel p79, com.yunke.repository.model.TokerExecuteUserModel p80, com.yunke.repository.model.TokerExecuteVideoModel p81, com.yunke.repository.model.TokerContactsModel p82, int p83, int p84, kotlin.jvm.internal.DefaultConstructorMarker p85)
    {
        boolean v1_1;
        if ((p83 & 1) == 0) {
            v1_1 = p43;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        String v4 = "";
        if ((p83 & 2) == 0) {
            v3_1 = p44;
        } else {
            v3_1 = "";
        }
        boolean v5_1;
        if ((p83 & 4) == 0) {
            v5_1 = p45;
        } else {
            v5_1 = 0;
        }
        long v10;
        if ((p83 & 8) == 0) {
            v10 = p46;
        } else {
            v10 = 0;
        }
        boolean v7_2;
        if ((p83 & 16) == 0) {
            v7_2 = p48;
        } else {
            v7_2 = 0;
        }
        int v12_1;
        if ((p83 & 32) == 0) {
            v12_1 = p49;
        } else {
            v12_1 = 0;
        }
        int v13_1;
        if ((p83 & 64) == 0) {
            v13_1 = p50;
        } else {
            v13_1 = 0;
        }
        int v14_1;
        if ((p83 & 128) == 0) {
            v14_1 = p51;
        } else {
            v14_1 = 0;
        }
        int v15_1;
        if ((p83 & 256) == 0) {
            v15_1 = p52;
        } else {
            v15_1 = 0;
        }
        java.util.List v2_1;
        if ((p83 & 512) == 0) {
            v2_1 = p53;
        } else {
            v2_1 = new java.util.ArrayList();
        }
        java.util.List v6_1;
        if ((p83 & 1024) == 0) {
            v6_1 = p54;
        } else {
            v6_1 = new java.util.ArrayList();
        }
        java.util.List v8_1;
        if ((p83 & 2048) == 0) {
            v8_1 = p55;
        } else {
            v8_1 = new java.util.ArrayList();
        }
        java.util.List v9_1;
        if ((p83 & 4096) == 0) {
            v9_1 = p56;
        } else {
            v9_1 = new java.util.ArrayList();
        }
        boolean v1_3;
        com.yunke.repository.model.TiktokTaskConfigModel v16 = v1_1;
        if ((p83 & 8192) == 0) {
            v1_3 = p57;
        } else {
            v1_3 = new java.util.ArrayList();
        }
        boolean v1_6;
        boolean v46_2 = v1_3;
        if ((p83 & 16384) == 0) {
            v1_6 = p58;
        } else {
            v1_6 = 1;
        }
        long v17_2;
        if ((p83 & 32768) == 0) {
            v17_2 = p59;
        } else {
            v17_2 = 0;
        }
        String v19_2;
        if ((p83 & 65536) == 0) {
            v19_2 = p61;
        } else {
            v19_2 = "";
        }
        int v20_2;
        if ((p83 & 131072) == 0) {
            v20_2 = p62;
        } else {
            v20_2 = 0;
        }
        String v21_2;
        if ((p83 & 262144) == 0) {
            v21_2 = p63;
        } else {
            v21_2 = "";
        }
        java.util.List v22_2;
        if ((p83 & 524288) == 0) {
            v22_2 = p64;
        } else {
            v22_2 = new java.util.ArrayList();
        }
        java.util.List v23_0;
        if ((p83 & 1048576) == 0) {
            v23_0 = p65;
        } else {
            v23_0 = new java.util.ArrayList();
        }
        String v24_2;
        if ((p83 & 2097152) == 0) {
            v24_2 = p66;
        } else {
            v24_2 = "";
        }
        boolean v25_2;
        if ((p83 & 4194304) == 0) {
            v25_2 = p67;
        } else {
            v25_2 = 0;
        }
        boolean v26_2;
        if ((p83 & 8388608) == 0) {
            v26_2 = p68;
        } else {
            v26_2 = 0;
        }
        String v27_2;
        if ((p83 & 16777216) == 0) {
            v27_2 = p69;
        } else {
            v27_2 = "";
        }
        boolean v28_2;
        if ((p83 & 33554432) == 0) {
            v28_2 = p70;
        } else {
            v28_2 = 0;
        }
        boolean v29_2;
        if ((p83 & 67108864) == 0) {
            v29_2 = p71;
        } else {
            v29_2 = 0;
        }
        boolean v30_2;
        if ((p83 & 134217728) == 0) {
            v30_2 = p72;
        } else {
            v30_2 = 0;
        }
        int v31_2;
        if ((p83 & 268435456) == 0) {
            v31_2 = p73;
        } else {
            v31_2 = 0;
        }
        if ((p83 & 536870912) == 0) {
            v4 = p74;
        }
        float v32_4;
        if ((p83 & 1073741824) == 0) {
            v32_4 = p75;
        } else {
            v32_4 = 0;
        }
        boolean v0_2;
        if ((p83 & -2147483648) == 0) {
            v0_2 = p76;
        } else {
            v0_2 = 0;
        }
        long v33_2;
        if ((p84 & 1) == 0) {
            v33_2 = p77;
        } else {
            v33_2 = 0;
        }
        com.yunke.repository.model.TokerLogModel v35_1;
        if ((p84 & 2) == 0) {
            v35_1 = p79;
        } else {
            v35_1 = new com.yunke.repository.model.TokerLogModel;
            v35_1(0, 0, 0, 0, 15, 0);
        }
        com.yunke.repository.model.TokerExecuteUserModel v36_2;
        if ((p84 & 4) == 0) {
            v36_2 = p80;
        } else {
            v36_2 = 0;
        }
        com.yunke.repository.model.TokerExecuteVideoModel v37_2;
        if ((p84 & 8) == 0) {
            v37_2 = p81;
        } else {
            v37_2 = 0;
        }
        com.yunke.repository.model.TokerContactsModel v83_1;
        if ((p84 & 16) == 0) {
            v83_1 = p82;
        } else {
            v83_1 = 0;
        }
        this(v16, v3_1, v5_1, v10, v7_2, v12_1, v13_1, v14_1, v15_1, v2_1, v6_1, v8_1, v9_1, v46_2, v1_6, v17_2, v19_2, v20_2, v21_2, v22_2, v23_0, v24_2, v25_2, v26_2, v27_2, v28_2, v29_2, v30_2, v31_2, v4, v32_4, v0_2, v33_2, v35_1, v36_2, v37_2, v83_1);
        return;
    }

    public static synthetic com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState P(com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState p17, com.yunke.repository.model.TiktokTaskConfigModel p18, String p19, boolean p20, long p21, boolean p23, int p24, int p25, int p26, int p27, java.util.List p28, java.util.List p29, java.util.List p30, java.util.List p31, java.util.List p32, boolean p33, long p34, String p36, int p37, String p38, java.util.List p39, java.util.List p40, String p41, boolean p42, boolean p43, String p44, boolean p45, boolean p46, boolean p47, int p48, String p49, float p50, boolean p51, long p52, com.yunke.repository.model.TokerLogModel p54, com.yunke.repository.model.TokerExecuteUserModel p55, com.yunke.repository.model.TokerExecuteVideoModel p56, com.yunke.repository.model.TokerContactsModel p57, int p58, int p59, Object p60)
    {
        com.yunke.repository.model.TokerExecuteUserModel v2_3;
        if ((p58 & 1) == 0) {
            v2_3 = p18;
        } else {
            v2_3 = p17.a;
        }
        String v3_1;
        if ((p58 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.b;
        }
        boolean v4_1;
        if ((p58 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.c;
        }
        long v5_1;
        if ((p58 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.d;
        }
        boolean v7_1;
        if ((p58 & 16) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.e;
        }
        int v8_1;
        if ((p58 & 32) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.f;
        }
        int v9_1;
        if ((p58 & 64) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.g;
        }
        int v10_1;
        if ((p58 & 128) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.h;
        }
        int v11_1;
        if ((p58 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.i;
        }
        java.util.List v12_1;
        if ((p58 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.j;
        }
        java.util.List v13_1;
        if ((p58 & 1024) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.k;
        }
        java.util.List v14_1;
        if ((p58 & 2048) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.l;
        }
        java.util.List v15_1;
        if ((p58 & 4096) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.m;
        }
        com.yunke.repository.model.TokerExecuteUserModel v2_5;
        if ((p58 & 8192) == 0) {
            v2_5 = p32;
        } else {
            v2_5 = p17.n;
        }
        com.yunke.repository.model.TokerExecuteUserModel v2_7;
        com.yunke.repository.model.TiktokTaskConfigModel v19_2 = v2_5;
        if ((p58 & 16384) == 0) {
            v2_7 = p33;
        } else {
            v2_7 = p17.o;
        }
        com.yunke.repository.model.TokerContactsModel v1_16;
        String v20_2 = v2_7;
        if ((p58 & 32768) == 0) {
            v1_16 = p34;
        } else {
            v1_16 = p17.p;
        }
        com.yunke.repository.model.TokerContactsModel v1_17;
        boolean v21_2 = v1_16;
        if ((p58 & 65536) == 0) {
            v1_17 = p36;
        } else {
            v1_17 = p17.q;
        }
        com.yunke.repository.model.TokerExecuteUserModel v2_10;
        if ((p58 & 131072) == 0) {
            v2_10 = p37;
        } else {
            v2_10 = p17.r;
        }
        com.yunke.repository.model.TokerContactsModel v1_18;
        if ((p58 & 262144) == 0) {
            v1_18 = p38;
        } else {
            v1_18 = p17.s;
        }
        com.yunke.repository.model.TokerContactsModel v1_19;
        boolean v24_2 = v1_18;
        if ((p58 & 524288) == 0) {
            v1_19 = p39;
        } else {
            v1_19 = p17.t;
        }
        com.yunke.repository.model.TokerContactsModel v1_20;
        int v25_2 = v1_19;
        if ((p58 & 1048576) == 0) {
            v1_20 = p40;
        } else {
            v1_20 = p17.u;
        }
        com.yunke.repository.model.TokerContactsModel v1_1;
        int v26_1 = v1_20;
        if ((p58 & 2097152) == 0) {
            v1_1 = p41;
        } else {
            v1_1 = p17.v;
        }
        com.yunke.repository.model.TokerContactsModel v1_2;
        int v27_1 = v1_1;
        if ((p58 & 4194304) == 0) {
            v1_2 = p42;
        } else {
            v1_2 = p17.w;
        }
        com.yunke.repository.model.TokerContactsModel v1_3;
        int v28_1 = v1_2;
        if ((p58 & 8388608) == 0) {
            v1_3 = p43;
        } else {
            v1_3 = p17.x;
        }
        com.yunke.repository.model.TokerContactsModel v1_4;
        java.util.List v29_1 = v1_3;
        if ((p58 & 16777216) == 0) {
            v1_4 = p44;
        } else {
            v1_4 = p17.y;
        }
        com.yunke.repository.model.TokerContactsModel v1_5;
        java.util.List v30_1 = v1_4;
        if ((p58 & 33554432) == 0) {
            v1_5 = p45;
        } else {
            v1_5 = p17.z;
        }
        com.yunke.repository.model.TokerContactsModel v1_6;
        java.util.List v31_1 = v1_5;
        if ((p58 & 67108864) == 0) {
            v1_6 = p46;
        } else {
            v1_6 = p17.A;
        }
        com.yunke.repository.model.TokerContactsModel v1_7;
        java.util.List v32_1 = v1_6;
        if ((p58 & 134217728) == 0) {
            v1_7 = p47;
        } else {
            v1_7 = p17.B;
        }
        com.yunke.repository.model.TokerContactsModel v1_8;
        java.util.List v33_1 = v1_7;
        if ((p58 & 268435456) == 0) {
            v1_8 = p48;
        } else {
            v1_8 = p17.C;
        }
        com.yunke.repository.model.TokerContactsModel v1_9;
        String v34_1 = v1_8;
        if ((p58 & 536870912) == 0) {
            v1_9 = p49;
        } else {
            v1_9 = p17.D;
        }
        com.yunke.repository.model.TokerContactsModel v1_10;
        boolean v35_0 = v1_9;
        if ((p58 & 1073741824) == 0) {
            v1_10 = p50;
        } else {
            v1_10 = p17.E;
        }
        com.yunke.repository.model.TokerContactsModel v1_11;
        float v36_1 = v1_10;
        if ((p58 & -2147483648) == 0) {
            v1_11 = p51;
        } else {
            v1_11 = p17.F;
        }
        com.yunke.repository.model.TokerContactsModel v1_12;
        int v38_1 = v1_11;
        String v37_1 = v2_10;
        if ((p59 & 1) == 0) {
            v1_12 = p52;
        } else {
            v1_12 = p17.G;
        }
        com.yunke.repository.model.TokerContactsModel v1_13;
        boolean v39_1 = v1_12;
        if ((p59 & 2) == 0) {
            v1_13 = p54;
        } else {
            v1_13 = p17.H;
        }
        com.yunke.repository.model.TokerExecuteUserModel v2_1;
        if ((p59 & 4) == 0) {
            v2_1 = p55;
        } else {
            v2_1 = p17.I;
        }
        com.yunke.repository.model.TokerContactsModel v1_14;
        int v41_1 = v1_13;
        if ((p59 & 8) == 0) {
            v1_14 = p56;
        } else {
            v1_14 = p17.J;
        }
        java.util.List v44_1;
        String v53;
        java.util.List v45_1;
        int v41_2;
        String v20_1;
        java.util.List v46_1;
        java.util.List v30_2;
        java.util.List v47_1;
        int v38_2;
        int v26_2;
        java.util.List v31_2;
        java.util.List v48_1;
        java.util.List v29_2;
        int v43_1;
        boolean v49_1;
        int v25_1;
        int v42_1;
        long v50_1;
        int v28_2;
        java.util.List v32_2;
        boolean v24_1;
        float v51_1;
        int v52_1;
        int v40_1;
        java.util.List v55_1;
        boolean v39_2;
        boolean v21_1;
        com.yunke.repository.model.TokerExecuteUserModel v56_1;
        com.yunke.repository.model.TokerContactsModel v57_1;
        int v27_2;
        boolean v35_1;
        com.yunke.repository.model.TokerExecuteVideoModel v58_1;
        java.util.List v33_2;
        String v34_2;
        if ((p59 & 16) == 0) {
            v58_1 = p57;
            v57_1 = v1_14;
            v42_1 = v27_1;
            v43_1 = v28_1;
            v44_1 = v29_1;
            v45_1 = v30_1;
            v46_1 = v31_1;
            v47_1 = v32_1;
            v48_1 = v33_1;
            v49_1 = v34_1;
            v50_1 = v35_0;
            v51_1 = v36_1;
            v52_1 = v38_1;
            v53 = v39_1;
            v55_1 = v41_1;
            v56_1 = v2_1;
            v27_2 = v10_1;
            v28_2 = v11_1;
            v29_2 = v12_1;
            v30_2 = v13_1;
            v31_2 = v14_1;
            v32_2 = v15_1;
            v33_2 = v19_2;
            v34_2 = v20_2;
            v35_1 = v21_2;
            v39_2 = v24_2;
            v40_1 = v25_2;
            v41_2 = v26_1;
            v38_2 = v37_1;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_2 = v9_1;
        } else {
            v57_1 = v1_14;
            v58_1 = p17.K;
            v43_1 = v28_1;
            v44_1 = v29_1;
            v45_1 = v30_1;
            v46_1 = v31_1;
            v47_1 = v32_1;
            v48_1 = v33_1;
            v49_1 = v34_1;
            v50_1 = v35_0;
            v51_1 = v36_1;
            v52_1 = v38_1;
            v53 = v39_1;
            v55_1 = v41_1;
            v56_1 = v2_1;
            v28_2 = v11_1;
            v29_2 = v12_1;
            v30_2 = v13_1;
            v31_2 = v14_1;
            v32_2 = v15_1;
            v33_2 = v19_2;
            v34_2 = v20_2;
            v35_1 = v21_2;
            v39_2 = v24_2;
            v40_1 = v25_2;
            v41_2 = v26_1;
            v42_1 = v27_1;
            v38_2 = v37_1;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_2 = v9_1;
            v27_2 = v10_1;
        }
        return p17.O(v2_3, v20_1, v21_1, v5_1, v24_1, v25_1, v26_2, v27_2, v28_2, v29_2, v30_2, v31_2, v32_2, v33_2, v34_2, v35_1, v1_17, v38_2, v39_2, v40_1, v41_2, v42_1, v43_1, v44_1, v45_1, v46_1, v47_1, v48_1, v49_1, v50_1, v51_1, v52_1, v53, v55_1, v56_1, v57_1, v58_1);
    }

    public final String A()
    {
        return this.D;
    }

    public final boolean A0()
    {
        return this.x;
    }

    public final float B()
    {
        return this.E;
    }

    public final boolean B0()
    {
        return this.A;
    }

    public final boolean C()
    {
        return this.F;
    }

    public final void C0()
    {
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j.clear();
        this.k.clear();
        this.l.clear();
        this.m.clear();
        this.n.clear();
        this.o = 1;
        this.p = 0;
        this.q = "";
        this.r = 0;
        this.s = "";
        this.t.clear();
        this.u.clear();
        this.v = "";
        this.w = 0;
        this.x = 0;
        this.y = "";
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = "";
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H.getVideos().clear();
        this.H.setExecuteUser(0);
        this.I = 0;
        this.J = 0;
        this.K = 0;
        return;
    }

    public final long D()
    {
        return this.G;
    }

    public final void D0(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        if (!this.m.contains(p2)) {
            this.m.add(p2);
            float v2_4 = ((((float) this.m.size()) / ((float) p3)) * ((float) 100));
            if (this.E != v2_4) {
                this.E = v2_4;
            } else {
                return;
            }
        }
        return;
    }

    public final com.yunke.repository.model.TokerLogModel E()
    {
        return this.H;
    }

    public final void E0(boolean p1)
    {
        this.c = p1;
        return;
    }

    public final com.yunke.repository.model.TokerExecuteUserModel F()
    {
        return this.I;
    }

    public final void F0(long p1)
    {
        this.d = p1;
        return;
    }

    public final com.yunke.repository.model.TokerExecuteVideoModel G()
    {
        return this.J;
    }

    public final void G0(int p1)
    {
        this.g = p1;
        return;
    }

    public final com.yunke.repository.model.TokerContactsModel H()
    {
        return this.K;
    }

    public final void H0(com.yunke.repository.model.TokerContactsModel p1)
    {
        this.K = p1;
        return;
    }

    public final long I()
    {
        return this.d;
    }

    public final void I0(com.yunke.repository.model.TokerExecuteVideoModel p1)
    {
        this.J = p1;
        return;
    }

    public final boolean J()
    {
        return this.e;
    }

    public final void J0(boolean p1)
    {
        this.z = p1;
        return;
    }

    public final int K()
    {
        return this.f;
    }

    public final void K0(com.yunke.repository.model.TokerExecuteUserModel p1)
    {
        this.I = p1;
        return;
    }

    public final int L()
    {
        return this.g;
    }

    public final void L0(boolean p1)
    {
        this.o = p1;
        return;
    }

    public final int M()
    {
        return this.h;
    }

    public final void M0(boolean p1)
    {
        this.e = p1;
        return;
    }

    public final int N()
    {
        return this.i;
    }

    public final void N0(boolean p1)
    {
        this.B = p1;
        return;
    }

    public final com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState O(com.yunke.repository.model.TiktokTaskConfigModel p43, String p44, boolean p45, long p46, boolean p48, int p49, int p50, int p51, int p52, java.util.List p53, java.util.List p54, java.util.List p55, java.util.List p56, java.util.List p57, boolean p58, long p59, String p61, int p62, String p63, java.util.List p64, java.util.List p65, String p66, boolean p67, boolean p68, String p69, boolean p70, boolean p71, boolean p72, int p73, String p74, float p75, boolean p76, long p77, com.yunke.repository.model.TokerLogModel p79, com.yunke.repository.model.TokerExecuteUserModel p80, com.yunke.repository.model.TokerExecuteVideoModel p81, com.yunke.repository.model.TokerContactsModel p82)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "saveSendPrivateList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p54, "showVideoList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p55, "lookPersonList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p56, "saveCommentLook");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "saveTiktokAvatar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p61, "oldVideoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p63, "showVideoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p64, "aiTextList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p65, "saveAiTextList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p66, "replyBackContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p69, "notAiMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p74, "oldCommentMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p79, "tokerModel");
        return new com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState(p43, p44, p45, p46, p48, p49, p50, p51, p52, p53, p54, p55, p56, p57, p58, p59, p61, p62, p63, p64, p65, p66, p67, p68, p69, p70, p71, p72, p73, p74, p75, p76, p77, p79, p80, p81, p82);
    }

    public final void O0(boolean p1)
    {
        this.F = p1;
        return;
    }

    public final void P0(int p1)
    {
        this.C = p1;
        return;
    }

    public final java.util.List Q()
    {
        return this.t;
    }

    public final void Q0(boolean p1)
    {
        this.x = p1;
        return;
    }

    public final long R()
    {
        return this.d;
    }

    public final void R0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.y = p2;
        return;
    }

    public final int S()
    {
        return this.g;
    }

    public final void S0(int p1)
    {
        this.h = p1;
        return;
    }

    public final com.yunke.repository.model.TokerContactsModel T()
    {
        return this.K;
    }

    public final void T0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.D = p2;
        return;
    }

    public final com.yunke.repository.model.TokerExecuteVideoModel U()
    {
        return this.J;
    }

    public final void U0(int p1)
    {
        this.r = p1;
        return;
    }

    public final com.yunke.repository.model.TokerExecuteUserModel V()
    {
        return this.I;
    }

    public final void V0(float p1)
    {
        this.E = p1;
        return;
    }

    public final int W()
    {
        return this.C;
    }

    public final void W0(long p1)
    {
        this.G = p1;
        return;
    }

    public final java.util.List X()
    {
        return this.l;
    }

    public final void X0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.q = p2;
        return;
    }

    public final String Y()
    {
        return this.y;
    }

    public final void Y0(int p1)
    {
        this.i = p1;
        return;
    }

    public final int Z()
    {
        return this.h;
    }

    public final void Z0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.v = p2;
        return;
    }

    public final void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nickName");
        if (!this.l.contains(p2)) {
            this.l.add(p2);
        }
        return;
    }

    public final String a0()
    {
        return this.D;
    }

    public final void a1(boolean p1)
    {
        this.w = p1;
        return;
    }

    public final void b(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "uid");
        if (!this.j.contains(p2)) {
            this.j.add(p2);
        }
        return;
    }

    public final int b0()
    {
        return this.r;
    }

    public final void b1(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.s = p2;
        return;
    }

    public final void c(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        if (!this.k.contains(p2)) {
            this.k.add(p2);
        }
        return;
    }

    public final float c0()
    {
        return this.E;
    }

    public final void c1(long p1)
    {
        this.p = p1;
        return;
    }

    public final com.yunke.repository.model.TiktokTaskConfigModel d()
    {
        return this.a;
    }

    public final long d0()
    {
        return this.G;
    }

    public final void d1(com.yunke.repository.model.TiktokTaskConfigModel p1)
    {
        this.a = p1;
        return;
    }

    public final java.util.List e()
    {
        return this.j;
    }

    public final String e0()
    {
        return this.q;
    }

    public final void e1(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).b)) {
                        if (this.c == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).c) {
                            if (this.d == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).d) {
                                if (this.e == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).e) {
                                    if (this.f == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).f) {
                                        if (this.g == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).g) {
                                            if (this.h == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).h) {
                                                if (this.i == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).i) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).j)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).k)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.l, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).l)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.m, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).m)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.n, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).n)) {
                                                                        if (this.o == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).o) {
                                                                            if (this.p == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).p) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.q, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).q)) {
                                                                                    if (this.r == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).r) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.s, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).s)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.t, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).t)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.u, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).u)) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.v, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).v)) {
                                                                                                        if (this.w == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).w) {
                                                                                                            if (this.x == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).x) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.y, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).y)) {
                                                                                                                    if (this.z == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).z) {
                                                                                                                        if (this.A == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).A) {
                                                                                                                            if (this.B == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).B) {
                                                                                                                                if (this.C == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).C) {
                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.D, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).D)) {
                                                                                                                                        if (Float.compare(this.E, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).E) == 0) {
                                                                                                                                            if (this.F == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).F) {
                                                                                                                                                if (this.G == ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).G) {
                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.H, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).H)) {
                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.I, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).I)) {
                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.J, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).J)) {
                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.K, ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState) p8).K)) {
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

    public final java.util.List f()
    {
        return this.k;
    }

    public final int f0()
    {
        return this.i;
    }

    public final void f1(boolean p1)
    {
        this.A = p1;
        return;
    }

    public final java.util.List g()
    {
        return this.l;
    }

    public final String g0()
    {
        return this.v;
    }

    public final void g1(int p1)
    {
        this.f = p1;
        return;
    }

    public final java.util.List h()
    {
        return this.m;
    }

    public final boolean h0()
    {
        return this.w;
    }

    public int hashCode()
    {
        int v0_48;
        int v0_0 = this.a;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_48 = v0_0.hashCode();
        } else {
            v0_48 = 0;
        }
        int v0_1 = ((v0_48 * 31) + this.b.hashCode());
        com.yunke.repository.model.TokerContactsModel v2_7 = this.c;
        boolean v3 = 1;
        if (v2_7 != null) {
            v2_7 = 1;
        }
        int v0_40 = ((((v0_1 * 31) + v2_7) * 31) + Long.hashCode(this.d));
        com.yunke.repository.model.TokerContactsModel v2_30 = this.e;
        if (v2_30 != null) {
            v2_30 = 1;
        }
        int v0_62 = ((((((((((((((((((((v0_40 * 31) + v2_30) * 31) + Integer.hashCode(this.f)) * 31) + Integer.hashCode(this.g)) * 31) + Integer.hashCode(this.h)) * 31) + Integer.hashCode(this.i)) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + this.m.hashCode()) * 31) + this.n.hashCode());
        com.yunke.repository.model.TokerContactsModel v2_50 = this.o;
        if (v2_50 != null) {
            v2_50 = 1;
        }
        int v0_7 = ((((((((((((((((v0_62 * 31) + v2_50) * 31) + Long.hashCode(this.p)) * 31) + this.q.hashCode()) * 31) + Integer.hashCode(this.r)) * 31) + this.s.hashCode()) * 31) + this.t.hashCode()) * 31) + this.u.hashCode()) * 31) + this.v.hashCode());
        com.yunke.repository.model.TokerContactsModel v2_5 = this.w;
        if (v2_5 != null) {
            v2_5 = 1;
        }
        com.yunke.repository.model.TokerContactsModel v2_6 = this.x;
        if (v2_6 != null) {
            v2_6 = 1;
        }
        int v0_13 = ((((((v0_7 * 31) + v2_5) * 31) + v2_6) * 31) + this.y.hashCode());
        com.yunke.repository.model.TokerContactsModel v2_10 = this.z;
        if (v2_10 != null) {
            v2_10 = 1;
        }
        com.yunke.repository.model.TokerContactsModel v2_11 = this.A;
        if (v2_11 != null) {
            v2_11 = 1;
        }
        com.yunke.repository.model.TokerContactsModel v2_12 = this.B;
        if (v2_12 != null) {
            v2_12 = 1;
        }
        int v0_25 = ((((((((((((v0_13 * 31) + v2_10) * 31) + v2_11) * 31) + v2_12) * 31) + Integer.hashCode(this.C)) * 31) + this.D.hashCode()) * 31) + Float.hashCode(this.E));
        com.yunke.repository.model.TokerContactsModel v2_19 = this.F;
        if (v2_19 == null) {
            v3 = v2_19;
        }
        com.yunke.repository.model.TokerContactsModel v2_25;
        int v0_34 = (((((((v0_25 * 31) + v3) * 31) + Long.hashCode(this.G)) * 31) + this.H.hashCode()) * 31);
        com.yunke.repository.model.TokerContactsModel v2_24 = this.I;
        if (v2_24 != null) {
            v2_25 = v2_24.hashCode();
        } else {
            v2_25 = 0;
        }
        com.yunke.repository.model.TokerContactsModel v2_27;
        int v0_36 = ((v0_34 + v2_25) * 31);
        com.yunke.repository.model.TokerContactsModel v2_26 = this.J;
        if (v2_26 != null) {
            v2_27 = v2_26.hashCode();
        } else {
            v2_27 = 0;
        }
        int v0_38 = ((v0_36 + v2_27) * 31);
        com.yunke.repository.model.TokerContactsModel v2_28 = this.K;
        if (v2_28 != null) {
            v1 = v2_28.hashCode();
        }
        return (v0_38 + v1);
    }

    public final java.util.List i()
    {
        return this.n;
    }

    public final java.util.List i0()
    {
        return this.u;
    }

    public final boolean j()
    {
        return this.o;
    }

    public final java.util.List j0()
    {
        return this.m;
    }

    public final long k()
    {
        return this.p;
    }

    public final java.util.List k0()
    {
        return this.j;
    }

    public final String l()
    {
        return this.q;
    }

    public final java.util.List l0()
    {
        return this.n;
    }

    public final int m()
    {
        return this.r;
    }

    public final java.util.List m0()
    {
        return this.k;
    }

    public final String n()
    {
        return this.s;
    }

    public final String n0()
    {
        return this.s;
    }

    public final String o()
    {
        return this.b;
    }

    public final long o0()
    {
        return this.p;
    }

    public final java.util.List p()
    {
        return this.t;
    }

    public final com.yunke.repository.model.TiktokTaskConfigModel p0()
    {
        return this.a;
    }

    public final java.util.List q()
    {
        return this.u;
    }

    public final String q0()
    {
        return this.b;
    }

    public final String r()
    {
        return this.v;
    }

    public final com.yunke.repository.model.TokerLogModel r0()
    {
        return this.H;
    }

    public final boolean s()
    {
        return this.w;
    }

    public final int s0()
    {
        return this.f;
    }

    public final boolean t()
    {
        return this.x;
    }

    public final boolean t0()
    {
        return this.c;
    }

    public String toString()
    {
        String v1_0 = this.a;
        String v2 = this.b;
        boolean v3 = this.c;
        long v4 = this.d;
        boolean v6 = this.e;
        int v7 = this.f;
        int v8 = this.g;
        int v9 = this.h;
        int v10 = this.i;
        java.util.List v11 = this.j;
        java.util.List v12 = this.k;
        java.util.List v13 = this.l;
        java.util.List v16 = this.n;
        java.util.List v17 = this.m;
        boolean v18 = this.o;
        long v19 = this.p;
        int v21 = this.r;
        String v22 = this.s;
        java.util.List v23 = this.t;
        java.util.List v24 = this.u;
        String v25 = this.v;
        boolean v26 = this.w;
        boolean v27 = this.x;
        String v28 = this.y;
        boolean v29 = this.z;
        boolean v30 = this.A;
        boolean v31 = this.B;
        int v32 = this.C;
        String v33 = this.D;
        float v34 = this.E;
        String v35 = this.q;
        boolean v36 = this.F;
        long v37 = this.G;
        com.yunke.repository.model.TokerLogModel v14_4 = this.H;
        com.yunke.repository.model.TokerExecuteUserModel v39 = this.I;
        com.yunke.repository.model.TokerExecuteVideoModel v40 = this.J;
        String v15_19 = this.K;
        String v0_3 = new StringBuilder();
        com.yunke.repository.model.TokerContactsModel v41 = v15_19;
        v0_3.append("TokerTiktokVideoScriptState(taskConfig=");
        v0_3.append(v1_0);
        v0_3.append(", taskKey=");
        v0_3.append(v2);
        v0_3.append(", isAuto=");
        v0_3.append(v3);
        v0_3.append(", autoTime=");
        v0_3.append(v4);
        v0_3.append(", isFromActivity=");
        v0_3.append(v6);
        v0_3.append(", videoMatcheCount=");
        v0_3.append(v7);
        v0_3.append(", commentMatcheCount=");
        v0_3.append(v8);
        v0_3.append(", nowTotal=");
        v0_3.append(v9);
        v0_3.append(", postIndex=");
        v0_3.append(v10);
        v0_3.append(", saveSendPrivateList=");
        v0_3.append(v11);
        v0_3.append(", showVideoList=");
        v0_3.append(v12);
        v0_3.append(", lookPersonList=");
        v0_3.append(v13);
        v0_3.append(", saveCommentLook=");
        v0_3.append(v17);
        v0_3.append(", saveTiktokAvatar=");
        v0_3.append(v16);
        v0_3.append(", isFirstShow=");
        v0_3.append(v18);
        v0_3.append(", startLookTime=");
        v0_3.append(v19);
        v0_3.append(", oldVideoName=");
        v0_3.append(v35);
        v0_3.append(", oldLookNumber=");
        v0_3.append(v21);
        v0_3.append(", showVideoName=");
        v0_3.append(v22);
        v0_3.append(", aiTextList=");
        v0_3.append(v23);
        v0_3.append(", saveAiTextList=");
        v0_3.append(v24);
        v0_3.append(", replyBackContent=");
        v0_3.append(v25);
        v0_3.append(", replyBackContentType=");
        v0_3.append(v26);
        v0_3.append(", isNotAi=");
        v0_3.append(v27);
        v0_3.append(", notAiMsg=");
        v0_3.append(v28);
        v0_3.append(", isEnd=");
        v0_3.append(v29);
        v0_3.append(", isTimeOut=");
        v0_3.append(v30);
        v0_3.append(", isHasPrivateSendComment=");
        v0_3.append(v31);
        v0_3.append(", lastCheckedThreshold=");
        v0_3.append(v32);
        v0_3.append(", oldCommentMsg=");
        v0_3.append(v33);
        v0_3.append(", oldPgNumber=");
        v0_3.append(v34);
        v0_3.append(", isInconformity=");
        v0_3.append(v36);
        v0_3.append(", oldRefresh=");
        v0_3.append(v37);
        v0_3.append(", tokerModel=");
        v0_3.append(v14_4);
        v0_3.append(", executeUser=");
        v0_3.append(v39);
        v0_3.append(", currentVideo=");
        v0_3.append(v40);
        v0_3.append(", currentContact=");
        v0_3.append(v41);
        v0_3.append(")");
        return v0_3.toString();
    }

    public final String u()
    {
        return this.y;
    }

    public final boolean u0()
    {
        return this.z;
    }

    public final boolean v()
    {
        return this.z;
    }

    public final boolean v0()
    {
        return this.o;
    }

    public final boolean w()
    {
        return this.A;
    }

    public final boolean w0()
    {
        int v0_0 = this.a;
        if (v0_0 != 0) {
            if (this.h < v0_0.getTodayFollowMax()) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final boolean x()
    {
        return this.B;
    }

    public final boolean x0()
    {
        return this.e;
    }

    public final int y()
    {
        return this.C;
    }

    public final boolean y0()
    {
        return this.B;
    }

    public final boolean z()
    {
        return this.c;
    }

    public final boolean z0()
    {
        return this.F;
    }
}
