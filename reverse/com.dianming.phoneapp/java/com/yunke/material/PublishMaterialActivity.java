package com.yunke.material;
public class PublishMaterialActivity extends com.yunke.view.YunkeBaseActivity implements com.yunke.view.l, com.yunke.material.j, android.view.View$OnClickListener, com.yunke.material.c1 {
    private static int I = 1;
    private static int J = 2;
    private static int K = 4;
    private static int L = 3;
    private String A;
    private com.zhy.view.flowlayout.b B;
    private java.util.List C;
    private com.zhy.view.flowlayout.TagFlowLayout D;
    private android.widget.TextView E;
    private java.util.ArrayList F;
    java.util.ArrayList G;
    java.util.ArrayList H;
    android.widget.GridView a;
    private java.util.ArrayList b;
    private com.yunke.material.PublishMaterialActivity$m c;
    private String d;
    private com.yunke.view.TitlebarUI e;
    private android.widget.EditText f;
    private android.widget.LinearLayout g;
    private com.yunke.material.video.MyVideoView h;
    private String i;
    private android.widget.RelativeLayout j;
    private android.widget.ImageView k;
    private String l;
    private com.yunke.common.net.entity.MaterialTypeEnum m;
    private android.widget.TextView n;
    private android.widget.RelativeLayout o;
    private com.yunke.common.net.entity.material.MaterialEntity p;
    private android.widget.RelativeLayout q;
    private android.widget.ImageView r;
    private android.view.View s;
    private android.widget.EditText t;
    private android.widget.EditText u;
    private android.widget.EditText v;
    private android.widget.TextView w;
    private android.widget.TextView x;
    private android.widget.ImageView y;
    private android.widget.LinearLayout z;

    static PublishMaterialActivity()
    {
        return;
    }

    public PublishMaterialActivity()
    {
        this.F = new java.util.ArrayList();
        this.G = new java.util.ArrayList();
        this.H = new java.util.ArrayList();
        return;
    }

    public static synthetic void J(com.yunke.material.PublishMaterialActivity p1, Void p2)
    {
        if (!android.text.TextUtils.isEmpty(p1.A)) {
            p1.y.setImageBitmap(android.graphics.BitmapFactory.decodeFile(p1.A));
            com.yunke.common.utils.f.a();
            String v2_1 = p1.m;
            if (v2_1 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK) {
                if (v2_1 == com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC) {
                    p1.w.setText("更换图片");
                }
            } else {
                p1.w.setText("编辑封面");
                return;
            }
        }
        return;
    }

