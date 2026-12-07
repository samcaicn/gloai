package com.yunke.helper.ui;
public class ActionBridgeActivity extends com.yunke.helper.ui.base.BaseActivity {
    private static java.util.List m = None;
    static final String n = "ActionBridgeActivity";
    private String a;
    private java.util.ArrayList b;
    private java.util.List c;
    private int d;
    private int e;
    private boolean f;
    private boolean g;
    private boolean h;
    private String i;
    private String j;
    private String k;
    private String l;

    static ActionBridgeActivity()
    {
        java.util.List v0_1 = new java.util.ArrayList();
        com.yunke.helper.ui.ActionBridgeActivity.m = v0_1;
        v0_1.add(Integer.valueOf(2));
        com.yunke.helper.ui.ActionBridgeActivity.m.add(Integer.valueOf(91));
        com.yunke.helper.ui.ActionBridgeActivity.m.add(Integer.valueOf(111));
        com.yunke.helper.ui.ActionBridgeActivity.m.add(Integer.valueOf(95));
        com.yunke.helper.ui.ActionBridgeActivity.m.add(Integer.valueOf(123));
        com.yunke.helper.ui.ActionBridgeActivity.m.add(Integer.valueOf(124));
        return;
    }

    public ActionBridgeActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.ActionBridgeActivity p1)
    {
        com.yunke.helper.task.data.o0.C(p1.i);
        com.yunke.helper.task.TaskId.start(95);
        p1.finish();
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.ActionBridgeActivity p0, android.content.DialogInterface p1)
    {
        p0.finish();
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.ActionBridgeActivity p2)
    {
        p2.getClass();
        new androidx.appcompat.app.AlertDialog$Builder(p2).setMessage("服务器连接异常，请稍后再试").setOnCancelListener(new com.yunke.helper.ui.c(p2)).setNegativeButton("确定", new com.yunke.helper.ui.d(p2)).show();
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.ActionBridgeActivity p0, android.content.DialogInterface p1, int p2)
    {
        p0.finish();
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.ActionBridgeActivity p2, Void p3)
    {
        p2.getClass();
        com.yunke.material.f0 v3_0 = com.yunke.util.LogUtils.a;
        v3_0.c("------UiKit.defer().then(()");
        com.yunke.util.j.c("wxz", "------UiKit.defer().then(()");
        com.yunke.common.utils.f.a();
        v3_0.c("------结束=then");
        com.yunke.login.l0.A().H(p2, new com.yunke.helper.rgx.SampleApplicationLike$LoginModuleInterfaceImpl());
        com.yunke.material.f0.b().e(p2, new com.yunke.helper.ui.ActionBridgeActivity$7(p2));
        p2.initView();
        return;
    }

    public static synthetic void O(com.yunke.helper.ui.ActionBridgeActivity p2)
    {
        p2.getClass();
        new androidx.appcompat.app.AlertDialog$Builder(p2).setMessage("请检查您的网络然后重试").setOnCancelListener(new com.yunke.helper.ui.g(p2)).setNegativeButton("确定", new com.yunke.helper.ui.h(p2)).show();
        return;
    }

    public static synthetic void P(com.yunke.helper.ui.ActionBridgeActivity p0, android.content.DialogInterface p1)
    {
        p0.finish();
        return;
    }

    public static synthetic void Q(com.yunke.helper.ui.ActionBridgeActivity p1)
    {
        p1.getClass();
        com.yunke.common.net.entity.APPUser v1_1 = com.yunke.common.utils.YunkePhoneUtils.a.f(p1);
        if (v1_1 != null) {
            com.yunke.login.l0.I(v1_1);
        }
        return;
    }

    public static synthetic void R(com.yunke.helper.ui.ActionBridgeActivity p8)
    {
        p8.getClass();
        com.yunke.helper.task.TaskId.start(2);
        com.yunke.helper.task.data.k.M(2, p8.b, p8.a, p8.g, p8.h, p8.l, p8.c);
        p8.finish();
        return;
    }

    public static synthetic void S(Throwable p1)
    {
        com.yunke.util.LogUtils.a.c("------UiKit.defer().fail(()");
        com.yunke.util.j.c("wxz", "------UiKit.defer().fail(()");
        return;
    }

    public static synthetic void T(com.yunke.helper.ui.ActionBridgeActivity p0, android.content.DialogInterface p1, int p2)
    {
        p0.finish();
        return;
    }

    public static synthetic void U(com.yunke.helper.ui.ActionBridgeActivity p12, String p13)
    {
        p12.getClass();
        com.yunke.util.LogUtils v1 = com.yunke.util.LogUtils.a;
        v1.c("------UiKit.defer().when(()");
        com.yunke.util.j.c("wxz", "------UiKit.defer().when(()");
        try {
            com.yunke.helper.ui.i v13_2 = ((com.yunke.helper.ui.SimpleRequestService) com.yunke.helper.ui.ActionBridgeActivity.b0().create(com.yunke.helper.ui.SimpleRequestService)).e(p13, "99", com.blankj.utilcode.util.h.l()).execute();
        } catch (Exception) {
            com.yunke.helper.w0.d(new com.yunke.helper.ui.k(p12));
            return;
        }
        if ((v13_2 == null) || ((v13_2.body() == null) || (((com.yunke.entity.YunkeDataEntity) v13_2.body()).getData() == null))) {
            com.yunke.helper.w0.d(new com.yunke.helper.ui.j(p12));
            return;
        } else {
            com.yunke.helper.ui.i v13_8 = ((com.yunke.common.net.entity.DomainEntity) ((com.yunke.entity.YunkeDataEntity) v13_2.body()).getData());
            boolean v2_8 = new StringBuilder();
            v2_8.append("------开始=");
            v2_8.append(new com.google.gson.Gson().toJson(v13_8));
            v1.c(v2_8.toString());
            String v5_1 = v13_8.getWxzDomain();
            com.yunke.common.utils.b0.s("host_server", com.yunke.util.GsonUtils.a.d(v13_8));
            com.yunke.common.utils.b0.p("function_show_recommend", 0);
            boolean v2_12 = com.yunke.common.b.c(v13_8);
            com.yunke.common.utils.b0.p("server_is_private", v2_12);
            com.yunke.helper.j v4_9 = com.yunke.common.b.d(v13_8);
            com.yunke.common.utils.b0.p("server_is_yk_slave", v4_9);
            com.yunke.helper.j.c().l(v2_12, v4_9);
            com.yunke.helper.j.c().e(v5_1, v13_8.getPhoneDomain(), v13_8.getDomain(), com.yunke.helper.UiApp.mContext, v13_8.getWxzNewDomain(), v13_8.getUserDomain(), v13_8.getQuarkusDomain());
            v1.c("------111111");
            com.yunke.util.j.c("wxz", "------111111");
            com.yunke.helper.w0.d(new com.yunke.helper.ui.i(p12));
            return;
        }
    }

    static bridge synthetic boolean V(com.yunke.helper.ui.ActionBridgeActivity p0)
    {
        return p0.g0();
    }

    static bridge synthetic void W(com.yunke.helper.ui.ActionBridgeActivity p0)
    {
        p0.h0();
        return;
    }

    static bridge synthetic boolean X(com.yunke.helper.ui.ActionBridgeActivity p0)
    {
        return p0.i0();
    }

    static bridge synthetic boolean Y(com.yunke.helper.ui.ActionBridgeActivity p0)
    {
        return p0.j0();
    }

    private void Z()
    {
        Thread v0_0 = this.getIntent();
        if (v0_0 == null) {
            com.yunke.util.j.c("wxz", "加好友5");
        } else {
            this.d = v0_0.getIntExtra("taskId", -1);
            this.b = v0_0.getStringArrayListExtra("stringList");
            this.c = v0_0.getStringArrayListExtra("labels");
            this.a = v0_0.getStringExtra("message");
            this.e = v0_0.getIntExtra("coverPhone", 2);
            this.f = v0_0.getBooleanExtra("encryption", 1);
            this.g = v0_0.getBooleanExtra("clienteleWeChat", 0);
            this.i = v0_0.getStringExtra("nikeName");
            this.j = v0_0.getStringExtra("pin");
            this.l = v0_0.getStringExtra("remark");
            this.k = v0_0.getStringExtra("jdAccountType");
            this.h = com.yunke.helper.utils.k.e(this);
            Thread v0_37 = this.b;
            if (v0_37 != null) {
                v0_37.toString();
            }
            android.text.TextUtils.isEmpty(this.j);
            android.text.TextUtils.isEmpty(this.k);
            if (this.d != 95) {
                java.util.List v4_14;
                Thread v0_42 = new StringBuilder();
                v0_42.append("加好友------mTaskId: ");
                v0_42.append(this.d);
                v0_42.append("------string_list: ");
                java.util.List v4_13 = this.b;
                String v5_0 = "";
                if (v4_13 == null) {
                    v4_14 = "";
                } else {
                    v4_14 = v4_13.toString();
                }
                java.util.List v4_0;
                v0_42.append(v4_14);
                v0_42.append("----coverPhone:  ");
                v0_42.append(this.e);
                v0_42.append("------encryption: ");
                v0_42.append(this.f);
                v0_42.append("------clienteleWeChat: ");
                v0_42.append(this.g);
                v0_42.append("------pin: ");
                String v6_0 = "NULL";
                if (!android.text.TextUtils.isEmpty(this.j)) {
                    v4_0 = this.j;
                } else {
                    v4_0 = "NULL";
                }
                v0_42.append(v4_0);
                v0_42.append("------jdAccountType: ");
                if (!android.text.TextUtils.isEmpty(this.k)) {
                    v6_0 = this.k;
                }
                v0_42.append(v6_0);
                v0_42.append("-----labels--");
                java.util.List v4_5 = this.c;
                if (v4_5 != null) {
                    v5_0 = v4_5.toString();
                }
                v0_42.append(v5_0);
                com.yunke.util.j.c("wxz", v0_42.toString());
            }
            if (com.yunke.helper.ui.ActionBridgeActivity.m.contains(Integer.valueOf(this.d))) {
                Thread v0_7 = this.d;
                if ((v0_7 == 123) || ((v0_7 == 124) || (com.yunke.helper.util.g.a))) {
                    if ((v0_7 == 123) || ((v0_7 == 124) || (com.yunke.helper.util.g.I()))) {
                        com.yunke.util.j.c("wxz", "加好友1");
                        if (1 == this.e) {
                            Thread v0_11 = this.d;
                            if ((v0_11 == 91) || (v0_11 == 111)) {
                                if (com.yunke.helper.y0.b(this)) {
                                    if (this.d == 91) {
                                        Thread v0_24 = new android.content.Intent("com.wxz.service.control.addfriend");
                                        v0_24.setPackage("com.wxz.service");
                                        v0_24.putExtra("control_add_friend_jd", 1);
                                        this.sendBroadcast(v0_24);
                                    }
                                    new Thread(new com.yunke.helper.ui.ActionBridgeActivity$2(this)).start();
                                    com.yunke.util.j.c("wxz", "加好友2");
                                    return;
                                } else {
                                    Thread v0_29 = new android.content.Intent();
                                    v0_29.setFlags(67108864);
                                    v0_29.setClass(this, com.yunke.helper.ui.newMain.NewMainActivity);
                                    this.startActivity(v0_29);
                                    this.finish();
                                    return;
                                }
                                Thread v0_5 = new StringBuilder();
                                v0_5.append("不存在的任务id:");
                                v0_5.append(this.d);
                                com.yunke.material.f1.a(this, v0_5.toString());
                                this.finish();
                                return;
                            }
                        }
                        Thread v0_12 = this.d;
                        if ((v0_12 != 124) && (v0_12 != 123)) {
                            if (v0_12 != 95) {
                                com.yunke.util.j.c("wxz", "加好友4");
                                new Thread(new com.yunke.helper.ui.ActionBridgeActivity$5(this)).start();
                                return;
                            } else {
                                new Thread(new com.yunke.helper.ui.ActionBridgeActivity$4(this)).start();
                                return;
                            }
                        } else {
                            com.yunke.util.j.c("wxz", "企业微信加好友3");
                            new Thread(new com.yunke.helper.ui.ActionBridgeActivity$3(this)).start();
                            return;
                        }
                    } else {
                        com.yunke.material.f1.a(this, "微信未安装！");
                        this.finish();
                        return;
                    }
                } else {
                    Thread v0_32 = new StringBuilder();
                    v0_32.append("当前微信版本与");
                    v0_32.append(com.blankj.utilcode.util.h.l());
                    v0_32.append("版本不匹配，请确认版本");
                    com.yunke.material.f1.a(this, v0_32.toString());
                    this.finish();
                    return;
                }
            }
        }
        v0_5 = new StringBuilder();
        v0_5.append("不存在的任务id:");
        v0_5.append(this.d);
        com.yunke.material.f1.a(this, v0_5.toString());
        this.finish();
        return;
    }

    private void a0()
    {
        if (com.yunke.common.utils.b0.e("key_clear_execute_file", 0) == 0) {
            android.content.Intent v0_3 = new android.content.Intent(this, com.yunke.helper.service.PushYunkeLogService);
            v0_3.putExtra("logType", "5");
            this.startService(v0_3);
        }
        return;
    }

    public static retrofit2.Retrofit b0()
    {
        retrofit2.Retrofit$Builder v1_9 = java.util.concurrent.TimeUnit.SECONDS;
        return new retrofit2.Retrofit$Builder().baseUrl("https://ykphone.yunkecn.com/yunkeCellPhone/").addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).client(new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(10, v1_9).readTimeout(10, v1_9).writeTimeout(10, v1_9).addInterceptor(new com.yunke.common.net.h()).dns(new com.yunke.common.net.ApiDns()).build()).build();
    }

    private void c0()
    {
        com.yunke.common.utils.YunkePhoneUtils.a.e(this);
        String v0_5 = com.yunke.common.utils.b0.h("key_miui_imei", "");
        if (android.text.TextUtils.isEmpty(v0_5)) {
            com.yunke.util.LogUtils.a.c("----获取Imei为空");
            com.yunke.util.j.c("wxz", "----获取Imei为空");
            com.yunke.common.utils.f.a();
            return;
        } else {
            com.yunke.helper.w0.a().c(new com.yunke.helper.ui.b(this, v0_5)).a(new com.yunke.helper.ui.e(this)).b(new com.yunke.helper.ui.f());
            return;
        }
    }

    private void d0()
    {
        try {
            if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                android.content.Intent v0_4 = new android.content.Intent("com.yunke.enterprisep.grant.power");
                v0_4.setPackage("com.yunke.enterprisep.service");
                v0_4.putExtra("packageName", com.blankj.utilcode.util.h.n());
                v0_4.putExtra("classPath", com.yunke.util.WorkPhonePermissionsUtil$WorkPhonePermissionsUtilPageStr.a.a());
                v0_4.setFlags(268435456);
                this.sendBroadcast(v0_4);
                return;
            }
        } catch (android.content.Intent v0_6) {
            String v2_4 = new StringBuilder();
            v2_4.append("--");
            v2_4.append(com.blankj.utilcode.util.h.l());
            v2_4.append("-------MainService OV-1  授权异常");
            v2_4.append(v0_6.getMessage());
            com.yunke.util.LogUtils.a.c(v2_4.toString());
        }
        return;
    }

    private void e0()
    {
        try {
            if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                int v1_1 = new StringBuilder();
                v1_1.append("--");
                v1_1.append(com.blankj.utilcode.util.h.l());
                v1_1.append("------app--- 授权申请 ActionBridgeActivity");
                com.yunke.util.LogUtils.a.c(v1_1.toString());
                android.content.Intent v0_6 = new android.content.Intent("com.yunke.enterprisep.grant.power");
                v0_6.setPackage("com.yunke.enterprisep.miui");
                v0_6.putExtra("packageName", com.blankj.utilcode.util.h.n());
                v0_6.putExtra("classPath", com.yunke.util.WorkPhonePermissionsUtil$WorkPhonePermissionsUtilPageStr.a.a());
                v0_6.setFlags(268435456);
                this.sendBroadcast(v0_6);
                return;
            }
        } catch (android.content.Intent v0_7) {
            String v2_7 = new StringBuilder();
            v2_7.append(" --------app ");
            v2_7.append(com.blankj.utilcode.util.h.l());
            v2_7.append("---授权异常");
            v2_7.append(v0_7.getMessage());
            com.yunke.util.LogUtils.a.c(v2_7.toString());
        }
        return;
    }

    private void f0()
    {
        try {
            String v0_2 = new java.util.ArrayList(java.util.Arrays.asList(new String[] {"18703422565", "18511872523"})));
            android.content.Intent v1_4 = new android.content.Intent();
            v1_4.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.ui.ActionBridgeActivity"));
            v1_4.putExtra("taskId", 2);
            v1_4.putStringArrayListExtra("stringList", v0_2);
            v1_4.putExtra("message", 0);
            this.startActivity(v1_4);
        } catch (android.content.ActivityNotFoundException) {
        }
        return;
    }

    private boolean g0()
    {
        boolean v0_0 = this.d;
        if ((v0_0 == 91) || (v0_0 == 111)) {
            boolean v0_13 = this.b;
            if ((!v0_13) || (v0_13.size() <= 0)) {
                com.yunke.material.f1.a(this, "string_list 不能为空");
                this.finish();
                return 1;
            } else {
                java.util.ArrayList v4_1 = new java.util.ArrayList();
                boolean v0_4 = this.b.iterator();
                while (v0_4.hasNext()) {
                    com.yunke.helper.ui.ActionBridgeActivity v3_4 = ((String) v0_4.next());
                    String v5_3 = new com.yunke.common.net.entity.AddFriendItemEntity();
                    try {
                        if (this.f) {
                            v5_3.setFriendKey(com.yunke.helper.utils.a.a(v3_4, "B594YN2OXWFZ3GVP"));
                        } else {
                            v5_3.setFriendKey(v3_4);
                        }
                        v5_3.setMessage(this.a);
                        v5_3.setRemark(this.l);
                        v4_1.add(v5_3);
                    } catch (Exception) {
                    }
                }
                if (this.d != 91) {
                    if (com.yunke.helper.task.m4.m4(this, v4_1, String.valueOf(this.e), this.g, this.h, this.c)) {
                        this.finish();
                        return 1;
                    }
                } else {
                    boolean v0_10;
                    this.a0();
                    boolean v0_8 = this.j;
                    if ((v0_8) && (!android.text.TextUtils.isEmpty(v0_8))) {
                        v0_10 = this.j;
                    } else {
                        v0_10 = "";
                    }
                    if (com.yunke.helper.task.m4.e3(this, v4_1, this.h, v0_10, this.g, this.k)) {
                        this.finish();
                        return 1;
                    }
                }
            }
        }
        return 0;
    }

    private void h0()
    {
        com.yunke.helper.a0 v0_0 = this.i;
        if ((v0_0 == null) || (android.text.TextUtils.isEmpty(v0_0))) {
            com.yunke.material.f1.a(this, "nikeName 不能为空");
            this.finish();
            return;
        } else {
            com.yunke.helper.a0.n().B(this, new com.yunke.helper.ui.l(this));
            return;
        }
    }

    private boolean i0()
    {
        if (this.d == 2) {
            com.yunke.helper.a0 v0_5 = this.b;
            if ((v0_5 == null) || (v0_5.size() <= 0)) {
                com.yunke.material.f1.a(this, "string_list 不能为空");
                return 1;
            } else {
                com.yunke.util.GsonUtils.a.d(this.b);
                com.yunke.helper.a0.n().B(this, new com.yunke.helper.ui.m(this));
            }
        }
        return 0;
    }

    private void initView()
    {
        this.e0();
        this.d0();
        com.yunke.helper.j.c().f(this.getApplicationContext());
        if (!android.text.TextUtils.isEmpty(com.yunke.login.m1.a().userId)) {
            if (!com.yunke.common.utils.b0.b("key_privacy_agreement", 0)) {
                com.yunke.common.utils.b0.p("key_privacy_agreement", 1);
            }
            com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
            if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                if (!com.yunke.common.utils.YunkePhoneUtils.a.c(this)) {
                    com.yunke.helper.util.f.b(String.format("请先打开%s辅助服务,并打开%s首页手动执行", new Object[] {com.blankj.utilcode.util.h.l(), com.blankj.utilcode.util.h.l()})));
                    com.yunke.helper.accessibility.n.I0(this);
                }
                return;
            } else {
                this.Z();
                return;
            }
        } else {
            com.yunke.material.f1.a(this, String.format("%s未登陆！", new Object[] {com.blankj.utilcode.util.h.l()})));
            this.finish();
            return;
        }
    }

    private boolean j0()
    {
        if (com.yunke.helper.util.g.H()) {
            Thread v0_8 = this.b;
            if ((v0_8 == null) || (v0_8.size() <= 0)) {
                com.yunke.material.f1.a(this, "string_list 不能为空");
                this.finish();
                return 1;
            } else {
                java.util.ArrayList v4_1 = new java.util.ArrayList();
                Thread v0_3 = this.b.iterator();
                while (v0_3.hasNext()) {
                    String v3_4 = ((String) v0_3.next());
                    int v5_2 = new com.yunke.common.net.entity.AddFriendItemEntity();
                    try {
                        if (this.f) {
                            v5_2.setFriendKey(com.yunke.helper.utils.a.a(v3_4, "B594YN2OXWFZ3GVP"));
                        } else {
                            v5_2.setFriendKey(v3_4);
                        }
                        v5_2.setMessage(this.a);
                        v4_1.add(v5_2);
                    } catch (Exception) {
                    }
                }
                if (this.d != 123) {
                    return 0;
                } else {
                    com.yunke.util.j.c("wxz", "当使用新方案");
                    com.yunke.helper.task.data.a.X(123, v4_1, 0, String.valueOf(this.e), this.g, 0);
                    new Thread(new com.yunke.helper.ui.ActionBridgeActivity$6(this)).start();
                    this.finish();
                    return 1;
                }
            }
        } else {
            com.yunke.helper.util.f.a("企业微信未安装！");
            this.finish();
            return 0;
        }
    }

    public void onAccServiceConnected(com.yunke.common.event.AccServiceConnectedEvent p2)
    {
        com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
        if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            if (!com.yunke.common.utils.YunkePhoneUtils.a.c(this)) {
                com.yunke.helper.util.f.b(String.format("请先打开%s辅助服务,并打开%s首页手动执行", new Object[] {com.blankj.utilcode.util.h.l(), com.blankj.utilcode.util.h.l()})));
                com.yunke.helper.accessibility.n.I0(this);
            }
            return;
        } else {
            this.Z();
            return;
        }
    }

    protected void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        if (!org.greenrobot.eventbus.EventBus.getDefault().isRegistered(this)) {
            org.greenrobot.eventbus.EventBus.getDefault().register(this);
        }
        if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            this.e0();
            this.d0();
        }
        this.requestWindowFeature(1);
        this.getWindow().addFlags(1024);
        this.getWindow().addFlags(67108864);
        this.setContentView(2131558449);
        com.yunke.util.j.e(1);
        if ((com.yunke.common.utils.b0.b("key_privacy_agreement", 0)) || (!com.yunke.helper.utils.k.d(this))) {
            this.initView();
        } else {
            com.yunke.util.LogUtils.a.c("没有打开过的，直接初始化部分内容");
            com.yunke.util.j.c("wxz", "没有打开过的，直接初始化部分内容");
            com.yunke.common.utils.f.b();
            this.c0();
        }
        java.util.concurrent.CompletableFuture.supplyAsync(new com.yunke.helper.ui.ActionBridgeActivity$1(this));
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        if (org.greenrobot.eventbus.EventBus.getDefault().isRegistered(this)) {
            org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        }
        return;
    }
}
