package com.yunke.helper.ui;
public class SplashActivity extends com.yunke.view.YunkeBaseActivity {
    private static final int b = 1000;
    private static final String c = "com.yunke.enterprisep";
    private k2.i a;

    public SplashActivity()
    {
        this.a = new com.yunke.helper.ui.SplashActivity$3(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.SplashActivity p0)
    {
        p0.f0();
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.SplashActivity p0, android.content.DialogInterface p1)
    {
        p0.finish();
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.SplashActivity p2)
    {
        p2.getClass();
        new androidx.appcompat.app.AlertDialog$Builder(p2).setMessage("请检查您的网络然后重试").setOnCancelListener(new com.yunke.helper.ui.n6(p2)).setNegativeButton("确定", new com.yunke.helper.ui.o6(p2)).show();
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.SplashActivity p9, String p10)
    {
        p9.getClass();
        try {
            new java.util.ArrayList();
            com.yunke.helper.ui.q6 v10_6 = ((com.yunke.helper.ui.SimpleRequestService) com.yunke.helper.ui.SplashActivity.X().create(com.yunke.helper.ui.SimpleRequestService)).e(p10, "99", com.blankj.utilcode.util.h.n()).execute();
        } catch (Exception) {
            com.yunke.helper.w0.d(new com.yunke.helper.ui.r6(p9));
            return;
        }
        if ((v10_6 == null) || ((v10_6.body() == null) || (((com.yunke.entity.YunkeDataEntity) v10_6.body()).getData() == null))) {
            com.yunke.helper.ui.q6 v10_7;
            com.yunke.helper.j v1_2 = new StringBuilder();
            v1_2.append("服务器接口返回: ");
            if (v10_6 != null) {
                v10_7 = v10_6.toString();
            } else {
                v10_7 = "execute == null";
            }
            v1_2.append(v10_7);
            com.yunke.util.j.c("wxz", v1_2.toString());
            com.yunke.helper.w0.d(new com.yunke.helper.ui.q6(p9));
            return;
        } else {
            com.yunke.helper.j v1_4 = new StringBuilder();
            v1_4.append("------开始=");
            v1_4.append(new com.google.gson.Gson().toJson(((com.yunke.entity.YunkeDataEntity) v10_6.body()).getData()));
            com.yunke.util.j.a("imei接口getHost获取", v1_4.toString());
            com.yunke.common.net.entity.DomainEntity v0_11 = ((com.yunke.common.net.entity.DomainEntity) ((com.yunke.entity.YunkeDataEntity) v10_6.body()).getData());
            String v2_6 = v0_11.getWxzDomain();
            com.yunke.common.utils.b0.s("host_server", com.yunke.util.GsonUtils.a.d(((com.yunke.entity.YunkeDataEntity) v10_6.body()).getData()));
            com.yunke.common.utils.b0.p("function_show_recommend", 0);
            com.yunke.helper.j v1_13 = com.yunke.common.b.c(((com.yunke.common.net.entity.DomainEntity) ((com.yunke.entity.YunkeDataEntity) v10_6.body()).getData()));
            com.yunke.common.utils.b0.p("server_is_private", v1_13);
            com.yunke.helper.ui.q6 v10_15 = com.yunke.common.b.d(((com.yunke.common.net.entity.DomainEntity) ((com.yunke.entity.YunkeDataEntity) v10_6.body()).getData()));
            com.yunke.common.utils.b0.p("server_is_yk_slave", v10_15);
            com.yunke.helper.j.c().l(v1_13, v10_15);
            com.yunke.helper.j.c().e(v2_6, v0_11.getPhoneDomain(), v0_11.getDomain(), com.yunke.helper.UiApp.mContext, v0_11.getWxzNewDomain(), v0_11.getUserDomain(), v0_11.getQuarkusDomain());
            com.yunke.helper.w0.d(new com.yunke.helper.ui.p6(p9));
            return;
        }
    }

    public static synthetic void N(com.yunke.helper.ui.SplashActivity p0, android.content.DialogInterface p1, int p2)
    {
        p0.finish();
        return;
    }

    public static synthetic void O(com.yunke.helper.ui.SplashActivity p1)
    {
        p1.U("服务器连接异常，请稍后再试");
        return;
    }

    public static synthetic void P(com.yunke.helper.ui.SplashActivity p0, android.content.DialogInterface p1, int p2)
    {
        p0.finish();
        return;
    }

    public static synthetic void Q(com.yunke.helper.ui.SplashActivity p0, android.content.DialogInterface p1)
    {
        p0.finish();
        return;
    }

    static bridge synthetic void R(com.yunke.helper.ui.SplashActivity p0)
    {
        p0.T();
        return;
    }

    static bridge synthetic void S(com.yunke.helper.ui.SplashActivity p0)
    {
        p0.a0();
        return;
    }

    private void T()
    {
        String v0_0 = com.yunke.util.b.d(this);
        if (android.text.TextUtils.isEmpty(v0_0)) {
            String v0_14 = com.yunke.util.b.j(this);
            if (android.text.TextUtils.isEmpty(v0_14)) {
                String v0_2 = com.yunke.helper.utils.k.d(this);
                com.yunke.util.b.a();
                Boolean v1_0 = com.yunke.util.b.e();
                if (android.text.TextUtils.isEmpty(v1_0)) {
                    if ((android.os.Build$VERSION.SDK_INT < 29) || (v0_2 == null)) {
                        this.c0(com.yunke.common.utils.y.g(this).e(), Boolean.valueOf(v0_2));
                        return;
                    } else {
                        com.yunke.util.j.c("wxz", "Android10及以上 有企业服务的准备获取 Imei信息...");
                        if (!android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_miui_imei", ""))) {
                            String v0_8 = new StringBuilder();
                            v0_8.append("Android10及以上 有企业服务的准备获取 本地缓存...");
                            v0_8.append(com.yunke.common.utils.b0.h("key_miui_imei", ""));
                            com.yunke.util.j.c("wxz", v0_8.toString());
                            this.c0(com.yunke.common.utils.b0.h("key_miui_imei", ""), Boolean.TRUE);
                            return;
                        } else {
                            com.yunke.util.j.c("wxz", "Android10及以上 有企业服务的准备获取 准备获取Imei信息 本地没有...");
                            String v0_12 = com.yunke.common.utils.y.d(this);
                            if (android.text.TextUtils.isEmpty(v0_12)) {
                                com.yunke.util.j.c("wxz", "Android10及以上 有企业服务的准备获取 准备获取Imei信息 数据库没有 开始发送广播...");
                                this.d0();
                                return;
                            } else {
                                String v4_6 = new StringBuilder();
                                v4_6.append("Android10及以上 有企业服务的准备获取 准备获取Imei信息 数据库有... imei");
                                v4_6.append(v0_12);
                                com.yunke.util.j.c("wxz", v4_6.toString());
                                com.yunke.common.utils.b0.s("key_miui_imei", v0_12);
                                this.c0(com.yunke.common.utils.b0.h("key_miui_imei", ""), Boolean.TRUE);
                                return;
                            }
                        }
                    }
                } else {
                    com.yunke.common.utils.b0.s("key_miui_imei", v1_0);
                    com.yunke.common.utils.b0.p("key_motorola", 1);
                    this.c0(com.yunke.common.utils.b0.h("key_miui_imei", ""), Boolean.valueOf(v0_2));
                    return;
                }
            } else {
                com.yunke.common.utils.b0.s("key_miui_imei", v0_14);
                this.c0(com.yunke.common.utils.b0.h("key_miui_imei", ""), Boolean.TRUE);
                return;
            }
        } else {
            com.yunke.util.j.c("直播机免密登录", v0_0);
            com.yunke.common.utils.b0.s("key_dxz_login_user_info", v0_0);
            this.c0("", Boolean.TRUE);
            return;
        }
    }

    private void U(String p3)
    {
        new androidx.appcompat.app.AlertDialog$Builder(this).setMessage(p3).setOnCancelListener(new com.yunke.helper.ui.l6(this)).setNegativeButton("确定", new com.yunke.helper.ui.m6(this)).show();
        return;
    }

    private String V()
    {
        String v1_1;
        android.database.Cursor v0_1 = this.getContentResolver().query(android.net.Uri.parse("content://com.android.dialer.domain/domain"), 0, 0, 0, 0);
        if ((v0_1 == null) || (!v0_1.moveToNext())) {
            v1_1 = "";
        } else {
            v1_1 = v0_1.getString(v0_1.getColumnIndex("url"));
        }
        if (v0_1 != null) {
            v0_1.close();
        }
        return v1_1;
    }

    private boolean W(String p7)
    {
        String v0_0 = com.yunke.util.LogUtils.a;
        int v1_1 = new StringBuilder();
        v1_1.append("getEnterprisepLoginInfo packageName=");
        v1_1.append(p7);
        v0_0.c(v1_1.toString());
        try {
            String v3_1;
            com.yunke.common.net.entity.APPUser v2_1 = new com.yunke.common.net.entity.APPUser();
            String v3_0 = this.getContentResolver();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("content://");
            v4_1.append(p7);
            v4_1.append(".provider.EnterpriseProvider");
            com.yunke.common.i$a v7_5 = v3_0.call(android.net.Uri.parse(v4_1.toString()), "getLoginInfo", 0, 0);
        } catch (Exception) {
            return 0;
        }
        if (v7_5 == null) {
            v3_1 = "";
        } else {
            v3_1 = v7_5.getString("loginInfo");
        }
        com.yunke.common.i$a v7_6;
        StringBuilder v4_4 = new StringBuilder();
        v4_4.append("getLoginInfo getLoginAccount!=null ");
        if (v7_5 == null) {
            v7_6 = 0;
        } else {
            v7_6 = 1;
        }
        v4_4.append(v7_6);
        v4_4.append(" loginInfo=");
        v4_4.append(v3_1);
        v0_0.c(v4_4.toString());
        if (android.text.TextUtils.isEmpty(v3_1)) {
            return 0;
        } else {
            v2_1.setPhone(com.blankj.utilcode.util.n0.w(v3_1, "phone"));
            v2_1.setName(com.blankj.utilcode.util.n0.w(v3_1, "name"));
            v2_1.setUserType(com.blankj.utilcode.util.n0.w(v3_1, "userType"));
            v2_1.setToken(com.blankj.utilcode.util.n0.w(v3_1, "token"));
            v2_1.setUserId(com.blankj.utilcode.util.n0.w(v3_1, "userId"));
            v2_1.setCompany(com.blankj.utilcode.util.n0.w(v3_1, "company"));
            v2_1.setCompanyCode(com.blankj.utilcode.util.n0.w(v3_1, "userCompanyId"));
            String v0_2 = new StringBuilder();
            v0_2.append("工作台登录信息: ");
            v0_2.append(v2_1.toString());
            com.yunke.util.j.c("wxz", v0_2.toString());
            if ((android.text.TextUtils.isEmpty(v2_1.getUserId())) || (android.text.TextUtils.isEmpty(v2_1.getToken()))) {
                return 0;
            } else {
                com.yunke.login.l0.I(v2_1);
                com.yunke.common.i.c().h(this);
                return 1;
            }
        }
    }

    public static retrofit2.Retrofit X()
    {
        retrofit2.Retrofit$Builder v1_9 = java.util.concurrent.TimeUnit.SECONDS;
        return new retrofit2.Retrofit$Builder().baseUrl("https://ykphone.yunkecn.com/yunkeCellPhone/").addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).client(new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(10, v1_9).readTimeout(10, v1_9).writeTimeout(10, v1_9).addInterceptor(new com.yunke.common.net.h()).dns(new com.yunke.common.net.ApiDns()).build()).build();
    }

