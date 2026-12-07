package com.yunke.helper.ui.mine;
public class AboutUsActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private static final int c = 1002;
    private android.widget.TextView a;
    private android.widget.TextView b;

    public AboutUsActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.mine.AboutUsActivity p0, android.view.View p1)
    {
        p0.getClass();
        com.yunke.helper.ui.BrowserUtil.b(p0);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.mine.AboutUsActivity p0, android.view.View p1)
    {
        p0.Q();
        return;
    }

    static bridge synthetic void L(com.yunke.helper.ui.mine.AboutUsActivity p0, com.yunke.common.net.entity.UpdateAppEntity p1)
    {
        p0.N(p1);
        return;
    }

    private int M()
    {
        try {
            return this.getPackageManager().getPackageInfo(this.getPackageName(), 16384).versionCode;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return -1;
        }
    }

    private void N(com.yunke.common.net.entity.UpdateAppEntity p6)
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
            com.yunke.common.SelectUpdateAppDialog v1_1 = this.M();
            if ((((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getUpdate() == null) || ((((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getUpdate().intValue() != 2) || (v1_1 >= ((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getVersionCode()))) {
                com.yunke.common.utils.t.b(this, "已是最新版本");
                return;
            } else {
                if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getUrl())) {
                    com.yunke.common.utils.t.b(this, "错误！缺少下载地址。");
                    return;
                } else {
                    com.yunke.helper.ui.mine.AboutUsActivity$2 v2_12 = new StringBuilder();
                    v2_12.append("V");
                    v2_12.append(((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getVersion());
                    com.yunke.helper.ui.mine.AboutUsActivity$2 v2_13 = v2_12.toString();
                    String v3_6 = new StringBuilder();
                    v3_6.append("更新内容：\n");
                    v3_6.append(v0_7);
                    new com.yunke.common.SelectUpdateAppDialog(this, v2_13, v3_6.toString(), 0).e(new com.yunke.helper.ui.mine.AboutUsActivity$2(this, p6, v0_7)).show();
                    return;
                }
            }
        } else {
            return;
        }
    }

    public static void P(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.mine.AboutUsActivity));
        return;
    }

    private void Q()
    {
        if (!com.yunke.helper.utils.k.f()) {
            com.yunke.common.net.d.E().f(new com.yunke.common.net.request.UpdateAppBody().imei(com.yunke.common.i.d().getPhone()).version(com.yunke.common.utils.y.g(this).a()).platform(com.yunke.common.i.a().b())).enqueue(new com.yunke.helper.ui.mine.AboutUsActivity$1(this));
            return;
        } else {
            com.yunke.helper.util.f.a("暂无新版本!");
            return;
        }
    }

    void O(androidx.constraintlayout.widget.Group p4, android.view.View$OnClickListener p5)
    {
        int[] v4_1 = p4.getReferencedIds();
        int v0 = v4_1.length;
        int v1 = 0;
        while (v1 < v0) {
            this.findViewById(v4_1[v1]).setOnClickListener(p5);
            v1++;
        }
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_10 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        String v1_8 = new StringBuilder();
        v1_8.append("关于");
        v1_8.append(com.blankj.utilcode.util.h.l());
        v0_10.a(this, v1_8.toString());
        this.findViewById(2131366110).setOnClickListener(this);
        ((android.widget.TextView) this.findViewById(2131365595)).setText(com.blankj.utilcode.util.h.l());
        this.findViewById(2131365837).setOnClickListener(this);
        ((android.widget.ImageView) this.findViewById(2131363625)).setImageResource(2131233240);
        this.O(((androidx.constraintlayout.widget.Group) this.findViewById(2131363304)), new com.yunke.helper.ui.mine.a(this));
        this.O(((androidx.constraintlayout.widget.Group) this.findViewById(2131363280)), new com.yunke.helper.ui.mine.b(this));
        this.findViewById(2131363278).setVisibility(8);
        this.a = ((android.widget.TextView) this.findViewById(2131366116));
        this.b = ((android.widget.TextView) this.findViewById(2131366115));
        android.widget.TextView v0_27 = this.a;
        String v1_11 = new StringBuilder();
        v1_11.append("版本号：");
        v1_11.append(com.blankj.utilcode.util.h.G());
        v0_27.setText(v1_11.toString());
        android.widget.TextView v0_28 = this.b;
        String v1_14 = new StringBuilder();
        v1_14.append("");
        v1_14.append(com.blankj.utilcode.util.h.G());
        v0_28.setText(v1_14.toString());
        return;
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
        String v2_1 = p2.getId();
        if (v2_1 == 2131365837) {
            com.yunke.common.module.web.WebActivity.O(this, com.yunke.common.net.d.e(), "隐私政策");
            return;
        } else {
            if (v2_1 == 2131366110) {
                com.yunke.common.module.web.WebActivity.O(this, com.yunke.common.net.d.f(), "用户协议");
                return;
            } else {
                return;
            }
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558445;
    }
}
