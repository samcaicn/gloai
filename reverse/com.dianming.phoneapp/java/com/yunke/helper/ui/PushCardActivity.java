package com.yunke.helper.ui;
public class PushCardActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private static final int r = 1;
    private static final int s = 2;
    private static String t;
    private static String u;
    private com.yunke.view.TitlebarUI a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.TextView e;
    private android.widget.EditText f;
    private android.widget.EditText g;
    private android.widget.EditText h;
    private android.widget.ImageView i;
    private com.yunke.common.widget.CircleImageView j;
    private String k;
    private String l;
    private String m;
    private String n;
    private java.util.List o;
    private final java.util.ArrayList p;
    private android.widget.TextView q;

    public PushCardActivity()
    {
        this.o = new java.util.ArrayList();
        this.p = new java.util.ArrayList();
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.PushCardActivity p17)
    {
        retrofit2.Call v1_1;
        String v5 = 0;
        try {
            if (p17.m == null) {
                v1_1 = 0;
            } else {
                retrofit2.Call v1_20 = new java.io.File(p17.m);
                retrofit2.Call v1_16 = ((com.yunke.entity.YunkeDataEntity) ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.createFormData("file", v1_20.getName(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("*/*"), v1_20))).execute().body());
                if ((v1_16 == null) || (v1_16.getData() == null)) {
                } else {
                    v1_1 = ((com.yunke.common.net.entity.FileEntity) v1_16.getData()).getFilePath();
                }
            }
            try {
                if (p17.l != null) {
                    com.yunke.common.net.request.UpWeCard v6_9 = new java.io.File(p17.l);
                    com.yunke.helper.ui.PushCardActivity$1 v2_8 = ((com.yunke.entity.YunkeDataEntity) ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.createFormData("file", v6_9.getName(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("*/*"), v6_9))).execute().body());
                    if ((v2_8 != null) && (v2_8.getData() != null)) {
                        ((com.yunke.common.net.entity.FileEntity) v2_8.getData()).getFilePath();
                        v5 = ((com.yunke.common.net.entity.FileEntity) v2_8.getData()).getFilePath();
                    }
                }
            } catch (java.io.IOException) {
            }
            String v10;
            com.yunke.helper.ui.PushCardActivity$1 v2_11 = com.yunke.common.net.d.with();
            String v8_0 = p17.f.getText().toString();
            String v9 = p17.g.getText().toString();
            String v7_0 = "";
            if (!p17.c.getText().toString().equals("点击设置  ")) {
                v10 = p17.c.getText().toString();
            } else {
                v10 = "";
            }
            String v11;
            if (!p17.d.getText().toString().equals("点击设置  ")) {
                v11 = p17.d.getText().toString();
            } else {
                v11 = "";
            }
            String v13;
            String v12 = p17.h.getText().toString();
            if (p17.m == null) {
                v1_1 = com.yunke.helper.ui.PushCardActivity.t;
                if (v1_1 == null) {
                    v13 = "";
                } else {
                    v13 = v1_1;
                }
            }
            String v14;
            if (p17.l == null) {
                v5 = com.yunke.helper.ui.PushCardActivity.u;
                if (v5 == null) {
                    v14 = "";
                } else {
                    v14 = v5;
                }
            }
            String v15 = com.yunke.common.i.d().getUserId();
            if (!p17.e.getText().toString().equals("点击设置  ")) {
                v7_0 = p17.e.getText().toString();
            }
            v2_11.g0(new com.yunke.common.net.request.UpWeCard("", v8_0, v9, v10, v11, v12, v13, v14, v15, v7_0)).enqueue(new com.yunke.helper.ui.PushCardActivity$1(p17));
            return;
        } catch (Exception) {
        }
    }

    public static synthetic void K(com.yunke.helper.ui.PushCardActivity p0, int p1, Void p2)
    {
        if (!android.text.TextUtils.isEmpty(p0.n)) {
            if (p1 != 1) {
                com.bumptech.glide.b.I(p0).O(p0.n).p1(p0.i);
                p0.l = p0.n;
            } else {
                com.bumptech.glide.b.I(p0).O(p0.n).p1(p0.j);
                p0.m = p0.n;
                return;
            }
        }
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.PushCardActivity p4, String p5)
    {
        p4.getClass();
        try {
            top.zibin.luban.f$b v0_2;
            if (new java.io.File(p5).length() != 0) {
                v0_2 = p5;
            } else {
                top.zibin.luban.f$b v0_1 = new StringBuilder();
                v0_1.append(p5);
                v0_1.append(".jpg");
                v0_2 = v0_1.toString();
                com.yunke.common.utils.m.c(p5, v0_2);
            }
        } catch (java.io.IOException) {
            return;
        }
        p4.n = top.zibin.luban.f.n(p4).p(v0_2).w(p4.k).j(p5).getAbsolutePath();
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.PushCardActivity p0)
    {
        p0.b0();
        return;
    }

    static bridge synthetic com.yunke.common.widget.CircleImageView N(com.yunke.helper.ui.PushCardActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic android.widget.EditText O(com.yunke.helper.ui.PushCardActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic android.widget.EditText P(com.yunke.helper.ui.PushCardActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic android.widget.EditText Q(com.yunke.helper.ui.PushCardActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic java.util.List R(com.yunke.helper.ui.PushCardActivity p0)
    {
        return p0.o;
    }

    static bridge synthetic java.util.ArrayList S(com.yunke.helper.ui.PushCardActivity p0)
    {
        return p0.p;
    }

    static bridge synthetic android.widget.ImageView T(com.yunke.helper.ui.PushCardActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic android.widget.TextView U(com.yunke.helper.ui.PushCardActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic android.widget.TextView V(com.yunke.helper.ui.PushCardActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic android.widget.TextView W(com.yunke.helper.ui.PushCardActivity p0)
    {
        return p0.c;
    }

    static bridge synthetic String X()
    {
        return com.yunke.helper.ui.PushCardActivity.t;
    }

    static bridge synthetic void Y(String p0)
    {
        com.yunke.helper.ui.PushCardActivity.t = p0;
        return;
    }

    static bridge synthetic void Z(String p0)
    {
        com.yunke.helper.ui.PushCardActivity.u = p0;
        return;
    }

    private void a0(int p5)
    {
        com.luck.picture.lib.PictureSelector.create(this).openGallery(com.luck.picture.lib.config.PictureMimeType.ofImage()).imageEngine(com.yunke.common.g.a()).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(int v1_0).previewVideo(1).withAspectRatio(5, 2).enablePreviewAudio(1).isCamera(1).isZoomAnim(1).enableCrop(0).compress(1).synOrAsy(1).glideOverride(160, 160).isGif(int v2_2).freeStyleCropEnabled(1).openClickSound(0).minimumCompressSize(32).forResult(p5);
        return;
    }

    private void b0()
    {
        java.util.ArrayList v0_3 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(new com.yunke.helper.g().a(this, "province.json"), new com.yunke.helper.ui.PushCardActivity$4(this).getType()));
        this.o = v0_3;
        int v2_1 = 0;
        while ((v0_3 != null) && (v2_1 < v0_3.size())) {
            java.util.ArrayList v3_2 = new java.util.ArrayList();
            java.util.ArrayList v4_1 = new java.util.ArrayList();
            int v5 = 0;
            while (v5 < ((com.yunke.helper.JsonBean) v0_3.get(v2_1)).getCityList().size()) {
                v3_2.add(((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_3.get(v2_1)).getCityList().get(v5)).getName());
                java.util.ArrayList v6_11 = new java.util.ArrayList();
                if ((((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_3.get(v2_1)).getCityList().get(v5)).getArea() != null) && (((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_3.get(v2_1)).getCityList().get(v5)).getArea().size() != 0)) {
                    v6_11.addAll(((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_3.get(v2_1)).getCityList().get(v5)).getArea());
                } else {
                    v6_11.add("");
                }
                v6_11.addAll(((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_3.get(v2_1)).getCityList().get(v5)).getArea());
                v4_1.add(v6_11);
                v5++;
            }
            this.p.add(v3_2);
            v2_1++;
        }
        return;
    }

    private void c0(String p3, int p4)
    {
        if (!new java.io.File(this.k).exists()) {
            new java.io.File(this.k).mkdirs();
        }
        com.yunke.material.g1.a().c(new com.yunke.helper.ui.s5(this, p3)).c(new com.yunke.helper.ui.t5(this, p4));
        return;
    }

    private void d0(android.widget.TextView p3)
    {
        com.bigkoo.pickerview.view.a v3_3 = new m.a(this, new com.yunke.helper.ui.PushCardActivity$3(this, p3)).G("城市选择").l(-16777216).A(-16777216).i(20).a();
        v3_3.H(this.o, this.p);
        v3_3.x();
        return;
    }

    protected void initView()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        com.yunke.common.thread.c v0_33 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.a = v0_33;
        v0_33.a(this, "上传名片");
        this.b = ((android.widget.TextView) this.findViewById(2131365649));
        this.e = ((android.widget.TextView) this.findViewById(2131365069));
        this.d = ((android.widget.TextView) this.findViewById(2131365411));
        this.c = ((android.widget.TextView) this.findViewById(2131365760));
        this.f = ((android.widget.EditText) this.findViewById(2131363123));
        this.g = ((android.widget.EditText) this.findViewById(2131363097));
        this.h = ((android.widget.EditText) this.findViewById(2131363102));
        this.i = ((android.widget.ImageView) this.findViewById(2131364267));
        this.j = ((com.yunke.common.widget.CircleImageView) this.findViewById(2131362175));
        com.yunke.common.thread.c v0_32 = ((android.widget.TextView) this.findViewById(2131363240));
        this.q = v0_32;
        v0_32.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.k = this.getExternalCacheDir().getAbsolutePath();
        this.q.setText(android.text.Html.fromHtml("手动上传名片信息太麻烦？点击 <font color=\'#44CAB5\'>智能获取</font"));
        com.yunke.material.g1.a().c(new com.yunke.helper.ui.r5(this));
        return;
    }

    protected void onActivityResult(int p3, int p4, android.content.Intent p5)
    {
        super.onActivityResult(p3, p4, p5);
        java.util.List v5_1 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p5);
        if (p4 == -1) {
            com.luck.picture.lib.entity.LocalMedia v1_1 = 0;
            if (p3 == 1) {
                if ((v5_1 != null) && (v5_1.size() > 0)) {
                    v1_1 = ((com.luck.picture.lib.entity.LocalMedia) v5_1.get(0));
                }
                if (v1_1 != null) {
                    this.c0(v1_1.getCompressPath(), 1);
                }
            } else {
                if (p3 == 2) {
                    if ((v5_1 != null) && (v5_1.size() > 0)) {
                        v1_1 = ((com.luck.picture.lib.entity.LocalMedia) v5_1.get(0));
                    }
                    if (v1_1 != null) {
                        this.c0(v1_1.getCompressPath(), 2);
                        return;
                    }
                }
            }
        }
        return;
    }

    public void onClick(android.view.View p15)
    {
        switch (p15.getId()) {
            case 2131362175:
                this.a0(1);
                return;
            case 2131363240:
                com.yunke.helper.task.m4.w3(this);
                return;
            case 2131364267:
                this.a0(2);
                return;
            case 2131365069:
                String v2 = "上班族";
                String v4 = "企业高管";
                String v6 = "普通网民";
                String v8 = "股市股民";
                com.yunke.helper.e0.b(this, this.e, new String[] {"在校学生", "分销商"}), "选择属性");
                return;
            case 2131365411:
                v2 = "电商";
                v4 = "IT互联网";
                v6 = "餐饮服务";
                v8 = "销售行业";
                String v10 = "文化娱乐";
                com.yunke.helper.e0.b(this, this.d, new String[] {"学生", "美容养生"}), "选择行业");
                return;
            case 2131365649:
                if (!android.text.TextUtils.isEmpty(this.f.getText().toString().trim())) {
                    if (!android.text.TextUtils.isEmpty(this.g.getText().toString().trim())) {
                        com.yunke.common.utils.f.c(this);
                        com.yunke.material.g1.a().c(new com.yunke.helper.ui.q5(this));
                        return;
                    } else {
                        com.yunke.helper.util.f.a("请填写手机号");
                        return;
                    }
                } else {
                    com.yunke.helper.util.f.a("请填写微信号");
                    return;
                }
            case 2131365760:
                this.d0(this.c);
                return;
            default:
                return;
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public void onUploadCardSuccess(com.yunke.common.event.UpLoadCardSuccessEvent p1)
    {
        com.yunke.common.utils.t.e("获取名片完成");
        this.refresh();
        return;
    }

    protected void refresh()
    {
        com.yunke.common.net.d.with().Z0(com.yunke.common.i.d().getUserId()).enqueue(new com.yunke.helper.ui.PushCardActivity$2(this));
        return;
    }

    protected int setContentId()
    {
        return 2131558639;
    }
}
