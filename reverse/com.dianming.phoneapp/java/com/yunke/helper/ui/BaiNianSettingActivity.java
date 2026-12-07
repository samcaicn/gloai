package com.yunke.helper.ui;
public class BaiNianSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private static final int[] n;
    private androidx.viewpager.widget.ViewPager a;
    private java.util.List b;
    private String c;
    private android.widget.LinearLayout d;
    private com.yunke.view.TitlebarUI e;
    private android.widget.EditText f;
    private android.widget.TextView g;
    private android.widget.Switch h;
    private android.widget.TextView i;
    private android.widget.TextView j;
    private android.widget.TextView k;
    private android.widget.TextView l;
    private android.widget.Button m;

    static BaiNianSettingActivity()
    {
        int[] v0_1 = new int[0];
        com.yunke.helper.ui.BaiNianSettingActivity.n = v0_1;
        return;
    }

    public BaiNianSettingActivity()
    {
        this.b = new java.util.ArrayList();
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.BaiNianSettingActivity p1, Void p2)
    {
        p1.getClass();
        com.yunke.common.utils.f.a();
        p1.a.setAdapter(new com.yunke.helper.ui.BaiNianSettingActivity$MyPagerAdapter(p1, p1.b));
        return;
    }

    public static synthetic void K(Throwable p0)
    {
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a("加载图片失败!");
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.BaiNianSettingActivity p6, android.widget.CompoundButton p7, boolean p8)
    {
        if (p8 == null) {
            p6.l.setText("");
            p6.l.setVisibility(4);
            p6.i.setVisibility(0);
            return;
        } else {
            p6.getClass();
            java.util.HashSet v4_1 = new java.util.HashSet();
            if (!android.text.TextUtils.isEmpty(p6.l.getText())) {
                v4_1.addAll(java.util.Arrays.asList(p6.l.getText().toString().split(",")));
            }
            java.util.HashSet v5_1 = new java.util.HashSet();
            java.util.Collection v7_1 = com.yunke.common.utils.b0.h("key_wechat_labels", "");
            if (!android.text.TextUtils.isEmpty(v7_1)) {
                v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v7_1, new com.yunke.helper.ui.BaiNianSettingActivity$1(p6).getType())));
            }
            new com.yunke.helper.ui.SelectLabelDialog("选择需要屏蔽的微信标签", "更新微信好友标签", p6, v4_1, v5_1).d(new com.yunke.helper.ui.BaiNianSettingActivity$2(p6)).show();
            return;
        }
    }

    public static synthetic void M(com.yunke.helper.ui.BaiNianSettingActivity p12, android.graphics.Paint p13, int p14, int p15, String p16, String p17, android.graphics.Rect p18)
    {
        p12.getClass();
        int v1 = 0;
        while(true) {
            java.util.List v2_2 = com.yunke.helper.ui.BaiNianSettingActivity.n;
            if (v1 >= v2_2.length) {
                break;
            }
            if ((v1 / 2) != 0) {
                p13.setColor(android.graphics.Color.parseColor("#FFD073"));
            } else {
                p13.setColor(-1);
            }
            java.util.List v2_1 = android.graphics.BitmapFactory.decodeResource(p12.getResources(), v2_2[v1]);
            float v3_4 = com.yunke.helper.vip.b.a(p12.c, p14, p15);
            android.graphics.Bitmap v4_1 = android.graphics.Bitmap.createBitmap(v2_1.getWidth(), v2_1.getHeight(), v2_1.getConfig());
            android.graphics.Canvas v5_2 = new android.graphics.Canvas(v4_1);
            v5_2.drawBitmap(v2_1, new android.graphics.Matrix(), 0);
            v5_2.drawBitmap(v3_4, ((float) com.yunke.helper.ui.DpUtil.a(p12, 30)), ((float) ((v2_1.getHeight() - p15) - com.yunke.helper.ui.DpUtil.a(p12, 10))), 0);
            int v10_1 = (p15 / 2);
            v5_2.drawText(p16, ((float) (com.yunke.helper.ui.DpUtil.a(p12, 35) + v3_4.getWidth())), ((float) ((v2_1.getHeight() - v10_1) - com.yunke.helper.ui.DpUtil.a(p12, 10))), p13);
            v5_2.drawText(p17, ((float) (com.yunke.helper.ui.DpUtil.a(p12, 35) + v3_4.getWidth())), ((float) ((((v2_1.getHeight() - v10_1) - com.yunke.helper.ui.DpUtil.a(p12, 10)) + p18.height()) + com.yunke.helper.ui.DpUtil.a(p12, 4))), p13);
            p12.b.add(v4_1);
            v1++;
        }
        return;
    }

    static bridge synthetic android.widget.TextView N(com.yunke.helper.ui.BaiNianSettingActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic android.widget.Switch O(com.yunke.helper.ui.BaiNianSettingActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic android.widget.TextView P(com.yunke.helper.ui.BaiNianSettingActivity p0)
    {
        return p0.i;
    }

    private void Q(String p10)
    {
        int v4 = com.yunke.helper.ui.DpUtil.a(this, 40);
        int v5 = com.yunke.helper.ui.DpUtil.a(this, 40);
        android.graphics.Paint v3_1 = new android.graphics.Paint();
        v3_1.setTextSize(((float) com.yunke.helper.ui.DpUtil.a(this, 8)));
        com.yunke.helper.ui.j0 v0_3 = new StringBuilder();
        v0_3.append("来自好友");
        v0_3.append(com.yunke.helper.ui.BaiNianSettingActivity.R(p10));
        v0_3.append("的祝福。");
        String v7 = v0_3.toString();
        android.graphics.Rect v8_1 = new android.graphics.Rect();
        v3_1.getTextBounds("扫码下载APP拜年送祝福，", 0, 1, v8_1);
        com.yunke.helper.w0.a().c(new com.yunke.helper.ui.h0(this, v3_1, v4, v5, "扫码下载APP拜年送祝福，", v7, v8_1)).c(new com.yunke.helper.ui.i0(this)).b(new com.yunke.helper.ui.j0());
        return;
    }

    public static String R(String p3)
    {
        if ((p3 != null) && (p3.length() > 7)) {
            p3 = new StringBuffer(p3).replace(3, 7, "****").toString();
        }
        return p3;
    }

    public static void S(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.BaiNianSettingActivity));
        return;
    }

    protected void initView()
    {
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "拜年专属");
        android.widget.Switch v0_24 = ((androidx.viewpager.widget.ViewPager) this.findViewById(2131366362));
        this.a = v0_24;
        v0_24.setPageTransformer(0, new com.yunke.helper.ui.BaiNianSettingActivity$ScalePageTransformer(this));
        this.h = ((android.widget.Switch) this.findViewById(2131364738));
        this.i = ((android.widget.TextView) this.findViewById(2131364842));
        this.j = ((android.widget.TextView) this.findViewById(2131364840));
        this.k = ((android.widget.TextView) this.findViewById(2131364844));
        this.l = ((android.widget.TextView) this.findViewById(2131364846));
        android.widget.Switch v0_20 = ((android.widget.Button) this.findViewById(2131361952));
        this.m = v0_20;
        v0_20.setOnClickListener(this);
        this.h.setOnCheckedChangeListener(new com.yunke.helper.ui.k0(this));
        return;
    }

    public void onClick(android.view.View p2)
    {
        if (p2.getId() == 2131361952) {
            android.graphics.Bitmap v2_3;
            if (!this.h.isChecked()) {
                v2_3 = 0;
            } else {
                v2_3 = this.l.getText().toString();
            }
            if (com.yunke.helper.task.m4.F2(this, v2_3)) {
                com.yunke.helper.ui.PictureUtil.e(this, ((android.graphics.Bitmap) this.b.get(this.a.getCurrentItem())));
                this.finish();
            }
        }
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        java.util.Iterator v0_1 = this.b.iterator();
        while (v0_1.hasNext()) {
            ((android.graphics.Bitmap) v0_1.next()).recycle();
        }
        return;
    }

    protected void refresh()
    {
        String v0_1 = com.yunke.common.i.d().getUserId();
        if (android.text.TextUtils.isEmpty(v0_1)) {
            com.yunke.helper.util.f.a("userId为空");
        }
        String v1_0 = new StringBuilder();
        v1_0.append(com.yunke.common.utils.b0.h("key_share_app_url", ""));
        v1_0.append(v0_1);
        this.c = v1_0.toString();
        com.yunke.common.utils.f.c(this);
        this.Q(v0_1);
        return;
    }

    protected int setContentId()
    {
        return 2131558517;
    }
}