    private boolean Y()
    {
        try {
            int v0_1 = com.yunke.common.utils.b0.h("key_work_model_login_info", "");
            com.yunke.common.net.entity.APPUser v1_2 = new com.yunke.common.net.entity.APPUser();
        } catch (Exception) {
            return 0;
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v1_2.setPhone(com.blankj.utilcode.util.n0.w(v0_1, "phone"));
            v1_2.setUserId(com.blankj.utilcode.util.n0.w(v0_1, "userId"));
            v1_2.setToken(com.blankj.utilcode.util.n0.w(v0_1, "token"));
            v1_2.setName(com.blankj.utilcode.util.n0.w(v0_1, "name"));
            v1_2.setCompanyCode(com.blankj.utilcode.util.n0.w(v0_1, "userCompanyId"));
            v1_2.setCompany(com.blankj.utilcode.util.n0.w(v0_1, "company"));
            v1_2.setUserType(com.blankj.utilcode.util.n0.w(v0_1, "userType"));
        }
        String v2_13 = new StringBuilder();
        v2_13.append("getWorkModel登录信息: ");
        v2_13.append(v1_2.toString());
        com.yunke.util.j.c("wxz", v2_13.toString());
        if ((android.text.TextUtils.isEmpty(v1_2.getUserId())) || (android.text.TextUtils.isEmpty(v1_2.getToken()))) {
            return 0;
        } else {
            com.yunke.login.l0.I(v1_2);
            com.yunke.common.i.c().h(this);
            return 1;
        }
    }

