package com.yunke.helper.task;
public class m4 {
    public static final String a = "";
    private static final String b = "";
    public static final String c = ".jpg";

    static m4()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(android.os.Environment.getExternalStorageDirectory());
        v0_1.append("/KK/Image/share/");
        com.yunke.helper.task.m4.a = v0_1.toString();
        String v0_3 = new StringBuilder();
        v0_3.append(android.os.Environment.getExternalStorageDirectory());
        v0_3.append("/KK/Image/video_share_used_pic.png");
        com.yunke.helper.task.m4.b = v0_3.toString();
        return;
    }

    public m4()
    {
        return;
    }

    public static synthetic void A(java.util.HashMap p1)
    {
        com.yunke.util.j.d("----defaultTask---startSearchLable----");
        com.yunke.helper.task.TaskId.start(89);
        com.yunke.helper.action.SyncLableBySearchMem.b = p1;
        com.yunke.helper.action.SyncLableBySearchMem.a = 0;
        return;
    }

    public static synthetic void A0(String p0, int p1, String p2, String p3, java.util.List p4, int p5)
    {
        com.yunke.helper.task.data.o.D(p0, p1, p2, p3, p4);
        com.yunke.helper.action.SayHelloMem.v(p5);
        com.yunke.helper.task.data.k.F(53, 0);
        if ((p4 == null) || (p4.isEmpty())) {
            com.yunke.helper.task.data.o0.v(p1);
        } else {
            com.yunke.helper.task.data.o0.x(0, p1, "");
        }
        com.yunke.helper.task.TaskId.start(53);
        com.yunke.helper.task.data.y0.l = com.yunke.helper.a0.n().p().K("default_float_window_tag");
        return;
    }

    public static synthetic void A1(String p0, java.util.List p1, int p2, java.util.List p3, String p4, String p5, String p6, java.util.List p7)
    {
        com.yunke.helper.task.data.q.w(p0, p1, p2, p3, p4, p5, p6, p7);
        com.yunke.helper.task.TaskId.start(146);
        return;
    }

    public static boolean A2(android.app.Activity p2, String p3, String p4, int p5)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.v3(p3, p4, p5));
    }

    public static boolean A3(android.app.Activity p6, String p7)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.g(p7), "标签", "", "同步");
    }

    public static boolean A4(android.app.Activity p8, String p9, String p10, android.graphics.Bitmap p11, String p12, String p13)
    {
        com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
        if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            com.yunke.helper.util.f.a(String.format("请先打开%s辅助服务", new Object[] {com.blankj.utilcode.util.h.l()})));
            com.yunke.helper.accessibility.n.I0(p8);
            return 0;
        } else {
            com.yunke.helper.task.TaskId.get().mCurrentId = 0;
            com.yunke.helper.action.SayHelloMem.R(p13);
            com.yunke.helper.task.TaskId.onlyStartTask(103);
            com.yunke.helper.a0.n().p().J(p8, p9, p10, p11, p12);
            return 1;
        }
    }

    public static synthetic void B(java.util.List p0, boolean p1, boolean p2)
    {
        com.yunke.helper.task.data.t0.e();
        com.yunke.helper.task.data.v0.m(p0, p1, p2);
        com.yunke.helper.task.TaskId.start(127);
        return;
    }

    public static synthetic void B0()
    {
        com.yunke.helper.task.TaskId.start(3);
        return;
    }

    public static synthetic void B1(java.util.List p0, java.util.List p1, String p2)
    {
        com.yunke.helper.task.data.g.B(p0, p1, p2);
        com.yunke.helper.task.TaskId.start(130);
        return;
    }

    public static boolean B2(android.app.Activity p7, String p8, String p9, String p10, boolean p11, int p12, boolean p13)
    {
        return com.yunke.helper.a0.n().C(p7, new com.yunke.helper.task.a4(p8, p9, p10, p12, p13, p11), "", "", "添加");
    }

    public static boolean B3(android.app.Activity p6, String p7, java.util.HashMap p8)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.n1(p7, p8), "标签", "", "同步");
    }

    public static boolean B4(android.app.Activity p19, java.util.LinkedHashMap p20, java.util.List p21, String p22, String p23, int p24, String p25, int p26, boolean p27, String p28, boolean p29, String p30, int p31, int p32, boolean p33, String p34, java.util.List p35)
    {
        return com.yunke.helper.task.m4.C4(p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, 1);
    }

    public static synthetic void C(String p1, boolean p2, String p3, String p4, java.util.List p5, int p6)
    {
        com.yunke.helper.task.TaskId.start(31);
        com.yunke.helper.task.data.h0.l0(p1, p2, p3, p4);
        if ((p5 == null) || (p5.isEmpty())) {
            com.yunke.helper.task.data.o0.v(p6);
        } else {
            com.yunke.helper.task.data.h0.g(p5);
            com.yunke.helper.task.data.o0.x(0, p6, "");
        }
        com.yunke.helper.task.data.s.c();
        return;
    }

    public static synthetic void C0(java.util.LinkedHashMap p8, java.util.List p9, java.util.List p10, String p11, String p12, String p13, int p14, int p15, java.util.List p16, boolean p17, String p18, int p19, int p20, boolean p21, java.util.List p22, boolean p23)
    {
        com.yunke.helper.task.data.w.I(p8, p9, p10, p11, p12, p13, p14, p15, p16);
        com.yunke.helper.task.data.o0.B(p15, p17, p18, p19, p20, p21, p22, 0);
        if (p8 == null) {
            com.yunke.helper.task.data.k.F(5, 0);
        } else {
            com.yunke.helper.task.data.k.F(85, 0);
        }
        if (p23) {
            com.yunke.helper.task.data.k.D();
        }
        if (p8 == null) {
            com.yunke.helper.task.TaskId.start(5);
        } else {
            com.yunke.helper.task.TaskId.start(85);
        }
        com.yunke.helper.task.m4.O1();
        return;
    }

    public static synthetic void C1(String p1, String p2, int p3, String p4, int p5, String p6, boolean p7, java.util.List p8, boolean p9)
    {
        com.yunke.helper.task.TaskId.start(8);
        com.yunke.helper.task.data.h0.i0(p1, p2, p3, p4, p5, p6, p7, p8);
        if ((p8 == null) || (p8.size() <= 0)) {
            com.yunke.helper.task.data.o0.A(p3, p9, 0);
        } else {
            com.yunke.helper.task.data.o0.A(0, p9, p3);
        }
        com.yunke.helper.task.data.s.c();
        com.yunke.helper.action.LabelSettingMem.x(p2, p8);
        return;
    }

    public static boolean C2(android.app.Activity p10, String p11, java.util.List p12, int p13, java.util.List p14, String p15, String p16, String p17, java.util.List p18)
    {
        return com.yunke.helper.a0.n().B(p10, new com.yunke.helper.task.g2(p11, p12, p13, p14, p15, p17, p16, p18));
    }

    public static boolean C3(android.app.Activity p10, String p11, String p12, java.util.List p13, int p14, int p15, int p16, int p17, java.util.List p18)
    {
        return com.yunke.helper.a0.n().C(p10, new com.yunke.helper.task.i0(p11, p12, p13, p14, p15, p18, p16, p17), "群组", "", "");
    }

    public static boolean C4(android.app.Activity p18, java.util.LinkedHashMap p19, java.util.List p20, String p21, String p22, int p23, String p24, int p25, boolean p26, String p27, boolean p28, String p29, int p30, int p31, boolean p32, String p33, java.util.List p34, boolean p35)
    {
        return com.yunke.helper.a0.n().E(p18, new com.yunke.helper.task.c1(p19, p20, p21, p24, p25, p23, p22, p27, p33, p34, p28, p29, p30, p31, p32, p26), p35);
    }

    public static synthetic void D(String p9, java.util.List p10, String p11, boolean p12, int p13, boolean p14, int p15)
    {
        com.yunke.helper.task.TaskId.start(58);
        com.yunke.helper.task.data.b.J(p9);
        com.yunke.helper.task.data.a.V(58, p10, 0, p11, p12, p13, p14, p15);
        return;
    }

    public static synthetic void D0(String p0)
    {
        com.yunke.helper.task.data.o0.C(p0);
        com.yunke.helper.task.TaskId.start(95);
        return;
    }

    public static synthetic void D1(String p0, String p1, String p2, String p3, String p4, java.util.List p5, int p6)
    {
        com.yunke.helper.task.data.w.G(p0, p1, p2, p3, p4, p5);
        com.yunke.helper.task.data.o0.w(p6, 0);
        com.yunke.helper.task.TaskId.start(97);
        return;
    }

    public static boolean D2(android.app.Activity p2)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.k1());
    }

    public static boolean D3(android.app.Activity p8, String p9, int p10, String p11, String p12, int p13, java.util.List p14)
    {
        return com.yunke.helper.a0.n().z(p8, 53, new com.yunke.helper.task.n2(p9, p10, p11, p12, p14, p13));
    }

    public static boolean D4(android.app.Activity p2, String p3, String p4, String p5)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.b3(p3, p4, p5));
    }

    public static synthetic void E(String p1, String p2, int p3, String p4, String p5)
    {
        com.yunke.helper.task.TaskId.start(26);
        com.yunke.helper.task.data.k.I(26, p1, p2, p3);
        com.yunke.helper.task.data.o.J(0, p3);
        com.yunke.helper.action.LabelSettingMem.v(p4, p5);
        return;
    }

    public static synthetic void E0(String p0, String p1)
    {
        com.yunke.helper.task.data.o0.D(p0, p1);
        com.yunke.helper.task.data.g.x();
        com.yunke.helper.task.TaskId.start(125);
        return;
    }

    public static synthetic void E1(java.util.List p2)
    {
        com.yunke.helper.task.TaskId.start(13);
        com.yunke.helper.task.data.k.K(13, p2, 0);
        return;
    }

    public static boolean E2(android.app.Activity p2)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.f1());
    }

    public static boolean E3(android.app.Activity p8, String p9, int p10, String p11, String p12, int p13, java.util.List p14)
    {
        return com.yunke.helper.a0.n().B(p8, new com.yunke.helper.task.p(p9, p10, p11, p12, p14, p13));
    }

    public static boolean E4(String p2, String p3, String p4, String p5)
    {
        com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
        return com.yunke.helper.a0.n().z(0, 71, new com.yunke.helper.task.x2(p2, p3, p4, p5));
    }

    public static synthetic void F(java.util.List p1, int p2, int p3, int p4, java.util.List p5)
    {
        com.yunke.helper.task.TaskId.start(166);
        com.yunke.helper.task.data.n0.C(p1, p2, p3, p4, p5);
        return;
    }

    public static synthetic void F0(android.app.Activity p0, String p1, String p2, String p3, String p4, String p5, String p6)
    {
        com.yunke.helper.task.m4.W1(p0, p1, p2, p3, p4);
        com.yunke.helper.task.TaskId.start(119);
        com.yunke.helper.task.data.d.p(p5, p6);
        return;
    }

    public static synthetic void F1()
    {
        com.yunke.helper.task.TaskId.start(44);
        return;
    }

    public static boolean F2(android.app.Activity p2, String p3)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.b2(p3));
    }

    public static boolean F3(android.app.Activity p7, String p8, int p9, String p10, String p11, int p12, java.util.List p13)
    {
        return com.yunke.helper.a0.n().C(p7, new com.yunke.helper.task.q(p8, p9, p10, p11, p13, p12), "群组", "", "");
    }

    public static void F4(android.app.Activity p2, int p3)
    {
        com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
        if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            com.yunke.helper.util.f.a(String.format("请先打开%s辅助服务", new Object[] {com.blankj.utilcode.util.h.l()})));
            com.yunke.helper.accessibility.n.I0(p2);
            return;
        } else {
            com.yunke.helper.task.TaskId.get().mCurrentId = 0;
            com.yunke.helper.task.data.h0.b0(0);
            com.yunke.helper.task.data.y0.e0(0, p3, 0, "");
            com.yunke.helper.task.TaskId.onlyStartTask(59);
            return;
        }
    }

    public static synthetic void G(java.util.ArrayList p0, int p1, String p2, String p3)
    {
        com.yunke.helper.task.data.c.g(p0, p1, p2, p3);
        com.yunke.helper.task.TaskId.start(135);
        return;
    }

    public static synthetic void G0(int p0, int p1, String p2, java.util.List p3, java.util.List p4, Long p5)
    {
        com.yunke.helper.task.data.h.H(p0, p1, p2, p3, p4, p5);
        com.yunke.helper.task.TaskId.start(140);
        return;
    }

    public static synthetic void G1(int p0, boolean p1)
    {
        com.yunke.helper.task.data.y0.m0(p0, p1);
        com.yunke.helper.task.TaskId.start(120);
        return;
    }

    public static boolean G2(android.app.Activity p7, int p8, int p9, String p10, String p11, java.util.List p12, Long p13)
    {
        return com.yunke.helper.a0.n().C(p7, new com.yunke.helper.task.a1(p8, p9, p10, p11, p12, p13), "标签", "", "拆分");
    }

    public static boolean G3(android.app.Activity p13, java.util.List p14, String p15, String p16, int p17, int p18, boolean p19, java.util.List p20, boolean p21, int p22, int p23, String p24, String p25)
    {
        return com.yunke.helper.a0.n().C(p13, new com.yunke.helper.task.d1(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24), "", p25, "添加");
    }

    public static boolean G4(android.app.Activity p6, int p7, boolean p8)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.n(p7, p8), "图片", "", "分享");
    }

    public static synthetic void H(String p0, java.util.List p1, Long p2)
    {
        com.yunke.helper.task.data.h.I(p0, p1, p2);
        com.yunke.helper.task.TaskId.start(154);
        return;
    }

    public static synthetic void H0(String p2, String p3, String p4, int p5, int p6, int p7, String p8, String p9, String p10, String p11, String p12)
    {
        com.yunke.helper.task.TaskId.start(1);
        com.yunke.helper.task.data.k.F(1, 0);
        com.yunke.helper.task.data.b.I(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        com.yunke.helper.task.data.o0.v(p5);
        return;
    }

    public static synthetic void H1(String p4, boolean p5, android.content.Context p6, java.util.LinkedList p7)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI"));
        v0_1.putExtra("Kdescription", p4);
        v0_1.setAction("android.intent.action.SEND_MULTIPLE");
        v0_1.setType("image/*");
        com.yunke.helper.task.TaskId.start(33);
        com.yunke.helper.task.data.y0.g0(p4, p5);
        if (!android.text.TextUtils.isEmpty(p4)) {
            ((android.content.ClipboardManager) p6.getSystemService("clipboard")).setPrimaryClip(android.content.ClipData.newPlainText(0, p4));
        }
        android.app.ProgressDialog v4_3 = new android.app.ProgressDialog(p6);
        v4_3.setCancelable(0);
        v4_3.show();
        com.yunke.helper.w0.a().c(new com.yunke.helper.task.c0(p7, p6, v0_1)).b(new com.yunke.helper.task.d0(v4_3)).c(new com.yunke.helper.task.e0(v4_3, p6, v0_1));
        return;
    }

    public static boolean H2(android.app.Activity p10, String p11, String p12, int p13, String p14, int p15, String p16, boolean p17, java.util.List p18)
    {
        return com.yunke.helper.task.m4.I2(p10, p11, p12, p13, p14, p15, p16, p17, p18, 1);
    }

    private static void H3(android.content.Context p2)
    {
        android.content.Intent v0_1 = new android.content.Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        v0_1.addFlags(268435456);
        p2.startActivity(v0_1);
        return;
    }

    public static void H4(android.content.Context p2, String p3)
    {
        com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
        if (!android.text.TextUtils.isEmpty(p3)) {
            if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                String v2_2 = ((android.content.ClipboardManager) p2.getSystemService("clipboard"));
                if (v2_2 != null) {
                    v2_2.setPrimaryClip(android.content.ClipData.newPlainText(0, p3));
                    com.yunke.helper.util.f.a("文案已复制到粘贴板");
                }
            } else {
                com.yunke.helper.task.TaskId.get().mCurrentId = 0;
                com.yunke.helper.task.data.h0.b0(p3);
                com.yunke.helper.task.TaskId.onlyStartTask(22);
                return;
            }
        }
        return;
    }

    public static synthetic void I()
    {
        com.yunke.helper.task.TaskId.start(77);
        return;
    }

    public static synthetic void I0(String p1)
    {
        com.yunke.helper.task.TaskId.start(25);
        com.yunke.helper.task.data.h0.d0(0, p1);
        return;
    }

    private static byte[] I1(android.graphics.Bitmap p4)
    {
        java.io.ByteArrayOutputStream v0_0 = 0;
        int v1 = 100;
        while (v1 > 10) {
            v0_0 = new java.io.ByteArrayOutputStream();
            p4.compress(android.graphics.Bitmap$CompressFormat.JPEG, v1, v0_0);
            v1 -= 10;
            if (v0_0.size() < 32768) {
                break;
            }
        }
        p4.recycle();
        return v0_0.toByteArray();
    }

    public static boolean I2(android.app.Activity p10, String p11, String p12, int p13, String p14, int p15, String p16, boolean p17, java.util.List p18, boolean p19)
    {
        return com.yunke.helper.a0.n().E(p10, new com.yunke.helper.task.b4(p11, p12, p13, p14, p15, p16, p18, p17), p19);
    }

    public static boolean I3(android.app.Activity p7, String p8, String p9, int p10, String p11, String p12)
    {
        return com.yunke.helper.a0.n().z(p7, 26, new com.yunke.helper.task.s0(p8, p9, p10, p12, p11));
    }

    public static void I4(android.content.Context p2, String p3)
    {
        com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
        if (!android.text.TextUtils.isEmpty(p3)) {
            if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                String v2_2 = ((android.content.ClipboardManager) p2.getSystemService("clipboard"));
                if (v2_2 != null) {
                    v2_2.setPrimaryClip(android.content.ClipData.newPlainText(0, p3));
                    com.yunke.helper.util.f.a("文案已复制到粘贴板");
                }
            } else {
                com.yunke.helper.task.TaskId.get().mCurrentId = 0;
                com.yunke.helper.task.data.h0.b0(p3);
                com.yunke.helper.task.data.y0.e0(0, 0, 0, "");
                com.yunke.helper.task.TaskId.onlyStartTask(23);
                return;
            }
        }
        return;
    }

    public static synthetic void J(java.util.List p0)
    {
        com.yunke.helper.task.data.a0.t(p0);
        com.yunke.helper.task.TaskId.start(114);
        return;
    }

    public static synthetic void J0(java.util.List p0, String p1)
    {
        com.yunke.helper.task.data.w0.g(p0, p1);
        com.yunke.helper.task.TaskId.start(79);
        return;
    }

    private static String J1(String p3)
    {
        if (p3 != null) {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append(p3);
            v0_2.append(System.currentTimeMillis());
            return v0_2.toString();
        } else {
            return String.valueOf(System.currentTimeMillis());
        }
    }

    public static boolean J2(android.app.Activity p10, String p11, String p12, String p13, int p14, String p15, int p16, boolean p17, java.util.List p18)
    {
        return com.yunke.helper.task.m4.K2(p10, p11, p12, p13, p14, p15, p16, p17, p18, 1);
    }

    public static boolean J3(android.app.Activity p10, String p11, java.util.List p12, Long p13, int p14, java.util.List p15, java.util.List p16, int p17, String p18)
    {
        return com.yunke.helper.a0.n().C(p10, new com.yunke.helper.task.e(p11, p12, p13, p14, p15, p16, p17, p18), "一键操作", "", "");
    }

    public static boolean J4(android.app.Activity p2)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.r0());
    }

    public static synthetic void K()
    {
        com.yunke.helper.task.TaskId.start(96);
        return;
    }

    public static synthetic void K0()
    {
        com.yunke.helper.task.TaskId.start(129);
        com.yunke.helper.task.data.g.x();
        return;
    }

    public static void K1()
    {
        com.yunke.helper.a0.n().p().h0(Boolean.FALSE);
        com.yunke.helper.task.TaskId.get().mCancel = 1;
        com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
        com.yunke.helper.task.TaskId.get().mInputCancel = 1;
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    public static boolean K2(android.app.Activity p10, String p11, String p12, String p13, int p14, String p15, int p16, boolean p17, java.util.List p18, boolean p19)
    {
        return com.yunke.helper.a0.n().C(p10, new com.yunke.helper.task.l3(p12, p13, p14, p16, p18, p11, p15, p17), "群组", "", "");
    }

    public static boolean K3(android.app.Activity p6, String p7, java.util.List p8, Long p9)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.r3(p7, p8, p9), "标签好友", "", "提取");
    }

    public static boolean K4(java.util.List p2, boolean p3)
    {
        com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
        return com.yunke.helper.a0.n().B(0, new com.yunke.helper.task.q1(p2, p3));
    }

    public static synthetic void L()
    {
        com.yunke.helper.BackToMainUiService.e(com.yunke.helper.a0.n().p().a(), 111);
        return;
    }

    public static synthetic void L0(java.util.List p1)
    {
        com.yunke.helper.task.TaskId.start(116);
        com.yunke.helper.task.data.a0.x(p1);
        return;
    }

    public static void L1(android.content.Context p2, String p3)
    {
        try {
            p2.getContentResolver().delete(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, "_data=?", new String[] {p3}));
        } catch (Exception) {
        }
        return;
    }

    public static boolean L2(android.app.Activity p6)
    {
        return com.yunke.helper.a0.n().A(p6, 68, new com.yunke.helper.task.z(), "内容", "");
    }

    public static boolean L3(android.app.Activity p6, java.util.List p7, java.util.List p8, Long p9)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.y2(p7, p8, p9), "标签好友", "", "排除");
    }

    public static boolean L4(android.app.Activity p2, int p3)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.h2(p3));
    }

    public static synthetic void M(String p0, String p1, String p2, String p3, int p4)
    {
        com.yunke.helper.task.data.s0.f(p0, p1, p2, p3, p4);
        com.yunke.helper.task.TaskId.start(164);
        return;
    }

    public static synthetic void M0(boolean p8, Long p9, Long p10, String p11, String p12, String p13, java.util.List p14)
    {
        if (p8 != 0) {
            com.yunke.helper.task.m4.P1();
        }
        com.yunke.helper.task.data.y0.k0(1, p9, p10, p11, p12, p13, p8, p14);
        com.yunke.helper.task.TaskId.start(40);
        return;
    }

    public static void M1(android.content.Context p5)
    {
        java.util.Iterator v0_5 = new java.io.File(com.yunke.helper.task.m4.a).listFiles();
        if (v0_5 != null) {
            android.net.Uri v1_4 = v0_5.length;
            int v2_1 = 0;
            while (v2_1 < v1_4) {
                java.util.Iterator v3 = v0_5[v2_1];
                com.yunke.helper.task.m4.L1(p5, v3.getAbsolutePath());
                v3.delete();
                v2_1++;
            }
        }
        java.util.List v5_1 = p5.getContentResolver();
        java.util.Iterator v0_3 = com.yunke.helper.task.TaskId.get().mUriCaches.iterator();
        while (v0_3.hasNext()) {
            android.net.Uri v1_3 = ((android.net.Uri) v0_3.next());
            v5_1.delete(v1_3, 0, 0);
            java.util.Objects.toString(v1_3);
        }
        com.yunke.helper.task.TaskId.get().mUriCaches.clear();
        return;
    }

    public static boolean M2(android.app.Activity p9, String p10, int p11, String p12, java.util.List p13, int p14, int p15, java.util.List p16)
    {
        return com.yunke.helper.a0.n().z(p9, 148, new com.yunke.helper.task.x0(p10, p11, p12, p13, p14, p15, p16));
    }

    public static boolean M3(android.app.Activity p6, int p7, boolean p8, String p9, String p10)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.w0(p7, p8, p9, p10), "", "", "点赞评论");
    }

    public static boolean M4(android.app.Activity p2, java.util.concurrent.LinkedBlockingQueue p3, java.util.Map p4, String p5, String p6)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.m0(p3, p4, p5, p6));
    }

    public static synthetic void N(String p1, String p2, String p3)
    {
        com.yunke.helper.task.TaskId.start(29);
        com.yunke.helper.task.data.h0.k0(p1, p2, p3);
        com.yunke.helper.action.LabelSettingMem.u(p2);
        return;
    }

    public static synthetic void N0(String p0, String p1, int p2, String p3, String p4, int p5, int p6)
    {
        com.yunke.helper.action.SayHelloMem.O(p0, p1, p2, p3, p4, p5, p6);
        com.yunke.helper.task.data.o0.y(p2, p1);
        com.yunke.helper.task.TaskId.start(50);
        return;
    }

    public static void N1(android.content.Context p2, String p3)
    {
        try {
            p2.getContentResolver().delete(android.provider.MediaStore$Video$Media.EXTERNAL_CONTENT_URI, "_data=?", new String[] {p3}));
        } catch (Exception) {
        }
        return;
    }

    public static boolean N2(android.app.Activity p9, int p10, int p11, String p12, java.util.List p13, int p14, int p15, java.util.List p16)
    {
        return com.yunke.helper.task.m4.O2(p9, p10, p11, p12, p13, p14, p15, p16, 1);
    }

    public static boolean N3(android.app.Activity p2)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.v1());
    }

    public static boolean N4(android.app.Activity p2, java.util.List p3)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.k(p3));
    }

    public static synthetic void O(java.util.List p1)
    {
        com.yunke.helper.task.data.a0.w(p1, "");
        com.yunke.helper.task.TaskId.start(115);
        return;
    }

    public static synthetic void O0(int p1, String p2, String[] p3)
    {
        com.yunke.helper.task.TaskId.start(48);
        com.yunke.helper.task.data.d0.d(p1, p2, p3);
        return;
    }

    public static void O1()
    {
        String v0_3 = ((java.util.List) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_wxz_cache_files", 0), new com.yunke.helper.task.m4$b().getType()));
        int v1_0 = 0;
        java.io.File[] v3_0 = 0;
        while ((v0_3 != null) && (v3_0 < v0_3.size())) {
            int v4_7 = new java.io.File(((String) v0_3.get(v3_0)));
            if (v4_7.exists()) {
                v4_7.getAbsolutePath();
                if (!v4_7.getName().endsWith(".jpg")) {
                    if (v4_7.getName().endsWith(".mp4")) {
                        com.yunke.helper.task.m4.N1(com.yunke.helper.a0.n().p().a(), v4_7.getAbsolutePath());
                    }
                } else {
                    com.yunke.helper.task.m4.L1(com.yunke.helper.a0.n().p().a(), v4_7.getAbsolutePath());
                }
                v4_7.delete();
            }
            v3_0++;
        }
        String v0_5 = new java.util.ArrayList();
        java.io.File[] v3_2 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES), com.yunke.common.b.b());
        if ((v3_2.exists()) && (v3_2.listFiles() != null)) {
            java.io.File[] v3_3 = v3_2.listFiles();
            int v4_5 = v3_3.length;
            while (v1_0 < v4_5) {
                java.io.File v5_1 = v3_3[v1_0];
                v0_5.add(v5_1.getAbsolutePath());
                v5_1.getAbsolutePath();
                v1_0++;
            }
        }
        com.yunke.common.utils.b0.s("key_wxz_cache_files", new com.google.gson.Gson().toJson(v0_5));
        return;
    }

    public static boolean O2(android.app.Activity p9, int p10, int p11, String p12, java.util.List p13, int p14, int p15, java.util.List p16, boolean p17)
    {
        return com.yunke.helper.a0.n().E(p9, new com.yunke.helper.task.w1(p10, p11, p12, p13, p14, p15, p16), p17);
    }

    public static boolean O3(android.app.Activity p2, java.util.List p3)
    {
        com.yunke.helper.a0 v0_1 = com.yunke.rpa.capture.ScreenCaptureRequest.b.a();
        java.util.Objects.requireNonNull(v0_1);
        if (v0_1.i(p2)) {
            return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.u3(p3));
        } else {
            return 0;
        }
    }

    public static boolean O4(android.app.Activity p6)
    {
        return com.yunke.helper.a0.n().A(p6, 42, new com.yunke.helper.task.i1(), "朋友圈内容", "转发");
    }

    public static synthetic void P(String p1, boolean p2, String p3, int p4, java.util.List p5, java.util.List p6, com.yunke.common.net.entity.TaskEntity p7, android.app.Activity p8)
    {
        com.yunke.helper.task.TaskId.start(35);
        com.yunke.helper.task.data.y0.i0(p1, p2, p3, p4, p5, p6, p7);
        if (!android.text.TextUtils.isEmpty(p1)) {
            if (p8 == null) {
                p8 = com.yunke.helper.a0.n().p().a();
            }
            ((android.content.ClipboardManager) p8.getSystemService("clipboard")).setPrimaryClip(android.content.ClipData.newPlainText(0, p1));
        }
        return;
    }

    public static synthetic void P0(java.util.List p9, String p10, int p11, String p12, int p13, String p14, String p15, java.util.List p16, String p17, int p18, int p19)
    {
        com.yunke.helper.task.data.r.j(p9);
        com.yunke.helper.task.data.h0.g0("", p10, p11, p12, p13, "", p14, p15, p16);
        com.yunke.helper.task.data.s.c();
        if ((p16 == null) || (p16.size() <= 0)) {
            com.yunke.helper.task.data.o0.B(p11, 0, p17, p18, 2, 0, 0, 0);
        } else {
            com.yunke.helper.task.data.o0.B(0, 0, p17, p18, 2, 0, 0, p11);
        }
        com.yunke.helper.action.LabelSettingMem.y(p10, p16, p19);
        com.yunke.helper.task.m4.O1();
        com.yunke.helper.task.TaskId.start(157);
        return;
    }

    public static void P1()
    {
        String v0_3 = ((java.util.List) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_weixin_sns_picture_cache_files_need_delete", 0), new com.yunke.helper.task.m4$a().getType()));
        int v1_0 = 0;
        java.io.File[] v2_0 = 0;
        while ((v0_3 != null) && (v2_0 < v0_3.size())) {
            int v3_6 = new java.io.File(((String) v0_3.get(v2_0)));
            if (v3_6.exists()) {
                v3_6.getAbsolutePath();
                if (!v3_6.getName().endsWith(".jpg")) {
                    if (v3_6.getName().endsWith(".mp4")) {
                        com.yunke.helper.task.m4.N1(com.yunke.helper.a0.n().p().a(), v3_6.getAbsolutePath());
                    }
                } else {
                    com.yunke.helper.task.m4.L1(com.yunke.helper.a0.n().p().a(), v3_6.getAbsolutePath());
                }
                v3_6.delete();
            }
            v2_0++;
        }
        String v0_5 = new java.util.ArrayList();
        java.io.File[] v2_2 = new java.io.File("/storage/emulated/0/Pictures/WeiXin");
        if ((v2_2.exists()) && (v2_2.listFiles() != null)) {
            java.io.File[] v2_4 = v2_2.listFiles();
            int v3_4 = v2_4.length;
            while (v1_0 < v3_4) {
                v0_5.add(v2_4[v1_0].getAbsolutePath());
                v1_0++;
            }
        }
        com.yunke.common.utils.b0.s("key_weixin_sns_picture_cache_files", new com.google.gson.Gson().toJson(v0_5));
        return;
    }

    public static boolean P2(android.app.Activity p8, int p9, int p10, String p11, int p12, int p13, java.util.List p14)
    {
        return com.yunke.helper.task.m4.Q2(p8, p9, p10, p11, p12, p13, p14, 1);
    }

    public static boolean P3(android.app.Activity p2, java.util.List p3)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.c(p3));
    }

    public static boolean P4(android.app.Activity p6)
    {
        return com.yunke.helper.a0.n().A(p6, 41, new com.yunke.helper.task.n0(), "朋友圈内容", "转发");
    }

    public static synthetic void Q(String p1, String p2, int p3, String p4, int p5, String p6, java.util.List p7, boolean p8)
    {
        com.yunke.helper.task.TaskId.start(9);
        com.yunke.helper.task.data.h0.h0(p1, p2, p3, p4, p5, p6, p7);
        if ((p7 == null) || (p7.size() <= 0)) {
            com.yunke.helper.task.data.o0.A(p3, p8, 0);
        } else {
            com.yunke.helper.task.data.o0.A(0, p8, p3);
        }
        com.yunke.helper.task.data.s.c();
        com.yunke.helper.action.LabelSettingMem.x(p2, p7);
        return;
    }

    public static synthetic void Q0(String p1, String p2, String p3, String p4)
    {
        com.yunke.helper.task.TaskId.start(71);
        com.yunke.helper.task.data.e0.a(p1, p2, p3, p4);
        return;
    }

    public static int Q1(com.yunke.common.net.entity.TaskEntity p4)
    {
        int v1 = 0;
        if ((!p4.isMaterialSource()) || (p4.getMaterial().getMsgs() == null)) {
            if ((!p4.isPhraserySource()) || (!"1".equals(p4.getTaskType()))) {
                if (p4.getPics() != null) {
                    return p4.getPics().size();
                } else {
                    return 1;
                }
            } else {
                String v4_6 = p4.getPhrasery().getMsgs().iterator();
                while (v4_6.hasNext()) {
                    int v0_9 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v4_6.next());
                    if ("2".equals(v0_9.getType())) {
                        v1 += v0_9.getChooseSizeFromMaterial();
                    }
                }
                String v4_8 = new StringBuilder();
                v4_8.append("---发圈话术库选图数=");
                v4_8.append(v1);
                com.yunke.util.j.c("wxz", v4_8.toString());
                return v1;
            }
        } else {
            int v0_12 = 0;
            while (v1 < p4.getMaterial().getMsgs().size()) {
                v0_12 += ((com.yunke.common.net.entity.MaterialMsgsEntity) p4.getMaterial().getMsgs().get(v1)).getChooseSizeFromMaterial();
                v1++;
            }
            return v0_12;
        }
    }

    public static boolean Q2(android.app.Activity p7, int p8, int p9, String p10, int p11, int p12, java.util.List p13, boolean p14)
    {
        return com.yunke.helper.a0.n().D(p7, new com.yunke.helper.task.a(p8, p9, p10, p11, p13, p12), "群组", "", "", p14);
    }

    public static boolean Q3(android.app.Activity p11, String p12, String p13, String p14, java.util.List p15, int p16, int p17, int p18, boolean p19, int p20)
    {
        return com.yunke.helper.a0.n().B(p11, new com.yunke.helper.task.x(p14, p12, p13, p15, p16, p17, p18, p19, p20));
    }

    public static void Q4()
    {
        new Thread(new com.yunke.helper.task.o1()).start();
        return;
    }

    public static synthetic void R(java.util.List p0, boolean p1, com.yunke.common.net.entity.TaskEntity p2)
    {
        com.yunke.helper.task.data.a1.u(p0, p1, p2);
        com.yunke.helper.task.TaskId.start(134);
        return;
    }

    public static synthetic void R0(String p1)
    {
        com.yunke.helper.action.SayHelloMem.L(p1, -1);
        com.yunke.helper.task.TaskId.start(51);
        return;
    }

    public static String R1(com.yunke.common.net.entity.TaskEntity p6)
    {
        if (p6.isMaterialSource()) {
            String v0_10 = p6.getMaterial().getDesc();
            if (!android.text.TextUtils.isEmpty(v0_10)) {
                return v0_10;
            }
        }
        if ((p6.isPhraserySource()) && ("1".equals(p6.getTaskType()))) {
            String v0_5 = new StringBuilder();
            String v2_2 = p6.getPhrasery().getMsgs().iterator();
            int v3 = 0;
            while (v2_2.hasNext()) {
                String v4_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_2.next());
                if (("1".equals(v4_2.getType())) && (!android.text.TextUtils.isEmpty(v4_2.getContent()))) {
                    v3++;
                    if (v0_5.length() > 0) {
                        v0_5.append("\n");
                    }
                    v0_5.append(v4_2.getContent());
                }
            }
            if (v0_5.length() <= 0) {
                String v0_7 = new StringBuilder();
                v0_7.append("---发圈话术库整合文案为空,兜底content=");
                v0_7.append(p6.getContent());
                com.yunke.util.j.c("wxz", v0_7.toString());
            } else {
                String v6_3 = new StringBuilder();
                v6_3.append("---发圈话术库整合文案: 文本条数=");
                v6_3.append(v3);
                v6_3.append(" 总长=");
                v6_3.append(v0_5.length());
                v6_3.append(" 内容=");
                v6_3.append(v0_5);
                com.yunke.util.j.c("wxz", v6_3.toString());
                return v0_5.toString();
            }
        }
        return p6.getContent();
    }

    public static boolean R2(android.app.Activity p1)
    {
        return com.yunke.helper.task.m4.S2(p1, 1);
    }

    public static boolean R3(android.app.Activity p14, String p15, String p16, String p17, java.util.List p18, int p19, int p20, int p21, boolean p22, int p23, boolean p24, int p25, int p26)
    {
        return com.yunke.helper.a0.n().B(p14, new com.yunke.helper.task.h3(p17, p15, p16, p18, p19, p20, p21, p24, p25, p26, p22, p23));
    }

    public static boolean R4(android.app.Activity p10)
    {
        if (!com.yunke.helper.util.g.a) {
            if (com.yunke.helper.util.g.I()) {
                if ((p10 == null) || (!com.yunke.helper.a0.n().k(0, p10, 1))) {
                    return 0;
                } else {
                    com.yunke.helper.util.g.S(com.yunke.helper.a0.n().p().a());
                    return 1;
                }
            } else {
                com.yunke.helper.util.f.a("微信未安装！");
                return 0;
            }
        } else {
            return com.yunke.helper.a0.n().F(0, p10, 15, new com.yunke.helper.task.a3(p10), "", "", "", 1);
        }
    }

    public static synthetic void S(java.util.List p2)
    {
        com.yunke.helper.task.TaskId.start(20);
        com.yunke.helper.task.data.k.K(20, p2, 0);
        return;
    }

    public static synthetic void S0(String p1)
    {
        com.yunke.helper.task.TaskId.start(65);
        com.yunke.helper.task.data.d1.y(p1);
        return;
    }

    public static void S1(android.content.Context p0, String p1, long p2, int p4)
    {
        if (android.os.Build$VERSION.SDK_INT < 29) {
            try {
                android.content.ContentValues v2_4 = new android.content.ContentValues();
                java.io.IOException v0_5 = p0.getContentResolver();
                v2_4.put("_data", p1);
                v2_4.put("mime_type", "image/jpeg");
                v0_5.insert(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v2_4);
                return;
            } catch (java.io.IOException v0_1) {
                android.util.Log.getStackTraceString(v0_1);
            }
        } else {
            android.content.ContentValues v2_2 = new java.io.File(p1);
            java.io.FileInputStream v1_2 = v2_2.getName();
            String v3_3 = new android.content.ContentValues();
            v3_3.put("_display_name", v1_2);
            v3_3.put("relative_path", android.os.Environment.DIRECTORY_DCIM);
            java.io.IOException v0_2 = p0.getContentResolver();
            java.io.FileInputStream v1_5 = v0_2.insert(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v3_3);
            com.yunke.helper.task.TaskId.get().mUriCaches.add(v1_5);
            if (v1_5 != null) {
                try {
                    com.yunke.common.utils.m.b(new java.io.FileInputStream(v2_2), v0_2.openOutputStream(v1_5));
                } catch (java.io.IOException v0_4) {
                    android.util.Log.getStackTraceString(v0_4);
                }
            } else {
                return;
            }
        }
        return;
    }

    public static boolean S2(android.app.Activity p7, boolean p8)
    {
        return com.yunke.helper.a0.n().D(p7, new com.yunke.helper.task.p3(), "消息", "", "清理", p8);
    }

    public static boolean S3(android.app.Activity p9, String p10, int p11, String p12, String p13, String p14, String p15, boolean p16, boolean p17, boolean p18)
    {
        return com.yunke.helper.a0.n().J(p9, new com.yunke.helper.task.r(p10, p11, p12, p13, p14, p15, p16), p17, p18);
    }

    public static boolean S4(android.app.Activity p2)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.k3());
    }

    public static synthetic void T()
    {
        com.yunke.helper.task.data.h0.b0(0);
        com.yunke.helper.task.TaskId.start(21);
        return;
    }

    public static synthetic void T0(int p0, int p1, String p2, java.util.List p3, int p4, int p5, java.util.List p6)
    {
        com.yunke.helper.task.data.j.z(p0, p1, p2, p3, p4, p5, p6);
        com.yunke.helper.task.TaskId.start(136);
        return;
    }

    public static android.net.Uri T1(android.content.Context p8, String p9)
    {
        try {
            android.content.ContentResolver v0 = p8.getContentResolver();
            android.net.Uri v1 = android.provider.MediaStore$Video$Media.EXTERNAL_CONTENT_URI;
            android.net.Uri v8_7 = v0.query(v1, 0, "_data=?", new String[] {p9}), 0);
            Long v2_0 = -1;
        } catch (Exception) {
            return 0;
        }
        if (v8_7 != null) {
            if (v8_7.moveToNext()) {
                v2_0 = v8_7.getInt(v8_7.getColumnIndex("_id"));
            }
            v8_7.close();
        }
        if (v2_0 <= null) {
            Long v2_3 = System.currentTimeMillis();
            android.net.Uri v8_2 = new android.content.ContentValues();
            v8_2.put("_data", p9);
            v8_2.put("mime_type", "video/*");
            v8_2.put("datetaken", Long.valueOf(v2_3));
            v8_2.put("date_added", Long.valueOf((v2_3 / 1000)));
            v8_2.put("date_modified", Long.valueOf((v2_3 / 1000)));
            return v0.insert(v1, v8_2);
        } else {
            return android.net.Uri.withAppendedPath(v1, String.valueOf(v2_0));
        }
    }

    public static boolean T2(android.app.Activity p6, java.util.List p7)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.x3(p7), "公众号", "", "清理");
    }

    public static boolean T3(android.app.Activity p2, java.util.List p3, int p4)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.e4(p3, p4));
    }

    public static boolean T4(android.app.Activity p2, int p3)
    {
        com.yunke.helper.task.TaskId.get().mVoiceLength = p3;
        return com.yunke.helper.a0.n().z(p2, 67, new com.yunke.helper.task.i3());
    }

    public static synthetic void U(java.util.List p0)
    {
        com.yunke.helper.task.data.c0.c(p0);
        com.yunke.helper.task.TaskId.start(163);
        return;
    }

    public static synthetic void U0()
    {
        com.yunke.helper.task.TaskId.start(14);
        com.yunke.helper.task.data.h0.b0(0);
        return;
    }

    public static void U1(android.content.Context p12, String p13, long p14)
    {
        try {
            if (android.os.Build$VERSION.SDK_INT < 29) {
                android.content.ContentValues v0_1 = new android.content.ContentValues();
                java.io.IOException v12_1 = p12.getContentResolver();
                v0_1.put("_data", p13);
                v0_1.put("datetaken", Long.valueOf(p14));
                v0_1.put("date_added", Long.valueOf((p14 / 1000)));
                v0_1.put("date_modified", Long.valueOf((p14 / 1000)));
                v0_1.put("mime_type", "video/mp4");
                java.util.List v14_3 = android.provider.MediaStore$Video$Media.EXTERNAL_CONTENT_URI;
                if (v12_1.update(v14_3, v0_1, "_data=?", new String[] {p13})) == 0) {
                    v12_1.insert(v14_3, v0_1);
                }
            } else {
                java.io.FileInputStream v13_3;
                android.content.ContentValues v0_3 = new java.io.File(p13);
                Long v1_5 = new android.media.MediaMetadataRetriever();
                v1_5.setDataSource(p13);
                long v9_2 = new android.content.ContentValues();
                java.io.IOException v12_2 = p12.getContentResolver();
                v9_2.put("relative_path", android.os.Environment.DIRECTORY_DCIM);
                v9_2.put("datetaken", Long.valueOf(p14));
                java.util.List v14_4 = (p14 / 1000);
                v9_2.put("date_added", Long.valueOf(v14_4));
                v9_2.put("date_modified", Long.valueOf(v14_4));
                v9_2.put("mime_type", "video/mp4");
                if (!new java.io.File(p13).exists()) {
                    v13_3 = 1;
                } else {
                    v13_3 = new java.io.File(p13).length();
                }
                v9_2.put("_size", Long.valueOf(v13_3));
                v9_2.put("duration", v1_5.extractMetadata(9));
                java.io.FileInputStream v13_8 = v12_2.insert(android.provider.MediaStore$Video$Media.EXTERNAL_CONTENT_URI, v9_2);
                com.yunke.helper.task.TaskId.get().mUriCaches.add(v13_8);
                if (v13_8 != null) {
                    try {
                        com.yunke.common.utils.m.b(new java.io.FileInputStream(v0_3), v12_2.openOutputStream(v13_8));
                    } catch (java.io.IOException v12_4) {
                        android.util.Log.getStackTraceString(v12_4);
                    }
                } else {
                    return;
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public static boolean U2(android.app.Activity p8, String p9, Long p10, Long p11, String p12, String p13, String p14, boolean p15, java.util.List p16)
    {
        return com.yunke.helper.a0.n().A(p8, 40, new com.yunke.helper.task.i4(p15, p10, p11, p12, p13, p14, p16), "朋友圈内容", "克隆");
    }

    public static boolean U3(android.app.Activity p14, String p15, String p16, String p17, int p18, boolean p19, int p20, boolean p21, String p22, int p23, int p24, boolean p25, java.util.List p26)
    {
        return com.yunke.helper.task.m4.V3(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, 1);
    }

    public static boolean U4(android.app.Activity p2, int p3)
    {
        com.yunke.helper.task.TaskId.get().mVoiceLength = p3;
        return com.yunke.helper.a0.n().z(p2, 66, new com.yunke.helper.task.r2());
    }

    public static synthetic void V(java.util.List p1, boolean p2)
    {
        com.yunke.helper.task.TaskId.start(88);
        com.yunke.helper.action.SyncLableMem.a(p1, p2);
        return;
    }

    public static synthetic void V0(String p0)
    {
        com.yunke.helper.action.SayHelloMem.P(p0);
        com.yunke.helper.task.data.w.C(0, 0, 0);
        com.yunke.helper.task.TaskId.start(17);
        return;
    }

    public static boolean V1(android.app.Activity p4, String p5, java.util.LinkedList p6, boolean p7)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI"));
        v0_1.putExtra("Kdescription", p5);
        v0_1.setAction("android.intent.action.SEND_MULTIPLE");
        v0_1.setType("image/*");
        com.yunke.helper.task.data.y0.g0(p5, p7);
        if (!android.text.TextUtils.isEmpty(p5)) {
            ((android.content.ClipboardManager) p4.getSystemService("clipboard")).setPrimaryClip(android.content.ClipData.newPlainText(0, p5));
            com.yunke.helper.util.f.a("文案已复制到粘贴板！");
        }
        com.yunke.helper.w0.a().c(new com.yunke.helper.task.s2(p6, p4, v0_1)).b(new com.yunke.helper.task.u2()).c(new com.yunke.helper.task.v2(p4, v0_1));
        return 1;
    }

    public static boolean V2(android.app.Activity p11, String p12, String p13, int p14, String p15, int p16, String p17, boolean p18, boolean p19, java.util.List p20)
    {
        return com.yunke.helper.task.m4.W2(p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, 1);
    }

    public static boolean V3(android.app.Activity p14, String p15, String p16, String p17, int p18, boolean p19, int p20, boolean p21, String p22, int p23, int p24, boolean p25, java.util.List p26, boolean p27)
    {
        return com.yunke.helper.a0.n().D(p14, new com.yunke.helper.task.d4(p15, p16, p17, p18, p20, p26, p21, p22, p23, p24, p25, p19), "群组", "", "", p27);
    }

    public static boolean V4(android.app.Activity p1)
    {
        if (!com.yunke.helper.a0.n().K(p1)) {
            return 0;
        } else {
            com.yunke.helper.task.TaskId.onlyStaryTaskWeWorkAdd("添加好友", 123);
            return 1;
        }
    }

    public static synthetic void W(String p0, java.util.List p1, String p2, int p3, String p4, boolean p5, boolean p6, java.util.List p7, boolean p8, int p9, int p10)
    {
        com.yunke.helper.task.data.m.o(p0, p1, p2, p3, p4, p5, p6, p7);
        com.yunke.helper.task.data.j0.b(p8, p9, p10);
        com.yunke.helper.task.TaskId.start(149);
        return;
    }

    public static synthetic void W0(android.app.Activity p1)
    {
        com.yunke.helper.task.TaskId.start(15);
        com.yunke.helper.util.g.U(p1);
        return;
    }

    private static void W1(android.app.Activity p2, String p3, String p4, String p5, String p6)
    {
        boolean v0_1 = new com.tencent.mm.opensdk.modelmsg.WXWebpageObject();
        v0_1.webpageUrl = p5;
        com.tencent.mm.opensdk.modelmsg.WXMediaMessage v5_2 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage(v0_1);
        if (android.text.TextUtils.isEmpty(p4)) {
            p4 = " ";
        }
        v5_2.title = p4;
        if (android.text.TextUtils.isEmpty(p6)) {
            p6 = " ";
        }
        v5_2.description = p6;
        if (!android.text.TextUtils.isEmpty(p3)) {
            android.graphics.Bitmap v4_4 = new java.io.File(p3);
            if (v4_4.exists()) {
                byte[] v3_3 = android.graphics.BitmapFactory.decodeFile(v4_4.getAbsolutePath());
                if (v3_3 != null) {
                    android.graphics.Bitmap v4_6 = android.graphics.Bitmap.createScaledBitmap(v3_3, 120, 120, 1);
                    v3_3.recycle();
                    v5_2.thumbData = com.yunke.helper.task.m4.I1(v4_6);
                }
            }
        }
        byte[] v3_6 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
        v3_6.transaction = com.yunke.helper.task.m4.J1("webpage");
        v3_6.message = v5_2;
        v3_6.scene = 0;
        android.graphics.Bitmap v4_12 = com.yunke.helper.a0.n().p().s0(1);
        com.tencent.mm.opensdk.openapi.IWXAPI v2_1 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(p2, v4_12, 1);
        v2_1.registerApp(v4_12);
        v2_1.sendReq(v3_6);
        return;
    }

    public static boolean W2(android.app.Activity p11, String p12, String p13, int p14, String p15, int p16, String p17, boolean p18, boolean p19, java.util.List p20, boolean p21)
    {
        return com.yunke.helper.a0.n().E(p11, new com.yunke.helper.task.l2(p12, p13, p14, p15, p16, p17, p19, p20, p18), p21);
    }

    public static boolean W3(android.app.Activity p20, java.util.LinkedHashMap p21, java.util.List p22, java.util.List p23, String p24, String p25, String p26, int p27, boolean p28, int p29, boolean p30, String p31, int p32, int p33, boolean p34, java.util.List p35)
    {
        return com.yunke.helper.task.m4.X3(p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, 0, 1, 0);
    }

    public static boolean W4(android.app.Activity p0, java.util.List p1, boolean p2, com.yunke.common.net.entity.TaskEntity p3)
    {
        if (!com.yunke.helper.a0.n().M()) {
            return 0;
        } else {
            com.yunke.helper.task.data.a1.u(p1, p2, p3);
            com.yunke.helper.task.TaskId.onlyStaryTaskWeWorkAdd("自动化群发", 134);
            com.yunke.helper.task.wework.WeWorkAutoSendMessageTask v1_1 = com.yunke.helper.task.wework.WeWorkAutoSendMessageTask.a;
            java.util.Objects.requireNonNull(v1_1);
            new Thread(new com.yunke.helper.task.q2(v1_1)).start();
            return 1;
        }
    }

    public static synthetic void X(java.util.List p1)
    {
        com.yunke.helper.task.TaskId.start(100);
        com.yunke.helper.task.data.k.N(p1);
        return;
    }

    public static synthetic void X0(int p1)
    {
        com.yunke.helper.task.TaskId.start(162);
        com.yunke.helper.task.data.m0.C(p1);
        com.yunke.helper.task.data.h0.y0(0);
        return;
    }

    public static boolean X1(android.content.Context p4, String p5, String p6, String p7, String p8, int p9, boolean p10, String p11, int p12, java.util.List p13, com.yunke.common.net.entity.TaskEntity p14)
    {
        if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            com.yunke.helper.util.f.b(String.format("请先打开%s辅助服务,并打开%s首页手动执行", new Object[] {com.blankj.utilcode.util.h.l(), com.blankj.utilcode.util.h.l()})));
            return 0;
        } else {
            java.io.File v0_3 = com.yunke.helper.a0.n().p().s0(1);
            int v4_6 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(p4, v0_3, 1);
            v4_6.registerApp(v0_3);
            java.io.File v0_5 = new com.tencent.mm.opensdk.modelmsg.WXWebpageObject();
            v0_5.webpageUrl = p6;
            boolean v6_3 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage(v0_5);
            String v3_0 = " ";
            if (android.text.TextUtils.isEmpty(p7)) {
                p7 = " ";
            }
            v6_3.title = p7;
            if (!android.text.TextUtils.isEmpty(p8)) {
                v3_0 = p8;
            }
            v6_3.description = v3_0;
            if (!android.text.TextUtils.isEmpty(p5)) {
                byte[] v5_3 = p5.substring((p5.lastIndexOf("/") + 1));
                android.graphics.Bitmap v7_8 = new StringBuilder();
                v7_8.append(com.yunke.helper.a0.n().p().a().getExternalCacheDir().getPath());
                java.io.File v0_13 = java.io.File.separator;
                v7_8.append(v0_13);
                v7_8.append("material");
                v7_8.append(v0_13);
                v7_8.append("thumbnails");
                java.io.File v0_16 = new java.io.File(v7_8.toString(), v5_3);
                if (v0_16.exists()) {
                    byte[] v5_6 = android.graphics.BitmapFactory.decodeFile(v0_16.getPath());
                    if (v5_6 != null) {
                        android.graphics.Bitmap v7_11 = android.graphics.Bitmap.createScaledBitmap(v5_6, 120, 120, 1);
                        v5_6.recycle();
                        v6_3.thumbData = com.yunke.helper.task.m4.I1(v7_11);
                    }
                }
            }
            byte[] v5_10 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
            v5_10.transaction = com.yunke.helper.task.m4.J1("webpage");
            v5_10.message = v6_3;
            v5_10.scene = p9;
            v4_6.sendReq(v5_10);
            if (1 == p9) {
                com.yunke.helper.task.TaskId.get().mCurrentId = 0;
                com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
                com.yunke.helper.task.TaskId.start(38);
                com.yunke.helper.task.data.y0.i0(p8, p10, p11, p12, 0, p13, p14);
            }
            return 1;
        }
    }

    public static boolean X2(android.app.Activity p11, String p12, String p13, String p14, int p15, String p16, int p17, boolean p18, boolean p19, java.util.List p20)
    {
        return com.yunke.helper.task.m4.Y2(p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, 1);
    }

    public static boolean X3(android.app.Activity p18, java.util.LinkedHashMap p19, java.util.List p20, java.util.List p21, String p22, String p23, String p24, int p25, boolean p26, int p27, boolean p28, String p29, int p30, int p31, boolean p32, java.util.List p33, java.util.List p34, boolean p35, boolean p36)
    {
        return com.yunke.helper.a0.n().G(1, p18, -1, new com.yunke.helper.task.h1(p19, p20, p21, p22, p23, p24, p25, p27, p34, p28, p29, p30, p31, p32, p33, p26), "群组", "", "", p35, p36);
    }

    public static boolean X4(android.app.Activity p0, String p1, boolean p2, boolean p3, String p4, int p5)
    {
        return com.yunke.helper.a0.n().N(p0, new com.yunke.helper.task.y3());
    }

    public static synthetic void Y(String p9, boolean p10, String p11, int p12, java.util.List p13, com.yunke.common.net.entity.TaskEntity p14)
    {
        com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
        com.yunke.helper.task.data.y0.i0(p9, p10, p11, p12, 0, p13, p14);
        com.yunke.helper.task.TaskId.start(39);
        return;
    }

    public static synthetic void Y0(java.util.List p0, java.util.List p1, Long p2)
    {
        com.yunke.helper.task.data.h.L(p0, p1, p2);
        com.yunke.helper.task.TaskId.start(152);
        return;
    }

    public static boolean Y1(android.content.Context p7, String p8, int p9, boolean p10, String p11, int p12, java.util.List p13, boolean p14, com.yunke.common.net.entity.TaskEntity p15)
    {
        if (p9 != 0) {
            return com.yunke.helper.a0.n().E(0, new com.yunke.helper.task.f2(p8, p10, p11, p12, p13, p15), p14);
        } else {
            com.yunke.helper.task.m4.a2(p7, p8);
            return 1;
        }
    }

    public static boolean Y2(android.app.Activity p11, String p12, String p13, String p14, int p15, String p16, int p17, boolean p18, boolean p19, java.util.List p20, boolean p21)
    {
        return com.yunke.helper.a0.n().D(p11, new com.yunke.helper.task.p0(p13, p14, p15, p17, p20, p12, p16, p19, p18), "群组", "", "", p21);
    }

    public static boolean Y3(android.app.Activity p6, String p7, java.util.List p8, Long p9, int p10)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.z3(p7, p8, p9, p10), "标签", "", "合并");
    }

    public static boolean Y4(android.app.Activity p2, java.util.List p3, boolean p4, com.yunke.common.net.entity.TaskEntity p5)
    {
        return com.yunke.helper.a0.n().N(p2, new com.yunke.helper.task.c2(p3, p4, p5));
    }

    public static synthetic void Z()
    {
        com.yunke.helper.a0.n().p().L(com.yunke.helper.a0.n().p().a(), "", 1);
        return;
    }

    public static synthetic void Z0()
    {
        com.yunke.helper.BackToMainUiService.e(com.yunke.helper.a0.n().p().a(), 91);
        return;
    }

    public static boolean Z1(android.content.Context p7, String p8, int p9, boolean p10, String p11, int p12, java.util.List p13, boolean p14, com.yunke.common.net.entity.TaskEntity p15, boolean p16)
    {
        if (p9) {
            return com.yunke.helper.a0.n().J(0, new com.yunke.helper.task.g4(p8, p10, p11, p12, p13, p15), p14, p16);
        } else {
            com.yunke.helper.task.m4.a2(p7, p8);
            return 1;
        }
    }

    public static boolean Z2(android.app.Activity p13, String p14, java.util.List p15, String p16, int p17, String p18, boolean p19, boolean p20, boolean p21, int p22, int p23, java.util.List p24, String p25)
    {
        return com.yunke.helper.a0.n().C(p13, new com.yunke.helper.task.s(p14, p15, p16, p17, p18, p19, p20, p24, p21, p22, p23), "", p25, "添加");
    }

    public static boolean Z3(android.app.Activity p2, java.util.List p3)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.n3(p3));
    }

    public static boolean Z4(android.app.Activity p6, int p7, String p8)
    {
        return com.yunke.helper.a0.n().A(p6, 52, new com.yunke.helper.task.s3(p7, p8), "", "点赞");
    }

    public static synthetic void a(android.app.ProgressDialog p0, Throwable p1)
    {
        p0.dismiss();
        return;
    }

    public static synthetic void a0(String p2, String p3, String p4, java.util.List p5, int p6, int p7, int p8, boolean p9, int p10, int p11, boolean p12, int p13)
    {
        java.util.ArrayList v4_2 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(p2)) {
            v4_2.addAll(java.util.Arrays.asList(p2.split(",")));
        }
        com.yunke.helper.task.data.x.B(p3, p4, v4_2, p5, p6, p7, p8, p9, p10, p11);
        com.yunke.helper.task.data.o0.F(p12, p13);
        com.yunke.helper.task.TaskId.start(4);
        com.yunke.helper.task.m4.O1();
        return;
    }

    public static synthetic void a1(String p0, int p1)
    {
        com.yunke.helper.task.data.p.b(p0, p1);
        com.yunke.helper.task.TaskId.start(54);
        return;
    }

    public static void a2(android.content.Context p4, String p5)
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.SEND");
        v0_1.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI"));
        v0_1.setType("text/plain");
        v0_1.putExtra("android.intent.extra.TEXT", p5);
        v0_1.addFlags(1);
        p4.startActivity(v0_1);
        return;
    }

    public static boolean a3(android.app.Activity p2)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.w3());
    }

    public static boolean a4(android.app.Activity p6, String p7, boolean p8, String p9, int p10, java.util.List p11)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.y(p7, p9, p10, p11, p8), "", "", "检测");
    }

    public static boolean a5(android.app.Activity p2, java.util.List p3, boolean p4, boolean p5)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.t0(p3, p4, p5));
    }

    public static synthetic void b()
    {
        com.yunke.helper.task.TaskId.start(106);
        return;
    }

    public static synthetic void b0(String p6, String p7, int p8, int p9, java.util.List p10, String p11, String p12, boolean p13)
    {
        com.yunke.helper.task.data.w.F(0, p6, p7, p8, p9, p10);
        com.yunke.helper.task.data.h0.f0(p11, 0, 0, 0, 0, p12, "");
        if ((p10 == 0) || (p10.size() <= 0)) {
            com.yunke.helper.task.data.o0.A(p9, p13, 0);
        } else {
            com.yunke.helper.task.data.o0.A(0, p13, p9);
        }
        com.yunke.helper.task.TaskId.start(62);
        return;
    }

    public static synthetic void b1(String p0, int p1, String p2, java.util.List p3, int p4, int p5, java.util.List p6)
    {
        com.yunke.helper.task.data.j.A(p0, p1, p2, p3, p4, p5, p6);
        com.yunke.helper.task.TaskId.start(148);
        return;
    }

    public static boolean b2(android.content.Context p1, String p2, java.util.LinkedList p3, boolean p4, int p5)
    {
        com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
        return com.yunke.helper.a0.n().B(0, new com.yunke.helper.task.o0(p2, p4, p1, p3));
    }

    public static boolean b3(android.app.Activity p7, int p8, int p9, String p10, java.util.List p11, java.util.List p12, Long p13)
    {
        return com.yunke.helper.a0.n().C(p7, new com.yunke.helper.task.a2(p8, p9, p10, p11, p12, p13), "标签", "", "复制");
    }

    public static void b4(android.app.Activity p0, String p1, String p2, int p3)
    {
        com.yunke.helper.task.data.t0.f(p1, p2, p3);
        com.yunke.helper.task.m4.c4(p0);
        return;
    }

    public static boolean b5(android.app.Activity p2, java.util.ArrayList p3, int p4, String p5, String p6)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.w(p3, p4, p5, p6));
    }

    public static synthetic void c(String p0, int p1, String p2, String p3, java.util.List p4, int p5)
    {
        com.yunke.helper.task.data.o.I(p0, p1, p2, p3, p4);
        com.yunke.helper.action.SayHelloMem.v(p5);
        com.yunke.helper.task.data.k.F(61, 0);
        if ((p4 == null) || (p4.size() <= 0)) {
            com.yunke.helper.task.data.o0.v(p1);
        } else {
            com.yunke.helper.task.data.o0.x(0, p1, "");
        }
        com.yunke.helper.task.TaskId.start(61);
        com.yunke.helper.task.data.y0.l = com.yunke.helper.a0.n().p().K("default_float_window_tag");
        return;
    }

    public static synthetic void c0(android.app.Activity p0, android.content.Intent p1, Void p2)
    {
        p0.startActivity(p1);
        return;
    }

    public static synthetic void c1()
    {
        com.yunke.helper.task.TaskId.start(47);
        return;
    }

    public static boolean c2(android.app.Activity p11, String p12, int p13, boolean p14, String p15, int p16, java.util.List p17, java.util.List p18, boolean p19, com.yunke.common.net.entity.TaskEntity p20)
    {
        return com.yunke.helper.task.m4.d2(p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, 0);
    }

    public static boolean c3(android.app.Activity p2, java.util.List p3, boolean p4)
    {
        if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            com.yunke.helper.util.f.b(String.format("请先打开%s辅助服务,并打开%s首页手动执行", new Object[] {com.blankj.utilcode.util.h.l()})));
            com.yunke.helper.accessibility.n.I0(p2);
            return 0;
        } else {
            com.yunke.helper.task.TaskId.get().mCurrentId = 0;
            com.yunke.helper.util.g.S(p2);
            com.yunke.helper.task.data.a.U(113, p3, 0, "1", p4);
            com.yunke.helper.w0.e(500, new com.yunke.helper.task.t1());
            com.yunke.helper.task.TaskId.onlyStartTaskMain(113);
            return 1;
        }
    }

    public static boolean c4(android.app.Activity p3)
    {
        boolean v3_1 = com.yunke.helper.a0.n().z(p3, 44, new com.yunke.helper.task.q3());
        if (v3_1) {
            com.yunke.helper.a0.n().p().c0("正在获取当前登录的微信信息");
        }
        return v3_1;
    }

    public static boolean c5(android.app.Activity p2, String p3)
    {
        return com.yunke.helper.a0.n().N(p2, new com.yunke.helper.task.u0(p3));
    }

    public static synthetic void d(String p1, String p2, int p3, java.util.List p4, boolean p5)
    {
        com.yunke.helper.task.TaskId.start(11);
        com.yunke.helper.task.data.h0.j0(p1, p2, p3, p4);
        if ((p4 == null) || (p4.size() <= 0)) {
            com.yunke.helper.task.data.o0.v(p3);
        } else {
            com.yunke.helper.task.data.o0.x(0, p3, "");
        }
        com.yunke.helper.task.data.o.J(p5, 0);
        com.yunke.helper.task.data.s.c();
        return;
    }

    public static synthetic void d0(String p1, String p2)
    {
        com.yunke.helper.task.TaskId.start(99);
        com.yunke.helper.action.CreateGroupMem.k(p1, p2);
        return;
    }

    public static synthetic void d1(int p0, boolean p1, String p2, String p3)
    {
        com.yunke.helper.task.data.f.k(p0, p1, p2, p3);
        com.yunke.helper.task.TaskId.start(142);
        return;
    }

    public static boolean d2(android.app.Activity p10, String p11, int p12, boolean p13, String p14, int p15, java.util.List p16, java.util.List p17, boolean p18, com.yunke.common.net.entity.TaskEntity p19, boolean p20)
    {
        return com.yunke.helper.a0.n().J(p10, new com.yunke.helper.task.k0(p11, p12, p13, p14, p15, p16, p17, p19), p18, p20);
    }

    public static boolean d3(android.app.Activity p2, java.util.List p3, boolean p4)
    {
        if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            com.yunke.helper.util.f.b(String.format("请先打开%s辅助服务,并打开%s首页手动执行", new Object[] {com.blankj.utilcode.util.h.l(), com.blankj.utilcode.util.h.l()})));
            com.yunke.helper.accessibility.n.I0(p2);
            return 0;
        } else {
            com.yunke.helper.task.TaskId.get().mCurrentId = 0;
            com.yunke.helper.util.g.S(p2);
            com.yunke.helper.task.data.a.U(91, p3, 0, "1", p4);
            com.yunke.helper.w0.e(500, new com.yunke.helper.task.o3());
            com.yunke.helper.task.TaskId.onlyStartTaskMain(91);
            return 1;
        }
    }

    public static boolean d4(android.app.Activity p2, int p3)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.l0(p3));
    }

    public static boolean d5(android.app.Activity p2, String p3, int p4, com.yunke.repository.db.table.WechatFriendInformationModel p5, int p6)
    {
        if (com.yunke.helper.util.i.a(p2)) {
            return com.yunke.helper.a0.n().N(p2, new com.yunke.helper.task.h0(p3, p4, p5, p6));
        } else {
            com.yunke.helper.util.f.a("该功能只支持企业微信3.1.18版本及以上");
            return 0;
        }
    }

    public static synthetic void e()
    {
        com.yunke.helper.task.data.x0.k();
        com.yunke.helper.task.TaskId.start(76);
        return;
    }

    public static synthetic void e0(android.app.ProgressDialog p0, android.content.Context p1, android.content.Intent p2, Void p3)
    {
        p0.dismiss();
        p1.startActivity(p2);
        return;
    }

    public static synthetic void e1(String p6, String p7, int p8, int p9, java.util.List p10, String p11, String p12, boolean p13, boolean p14)
    {
        com.yunke.helper.task.data.w.F(0, p6, p7, p8, p9, p10);
        com.yunke.helper.task.data.h0.i0(p11, 0, 0, 0, 0, p12, p13, 0);
        if ((p10 == 0) || (p10.size() <= 0)) {
            com.yunke.helper.task.data.o0.A(p9, p14, 0);
        } else {
            com.yunke.helper.task.data.o0.A(0, p14, p9);
        }
        com.yunke.helper.task.TaskId.start(63);
        return;
    }

    public static void e2(String p3, String p4, String p5, String p6)
    {
        com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
        String v0_4 = new com.tencent.mm.opensdk.modelmsg.WXWebpageObject();
        v0_4.webpageUrl = p5;
        com.tencent.mm.opensdk.openapi.IWXAPI v5_2 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage(v0_4);
        if (android.text.TextUtils.isEmpty(p6)) {
            p6 = " ";
        }
        v5_2.title = p6;
        if (android.text.TextUtils.isEmpty(p4)) {
            p4 = " ";
        }
        v5_2.description = p4;
        if (!android.text.TextUtils.isEmpty(p3)) {
            byte[] v3_1 = p3.substring((p3.lastIndexOf("/") + 1));
            android.graphics.Bitmap v4_6 = new StringBuilder();
            v4_6.append(com.yunke.helper.a0.n().p().a().getExternalCacheDir().getPath());
            java.io.File v6_7 = java.io.File.separator;
            v4_6.append(v6_7);
            v4_6.append("material");
            v4_6.append(v6_7);
            v4_6.append("thumbnails");
            java.io.File v6_10 = new java.io.File(v4_6.toString(), v3_1);
            if (v6_10.exists()) {
                byte[] v3_4 = android.graphics.BitmapFactory.decodeFile(v6_10.getPath());
                android.graphics.Bitmap v4_9 = android.graphics.Bitmap.createScaledBitmap(v3_4, 120, 120, 1);
                v3_4.recycle();
                v5_2.thumbData = com.yunke.helper.task.m4.I1(v4_9);
            }
        }
        byte[] v3_7 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
        v3_7.transaction = com.yunke.helper.task.m4.J1("webpage");
        v3_7.message = v5_2;
        v3_7.scene = 0;
        android.graphics.Bitmap v4_15 = com.yunke.helper.a0.n().p().s0(1);
        com.tencent.mm.opensdk.openapi.IWXAPI v5_6 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(com.yunke.helper.a0.n().p().a(), v4_15, 1);
        v5_6.registerApp(v4_15);
        v5_6.sendReq(v3_7);
        return;
    }

    public static boolean e3(android.app.Activity p10, java.util.List p11, boolean p12, String p13, boolean p14, String p15)
    {
        if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            com.yunke.helper.util.f.b(String.format("请先打开%s辅助服务,并打开%s首页手动执行", new Object[] {com.blankj.utilcode.util.h.l(), com.blankj.utilcode.util.h.l()})));
            com.yunke.helper.accessibility.n.I0(p10);
            return 0;
        } else {
            com.yunke.helper.task.TaskId.get().mCurrentId = 0;
            com.yunke.helper.util.g.S(p10);
            com.yunke.helper.task.data.a.W(91, p11, 0, "1", p12, p13, p14, p15);
            com.yunke.helper.w0.e(500, new com.yunke.helper.task.f3());
            com.yunke.helper.task.TaskId.onlyStartTaskMain(91);
            return 1;
        }
    }

    public static boolean e4(android.app.Activity p2, java.util.List p3)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.l1(p3));
    }

    public static boolean e5(android.app.Activity p1, String p2, String p3, int p4, String p5, String p6, int p7, boolean p8, String p9, boolean p10)
    {
        if (!com.yunke.helper.a0.n().M()) {
            return 0;
        } else {
            com.yunke.helper.task.data.u0.s(p2, p4, p3, p5, p6, p7, p8, p9, p10);
            com.yunke.helper.task.TaskId.onlyStaryTaskWeWorkAdd("搜索发消息", 160);
            new Thread(new com.yunke.helper.task.y1()).start();
            return 1;
        }
    }

    public static synthetic void f()
    {
        com.yunke.helper.task.TaskId.start(66);
        return;
    }

    public static synthetic void f0(java.util.List p0, int p1, int p2, java.util.List p3, int p4)
    {
        com.yunke.helper.task.data.j.B(p0, p1, p2, p3, p4);
        com.yunke.helper.task.TaskId.start(136);
        return;
    }

    public static synthetic void f1(java.util.List p0, String p1, String p2, int p3, int p4, boolean p5, java.util.List p6, boolean p7, int p8, int p9, String p10)
    {
        com.yunke.helper.task.data.v.t(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        com.yunke.helper.task.TaskId.start(143);
        return;
    }

    public static boolean f2(android.app.Activity p9, String p10, String p11, String p12, boolean p13, String p14, int p15, java.util.List p16, java.util.List p17, boolean p18, com.yunke.common.net.entity.TaskEntity p19)
    {
        android.app.Activity v11_0 = com.yunke.helper.a0.n();
        p12 = new com.yunke.helper.task.y0;
        p12(p10, p13, p14, p15, p16, p17, p19, p9);
        return v11_0.D(p9, p12, "朋友圈内容", "", "转发", p18);
    }

    public static boolean f3(android.app.Activity p11, String p12, String p13, String p14, String p15, boolean p16, boolean p17, boolean p18, boolean p19, String p20)
    {
        return com.yunke.helper.a0.n().B(p11, new com.yunke.helper.task.v(p12, p13, p14, p15, p16, p17, p18, p19, p20));
    }

    public static boolean f4(int p2, String p3)
    {
        com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
        return com.yunke.helper.a0.n().z(0, 48, new com.yunke.helper.task.g1(p2, p3));
    }

    public static boolean f5()
    {
        com.yunke.util.j.d("----startWeworkSnsSop-----context===null");
        com.yunke.util.j.d("----startWeworkSnsSop-----44444");
        if (!com.yunke.helper.a0.n().v()) {
            com.yunke.util.j.d("----startWeworkSnsSop-----3333");
            return 0;
        } else {
            com.yunke.util.j.d("----startWeworkSnsSop-----55555");
            com.yunke.helper.task.TaskId.onlyStaryTaskWeWorkAdd("执行SOP", 161);
            new Thread(new com.yunke.helper.task.i2()).start();
            return 1;
        }
    }

    public static synthetic void g()
    {
        com.yunke.helper.task.TaskId.start(101);
        return;
    }

    public static synthetic void g0(String p0, int p1)
    {
        com.yunke.helper.action.SayHelloMem.L(p0, p1);
        com.yunke.helper.task.TaskId.start(51);
        return;
    }

    public static synthetic void g1(java.util.LinkedHashMap p11, java.util.List p12, String p13, String p14, int p15, int p16, String p17, String p18, String p19, java.util.List p20, boolean p21, String p22, int p23, int p24, boolean p25, boolean p26)
    {
        if (p11 == null) {
            com.yunke.helper.task.TaskId.start(6);
        } else {
            com.yunke.helper.task.TaskId.start(84);
            com.yunke.helper.task.data.w.H(p11, p12, 0, p13, 0, p14, p15, p16);
        }
        com.yunke.helper.task.data.h0.g0(p13, p17, p16, p14, p15, "", p18, p19, p20);
        com.yunke.helper.task.data.s.c();
        if ((p20 == null) || (p20.size() <= 0)) {
            com.yunke.helper.task.data.o0.B(p16, p21, p22, p23, p24, p25, 0, 0);
            int v12_3 = new StringBuilder();
            v12_3.append("");
            v12_3.append(p16);
            com.yunke.util.j.a("标签起始", v12_3.toString());
        } else {
            com.yunke.helper.task.data.o0.B(0, p21, p22, p23, p24, p25, 0, p16);
        }
        if (p11 == null) {
            com.yunke.helper.task.data.k.F(6, 0);
        } else {
            com.yunke.helper.task.data.k.F(84, 0);
        }
        com.yunke.helper.action.LabelSettingMem.x(p17, p20);
        if (p26) {
            com.yunke.helper.task.data.k.D();
        }
        com.yunke.helper.task.m4.O1();
        return;
    }

    public static boolean g2(android.app.Activity p9, String p10, String p11, String p12, boolean p13, String p14, int p15, java.util.List p16, java.util.List p17, boolean p18, com.yunke.common.net.entity.TaskEntity p19, boolean p20)
    {
        android.app.Activity v11_0 = com.yunke.helper.a0.n();
        p12 = new com.yunke.helper.task.c3;
        p12(p10, p13, p14, p15, p16, p17, p19, p9);
        return v11_0.I(p9, p12, "朋友圈内容", "", "转发", p18, p20);
    }

    public static boolean g3(android.app.Activity p2, String p3, String p4)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.k2(p3, p4));
    }

    public static boolean g4(int p2, String p3, String[] p4)
    {
        com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
        return com.yunke.helper.a0.n().z(0, 48, new com.yunke.helper.task.z2(p2, p3, p4));
    }

    public static boolean g5(android.app.Activity p4)
    {
        int v3;
        com.yunke.helper.task.i2 v0_1 = new StringBuilder();
        v0_1.append("----startWeworkSnsSop-----context!=null");
        if (p4 == null) {
            v3 = 0;
        } else {
            v3 = 1;
        }
        v0_1.append(v3);
        com.yunke.util.j.d(v0_1.toString());
        if (p4 != null) {
            if (!com.yunke.helper.a0.n().M()) {
                com.yunke.util.j.d("----startWeworkSnsSop-----22222");
                return 0;
            } else {
                com.yunke.util.j.d("----startWeworkSnsSop-----11111");
                com.yunke.helper.task.TaskId.onlyStaryTaskWeWorkAdd("执行SOP", 161);
                new Thread(new com.yunke.helper.task.i2()).start();
                return 1;
            }
        } else {
            return com.yunke.helper.task.m4.f5();
        }
    }

    public static synthetic void h(int p1)
    {
        com.yunke.helper.task.TaskId.start(162);
        com.yunke.helper.task.data.m0.C(p1);
        com.yunke.helper.task.data.h0.y0(0);
        return;
    }

    public static synthetic void h0(String p1, int p2, boolean p3, String p4, int p5, java.util.List p6, java.util.List p7, com.yunke.common.net.entity.TaskEntity p8)
    {
        com.yunke.helper.task.TaskId.start(43);
        com.yunke.helper.task.data.y0.f0(p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic void h1(int p0, String p1)
    {
        com.yunke.helper.action.SayHelloMem.K(p0);
        com.yunke.helper.task.data.o.K(p1);
        com.yunke.helper.task.TaskId.start(52);
        return;
    }

    public static boolean h2(android.app.Activity p0, String p1, String p2, boolean p3, int p4)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            ((android.content.ClipboardManager) p0.getSystemService("clipboard")).setPrimaryClip(android.content.ClipData.newPlainText(0, p1));
            com.yunke.helper.util.f.a("文案已复制到粘贴板");
        }
        com.yunke.helper.task.m4.k5(p0, p2);
        return 1;
    }

    public static boolean h3(android.content.Context p1, java.util.List p2)
    {
        return com.yunke.helper.a0.n().B(0, new com.yunke.helper.task.e2(p2));
    }

    public static boolean h4(android.app.Activity p2, boolean p3, java.util.List p4)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.u1(p4, p3));
    }

    public static boolean h5()
    {
        com.yunke.util.j.d("----startWeworkSop-----context===null");
        com.yunke.util.j.d("----startWeworkSop-----44444");
        if (!com.yunke.helper.a0.n().v()) {
            com.yunke.util.j.d("----startWeworkSop-----3333");
            return 0;
        } else {
            com.yunke.util.j.d("----startWeworkSop-----55555");
            com.yunke.helper.task.TaskId.onlyStaryTaskWeWorkAdd("执行SOP", 159);
            new Thread(new com.yunke.helper.task.z0()).start();
            return 1;
        }
    }

    public static synthetic void i(String p10, String p11, String p12, java.util.List p13, int p14, int p15, int p16, boolean p17, int p18)
    {
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(p10)) {
            v2_1.addAll(java.util.Arrays.asList(p10.split(",")));
        }
        com.yunke.helper.task.data.x.B(p11, p12, v2_1, p13, p14, p15, p16, 0, 200, -1);
        com.yunke.helper.task.data.o0.F(p17, p18);
        com.yunke.helper.task.TaskId.start(4);
        com.yunke.helper.task.m4.O1();
        return;
    }

    public static synthetic void i0(java.util.List p1, String p2)
    {
        com.yunke.helper.task.TaskId.start(28);
        com.yunke.helper.task.data.k.K(28, p1, p2);
        return;
    }

    public static synthetic void i1(java.util.List p1, int p2)
    {
        com.yunke.helper.task.data.a0.v(p1, 2, p2);
        com.yunke.helper.task.TaskId.start(117);
        return;
    }

    public static boolean i2(android.app.Activity p2, java.util.concurrent.LinkedBlockingQueue p3, java.util.Map p4, String p5)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.l(p3, p4, p5));
    }

    public static boolean i3(android.app.Activity p8, String p9, java.util.List p10, int p11, int p12, int p13, int p14, java.util.List p15)
    {
        return com.yunke.helper.a0.n().C(p8, new com.yunke.helper.task.m2(p9, p10, p11, p12, p15, p13, p14), "群备注", "", "删除");
    }

    public static boolean i4(android.app.Activity p3)
    {
        com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
        return com.yunke.helper.a0.n().z(p3, 105, new com.yunke.helper.task.v0());
    }

    public static boolean i5(android.app.Activity p4)
    {
        int v3;
        com.yunke.helper.task.z0 v0_1 = new StringBuilder();
        v0_1.append("----startWeworkSop-----context!=null");
        if (p4 == null) {
            v3 = 0;
        } else {
            v3 = 1;
        }
        v0_1.append(v3);
        com.yunke.util.j.d(v0_1.toString());
        if (p4 != null) {
            if (!com.yunke.helper.a0.n().M()) {
                com.yunke.util.j.d("----startWeworkSop-----22222");
                return 0;
            } else {
                com.yunke.util.j.d("----startWeworkSop-----11111");
                com.yunke.helper.task.TaskId.onlyStaryTaskWeWorkAdd("执行SOP", 159);
                new Thread(new com.yunke.helper.task.z0()).start();
                return 1;
            }
        } else {
            return com.yunke.helper.task.m4.h5();
        }
    }

    public static synthetic void j(String p0, int p1, com.yunke.repository.db.table.WechatFriendInformationModel p2, int p3)
    {
        com.yunke.helper.task.data.g.y(p0, p1, p2, p3);
        com.yunke.helper.task.TaskId.start(126);
        return;
    }

    public static synthetic void j0(String p0, String p1, String p2, int p3, boolean p4, boolean p5)
    {
        com.yunke.helper.task.data.h0.b0(p0);
        com.yunke.helper.task.data.b.H(p1, p2, p3, p4);
        if (!p5) {
            com.yunke.helper.task.data.b.i();
        }
        com.yunke.helper.task.TaskId.start(30);
        return;
    }

    public static synthetic void j1()
    {
        com.yunke.helper.action.LabelSettingMem.t();
        com.yunke.helper.task.TaskId.start(68);
        com.yunke.helper.task.data.y0.l = com.yunke.helper.a0.n().p().K("default_float_window_tag");
        com.yunke.helper.task.m4.P1();
        return;
    }

    public static boolean j2(android.app.Activity p6, String p7, int p8, boolean p9, int p10)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.j3(p7, p10, p8, p9), "", "", "添加");
    }

    public static boolean j3(android.app.Activity p6, java.util.List p7, java.util.List p8, Long p9)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.g0(p7, p8, p9), "标签好友", "", "剔除");
    }

    public static boolean j4(android.app.Activity p3)
    {
        com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
        return com.yunke.helper.a0.n().z(p3, 104, new com.yunke.helper.task.m());
    }

    public static void j5()
    {
        com.yunke.helper.task.TaskId.get().mInputCancel = 1;
        com.yunke.helper.task.TaskId.get().mBreak = 1;
        com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    public static synthetic void k(java.util.List p1, String p2)
    {
        com.yunke.helper.task.TaskId.start(27);
        com.yunke.helper.task.data.k.K(27, p1, p2);
        return;
    }

    public static synthetic void k0(int p0, int p1, String p2, int p3, java.util.List p4, int p5)
    {
        com.yunke.helper.task.data.j.y(p0, p1, p2, p3, p4, p5);
        com.yunke.helper.task.TaskId.start(138);
        return;
    }

    public static synthetic void k1(String p0, java.util.List p1, Long p2, int p3, java.util.List p4, java.util.List p5, int p6, String p7)
    {
        com.yunke.helper.task.data.h.K(p0, p1, p2, p3, p4, p5, p6, p7);
        com.yunke.helper.task.TaskId.start(167);
        return;
    }

    public static boolean k2(android.app.Activity p2, java.util.List p3, String p4, boolean p5, boolean p6)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.j(p3, p4, p5, p6));
    }

    public static boolean k3(android.content.Context p1, java.util.List p2)
    {
        return com.yunke.helper.a0.n().B(0, new com.yunke.helper.task.s1(p2));
    }

    public static boolean k4(android.app.Activity p2, java.util.List p3, String p4)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.l4(p3, p4));
    }

    public static void k5(android.app.Activity p4, String p5)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI"));
        v0_1.setAction("android.intent.action.SEND");
        v0_1.setFlags(185073665);
        v0_1.setType("video/*");
        android.net.Uri v1_1 = 0;
        try {
            if (android.os.Build$VERSION.SDK_INT < 30) {
                v1_1 = android.net.Uri.fromFile(new java.io.File(p5));
            } else {
                java.io.File v2_4 = new java.io.File(p5);
                int v5_2 = new StringBuilder();
                v5_2.append(p4.getPackageName());
                v5_2.append(".fileProvider");
                v1_1 = androidx.core.content.FileProvider.getUriForFile(p4, v5_2.toString(), v2_4);
                v0_1.addFlags(1);
            }
        } catch (Exception) {
        }
        v0_1.putExtra("android.intent.extra.STREAM", v1_1);
        p4.startActivity(v0_1);
        return;
    }

    public static synthetic void l(String p1, java.util.HashMap p2)
    {
        com.yunke.helper.action.SayHelloMem.M(p1, -1, p2);
        com.yunke.helper.task.TaskId.start(51);
        return;
    }

    public static synthetic void l0(String p0)
    {
        com.yunke.helper.task.data.o0.C(p0);
        com.yunke.helper.task.TaskId.start(95);
        return;
    }

    public static synthetic void l1(String p1, int p2, int p3, boolean p4)
    {
        com.yunke.helper.task.data.k.H(16, p1, p2, p3, p4);
        com.yunke.helper.task.data.o0.v(p2);
        com.yunke.helper.task.TaskId.start(16);
        return;
    }

    public static boolean l2(android.app.Activity p10, java.util.List p11, String p12, String p13, boolean p14, int p15, boolean p16, int p17, boolean p18)
    {
        return com.yunke.helper.task.m4.m2(p10, p11, p12, p13, p14, p15, p16, p17, p18, 0);
    }

    public static boolean l3(android.app.Activity p7, int p8, String p9, boolean p10, String p11, String p12, java.util.List p13)
    {
        return com.yunke.helper.a0.n().C(p7, new com.yunke.helper.task.t(p9, p10, p11, p12, p13, p8), "", "", "检测");
    }

    public static boolean l4(android.app.Activity p8, String p9, String p10, String p11, String p12)
    {
        com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
        if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            com.yunke.helper.util.f.a(String.format("请先打开%s辅助服务", new Object[] {com.blankj.utilcode.util.h.l()})));
            com.yunke.helper.accessibility.n.I0(p8);
            return 0;
        } else {
            com.yunke.helper.task.TaskId.get().mCurrentId = 0;
            com.yunke.helper.task.TaskId.onlyStartTask(69);
            com.yunke.helper.a0.n().p().p(p8, p9, p10, p11, p12);
            return 1;
        }
    }

    public static synthetic void m()
    {
        com.yunke.helper.task.TaskId.start(137);
        return;
    }

    public static synthetic void m0(String p0, int p1, String p2, String p3, String p4, String p5, boolean p6)
    {
        com.yunke.helper.task.data.g0.m(p0, p1, p2, p3, p4, p5, p6);
        com.yunke.helper.task.m4.O1();
        com.yunke.helper.task.TaskId.start(156);
        return;
    }

    public static synthetic void m1(java.util.List p7, String p8, boolean p9, boolean p10)
    {
        com.yunke.helper.task.TaskId.start(2);
        com.yunke.helper.task.data.k.L(2, p7, p8, p9, p10, "");
        return;
    }

    public static boolean m2(android.app.Activity p11, java.util.List p12, String p13, String p14, boolean p15, int p16, boolean p17, int p18, boolean p19, boolean p20)
    {
        return com.yunke.helper.task.m4.n2(p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, -1);
    }

    public static boolean m3(android.app.Activity p3)
    {
        if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            com.yunke.helper.util.f.a(String.format("请先打开%s辅助服务", new Object[] {com.blankj.utilcode.util.h.l()})));
            com.yunke.helper.accessibility.n.I0(p3);
            return 0;
        } else {
            com.yunke.helper.task.TaskId.get().mCurrentId = 0;
            com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
            com.yunke.helper.task.data.b1.k();
            com.yunke.helper.task.TaskId.start(132);
            return 1;
        }
    }

    public static boolean m4(android.app.Activity p9, java.util.List p10, String p11, boolean p12, boolean p13, java.util.List p14)
    {
        if (!"1".equals(p11)) {
            com.yunke.helper.util.f.a("配置参数错误");
            return 0;
        } else {
            if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                com.yunke.helper.util.f.b(String.format("请先打开%s辅助服务,并打开%s首页手动执行", new Object[] {com.blankj.utilcode.util.h.l(), com.blankj.utilcode.util.h.l()})));
                com.yunke.helper.accessibility.n.I0(p9);
                return 0;
            } else {
                com.yunke.helper.task.TaskId.get().mCurrentId = 0;
                com.yunke.helper.util.g.S(p9);
                com.yunke.helper.w0.e(500, new com.yunke.helper.task.u());
                com.yunke.helper.task.data.a.Z(111, p10, 0, p11, p12, p13, p14);
                com.yunke.helper.task.TaskId.onlyStartTaskMain(111);
                return 1;
            }
        }
    }

    public static synthetic void n()
    {
        com.yunke.helper.task.TaskId.start(87);
        return;
    }

    public static synthetic void n0()
    {
        com.yunke.helper.task.TaskId.start(105);
        com.yunke.helper.task.data.k.F(105, 0);
        com.yunke.helper.action.SayHelloMem.v(0);
        return;
    }

    public static synthetic void n1(java.util.List p1, boolean p2)
    {
        com.yunke.helper.task.TaskId.start(128);
        if ((p1 == null) || (p1.size() <= 0)) {
            com.yunke.helper.task.data.g.C(p2);
            return;
        } else {
            com.yunke.helper.task.data.g.z(p1);
            return;
        }
    }

    public static boolean n2(android.app.Activity p11, java.util.List p12, String p13, String p14, boolean p15, int p16, boolean p17, int p18, boolean p19, boolean p20, int p21)
    {
        if (!"1".equals(p13)) {
            return com.yunke.helper.a0.n().H(1, p11, -1, new com.yunke.helper.task.z1(p14, p12, p13, p15, p16, p17, p18), "", "", "添加", p19, p20, p21);
        } else {
            return com.yunke.helper.task.m4.c3(p11, p12, p15);
        }
    }

    public static boolean n3(String p2, int p3)
    {
        return com.yunke.helper.a0.n().z(0, 54, new com.yunke.helper.task.x1(p2, p3));
    }

    public static boolean n4(android.app.Activity p2)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.b0());
    }

    public static synthetic void o(java.util.LinkedList p6, android.app.Activity p7, android.content.Intent p8)
    {
        java.util.ArrayList v0_0 = p6.iterator();
        while (v0_0.hasNext()) {
            int v1_3 = ((java.io.File) v0_0.next());
            android.net.Uri v2_3 = new android.graphics.BitmapFactory$Options();
            v2_3.inJustDecodeBounds = 1;
            android.graphics.BitmapFactory.decodeFile(v1_3.getAbsolutePath(), v2_3);
            int v1_5 = v2_3.outMimeType;
            if ((!android.text.TextUtils.isEmpty(v1_5)) && (v1_5.contains("gif"))) {
                com.yunke.helper.util.f.a("图片包含gif格式，不支持分享");
                return;
            }
        }
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        int v1_1 = 0;
        while (v1_1 < p6.size()) {
            try {
                android.net.Uri v2_1 = android.net.Uri.parse(android.provider.MediaStore$Images$Media.insertImage(p7.getContentResolver(), ((java.io.File) p6.get(v1_1)).getAbsolutePath(), ((java.io.File) p6.get(v1_1)).getName(), 0));
            } catch (Exception) {
            }
            if (v2_1 != null) {
                v0_2.add(v2_1);
            }
            v1_1++;
        }
        p8.putParcelableArrayListExtra("android.intent.extra.STREAM", v0_2);
        return;
    }

    public static synthetic void o0(String p0, int p1, String p2, String p3, java.util.List p4, int p5)
    {
        com.yunke.helper.task.data.o.I(p0, p1, p2, p3, p4);
        com.yunke.helper.action.SayHelloMem.v(p5);
        if ((p4 == null) || (p4.size() <= 0)) {
            com.yunke.helper.task.data.o0.x(p1, 0, "");
        } else {
            com.yunke.helper.task.data.o0.x(0, p1, "");
        }
        com.yunke.helper.task.TaskId.start(60);
        return;
    }

    public static synthetic void o1(String p9, int p10, String p11, int p12, String p13, String p14, boolean p15)
    {
        com.yunke.helper.task.TaskId.start(10);
        com.yunke.common.utils.b0.s("key_wechat_checked_file_names", "");
        com.yunke.helper.task.data.h0.f0(0, p9, p10, p11, p12, p13, p14);
        com.yunke.helper.task.data.o0.z(p10, p15);
        com.yunke.helper.task.data.s.c();
        com.yunke.helper.action.LabelSettingMem.u(p9);
        return;
    }

    public static boolean o2(android.app.Activity p13, String p14, String p15, String p16, int p17, int p18, int p19, String p20, String p21, String p22, String p23, String p24, int p25)
    {
        if (p25 > 0) {
            com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
        }
        return com.yunke.helper.a0.n().C(p13, new com.yunke.helper.task.o(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24), "", String.valueOf(p19), "添加");
    }

    public static boolean o3(android.app.Activity p9, String p10, int p11, String p12, int p13, String p14, String p15, boolean p16)
    {
        return com.yunke.helper.a0.n().B(p9, new com.yunke.helper.task.j1(p10, p11, p12, p13, p14, p15, p16));
    }

    public static boolean o4(android.app.Activity p2, java.util.HashMap p3)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.r1(p3));
    }

    public static synthetic void p(String p0, String p1, java.util.List p2, int p3, int p4, java.util.List p5, int p6, int p7)
    {
        com.yunke.helper.task.data.q.u(p0, p1, p2, p3, p4, p5);
        com.yunke.helper.task.data.i0.b(p6, p7);
        com.yunke.helper.task.data.w.J();
        com.yunke.helper.task.TaskId.start(144);
        return;
    }

    public static synthetic void p0()
    {
        com.yunke.helper.task.data.y0.g0("", 1);
        com.yunke.helper.task.TaskId.start(41);
        com.yunke.helper.task.data.y0.l = com.yunke.helper.a0.n().p().K("default_float_window_tag");
        com.yunke.helper.task.m4.P1();
        return;
    }

    public static synthetic void p1(int p0, int p1, String p2, String p3, java.util.List p4, Long p5)
    {
        com.yunke.helper.task.data.h.G(p0, p1, p2, p3, p4, p5);
        com.yunke.helper.task.TaskId.start(139);
        return;
    }

    public static boolean p2(android.app.Activity p8, String p9, String p10, int p11, String p12, String p13, int p14, int p15)
    {
        return com.yunke.helper.a0.n().C(p8, new com.yunke.helper.task.h4(p9, p10, p11, p12, p13, p14, p15), "", String.valueOf(p15), "添加");
    }

    public static boolean p3(android.app.Activity p2, java.util.List p3, String p4)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.m1(p3, p4));
    }

    public static boolean p4(android.app.Activity p2, String p3)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.d(p3));
    }

    public static synthetic void q(java.util.LinkedList p6, android.content.Context p7, android.content.Intent p8)
    {
        java.util.ArrayList v0_0 = p6.iterator();
        while (v0_0.hasNext()) {
            int v1_3 = ((java.io.File) v0_0.next());
            android.net.Uri v2_3 = new android.graphics.BitmapFactory$Options();
            v2_3.inJustDecodeBounds = 1;
            android.graphics.BitmapFactory.decodeFile(v1_3.getAbsolutePath(), v2_3);
            int v1_5 = v2_3.outMimeType;
            if ((!android.text.TextUtils.isEmpty(v1_5)) && (v1_5.contains("gif"))) {
                com.yunke.helper.util.f.a("图片包含gif格式，不支持分享");
                return;
            }
        }
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        int v1_1 = 0;
        while (v1_1 < p6.size()) {
            try {
                android.net.Uri v2_1 = android.net.Uri.parse(android.provider.MediaStore$Images$Media.insertImage(p7.getContentResolver(), ((java.io.File) p6.get(v1_1)).getAbsolutePath(), ((java.io.File) p6.get(v1_1)).getName(), 0));
            } catch (Exception) {
            }
            if (v2_1 != null) {
                v0_2.add(v2_1);
            }
            v1_1++;
        }
        p8.putParcelableArrayListExtra("android.intent.extra.STREAM", v0_2);
        return;
    }

    public static synthetic void q0()
    {
        com.yunke.helper.task.data.y0.g0("", 1);
        com.yunke.helper.task.TaskId.start(42);
        com.yunke.helper.task.data.y0.l = com.yunke.helper.a0.n().p().K("default_float_window_tag");
        com.yunke.helper.task.m4.P1();
        return;
    }

    public static synthetic void q1(String p0, String p1, String p2, int p3, int p4, java.util.List p5, boolean p6, String p7, int p8, int p9, boolean p10, boolean p11)
    {
        com.yunke.helper.task.data.w.F(p0, p1, p2, p3, p4, p5);
        if ((!p5) || (p5.size() <= 0)) {
            com.yunke.helper.task.data.o0.B(p4, p6, p7, p8, p9, p10, 0, 0);
        } else {
            com.yunke.helper.task.data.o0.B(0, p6, p7, p8, p9, p10, 0, p4);
        }
        com.yunke.helper.task.data.k.F(5, 0);
        if (p11) {
            com.yunke.helper.task.data.k.D();
        }
        com.yunke.helper.task.TaskId.start(5);
        com.yunke.helper.task.m4.O1();
        return;
    }

    public static boolean q2(android.app.Activity p2)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.g3());
    }

    public static boolean q3(android.app.Activity p2, java.util.List p3, java.util.List p4, String p5)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.b1(p3, p4, p5));
    }

    public static boolean q4(android.app.Activity p1, String p2, boolean p3)
    {
        return com.yunke.helper.a0.n().E(0, new com.yunke.helper.task.f0(p2), p3);
    }

    public static synthetic void r(android.app.Activity p0, String p1, String p2, String p3, String p4, String p5, String p6)
    {
        com.yunke.helper.task.m4.W1(p0, p1, p2, p3, p4);
        com.yunke.helper.task.TaskId.start(122);
        com.yunke.helper.task.data.d.p(p5, p6);
        return;
    }

    public static synthetic void r0(String p0, java.util.HashMap p1)
    {
        com.yunke.helper.action.SayHelloMem.Q(p0, p1);
        com.yunke.helper.task.data.w.C(0, 0, 0);
        com.yunke.helper.task.TaskId.start(17);
        return;
    }

    public static synthetic void r1(java.util.List p0, java.util.List p1, Long p2)
    {
        com.yunke.helper.task.data.h.L(p0, p1, p2);
        com.yunke.helper.task.TaskId.start(153);
        return;
    }

    public static boolean r2(android.app.Activity p7, java.util.List p8, int p9, int p10, java.util.List p11, int p12)
    {
        return com.yunke.helper.a0.n().B(p7, new com.yunke.helper.task.m3(p8, p9, p10, p11, p12));
    }

    public static boolean r3(android.app.Activity p2, String p3, int p4)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.j2(p3, p4));
    }

    public static boolean r4(android.app.Activity p2, java.util.List p3, String p4)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.j0(p3, p4));
    }

    public static synthetic void s(java.util.concurrent.LinkedBlockingQueue p0, java.util.Map p1, String p2, String p3)
    {
        com.yunke.helper.task.data.y0.n0(p0, p1, p2, p3);
        com.yunke.helper.task.TaskId.start(72);
        return;
    }

    public static synthetic void s0(java.util.List p0)
    {
        com.yunke.helper.task.data.t0.e();
        com.yunke.helper.task.data.t.l(p0);
        com.yunke.helper.task.TaskId.start(133);
        return;
    }

    public static synthetic void s1(String p1, String p2, int p3)
    {
        com.yunke.helper.task.TaskId.start(24);
        com.yunke.helper.task.data.h0.e0(p1, p2, p3);
        com.yunke.helper.task.data.h0.y0(0);
        return;
    }

    public static boolean s2(android.app.Activity p7, java.util.List p8, int p9, int p10, int p11, java.util.List p12)
    {
        return com.yunke.helper.task.m4.t2(p7, p8, p9, p10, p11, p12, 1);
    }

    public static boolean s3(android.app.Activity p1, int p2)
    {
        return com.yunke.helper.task.m4.t3(p1, p2, 1);
    }

    public static boolean s4(android.app.Activity p2, java.util.List p3, String p4)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.f4(p3, p4));
    }

    public static synthetic void t(String p1, String p2, String p3, String p4, boolean p5, boolean p6, boolean p7, boolean p8, String p9)
    {
        com.yunke.helper.task.TaskId.start(98);
        com.yunke.helper.action.CreateGroupMem.l(p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic void t0(String p9, boolean p10, String p11, int p12, java.util.List p13, com.yunke.common.net.entity.TaskEntity p14)
    {
        com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
        com.yunke.helper.task.data.y0.i0(p9, p10, p11, p12, 0, p13, p14);
        com.yunke.helper.task.TaskId.start(39);
        return;
    }

    public static synthetic void t1(java.util.concurrent.LinkedBlockingQueue p1, java.util.Map p2, String p3)
    {
        com.yunke.helper.task.data.y0.n0(p1, p2, p3, "0");
        com.yunke.helper.task.TaskId.start(92);
        return;
    }

    public static boolean t2(android.app.Activity p8, java.util.List p9, int p10, int p11, int p12, java.util.List p13, boolean p14)
    {
        return com.yunke.helper.task.m4.u2(p8, p9, p10, p11, p12, p13, p14, 0);
    }

    public static boolean t3(android.app.Activity p2, int p3, boolean p4)
    {
        return com.yunke.helper.a0.n().E(p2, new com.yunke.helper.task.j4(p3), p4);
    }

    public static boolean t4(android.app.Activity p2)
    {
        return com.yunke.helper.a0.n().N(p2, new com.yunke.helper.task.c4());
    }

    public static synthetic void u(java.util.List p2)
    {
        com.yunke.helper.task.TaskId.start(12);
        com.yunke.helper.task.data.k.K(12, p2, 0);
        return;
    }

    public static synthetic void u0(int p1, String p2)
    {
        com.yunke.helper.task.TaskId.start(48);
        com.yunke.helper.task.data.d0.d(p1, p2, 0);
        return;
    }

    public static synthetic void u1(String p1, boolean p2, String p3, int p4, java.util.List p5, java.util.List p6, com.yunke.common.net.entity.TaskEntity p7, android.app.Activity p8)
    {
        com.yunke.helper.task.TaskId.start(35);
        com.yunke.helper.task.data.y0.i0(p1, p2, p3, p4, p5, p6, p7);
        if (!android.text.TextUtils.isEmpty(p1)) {
            if (p8 == null) {
                p8 = com.yunke.helper.a0.n().p().a();
            }
            ((android.content.ClipboardManager) p8.getSystemService("clipboard")).setPrimaryClip(android.content.ClipData.newPlainText(0, p1));
        }
        return;
    }

    public static boolean u2(android.app.Activity p7, java.util.List p8, int p9, int p10, int p11, java.util.List p12, boolean p13, boolean p14)
    {
        return com.yunke.helper.a0.n().J(p7, new com.yunke.helper.task.b(p8, p9, p10, p11, p12), p13, p14);
    }

    public static boolean u3(android.app.Activity p2, int p3, boolean p4, boolean p5)
    {
        return com.yunke.helper.a0.n().J(p2, new com.yunke.helper.task.h(p3), p4, p5);
    }

    public static boolean u4(android.app.Activity p7, String p8, int p9, String p10, String p11, int p12, java.util.List p13)
    {
        return com.yunke.helper.a0.n().A(p7, 61, new com.yunke.helper.task.i(p8, p9, p10, p11, p13, p12), "群组", "");
    }

    public static synthetic void v(Throwable p0)
    {
        return;
    }

    public static synthetic void v0(String p0, java.util.List p1, Long p2, int p3)
    {
        com.yunke.helper.task.data.h.J(p0, p1, p2, p3);
        com.yunke.helper.task.TaskId.start(151);
        return;
    }

    public static synthetic void v1()
    {
        com.yunke.helper.task.TaskId.start(57);
        return;
    }

    public static boolean v2(android.app.Activity p0, java.util.LinkedHashMap p1, String p2)
    {
        return com.yunke.helper.a0.n().B(p0, new com.yunke.helper.task.q0());
    }

    public static boolean v3(android.app.Activity p2)
    {
        boolean v2_1 = com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.p1());
        if (v2_1) {
            com.yunke.helper.a0.n().p().c0("当前登录微信号信息还未获取到，前往获取...");
        }
        com.yunke.helper.task.data.x0.l(1);
        return v2_1;
    }

    public static boolean v4(android.app.Activity p14, String p15, int p16, String p17, int p18, String p19, String p20, int p21, String p22, java.util.List p23, java.util.List p24, int p25)
    {
        return com.yunke.helper.task.m4.w4(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, 1, 0);
    }

    public static synthetic void w(int p0, String p1, java.util.List p2)
    {
        com.yunke.helper.task.data.o0.H(p0);
        com.yunke.helper.task.data.w.K(p1);
        com.yunke.helper.task.data.k.F(158, 0);
        com.yunke.helper.task.data.r.j(p2);
        com.yunke.helper.task.m4.O1();
        com.yunke.helper.task.TaskId.start(158);
        return;
    }

    public static synthetic void w0()
    {
        com.yunke.helper.task.TaskId.start(147);
        return;
    }

    public static synthetic void w1(String p0, int p1, String p2, String p3, java.util.List p4, int p5)
    {
        com.yunke.helper.task.data.o.I(p0, p1, p2, p3, p4);
        com.yunke.helper.action.SayHelloMem.v(p5);
        if ((p4 == null) || (p4.size() <= 0)) {
            com.yunke.helper.task.data.o0.x(p1, 0, "");
        } else {
            com.yunke.helper.task.data.o0.x(0, p1, "");
        }
        com.yunke.helper.task.TaskId.start(55);
        return;
    }

    public static boolean w2(android.app.Activity p8, String p9, String p10, String p11, String p12, String p13, java.util.List p14, int p15)
    {
        return com.yunke.helper.a0.n().C(p8, new com.yunke.helper.task.t2(p9, p10, p11, p12, p13, p14, p15), "群组", "", "");
    }

    public static boolean w3(android.app.Activity p2)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.o2());
    }

    public static boolean w4(android.app.Activity p13, String p14, int p15, String p16, int p17, String p18, String p19, int p20, String p21, java.util.List p22, java.util.List p23, int p24, boolean p25, boolean p26)
    {
        return com.yunke.helper.a0.n().I(p13, new com.yunke.helper.task.a0(p23, p14, p15, p16, p17, p18, p21, p22, p19, p20, p24), "好友", "", "", p25, p26);
    }

    public static synthetic void x()
    {
        com.yunke.helper.BackToMainUiService.e(com.yunke.helper.a0.n().p().a(), 91);
        return;
    }

    public static synthetic void x0()
    {
        com.yunke.helper.BackToMainUiService.e(com.yunke.helper.a0.n().p().a(), 113);
        return;
    }

    public static synthetic void x1()
    {
        com.yunke.helper.task.TaskId.start(67);
        return;
    }

    public static boolean x2(android.app.Activity p8, String p9, String p10, com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p11)
    {
        String v2 = p11.getImagePath();
        String v3 = p11.getTitle();
        String v4 = p11.getRemark();
        String v5 = p11.getContent();
        com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
        return com.yunke.helper.a0.n().z(p8, 119, new com.yunke.helper.task.t3(p8, v2, v3, v4, v5, p9, p10));
    }

    public static boolean x3(android.app.Activity p6, String p7)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.d3(p7), "群组", "", "同步");
    }

    public static boolean x4(android.app.Activity p7, java.util.List p8, String p9, int p10, boolean p11)
    {
        return com.yunke.helper.a0.n().D(p7, new com.yunke.helper.task.w2(p10, p9, p8), "群组", "", "", p11);
    }

    public static synthetic void y()
    {
        com.yunke.helper.task.TaskId.start(46);
        return;
    }

    public static synthetic void y0()
    {
        com.yunke.helper.task.TaskId.start(104);
        com.yunke.helper.action.SayHelloMem.v(0);
        com.yunke.helper.task.data.k.F(104, 0);
        return;
    }

    public static synthetic void y1(int p2)
    {
        com.yunke.helper.task.data.h0.b0(0);
        com.yunke.helper.task.data.k.F(45, 0);
        com.yunke.helper.task.data.o0.v(p2);
        com.yunke.helper.task.TaskId.start(45);
        return;
    }

    public static boolean y2(android.app.Activity p8, String p9, String p10, com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p11)
    {
        String v2 = p11.getImagePath();
        String v3 = p11.getTitle();
        String v4 = p11.getRemark();
        String v5 = p11.getContent();
        com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
        return com.yunke.helper.a0.n().z(p8, 122, new com.yunke.helper.task.k4(p8, v2, v3, v4, v5, p9, p10));
    }

    public static boolean y3(android.app.Activity p6, String p7, java.util.HashMap p8)
    {
        return com.yunke.helper.a0.n().C(p6, new com.yunke.helper.task.f(p7, p8), "群组", "", "同步");
    }

    public static boolean y4(android.app.Activity p7, String p8, String p9, String p10, String p11, int p12)
    {
        com.yunke.helper.a0 v0_1 = new StringBuilder();
        v0_1.append("---启动中---name");
        v0_1.append(p8);
        v0_1.append("---语音路径");
        v0_1.append(p11);
        com.yunke.util.j.d(v0_1.toString());
        return com.yunke.helper.a0.n().z(p7, 164, new com.yunke.helper.task.e3(p8, p9, p10, p11, p12));
    }

    public static synthetic void z(String p0, java.util.List p1, int p2, int p3, java.util.List p4, int p5, int p6)
    {
        com.yunke.helper.task.data.q.v(p0, p1, p2, p3, p4);
        com.yunke.helper.task.data.i0.b(p5, p6);
        com.yunke.helper.task.data.w.J();
        com.yunke.helper.task.TaskId.start(145);
        return;
    }

    public static synthetic void z0(java.util.List p0, String p1)
    {
        com.yunke.helper.task.data.g.A(p0, p1);
        com.yunke.helper.task.TaskId.start(131);
        return;
    }

    public static synthetic void z1(int p1)
    {
        com.yunke.helper.task.data.h0.c0(0, p1);
        com.yunke.helper.task.TaskId.start(78);
        return;
    }

    public static boolean z2(android.app.Activity p2, String p3, String p4)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.p2(p3, p4));
    }

    public static boolean z3(android.app.Activity p2)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.e1());
    }

    public static boolean z4(android.app.Activity p2, java.util.List p3)
    {
        return com.yunke.helper.a0.n().B(p2, new com.yunke.helper.task.d2(p3));
    }
}
