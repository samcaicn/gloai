package com.yunke.helper;
public class a0 {
    private static final com.yunke.helper.a0 e;
    private static final java.util.List f;
    private static final java.util.List g;
    private static final java.util.List h;
    private com.yunke.helper.a0$i a;
    private com.tencent.mm.opensdk.openapi.IWXAPI b;
    private String c;
    private String d;

    static a0()
    {
        com.yunke.helper.a0.e = new com.yunke.helper.a0();
        Integer v1_1 = Integer.valueOf(26);
        Integer.valueOf(40);
        Integer.valueOf(42);
        Integer.valueOf(41);
        Integer.valueOf(68);
        Integer.valueOf(53);
        Integer.valueOf(61);
        com.yunke.helper.a0.f = java.util.Arrays.asList(new Integer[] {v1_1, Integer.valueOf(148)}));
        Integer v1_0 = Integer.valueOf(69);
        Integer.valueOf(104);
        Integer.valueOf(105);
        Integer.valueOf(119);
        Integer.valueOf(122);
        Integer.valueOf(44);
        Integer.valueOf(54);
        Integer.valueOf(48);
        com.yunke.helper.a0.g = java.util.Arrays.asList(new Integer[] {v1_0, Integer.valueOf(71)}));
        com.yunke.helper.a0.h = java.util.Arrays.asList(new Integer[] {Integer.valueOf(164)}));
        return;
    }

    private a0()
    {
        return;
    }

    public static boolean Q(int p1)
    {
        return com.yunke.helper.a0.f.contains(Integer.valueOf(p1));
    }

    public static synthetic void a(com.yunke.helper.a0 p4, android.app.Activity p5)
    {
        p4.getClass();
        new com.yunke.view.dialog.SelectOpenServiceDialog(p5, "检测新版本", "点击检查更新按钮，查看是否适配。", "检查更新").e(new com.yunke.helper.a0$e(p4, p5)).show();
        return;
    }

    public static synthetic void b()
    {
        com.yunke.helper.a0.n().p().a0();
        return;
    }

    public static synthetic void c(com.yunke.helper.a0 p3, android.app.Activity p4, String p5)
    {
        p3.getClass();
        String v1_2 = new StringBuilder();
        v1_2.append("开启存储权限后，");
        v1_2.append(p5);
        v1_2.append("的功能才能正常使用。");
        new com.yunke.view.dialog.SelectOpenServiceDialog(p4, "请求存储权限", v1_2.toString(), "前往开启").e(new com.yunke.helper.a0$c(p3, p4)).show();
        return;
    }

    public static synthetic void d(com.yunke.helper.a0 p4, android.app.Activity p5)
    {
        p4.getClass();
        new com.yunke.view.dialog.SelectOpenServiceDialog(p5, "检测新版本", "点击检查更新按钮，查看是否适配。", "检查更新").e(new com.yunke.helper.a0$h(p4, p5)).show();
        return;
    }

    public static synthetic void e(com.yunke.helper.a0 p3, android.app.Activity p4, String p5)
    {
        p3.getClass();
        String v1_2 = new StringBuilder();
        v1_2.append("开启悬浮窗权限后，");
        v1_2.append(p5);
        v1_2.append("的功能按钮才能在微信的界面上显示，如果不开启将无法使用");
        v1_2.append(p5);
        v1_2.append("的所有功能。");
        new com.yunke.view.dialog.SelectOpenServiceDialog(p4, "请求悬浮窗权限", v1_2.toString(), "前往开启").e(new com.yunke.helper.a0$b(p3, p4)).show();
        return;
    }

    public static synthetic void f(android.app.Activity p3)
    {
        new com.yunke.view.dialog.MainWechatInitHighDialog(p3, "版本提示", "当前微信版本未兼容，请联系管理员").show();
        return;
    }

    public static synthetic void g(com.yunke.helper.a0 p3, android.app.Activity p4, String p5)
    {
        p3.getClass();
        String v1_2 = new StringBuilder();
        v1_2.append("到【设置>辅助功能>无障碍>");
        v1_2.append(p5);
        v1_2.append("辅助服务】去开启辅助功能服务。\n如果已开启，请重启手机重试。");
        new com.yunke.view.dialog.SelectOpenServiceDialog(p4, "开启辅助服务", v1_2.toString(), "去开启").e(new com.yunke.helper.a0$d(p3, p4)).show();
        return;
    }

    public static synthetic void h(com.yunke.helper.a0 p4, android.app.Activity p5)
    {
        p4.getClass();
        com.yunke.helper.a0$f v1_4 = new StringBuilder();
        v1_4.append("为了让");
        v1_4.append(com.blankj.utilcode.util.h.l());
        v1_4.append("更好的运行，请把");
        v1_4.append(com.blankj.utilcode.util.h.l());
        v1_4.append("加入电池优化白名单中。请在接下来的系统页面中选择\"允许/无限制\"");
        new com.yunke.view.dialog.SelectOpenServiceDialog(p5, "关于后台运行", v1_4.toString(), "确定").e(new com.yunke.helper.a0$f(p4, p5)).show();
        return;
    }

    public static synthetic void i(com.yunke.helper.a0 p3, android.app.Activity p4, String p5)
    {
        p3.getClass();
        String v1_2 = new StringBuilder();
        v1_2.append("到【设置>辅助功能>无障碍>");
        v1_2.append(p5);
        v1_2.append("辅助服务】去开启辅助功能服务。\n如果已开启，请重启手机重试。");
        new com.yunke.view.dialog.SelectOpenServiceDialog(p4, "开启辅助服务", v1_2.toString(), "去开启").e(new com.yunke.helper.a0$g(p3, p4)).show();
        return;
    }

    static bridge synthetic com.yunke.helper.a0$i j(com.yunke.helper.a0 p0)
    {
        return p0.a;
    }

    private int m()
    {
        int v0_5 = com.yunke.common.utils.b0.h("key_wechat_high_version_file", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v0_2 = ((com.yunke.common.net.entity.WechatInitVersionEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.common.net.entity.WechatInitVersionEntity));
            if (v0_2 != 0) {
                com.yunke.util.LogUtils.a.c("getHighType:  $wechatInitVersionEntity");
                return v0_2.getInitType();
            }
        }
        return 1;
    }

    public static com.yunke.helper.a0 n()
    {
        return com.yunke.helper.a0.e;
    }

    public static boolean t(int p1)
    {
        return com.yunke.helper.a0.h.contains(Integer.valueOf(p1));
    }

    public static boolean u(int p1)
    {
        return com.yunke.helper.a0.g.contains(Integer.valueOf(p1));
    }

    private void w()
    {
        try {
            com.yunke.common.utils.b0.s("key_real_execute_time", new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date()));
        } catch (Exception) {
        }
        return;
    }

    public boolean A(android.app.Activity p10, int p11, Runnable p12, String p13, String p14)
    {
        return this.F(1, p10, p11, p12, p13, "", p14, 1);
    }

    public boolean B(android.app.Activity p10, Runnable p11)
    {
        return this.F(1, p10, -1, p11, "", "", "", 1);
    }

    public boolean C(android.app.Activity p10, Runnable p11, String p12, String p13, String p14)
    {
        return this.F(1, p10, -1, p11, p12, p13, p14, 1);
    }

    public boolean D(android.app.Activity p10, Runnable p11, String p12, String p13, String p14, boolean p15)
    {
        return this.F(1, p10, -1, p11, p12, p13, p14, p15);
    }

    public boolean E(android.app.Activity p2, Runnable p3, boolean p4)
    {
        return this.J(p2, p3, p4, 0);
    }

    public boolean F(boolean p11, android.app.Activity p12, int p13, Runnable p14, String p15, String p16, String p17, boolean p18)
    {
        return this.G(p11, p12, p13, p14, p15, p16, p17, p18, 0);
    }

    public boolean G(boolean p12, android.app.Activity p13, int p14, Runnable p15, String p16, String p17, String p18, boolean p19, boolean p20)
    {
        return this.H(p12, p13, p14, p15, p16, p17, p18, p19, p20, -1);
    }

    public boolean H(boolean p3, android.app.Activity p4, int p5, Runnable p6, String p7, String p8, String p9, boolean p10, boolean p11, int p12)
    {
        if (com.yunke.helper.util.g.I()) {
            if (com.yunke.helper.util.g.P()) {
                com.yunke.helper.task.data.n.t(p7, p8, p9);
                if ((p4 != null) && (!com.yunke.helper.a0.n().k(p3, p4, 1))) {
                    com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
                    com.yunke.util.LogUtils.a.c("--------------走这里了999");
                    return 0;
                } else {
                    this.w();
                    com.yunke.helper.a0.n().p().h0(Boolean.FALSE);
                    if (this.a != null) {
                        com.yunke.util.LogUtils.a.c("--------------走这里了222");
                        this.a.t0(p5, p6);
                        com.yunke.helper.task.TaskId.get().mCurrentId = 0;
                        com.yunke.util.j.c("wxz", "----run  TaskId.get().mCurrentId = 0;");
                    }
                    com.yunke.helper.task.TaskId.get().mTaskWaiting = 1;
                    if (!com.yunke.helper.a0.u(p5)) {
                        com.yunke.util.LogUtils.a.c("--------------走这里了333");
                        com.yunke.common.utils.b0.s("key_current_login_wxid", "");
                        android.content.Context v3_33 = new StringBuilder();
                        v3_33.append("1");
                        v3_33.append(p10);
                        v3_33.append(p11);
                        v3_33.append(p12);
                        com.yunke.util.j.a("老脚本执行执行状态", v3_33.toString());
                        if (p12 < 0) {
                            if (p10) {
                                if (!p11) {
                                    com.yunke.helper.util.g.S(com.yunke.helper.a0.n().p().a());
                                } else {
                                    com.yunke.helper.util.g.Q(com.yunke.helper.a0.n().p().a());
                                }
                            }
                        } else {
                            android.content.Context v3_42 = new StringBuilder();
                            v3_42.append("准备启动指定微信---");
                            v3_42.append(p12);
                            com.yunke.util.j.a("wxz", v3_42.toString());
                            com.yunke.helper.util.g.R(com.yunke.helper.a0.n().p().a(), p12);
                        }
                    }
                    if (!com.yunke.helper.a0.t(p5)) {
                        if (!com.yunke.helper.a0.Q(p5)) {
                            android.content.Context v3_2 = com.yunke.util.LogUtils.a;
                            v3_2.c("--------------走这里了555");
                            if (!com.yunke.helper.task.TaskId.get().mStartFromWindow) {
                                v3_2.c("--------------走这里了777");
                                com.yunke.helper.task.TaskId.get().mTaskToggle = 0;
                                com.yunke.helper.BackToMainUiService.d(com.yunke.helper.a0.n().p().a());
                            } else {
                                v3_2.c("--------------走这里了666");
                                com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
                                com.yunke.helper.w0.e(1000, new com.yunke.helper.t());
                            }
                        }
                    } else {
                        com.yunke.util.LogUtils.a.c("--------------走这里了10101010101");
                        com.yunke.helper.task.TaskId.get().mTaskToggle = 0;
                        com.yunke.helper.ForceBackToMainUiService.e(com.yunke.helper.a0.n().p().a());
                    }
                    com.yunke.util.LogUtils.a.c("--------------走这里了888");
                    return 1;
                }
            } else {
                com.yunke.helper.util.f.a("当前系统不适配，请联系管理员");
                return 0;
            }
        } else {
            com.yunke.helper.util.f.a("微信未安装！");
            return 0;
        }
    }

    public boolean I(android.app.Activity p11, Runnable p12, String p13, String p14, String p15, boolean p16, boolean p17)
    {
        return this.G(1, p11, -1, p12, p13, p14, p15, p16, p17);
    }

    public boolean J(android.app.Activity p11, Runnable p12, boolean p13, boolean p14)
    {
        return this.G(1, p11, -1, p12, "", "", "", p13, p14);
    }

    public boolean K(android.app.Activity p4)
    {
        if (com.yunke.helper.util.g.H()) {
            if (!com.yunke.helper.a0.n().k(1, p4, 0)) {
                return 0;
            } else {
                com.yunke.helper.task.TaskId.get().mCurrentId = 0;
                com.yunke.helper.util.g.T(com.yunke.helper.a0.n().p().a());
                return 1;
            }
        } else {
            com.yunke.helper.util.f.a("企业微信未安装！");
            return 0;
        }
    }

    public boolean L(android.app.Activity p4, String p5, String p6, String p7, String p8, String p9)
    {
        if (com.yunke.helper.util.g.H()) {
            if (!com.yunke.helper.a0.n().k(1, p4, 0)) {
                return 0;
            } else {
                com.yunke.helper.util.g.T(com.yunke.helper.a0.n().p().a());
                if (!"1".equals(p9)) {
                    com.yunke.helper.task.data.n.t(p6, p7, p8);
                    com.yunke.helper.a0.n().a.S(p5);
                }
                return 1;
            }
        } else {
            com.yunke.helper.util.f.a("企业微信未安装！");
            return 0;
        }
    }

    public boolean M()
    {
        if (com.yunke.helper.util.g.H()) {
            com.yunke.helper.task.TaskId.get().mCurrentId = 0;
            com.yunke.helper.util.g.T(com.yunke.helper.a0.n().p().a());
            return 1;
        } else {
            com.yunke.helper.util.f.a("企业微信未安装！");
            return 0;
        }
    }

    public boolean N(android.app.Activity p6, Runnable p7)
    {
        if (com.yunke.helper.util.g.H()) {
            if ((p6 == null) || (com.yunke.helper.a0.n().k(1, p6, 0))) {
                this.w();
                if (!com.yunke.helper.util.i.n(p6)) {
                    android.content.Context v6_1 = this.a;
                    if (v6_1 != null) {
                        v6_1.t0(-1, p7);
                    }
                    com.yunke.helper.task.TaskId.get().mCurrentId = 0;
                    com.yunke.helper.task.data.n.t("", "", "");
                    com.yunke.helper.util.g.T(com.yunke.helper.a0.n().p().a());
                    com.yunke.helper.task.TaskId.get().mTaskToggle = 0;
                    com.yunke.helper.BackToWeWorkMainUiService.c(com.yunke.helper.a0.n().p().a());
                    return 1;
                } else {
                    int v2_3 = new StringBuilder();
                    v2_3.append("当前企业微信版本过高，请卸载后，到“");
                    v2_3.append(com.blankj.utilcode.util.h.l());
                    v2_3.append("app中 我的--设置--企业微信适配版本下载”处，安装适配版本（有源文件下载提示请点击源文件下载哦！）");
                    new com.yunke.view.dialog.SelectRunTaskDialog(p6, "企业微信适配提示", v2_3.toString(), "确定").e(new com.yunke.helper.a0$a(this, p7)).show();
                }
            }
            return 0;
        } else {
            com.yunke.helper.util.f.a("企业微信未安装！");
            return 0;
        }
    }

    public void O(String p1)
    {
        this.c = p1;
        return;
    }

    public void P(String p1)
    {
        this.d = p1;
        return;
    }

    public boolean k(boolean p3, android.app.Activity p4, boolean p5)
    {
        if (com.yunke.util.f.b(p4)) {
            if (com.hjq.permissions.g0.j(p4, new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}))) {
                if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                    if ((p3 == null) || (this.m() != 0)) {
                        if (this.m() != 2) {
                            if (com.hjq.permissions.g0.j(p4, new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}))) {
                                return 1;
                            } else {
                                if (!com.yunke.common.utils.y.u(p4)) {
                                    p4.runOnUiThread(new com.yunke.helper.z(this, p4));
                                    return 0;
                                } else {
                                    com.yunke.util.j.a("工作手机", "老脚本工作手机跳过白名单校验");
                                    return 1;
                                }
                            }
                        } else {
                            p4.runOnUiThread(new com.yunke.helper.y(p4));
                            return 0;
                        }
                    } else {
                        this.a.n0(p4);
                        p4.runOnUiThread(new com.yunke.helper.x(this, p4));
                        return 0;
                    }
                } else {
                    p4.runOnUiThread(new com.yunke.helper.w(this, p4, com.blankj.utilcode.util.h.l()));
                    return 0;
                }
            } else {
                p4.runOnUiThread(new com.yunke.helper.v(this, p4, com.blankj.utilcode.util.h.l()));
                return 0;
            }
        } else {
            p4.runOnUiThread(new com.yunke.helper.u(this, p4, com.blankj.utilcode.util.h.l()));
            return 0;
        }
    }

    public boolean l(boolean p2, android.app.Activity p3, boolean p4)
    {
        if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            if ((p2 == null) || (this.m() != 0)) {
                return 1;
            } else {
                this.a.n0(p3);
                p3.runOnUiThread(new com.yunke.helper.s(this, p3));
                return 0;
            }
        } else {
            p3.runOnUiThread(new com.yunke.helper.q(this, p3, com.blankj.utilcode.util.h.l()));
            return 0;
        }
    }

    public String o()
    {
        return this.c;
    }

    public com.yunke.helper.a0$i p()
    {
        return this.a;
    }

    public String q()
    {
        return this.d;
    }

    public com.tencent.mm.opensdk.openapi.IWXAPI r()
    {
        return this.b;
    }

    public void s(android.content.Context p2)
    {
        com.yunke.util.j.d("---initWechatIds---");
        if (!com.yunke.helper.util.g.I()) {
            com.yunke.util.j.d("当前没有安装微信，不去初始化任何东西");
            return;
        } else {
            com.yunke.util.j.d("---initWechatIds---111");
            com.yunke.helper.util.g.K(p2);
            com.yunke.helper.action.WechatCurrentActivity.j().o();
            return;
        }
    }

    public boolean v()
    {
        if (com.yunke.helper.util.g.H()) {
            com.yunke.helper.task.TaskId.get().mCurrentId = 0;
            com.yunke.helper.util.g.T(com.yunke.helper.a0.n().p().a());
            return 1;
        } else {
            com.yunke.helper.util.f.a("企业微信未安装！");
            return 0;
        }
    }

    public void x(android.content.Context p3, com.yunke.helper.a0$i p4)
    {
        com.yunke.util.j.c("wxz", "-------regist");
        this.a = p4;
        if (com.yunke.helper.util.g.I()) {
            com.yunke.helper.util.g.K(p3);
            com.yunke.helper.action.WechatCurrentActivity.j().o();
        }
        if (com.yunke.helper.util.i.j()) {
            com.yunke.helper.util.i.l(p3);
        }
        return;
    }

    public void y(android.content.Context p3)
    {
        if (com.yunke.helper.a0.n().p() != null) {
            String v0_1 = com.yunke.helper.a0.n().p().s0(0);
            com.tencent.mm.opensdk.openapi.IWXAPI v3_1 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(p3, v0_1, 1);
            this.b = v3_1;
            v3_1.registerApp(v0_1);
        }
        return;
    }

    public boolean z(android.app.Activity p10, int p11, Runnable p12)
    {
        return this.F(1, p10, p11, p12, "", "", "", 1);
    }
}