    private boolean Z()
    {
        int v0_4 = this.getPackageManager().getInstalledPackages(128).iterator();
        while (v0_4.hasNext()) {
            if ("com.yunke".equals(((android.content.pm.PackageInfo) v0_4.next()).packageName)) {
                return 1;
            }
        }
        return 0;
    }

    private void a0()
    {
        com.bumptech.glide.l v0_4 = com.yunke.common.utils.b0.b("key_privacy_agreement", 0);
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        if (v0_4 != null) {
            com.bumptech.glide.l v0_13 = com.yunke.common.utils.b0.c();
            if ((v0_13 != null) && (!android.text.TextUtils.isEmpty(v0_13.getOneClickLoginLogo()))) {
                com.bumptech.glide.b.I(this).O(v0_13.getOneClickLoginLogo()).p1(((android.widget.ImageView) this.findViewById(2131363392)));
            }
            this.T();
            return;
        } else {
            com.yunke.helper.ui.SplashActivity$2 v2_2 = Boolean.FALSE;
            new com.lxj.xpopup.XPopup$Builder(this).Z(1).J(1097859072).M(v2_2).N(v2_2).O(0).t0(this.a).r(new com.yunke.helper.dialog.LaunchAgreementDialog(this, new com.yunke.helper.ui.SplashActivity$2(this))).P();
            return;
        }
    }