    public static synthetic void K(com.yunke.material.PublishMaterialActivity p4, String p5)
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
        p4.A = top.zibin.luban.f.n(p4).p(v0_2).w(p4.d).j(p5).getAbsolutePath();
        return;
    }

    public static synthetic boolean L(android.view.View p0, int p1, com.zhy.view.flowlayout.FlowLayout p2)
    {
        ((android.widget.CheckedTextView) p0.findViewById(com.yunke.helper.material.R$id.tv_name)).setChecked(((com.zhy.view.flowlayout.TagView) p0).isChecked());
        return 1;
    }

    static bridge synthetic String M(com.yunke.material.PublishMaterialActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic android.widget.ImageView N(com.yunke.material.PublishMaterialActivity p0)
    {
        return p0.r;
    }

    static bridge synthetic com.yunke.common.net.entity.material.MaterialEntity O(com.yunke.material.PublishMaterialActivity p0)
    {
        return p0.p;
    }

    static bridge synthetic String P(com.yunke.material.PublishMaterialActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic com.yunke.material.PublishMaterialActivity$m Q(com.yunke.material.PublishMaterialActivity p0)
    {
        return p0.c;
    }

    static bridge synthetic android.widget.TextView R(com.yunke.material.PublishMaterialActivity p0)
    {
        return p0.n;
    }

    static bridge synthetic com.yunke.material.video.MyVideoView S(com.yunke.material.PublishMaterialActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic void T(com.yunke.material.PublishMaterialActivity p0, String p1)
    {
        p0.l = p1;
        return;
    }

    static bridge synthetic void U(com.yunke.material.PublishMaterialActivity p0, String p1)
    {
        p0.l0(p1);
        return;
    }

    static bridge synthetic void V(com.yunke.material.PublishMaterialActivity p0)
    {
        p0.m0();
        return;
    }

    static bridge synthetic void W(com.yunke.material.PublishMaterialActivity p0, com.yunke.common.net.request.material.PublishEventBody p1)
    {
        p0.s0(p1);
        return;
    }

    static bridge synthetic void X(com.yunke.material.PublishMaterialActivity p0, java.util.List p1)
    {
        p0.t0(p1);
        return;
    }

    static bridge synthetic void Y(com.yunke.material.PublishMaterialActivity p0)
    {
        p0.u0();
        return;
    }

    static bridge synthetic int Z()
    {
        return com.yunke.material.PublishMaterialActivity.I;
    }

    static bridge synthetic int a0()
    {
        return com.yunke.material.PublishMaterialActivity.L;
    }

    private void b0()
    {
        androidx.appcompat.app.AlertDialog$Builder v0_1 = new android.widget.EditText(this);
        v0_1.setHint("请输入链接地址");
        new androidx.appcompat.app.AlertDialog$Builder(this, com.yunke.helper.material.R$style.Theme_AppCompat_Light_Dialog_Alert).setTitle("更换网页链接").setView(v0_1).setNegativeButton("取消", 0).setPositiveButton("确定", new com.yunke.material.PublishMaterialActivity$b(this, v0_1)).show();
        return;
    }

    private void c0()
    {
        this.finish();
        return;
    }

    private void d0(boolean p5)
    {
        int v3;
        int v1 = 4;
        if (!p5) {
            v3 = 4;
        } else {
            v3 = 0;
        }
        this.j.setVisibility(v3);
        if (!p5) {
            v1 = 0;
        }
        this.a.setVisibility(v1);
        return;
    }

    private void e0()
    {
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.material.PublishMaterialActivity$a(this));
        return;
    }

    private void f0()
    {
        this.h.y();
        this.i = 0;
        this.d0(0);
        return;
    }

    private java.util.LinkedList g0(java.util.List p1)
    {
        return new java.util.LinkedList();
    }

    private void h0()
    {
        com.yunke.material.f1.b("发布成功");
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.material.z0());
        this.finish();
        return;
    }

    private void j0()
    {
        com.yunke.common.net.d.with().t0(new com.yunke.common.net.entity.PublishLabelGroupEntity().type(this.m.getType())).enqueue(new com.yunke.material.PublishMaterialActivity$f(this));
        return;
    }

    private int k0(android.view.View p3)
    {
        int v0 = 0;
        while (v0 < this.F.size()) {
            if (this.F.get(v0) != p3) {
                v0++;
            } else {
                return v0;
            }
        }
        return -1;
    }

    private void l0(String p1)
    {
        com.yunke.common.utils.f.a();
        com.yunke.material.f1.b(p1);
        return;
    }

    private void m0()
    {
        com.yunke.common.utils.f.a();
        this.h0();
        return;
    }

    private void n0(String p3)
    {
        if (!new java.io.File(this.d).exists()) {
            new java.io.File(this.d).mkdirs();
        }
        com.yunke.material.g1.a().c(new com.yunke.material.w0(this, p3)).c(new com.yunke.material.x0(this));
        return;
    }

    private void o0(java.util.ArrayList p4)
    {
        this.H.clear();
        int v0_1 = 0;
        while (v0_1 < p4.size()) {
            String v1_1 = ((String) p4.get(v0_1));
            if (!this.G.contains(v1_1)) {
                this.H.add(v1_1);
            }
            v0_1++;
        }
        new com.yunke.material.PublishMaterialActivity$i(this).start();
        return;
    }

    private void p0()
    {
        String v0_4 = this.D.getSelectedList();
        String v1_27 = new StringBuilder();
        java.util.ArrayList v2_6 = new StringBuilder();
        String v0_10 = v0_4.iterator();
        while (v0_10.hasNext()) {
            int v3_4 = ((Integer) v0_10.next());
            v1_27.append(((com.yunke.common.net.entity.PublishLabelGroupEntity) this.C.get(v3_4.intValue())).getId());
            v1_27.append(",");
            v2_6.append(((com.yunke.common.net.entity.PublishLabelGroupEntity) this.C.get(v3_4.intValue())).getContent());
            v2_6.append(",");
        }
        String v0_3;
        String v5_0 = "";
        if (v1_27.length() <= 0) {
            v0_3 = "";
        } else {
            v0_3 = v1_27.substring(0, (v1_27.length() - 1));
        }
        if (v2_6.length() > 0) {
            v5_0 = v2_6.substring(0, (v2_6.length() - 1));
        }
        String v1_29;
        String v0_8 = new com.yunke.common.net.request.material.PublishEventBody().type(this.m.getType()).labels(v0_3).labelsValue(v5_0);
        String v1_28 = this.p;
        java.util.ArrayList v2_1 = 0;
        if (v1_28 == null) {
            v1_29 = 0;
        } else {
            v1_29 = v1_28.getId();
        }
        String v0_9 = v0_8.id(v1_29);
        String v1_31 = com.yunke.material.PublishMaterialActivity$c.a[this.m.ordinal()];
        if (v1_31 == 1) {
            if (!android.text.TextUtils.isEmpty(this.A)) {
                v0_9.content(this.u.getText().toString().trim());
                v0_9.title(this.t.getText().toString().trim());
                v0_9.remark(this.v.getText().toString().trim());
                this.q0(v0_9, this.A);
                return;
            } else {
                com.yunke.material.f1.c("请先选择封面图");
                return;
            }
        } else {
            if (v1_31 == 2) {
                if (!android.text.TextUtils.isEmpty(this.e())) {
                    v2_1 = new java.util.ArrayList();
                    v2_1.add(this.e());
                }
                v0_9.remark(this.f.getText().toString().trim());
                this.r0(v0_9, v2_1);
                return;
            } else {
                if (v1_31 == 3) {
                    if (this.D() != null) {
                        v2_1 = new java.util.ArrayList();
                        v2_1.addAll(this.D());
                    }
                    v0_9.remark(this.f.getText().toString().trim());
                    this.r0(v0_9, v2_1);
                    return;
                } else {
                    if (v1_31 == 4) {
                        if (!android.text.TextUtils.isEmpty(this.f.getText().toString().trim())) {
                            v0_9.content(this.f.getText().toString().trim());
                            this.s0(v0_9);
                            return;
                        } else {
                            com.yunke.material.f1.c("请填写内容");
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private void q0(com.yunke.common.net.request.material.PublishEventBody p4, String p5)
    {
        com.yunke.material.PublishMaterialActivity$l v0_1 = new java.io.File(p5);
        retrofit2.Call v5_1 = okhttp3.MultipartBody$Part.createFormData("file", v0_1.getName(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("*/*"), v0_1));
        com.yunke.common.utils.f.c(this);
        ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).Y(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), v5_1).enqueue(new com.yunke.material.PublishMaterialActivity$l(this, p4));
        return;
    }

    private void r0(com.yunke.common.net.request.material.PublishEventBody p8, java.util.List p9)
    {
        if ((p9 != null) && (p9.size() != 0)) {
            java.util.ArrayList v6_1 = new java.util.ArrayList();
            okhttp3.MediaType v0_4 = 0;
            while (v0_4 < p9.size()) {
                com.yunke.common.net.g v1_7 = new java.io.File(((String) p9.get(v0_4)));
                v6_1.add(okhttp3.MultipartBody$Part.createFormData("file", v1_7.getName(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("*/*"), v1_7)));
                v0_4++;
            }
            com.yunke.common.net.g v1_1;
            okhttp3.MediaType v0_0 = okhttp3.MediaType.parse("multipart/form-data");
            if (p8.getId() != null) {
                v1_1 = p8.getId();
            } else {
                v1_1 = "";
            }
            okhttp3.RequestBody v2_0 = okhttp3.RequestBody.create(v0_0, v1_1);
            okhttp3.RequestBody v3_0 = okhttp3.RequestBody.create(okhttp3.MediaType.parse("multipart/form-data"), String.valueOf(p8.getType()));
            okhttp3.RequestBody v4 = okhttp3.RequestBody.create(okhttp3.MediaType.parse("multipart/form-data"), p8.getRemark());
            okhttp3.RequestBody v5 = okhttp3.RequestBody.create(okhttp3.MediaType.parse("multipart/form-data"), p8.getLabels());
            this.v0();
            com.yunke.common.net.d.with().p0(v2_0, v3_0, v4, v5, v6_1).enqueue(new com.yunke.material.PublishMaterialActivity$k(this));
            return;
        } else {
            com.yunke.material.f1.b("请选择图片或者视频");
            return;
        }
    }

    private void s0(com.yunke.common.net.request.material.PublishEventBody p2)
    {
        this.v0();
        com.yunke.common.net.d.with().k1(p2).enqueue(new com.yunke.material.PublishMaterialActivity$j(this));
        return;
    }

    private void t0(java.util.List p4)
    {
        java.util.HashSet v0_0 = this.C;
        if (v0_0 != null) {
            v0_0.clear();
        } else {
            this.C = new java.util.ArrayList();
        }
        this.C.addAll(p4);
        com.zhy.view.flowlayout.b v4_1 = new java.util.ArrayList(this.C);
        java.util.HashSet v0_2 = new com.yunke.material.PublishMaterialActivity$e(this, v4_1);
        this.B = v0_2;
        this.D.setAdapter(v0_2);
        java.util.HashSet v0_4 = new java.util.HashSet();
        int v1_1 = 0;
        while (v1_1 < v4_1.size()) {
            if (((com.yunke.common.net.entity.PublishLabelGroupEntity) v4_1.get(v1_1)).isSelected()) {
                v0_4.add(Integer.valueOf(v1_1));
            }
            v1_1++;
        }
        this.B.h(v0_4);
        return;
    }

    private void u0()
    {
        if (this.m == com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK) {
            int v1_2 = 1;
            com.luck.picture.lib.PictureSelector.create(this).openGallery(com.luck.picture.lib.config.PictureMimeType.ofImage()).imageEngine(com.yunke.common.g.a()).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(v1_2).previewVideo(v1_2).withAspectRatio(v1_2, v1_2).enablePreviewAudio(1).isCamera(v1_2).isZoomAnim(1).enableCrop(v1_2).compress(v1_2).synOrAsy(v1_2).glideOverride(160, 160).isGif(0).freeStyleCropEnabled(1).openClickSound(0).minimumCompressSize(32).forResult(com.yunke.material.PublishMaterialActivity.K);
        }
        return;
    }

    private void v0()
    {
        com.yunke.common.utils.f.c(this);
        return;
    }

    public static void w0(android.app.Activity p3, com.yunke.common.net.entity.material.MaterialEntity p4)
    {
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.material.PublishMaterialActivity);
        v0_1.putExtra("type", p4.getType());
        v0_1.putExtra("entity", p4);
        p3.startActivityForResult(v0_1, 0);
        return;
    }

    public static void x0(android.app.Activity p2, int p3, String p4)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.material.PublishMaterialActivity);
        v0_1.putExtra("type", p3);
        v0_1.putExtra("link", p4);
        p2.startActivityForResult(v0_1, 0);
        return;
    }

    public void C(com.yunke.material.i p1)
    {
        return;
    }

    public java.util.ArrayList D()
    {
        return this.c.c();
    }

    public String e()
    {
        return this.i;
    }

    public boolean g()
    {
        return 0;
    }

    public java.util.ArrayList i0()
    {
        return this.G;
    }

    protected void initView()
    {
        this.d = this.getExternalCacheDir().getAbsolutePath();
        if (this.getIntent() != null) {
            this.m = com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.getIntent().getIntExtra("type", com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType()));
            this.l = this.getIntent().getStringExtra("link");
            this.p = ((com.yunke.common.net.entity.material.MaterialEntity) this.getIntent().getSerializableExtra("entity"));
        }
        this.e = ((com.yunke.view.TitlebarUI) this.findViewById(com.yunke.helper.material.R$id.status_bar_title_bar));
        this.s = this.findViewById(com.yunke.helper.material.R$id.ll_link_container2);
        this.u = ((android.widget.EditText) this.findViewById(com.yunke.helper.material.R$id.et_link));
        this.t = ((android.widget.EditText) this.findViewById(com.yunke.helper.material.R$id.et_link_title));
        this.v = ((android.widget.EditText) this.findViewById(com.yunke.helper.material.R$id.et_link_desc));
        this.w = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv_res_name));
        this.x = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv_res_hint));
        this.y = ((android.widget.ImageView) this.findViewById(com.yunke.helper.material.R$id.iv_pic));
        this.h = ((com.yunke.material.video.MyVideoView) this.findViewById(com.yunke.helper.material.R$id.video_view));
        this.n = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv_link));
        com.yunke.material.PublishMaterialActivity$m v0_111 = ((android.widget.RelativeLayout) this.findViewById(com.yunke.helper.material.R$id.ll_link_container));
        this.q = v0_111;
        v0_111.setOnClickListener(this);
        this.findViewById(com.yunke.helper.material.R$id.iv_delete_link).setOnClickListener(this);
        this.r = ((android.widget.ImageView) this.findViewById(com.yunke.helper.material.R$id.iv_link_thumb));
        this.o = ((android.widget.RelativeLayout) this.findViewById(com.yunke.helper.material.R$id.rl_media_container));
        this.k = ((android.widget.ImageView) this.findViewById(com.yunke.helper.material.R$id.iv_delete));
        this.j = ((android.widget.RelativeLayout) this.findViewById(com.yunke.helper.material.R$id.video_container));
        this.a = ((android.widget.GridView) this.findViewById(com.yunke.helper.material.R$id.grid_view));
        this.f = ((android.widget.EditText) this.findViewById(com.yunke.helper.material.R$id.et_topic_main_text));
        this.g = ((android.widget.LinearLayout) this.findViewById(com.yunke.helper.material.R$id.ll));
        this.z = ((android.widget.LinearLayout) this.findViewById(com.yunke.helper.material.R$id.ll_select_container));
        this.E = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv_push));
        this.z.setOnClickListener(this);
        this.e.a(this, "添加素材");
        this.k.setOnClickListener(this);
        this.E.setOnClickListener(this);
        com.yunke.material.PublishMaterialActivity$m v0_27 = new com.yunke.material.PublishMaterialActivity$m(this, this, this.m);
        this.c = v0_27;
        this.a.setAdapter(v0_27);
        this.b = new java.util.ArrayList();
        com.yunke.material.PublishMaterialActivity$m v0_31 = this.p;
        if ((v0_31 != null) && (!android.text.TextUtils.isEmpty(v0_31.getContent()))) {
            this.f.setText(this.p.getContent());
            this.f.setSelection(this.p.getContent().length());
        }
        com.yunke.material.PublishMaterialActivity$m v0_38 = com.yunke.material.PublishMaterialActivity$c.a[this.m.ordinal()];
        if (v0_38 == 1) {
            this.f.setVisibility(8);
            this.y.setImageResource(com.yunke.helper.material.R$drawable.bg_material_default_file);
            this.w.setText("上传封面");
            this.x.setText("请上传jpg/png格式的图片");
            this.s.setVisibility(0);
            this.n.setText(this.l);
            com.yunke.common.h.a().i(this, "", this.r);
            com.yunke.material.PublishMaterialActivity$m v0_47 = this.p;
            if (v0_47 != null) {
                this.n.setText(v0_47.getLinkUrl());
                this.u.setText(this.p.getLinkUrl());
                this.t.setText(this.p.getTitle());
                this.v.setText(this.p.getRemark());
                com.yunke.common.h.a().l(this, this.p.getImagePath(), this.y);
                this.w.setText("编辑封面");
            }
        } else {
            if (v0_38 == 2) {
                this.o.setVisibility(0);
                this.a.setVisibility(0);
                com.yunke.material.PublishMaterialActivity$m v0_57 = this.p;
                if ((v0_57 != null) && (!android.text.TextUtils.isEmpty(v0_57.getVideoUrl()))) {
                    com.yunke.material.PublishMaterialActivity$m v0_62 = i3.d.c(this.p.getVideoUrl());
                    this.h.setVideoPath(v0_62);
                    this.h.setOnPreparedListener(new com.yunke.material.PublishMaterialActivity$d(this));
                    this.i = v0_62;
                    this.d0(1);
                }
            } else {
                if (v0_38 == 3) {
                    this.o.setVisibility(0);
                    this.a.setVisibility(0);
                    com.yunke.material.PublishMaterialActivity$m v0_66 = this.p;
                    if ((v0_66 != null) && (v0_66.getPics() != null)) {
                        com.yunke.material.PublishMaterialActivity$m v0_70 = this.g0(this.p.getPics());
                        this.b.addAll(v0_70);
                        this.G.addAll(v0_70);
                        this.c.d(this.G);
                        this.d0(0);
                    }
                } else {
                    if (v0_38 == 4) {
                        this.o.setVisibility(8);
                    }
                }
            }
        }
        com.yunke.material.PublishMaterialActivity$m v0_76 = ((com.zhy.view.flowlayout.TagFlowLayout) this.findViewById(com.yunke.helper.material.R$id.gl_lable2));
        this.D = v0_76;
        v0_76.setOnTagClickListener(new com.yunke.material.y0());
        return;
    }

    public String j()
    {
        return 0;
    }

    protected void onActivityResult(int p5, int p6, android.content.Intent p7)
    {
        super.onActivityResult(p5, p6, p7);
        if (p5 != com.yunke.material.PublishMaterialActivity.I) {
            com.luck.picture.lib.entity.LocalMedia v3_1 = 0;
            if (p5 != com.yunke.material.PublishMaterialActivity.L) {
                if (p5 != com.yunke.material.PublishMaterialActivity.J) {
                    if (p5 == com.yunke.material.PublishMaterialActivity.K) {
                        String v5_1 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p7);
                        if ((v5_1 != null) && (v5_1.size() > 0)) {
                            v3_1 = ((com.luck.picture.lib.entity.LocalMedia) v5_1.get(0));
                        }
                        if (v3_1 != null) {
                            this.n0(v3_1.getCutPath());
                        }
                    }
                } else {
                    if (p6 != 10001) {
                        if (p6 == 10002) {
                            String v5_7 = p7.getStringExtra("extra_photo_path");
                            this.b.clear();
                            this.b.add(v5_7);
                            com.yunke.common.utils.f.c(this);
                            this.o0(this.b);
                            this.d0(0);
                            return;
                        }
                    } else {
                        String v5_10 = p7.getStringExtra("extra_video_path");
                        this.h.setVideoPath(v5_10);
                        this.h.setOnPreparedListener(new com.yunke.material.PublishMaterialActivity$h(this));
                        this.i = v5_10;
                        this.d0(1);
                        return;
                    }
                }
            } else {
                String v5_11 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p7);
                if ((v5_11 != null) && (v5_11.size() > 0)) {
                    v3_1 = ((com.luck.picture.lib.entity.LocalMedia) v5_11.get(0));
                }
                new com.google.gson.Gson().toJson(v3_1);
                if (v3_1 != null) {
                    this.h.setVideoPath(v3_1.getRealPath());
                    this.h.setOnPreparedListener(new com.yunke.material.PublishMaterialActivity$g(this));
                    this.i = v3_1.getRealPath();
                    this.d0(1);
                    return;
                }
            }
        } else {
            if (p6 == -1) {
                this.b.clear();
                String v5_20 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p7);
                if (v5_20 != null) {
                    String v5_21 = v5_20.iterator();
                    while (v5_21.hasNext()) {
                        this.b.add(com.yunke.common.utils.z.b(this, ((com.luck.picture.lib.entity.LocalMedia) v5_21.next()).getPath()));
                    }
                }
                com.yunke.common.utils.f.c(this);
                this.o0(this.b);
                this.d0(0);
                return;
            }
        }
        return;
    }

    public void onClick(android.view.View p2)
    {
        String v2_1 = p2.getId();
        if (v2_1 != com.yunke.helper.material.R$id.ll_select_container) {
            if (v2_1 != com.yunke.helper.material.R$id.tv_push) {
                if (v2_1 != com.yunke.helper.material.R$id.iv_delete) {
                    if (v2_1 != com.yunke.helper.material.R$id.ll_link_container) {
                        if (v2_1 == com.yunke.helper.material.R$id.iv_delete_link) {
                            this.b0();
                        }
                        return;
                    } else {
                        String v2_4;
                        if (!android.text.TextUtils.isEmpty(this.l)) {
                            v2_4 = this.l;
                        } else {
                            v2_4 = this.p.getLinkUrl();
                        }
                        com.yunke.material.d.a(this, v2_4);
                        return;
                    }
                } else {
                    this.f0();
                    return;
                }
            } else {
                this.p0();
                return;
            }
        } else {
            this.e0();
            return;
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public java.util.ArrayList r()
    {
        return this.c.c;
    }

    protected void refresh()
    {
        this.j0();
        return;
    }

    public String s()
    {
        return this.f.getText().toString().trim();
    }

    protected int setContentId()
    {
        return com.yunke.helper.material.R$layout.activity_publish_event;
    }

    public void youbian(android.view.View p1)
    {
        return;
    }

    public void zhongjian(android.view.View p1)
    {
        return;
    }

    public void zuobian(android.view.View p1)
    {
        this.c0();
        return;
    }
}
