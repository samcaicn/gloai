package com.yunke.common.module.setting;
public class AppSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int h = 1000;
    private static final int i = 1002;
    private static final String j = "UPDATE_ENTITY";
    private static final String k = "appsetting_activity_flag";
    private static final String l = "appsetting_activity_flag_check_authority";
    android.widget.TextView a;
    android.widget.TextView b;
    android.widget.TextView c;
    android.widget.TextView d;
    android.widget.Button e;
    android.widget.LinearLayout f;
    com.yunke.view.ImageOverlapView.CircleImageView g;

    public AppSettingActivity()
    {
        return;
    }

    public static synthetic void J(androidx.appcompat.app.AlertDialog p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    static bridge synthetic void K(com.yunke.common.module.setting.AppSettingActivity p0, com.yunke.common.net.entity.UpdateAppEntity p1)
    {
        p0.O(p1);
        return;
    }

    private void L()
    {
        return;
    }

    private void M(android.app.Dialog p2)
    {
        if ((p2 != null) && (p2.isShowing())) {
            p2.dismiss();
        }
        return;
    }

    private int N()
    {
        try {
            return this.getPackageManager().getPackageInfo(this.getPackageName(), 16384).versionCode;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return -1;
        }
    }

    private void O(com.yunke.common.net.entity.UpdateAppEntity p6)
    {
        if (p6.getData() != null) {
            if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getTitle())) {
                ((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getTitle();
            }
            String v0_7;
            if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getDesc())) {
                v0_7 = "";
            } else {
                v0_7 = ((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getDesc().replace("<br>", "\n");
            }
            com.yunke.common.SelectUpdateAppDialog v1_1 = this.N();
            if ((((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getUpdate() == null) || ((((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getUpdate().intValue() != 2) || (v1_1 >= ((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getVersionCode()))) {
                com.yunke.common.utils.t.b(this, "已是最新版本");
                return;
            } else {
                if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getUrl())) {
                    com.yunke.common.utils.t.b(this, "错误！缺少下载地址。");
                    return;
                } else {
                    com.yunke.common.module.setting.AppSettingActivity$c v2_12 = new StringBuilder();
                    v2_12.append("V");
                    v2_12.append(((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getVersion());
                    com.yunke.common.module.setting.AppSettingActivity$c v2_13 = v2_12.toString();
                    String v3_6 = new StringBuilder();
                    v3_6.append("更新内容：\n");
                    v3_6.append(v0_7);
                    new com.yunke.common.SelectUpdateAppDialog(this, v2_13, v3_6.toString(), 0).e(new com.yunke.common.module.setting.AppSettingActivity$c(this, p6, v0_7)).show();
                    return;
                }
            }
        } else {
            return;
        }
    }

    public static void P(android.content.Context p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.common.module.setting.AppSettingActivity));
        return;
    }

    public static void Q(android.content.Context p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.common.module.setting.AppSettingActivity);
        v0_1.putExtra("appsetting_activity_flag", "appsetting_activity_flag_check_authority");
        p3.startActivity(v0_1);
        return;
    }

    public static void R(android.content.Context p2, com.yunke.common.net.entity.UpdateAppEntity p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.common.module.setting.AppSettingActivity);
        v0_1.putExtra("UPDATE_ENTITY", p3);
        p2.startActivity(v0_1);
        return;
    }

    private void S()
    {
        com.yunke.common.net.d.E().f(new com.yunke.common.net.request.UpdateAppBody().imei(com.yunke.common.i.d().getPhone()).version(com.yunke.common.utils.y.g(this).a()).platform(com.yunke.common.i.a().b())).enqueue(new com.yunke.common.module.setting.AppSettingActivity$b(this));
        return;
    }

    private void T()
    {
        com.yunke.common.i.c().u(this);
        androidx.appcompat.app.AlertDialog v0_2 = new androidx.appcompat.app.AlertDialog$Builder(this);
        v0_2.setTitle(0);
        com.yunke.common.module.setting.AppSettingActivity$a v1_5 = android.view.View.inflate(this, com.yunke.enterprise.R$layout.window_wechat_version_support, 0);
        android.widget.Button v2_2 = ((android.widget.TextView) v1_5.findViewById(com.yunke.enterprise.R$id.tv_desc));
        android.widget.Button v3_1 = new StringBuilder();
        v3_1.append("由于微信的每个版本都有差别，导致");
        v3_1.append(com.blankj.utilcode.util.h.l());
        v3_1.append("无法通用所有微信版本，必须经过版本适配才可使用。\\n请安装");
        v3_1.append(com.blankj.utilcode.util.h.l());
        v3_1.append("支持的微信版本，建议微信发新版本的时候不要立即升级，等");
        v3_1.append(com.blankj.utilcode.util.h.l());
        v3_1.append("适配支持后再升级。\\n\\n目前支持的微信版本：\\n7.0.20、7.0.19、7.0.18、7.0.17、7.0.16、7.0.15、7.0.14、7.0.13、7.0.12、7.0.11、7.0.10、7.0.9、7.0.8、7.0.7、7.0.6、7.0.5、7.0.4\\n\\n目前支持的企业微信版本：\\n3.0.30，3.0.28，3.0.27，3.0.26，3.0.25，3.0.24，3.0.23，3.0.22，3.0.21，3.0.20，3.0.16，3.0.14，3.0.12，3.0.10");
        v2_2.setText(v3_1.toString());
        android.widget.Button v2_5 = ((android.widget.Button) v1_5.findViewById(com.yunke.enterprise.R$id.btn1));
        android.widget.Button v3_5 = ((android.widget.Button) v1_5.findViewById(com.yunke.enterprise.R$id.btn2));
        v0_2.setView(v1_5);
        androidx.appcompat.app.AlertDialog v0_3 = v0_2.create();
        v0_3.show();
        v2_5.setOnClickListener(new com.yunke.common.module.setting.a(v0_3));
        v3_5.setOnClickListener(new com.yunke.common.module.setting.AppSettingActivity$a(this, v0_3));
        return;
    }

    protected void initView()
    {
        this.a = ((android.widget.TextView) this.findViewById(com.yunke.enterprise.R$id.tv_login_name));
        this.b = ((android.widget.TextView) this.findViewById(com.yunke.enterprise.R$id.tv_current_version));
        this.c = ((android.widget.TextView) this.findViewById(com.yunke.enterprise.R$id.tv_host));
        this.d = ((android.widget.TextView) this.findViewById(com.yunke.enterprise.R$id.tv_host_server));
        boolean v0_10 = com.yunke.enterprise.R$id.btn_logout;
        this.e = ((android.widget.Button) this.findViewById(v0_10));
        this.f = ((android.widget.LinearLayout) this.findViewById(com.yunke.enterprise.R$id.ll_parent));
        String v1_7 = com.yunke.enterprise.R$id.civ_avater;
        this.g = ((com.yunke.view.ImageOverlapView.CircleImageView) this.findViewById(v1_7));
        this.c.setVisibility(8);
        this.c.setText("release");
        this.d.setText(com.yunke.common.utils.b0.h("host_server", ""));
        this.findViewById(com.yunke.enterprise.R$id.rl_back).setOnClickListener(this);
        this.findViewById(com.yunke.enterprise.R$id.rl_update_app_version).setOnClickListener(this);
        this.findViewById(com.yunke.enterprise.R$id.rl_wechat_support).setOnClickListener(this);
        this.findViewById(com.yunke.enterprise.R$id.rl_login).setOnClickListener(this);
        this.findViewById(v1_7).setOnClickListener(this);
        this.findViewById(v0_10).setOnClickListener(this);
        if (android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserId())) {
            this.e.setVisibility(8);
        }
        boolean v0_19 = this.b;
        String v1_10 = new StringBuilder();
        v1_10.append("当前版本：");
        v1_10.append(com.yunke.common.utils.y.g(this).a());
        v0_19.setText(v1_10.toString());
        boolean v0_23 = ((com.yunke.common.net.entity.UpdateAppEntity) this.getIntent().getSerializableExtra("UPDATE_ENTITY"));
        if (!v0_23) {
            if ("appsetting_activity_flag_check_authority".equals(this.getIntent().getStringExtra("appsetting_activity_flag"))) {
                this.L();
            }
            return;
        } else {
            this.O(v0_23);
            return;
        }
    }

    protected void onActivityResult(int p1, int p2, android.content.Intent p3)
    {
        super.onActivityResult(p1, p2, p3);
        if ((p1 == 1002) && (p2 == -1)) {
            String v1_6 = com.yunke.common.utils.b0.h("json_update_cache", 0);
            if (!android.text.TextUtils.isEmpty(v1_6)) {
                String v1_2 = ((com.yunke.common.net.entity.UpdateCacheEntity) new com.google.gson.Gson().fromJson(v1_6, com.yunke.common.net.entity.UpdateCacheEntity));
                com.yunke.common.module.update.NewVersionApkDownloadService.h(this, v1_2.getUrl(), v1_2.getDesc());
            }
        }
        return;
    }

    public void onClick(android.view.View p2)
    {
        com.yunke.common.i$a v2_1 = p2.getId();
        if (v2_1 != com.yunke.enterprise.R$id.rl_back) {
            if (v2_1 != com.yunke.enterprise.R$id.rl_update_app_version) {
                if (v2_1 != com.yunke.enterprise.R$id.btn_logout) {
                    if (v2_1 == com.yunke.enterprise.R$id.rl_wechat_support) {
                        this.T();
                    }
                } else {
                    com.yunke.common.i.c().d("-2");
                    return;
                }
            }
            return;
        } else {
            this.finish();
            return;
        }
    }

    protected void onResume()
    {
        super.onResume();
        ((android.widget.TextView) this.findViewById(com.yunke.enterprise.R$id.tv_current_wechat_config)).setText(com.yunke.common.i.c().e());
        return;
    }

    protected void refresh()
    {
        if ((!this.isDestroyed()) && ((!this.isFinishing()) && (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserId())))) {
            String v1_4;
            com.yunke.common.h v0_2 = this.a;
            if (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getName())) {
                v1_4 = com.yunke.common.i.d().getName();
            } else {
                v1_4 = com.yunke.common.i.d().getPhone();
            }
            v0_2.setText(v1_4);
            if (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getHeadUrl())) {
                com.yunke.common.h.a().i(this, com.yunke.common.i.d().getHeadUrl(), this.g);
            }
        }
        return;
    }

    protected int setContentId()
    {
        return com.yunke.enterprise.R$layout.activity_app_setting;
    }
}