    private void b0(com.yunke.common.net.entity.CompanyConfigEntity p12)
    {
        com.yunke.helper.j v0_2;
        int v1 = 1;
        if (p12.getDtsSource() != 2) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        com.yunke.common.utils.b0.p("server_is_yk_slave", v0_2);
        com.yunke.helper.j v0_1 = com.yunke.helper.j.c();
        if (p12.getDtsSource() != 2) {
            v1 = 0;
        }
        v0_1.l(0, v1);
        com.yunke.helper.j.c().e(p12.getWxzDomain(), p12.getYkPhoneDomain(), p12.getDomain(), this, p12.getWxzNewDomain(), p12.getUserCenterDomain(), p12.getQuarkusDomain());
        com.yunke.helper.w0.d(new com.yunke.helper.ui.p6(this));
        return;
    }

    private void c0(String p3, Boolean p4)
    {
        if (!p4.booleanValue()) {
            com.yunke.common.net.entity.CompanyConfigEntity v4_6 = com.yunke.common.utils.b0.h("key_http_host", "");
            if (!android.text.TextUtils.isEmpty(v4_6)) {
                com.yunke.common.net.entity.CompanyConfigEntity v4_3 = ((com.yunke.common.net.entity.CompanyConfigEntity) com.yunke.util.GsonUtils.a.a(v4_6, com.yunke.common.net.entity.CompanyConfigEntity));
                if ((v4_3 != null) && (!android.text.TextUtils.isEmpty(v4_3.getUserId()))) {
                    this.b0(v4_3);
                    return;
                }
            }
        }
        com.yunke.helper.w0.a().c(new com.yunke.helper.ui.s6(this, p3));
        return;
    }

    private void d0()
    {
        String v0_1 = new android.content.Intent("com.yunke.imei.request");
        v0_1.setFlags(268435456);
        v0_1.setPackage("com.yunke.enterprisep.miui");
        this.sendBroadcast(v0_1);
        com.yunke.util.j.c("wxz", "发送获取Imei广播...");
        return;
    }

    private void e0()
    {
        com.yunke.util.j.c("wxz", "--shanYanInit--111");
        return;
    }

    private void f0()
    {
        String v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("------success");
        String v1_11 = com.yunke.util.b.c();
        if ((v1_11 == null) || (android.text.TextUtils.isEmpty(v1_11.userId))) {
            if (com.yunke.helper.utils.k.d(this)) {
                if (((!this.Y()) && ((!com.yunke.helper.utils.k.e(this)) || (!this.g0()))) && (!this.W("com.yunke.enterprisep.miui"))) {
                    if (!this.W("com.yunke.enterprisep.service")) {
                        v0_0.c("------success--666");
                        if (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_work_model_login_info", ""))) {
                            if (!com.yunke.helper.utils.k.e(this)) {
                                com.yunke.login.CodeLoginActivity.U(this);
                                return;
                            } else {
                                String v0_6 = this.getPackageManager().getLaunchIntentForPackage("com.yunke.enterprisep");
                                if (v0_6 != null) {
                                    this.startActivity(v0_6);
                                    com.yunke.helper.util.f.a("工作台打开失败");
                                }
                                this.finish();
                                return;
                            }
                        } else {
                            com.yunke.login.CodeLoginActivity.U(this);
                            return;
                        }
                    } else {
                        v0_0.c("------success--555");
                        return;
                    }
                } else {
                    return;
                }
            } else {
                com.yunke.login.l0.A().y(this);
                return;
            }
        } else {
            String v2_2 = new StringBuilder();
            v2_2.append("---dzsAppUser--");
            v2_2.append(com.yunke.util.GsonUtils.a.d(v1_11));
            v0_0.c(v2_2.toString());
            com.yunke.login.l0.I(v1_11);
            com.yunke.common.i.c().h(this);
            return;
        }
    }

    private boolean g0()
    {
        com.yunke.util.j.c("wxz", "开始获取工作台登录信息...");
        try {
            int v0_2 = new com.yunke.common.net.entity.APPUser();
            int v7 = "COMPANY";
            String v9 = "PHONE";
            String v2_0 = this.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL"), new String[] {"ID", "HEAD_URL"}), 0, 0, 0);
        } catch (Exception) {
            return 0;
        }
        if (v2_0 != null) {
            if (v2_0.moveToFirst()) {
                v0_2.setUserId(v2_0.getString(v2_0.getColumnIndex("ID")));
                v0_2.setToken(v2_0.getString(v2_0.getColumnIndex("TOKEN")));
                v0_2.setCompanyCode(v2_0.getString(v2_0.getColumnIndex("COMPANY")));
                v0_2.setName(v2_0.getString(v2_0.getColumnIndex("NAME")));
                v0_2.setPhone(v2_0.getString(v2_0.getColumnIndex("PHONE")));
                v0_2.setBindState(v2_0.getString(v2_0.getColumnIndex("BIND_STATE")));
                v0_2.setHeadUrl(v2_0.getString(v2_0.getColumnIndex("HEAD_URL")));
            }
            v2_0.close();
        }
        String v2_3 = new StringBuilder();
        v2_3.append("工作台登录信息: ");
        v2_3.append(v0_2.toString());
        com.yunke.util.j.c("wxz", v2_3.toString());
        if ((android.text.TextUtils.isEmpty(v0_2.getUserId())) || (android.text.TextUtils.isEmpty(v0_2.getToken()))) {
            return 0;
        } else {
            com.yunke.login.l0.I(v0_2);
            com.yunke.common.i.c().h(this);
            return 1;
        }
    }

    public void UpdateImei(com.yunke.helper.event.UpdateImeiEvent p2)
    {
        this.c0(p2.getImei(), Boolean.valueOf(com.yunke.helper.utils.k.d(this)));
        return;
    }

    protected void initView()
    {
        if (!"com.yunke.helper".equals(com.blankj.utilcode.util.h.n())) {
            com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.SplashActivity$1(this));
            return;
        } else {
            this.a0();
            return;
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558667;
    }
}
