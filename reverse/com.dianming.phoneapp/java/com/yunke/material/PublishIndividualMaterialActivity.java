package com.yunke.material;
public class PublishIndividualMaterialActivity extends com.yunke.view.YunkeBaseActivity implements com.yunke.view.l, android.view.View$OnClickListener {
    private static int A = 2;
    private static int B = 3;
    private static int C = 4;
    private static int z = 1;
    private String a;
    private android.widget.EditText b;
    private android.widget.EditText c;
    private android.widget.LinearLayout d;
    private android.widget.LinearLayout e;
    private String f;
    private String g;
    private String h;
    private com.yunke.common.net.entity.MaterialTypeEnum i;
    private com.yunke.common.net.entity.material.MaterialEntity j;
    private android.widget.LinearLayout k;
    private com.zhy.view.flowlayout.TagFlowLayout l;
    private com.zhy.view.flowlayout.b m;
    private String n;
    private android.widget.TextView o;
    private android.widget.TextView p;
    private android.widget.TextView q;
    private android.widget.TextView r;
    private android.widget.ImageView s;
    private android.widget.ImageView t;
    private android.widget.EditText u;
    private android.widget.EditText v;
    private com.yunke.common.net.entity.PublishLabelGroupEntity w;
    private java.util.List x;
    private java.util.ArrayList y;

    static PublishIndividualMaterialActivity()
    {
        return;
    }

    public PublishIndividualMaterialActivity()
    {
        this.n = "";
        this.y = new java.util.ArrayList();
        return;
    }

    public static synthetic void J(com.yunke.material.PublishIndividualMaterialActivity p3, android.view.View p4)
    {
        if (p3.w != null) {
            int v4_1 = p3.x;
            if (v4_1 != 0) {
                int v4_5 = v4_1.iterator();
                while (v4_5.hasNext()) {
                    com.yunke.common.net.entity.PublishLabelGroupEntity v0_1 = ((com.yunke.common.net.entity.PublishLabelGroupEntity) v4_5.next());
                    if (android.text.TextUtils.equals(v0_1.getId(), p3.w.getId())) {
                        v0_1.setSelected(1);
                        break;
                    }
                }
            }
        }
        new com.yunke.material.h0(p3, p3.x, p3.i.getType()).show();
        return;
    }

    public static synthetic void K(com.yunke.material.PublishIndividualMaterialActivity p1, Void p2)
    {
        if (!android.text.TextUtils.isEmpty(p1.g)) {
            p1.s.setImageBitmap(android.graphics.BitmapFactory.decodeFile(p1.g));
            com.yunke.common.utils.f.a();
            String v2_1 = p1.i;
            if (v2_1 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK) {
                if (v2_1 == com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC) {
                    p1.o.setText("更换图片");
                }
            } else {
                p1.o.setText("编辑封面");
                return;
            }
        }
        return;
    }

    public static synthetic void L(com.yunke.material.PublishIndividualMaterialActivity p0, android.view.View p1)
    {
        p0.finish();
        return;
    }

    public static synthetic void M(com.yunke.material.PublishIndividualMaterialActivity p4, String p5)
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
        p4.g = top.zibin.luban.f.n(p4).p(v0_2).w(p4.a).j(p5).getAbsolutePath();
        return;
    }

    static bridge synthetic com.yunke.common.net.entity.MaterialTypeEnum N(com.yunke.material.PublishIndividualMaterialActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic void O(com.yunke.material.PublishIndividualMaterialActivity p0, java.util.List p1)
    {
        p0.x = p1;
        return;
    }

    static bridge synthetic void P(com.yunke.material.PublishIndividualMaterialActivity p0, String p1)
    {
        p0.Y(p1);
        return;
    }

    static bridge synthetic void Q(com.yunke.material.PublishIndividualMaterialActivity p0)
    {
        p0.Z();
        return;
    }

    static bridge synthetic void R(com.yunke.material.PublishIndividualMaterialActivity p0, com.yunke.common.net.request.material.PublishEventBody p1)
    {
        p0.e0(p1);
        return;
    }

    static bridge synthetic void S(com.yunke.material.PublishIndividualMaterialActivity p0)
    {
        p0.f0();
        return;
    }

    private void T()
    {
        this.finish();
        return;
    }

    private void U()
    {
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.material.PublishIndividualMaterialActivity$d(this));
        return;
    }

    private java.util.LinkedList V(java.util.List p3)
    {
        java.util.LinkedList v0_1 = new java.util.LinkedList();
        if ((p3 != null) && (!p3.isEmpty())) {
            java.util.Iterator v3_2 = p3.iterator();
            while (v3_2.hasNext()) {
                v3_2.next();
            }
            return v0_1;
        } else {
            return 0;
        }
    }

    private void W()
    {
        com.yunke.material.f1.b("发布成功");
        this.finish();
        return;
    }

    private void X()
    {
        com.yunke.common.net.d.with().S(new com.yunke.common.net.request.EmptyBody()).enqueue(new com.yunke.material.PublishIndividualMaterialActivity$a(this));
        return;
    }

    private void Y(String p1)
    {
        com.yunke.common.utils.f.a();
        com.yunke.material.f1.b(p1);
        return;
    }

    private void Z()
    {
        com.yunke.common.utils.f.a();
        this.W();
        return;
    }

    private void a0(String p3)
    {
        if (!new java.io.File(this.a).exists()) {
            new java.io.File(this.a).mkdirs();
        }
        com.yunke.material.g1.a().c(new com.yunke.material.s0(this, p3)).c(new com.yunke.material.t0(this));
        return;
    }

    private void b0()
    {
        String v1_0;
        String v0_7 = new com.yunke.common.net.request.material.PublishEventBody().type(this.i.getType());
        String v1_34 = this.w;
        int v2_1 = 0;
        if (v1_34 == null) {
            v1_0 = 0;
        } else {
            v1_0 = v1_34.getId();
        }
        String v0_4 = v0_7.groupId(v1_0);
        String v1_11 = this.j;
        if (v1_11 != null) {
            v2_1 = v1_11.getId();
        }
        String v0_5 = v0_4.id(v2_1);
        String v1_14 = com.yunke.material.PublishIndividualMaterialActivity$e.a[this.i.ordinal()];
        if (v1_14 == 1) {
            if (!android.text.TextUtils.isEmpty(this.g)) {
                v0_5.content(this.c.getText().toString().trim());
                v0_5.title(this.u.getText().toString().trim());
                v0_5.remark(this.v.getText().toString().trim());
                this.d0(v0_5, this.g, 1);
                return;
            } else {
                com.yunke.material.f1.c("请先选择封面图");
                return;
            }
        } else {
            if (v1_14 == 2) {
                if (!android.text.TextUtils.isEmpty(this.f)) {
                    this.c0(v0_5, this.f);
                    return;
                } else {
                    com.yunke.material.f1.c("请先选择视频");
                    return;
                }
            } else {
                if (v1_14 == 3) {
                    if (!android.text.TextUtils.isEmpty(this.g)) {
                        this.c0(v0_5, this.g);
                        return;
                    } else {
                        com.yunke.material.f1.c("请先选择图片");
                        return;
                    }
                } else {
                    if (v1_14 == 4) {
                        if (!android.text.TextUtils.isEmpty(this.b.getText().toString().trim())) {
                            v0_5.content(this.b.getText().toString().trim());
                            this.e0(v0_5);
                            return;
                        } else {
                            com.yunke.material.f1.c("请先填写内容");
                            return;
                        }
                    } else {
                        if (v1_14 == 5) {
                            if (!android.text.TextUtils.isEmpty(this.n)) {
                                v0_5.remark(this.o.getText().toString().trim());
                                this.c0(v0_5, this.n);
                                return;
                            } else {
                                com.yunke.material.f1.c("请先选择文件");
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    private void c0(com.yunke.common.net.request.material.PublishEventBody p2, String p3)
    {
        this.d0(p2, p3, 0);
        return;
    }

    private void d0(com.yunke.common.net.request.material.PublishEventBody p4, String p5, boolean p6)
    {
        com.yunke.material.PublishIndividualMaterialActivity$c v0_1 = new java.io.File(p5);
        retrofit2.Call v5_1 = okhttp3.MultipartBody$Part.createFormData("file", v0_1.getName(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("*/*"), v0_1));
        com.yunke.common.utils.f.c(this);
        ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), v5_1).enqueue(new com.yunke.material.PublishIndividualMaterialActivity$c(this, p6, p4));
        return;
    }

    private void e0(com.yunke.common.net.request.material.PublishEventBody p2)
    {
        this.g0();
        com.yunke.common.net.d.with().q0(p2).enqueue(new com.yunke.material.PublishIndividualMaterialActivity$b(this));
        return;
    }

    private void f0()
    {
        android.content.Intent v0_0 = this.i;
        int v3 = 0;
        int v4 = 1;
        if (v0_0 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC) {
            if (v0_0 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK) {
                if (v0_0 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO) {
                    if (v0_0 == com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE) {
                        android.content.Intent v0_23 = new android.content.Intent("android.intent.action.GET_CONTENT");
                        v0_23.setType("*/*");
                        v0_23.addCategory("android.intent.category.OPENABLE");
                        this.startActivityForResult(v0_23, com.yunke.material.PublishIndividualMaterialActivity.C);
                    }
                    return;
                } else {
                    com.luck.picture.lib.PictureSelector.create(this).openGallery(com.luck.picture.lib.config.PictureMimeType.ofVideo()).imageEngine(com.yunke.common.g.a()).maxSelectNum(v4).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(v4).previewVideo(v4).enablePreviewAudio(v4).isCamera(v4).isZoomAnim(1).enableCrop(0).compress(v3).synOrAsy(1).glideOverride(160, 160).isGif(0).freeStyleCropEnabled(1).openClickSound(0).minimumCompressSize(100).videoMaxSecond(300).recordVideoSecond(300).forResult(com.yunke.material.PublishIndividualMaterialActivity.B);
                    return;
                }
            } else {
                com.luck.picture.lib.PictureSelector.create(this).openGallery(com.luck.picture.lib.config.PictureMimeType.ofImage()).imageEngine(com.yunke.common.g.a()).maxSelectNum(v4).minSelectNum(v4).imageSpanCount(4).selectionMode(1).previewImage(v4).previewVideo(1).withAspectRatio(v4, v4).enablePreviewAudio(v4).isCamera(v4).isZoomAnim(v4).enableCrop(v4).compress(v4).synOrAsy(1).glideOverride(160, 160).isGif(v3).freeStyleCropEnabled(1).openClickSound(v3).minimumCompressSize(32).forResult(com.yunke.material.PublishIndividualMaterialActivity.A);
                return;
            }
        } else {
            com.luck.picture.lib.PictureSelector.create(this).openGallery(com.luck.picture.lib.config.PictureMimeType.ofImage()).imageEngine(com.yunke.common.g.a()).maxSelectNum(v4).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(v4).isCamera(v4).enableCrop(v3).compress(0).isGif(v3).openClickSound(v3).forResult(com.yunke.material.PublishIndividualMaterialActivity.z);
            return;
        }
    }

    private void g0()
    {
        com.yunke.common.utils.f.c(this);
        return;
    }

    public static void h0(android.app.Activity p3, com.yunke.common.net.entity.material.MaterialEntity p4)
    {
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.material.PublishIndividualMaterialActivity);
        v0_1.putExtra("type", p4.getType());
        v0_1.putExtra("entity", p4);
        p3.startActivityForResult(v0_1, 0);
        return;
    }

    public static void i0(android.app.Activity p2, int p3, String p4)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.material.PublishIndividualMaterialActivity);
        v0_1.putExtra("type", p3);
        v0_1.putExtra("link", p4);
        p2.startActivityForResult(v0_1, 0);
        return;
    }

    protected void initView()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        this.a = this.getExternalCacheDir().getAbsolutePath();
        if (this.getIntent() != null) {
            this.i = com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.getIntent().getIntExtra("type", com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType()));
            this.h = this.getIntent().getStringExtra("link");
            this.j = ((com.yunke.common.net.entity.material.MaterialEntity) this.getIntent().getSerializableExtra("entity"));
        }
        this.r = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv_title));
        this.k = ((android.widget.LinearLayout) this.findViewById(com.yunke.helper.material.R$id.ll_link_container2));
        this.b = ((android.widget.EditText) this.findViewById(com.yunke.helper.material.R$id.et_topic_main_text));
        this.c = ((android.widget.EditText) this.findViewById(com.yunke.helper.material.R$id.et_link));
        this.u = ((android.widget.EditText) this.findViewById(com.yunke.helper.material.R$id.et_link_title));
        this.v = ((android.widget.EditText) this.findViewById(com.yunke.helper.material.R$id.et_link_desc));
        this.o = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv_res_name));
        this.p = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv_res_hint));
        this.q = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv_change));
        this.s = ((android.widget.ImageView) this.findViewById(com.yunke.helper.material.R$id.iv_pic));
        this.t = ((android.widget.ImageView) this.findViewById(com.yunke.helper.material.R$id.iv_video_icon));
        this.d = ((android.widget.LinearLayout) this.findViewById(com.yunke.helper.material.R$id.ll));
        java.util.List v0_103 = ((android.widget.LinearLayout) this.findViewById(com.yunke.helper.material.R$id.ll_select_container));
        this.e = v0_103;
        v0_103.setOnClickListener(this);
        this.findViewById(com.yunke.helper.material.R$id.tv_save).setOnClickListener(this);
        this.findViewById(com.yunke.helper.material.R$id.iv_back).setOnClickListener(new com.yunke.material.u0(this));
        this.r.setText("新建素材");
        java.util.List v0_6 = this.i;
        if (v0_6 != null) {
            this.r.setText(String.format("新建%s素材", new Object[] {v0_6.getTypeName()})));
        }
        this.l = ((com.zhy.view.flowlayout.TagFlowLayout) this.findViewById(com.yunke.helper.material.R$id.gl_lable2));
        this.findViewById(com.yunke.helper.material.R$id.ll_select_group).setOnClickListener(new com.yunke.material.v0(this));
        java.util.List v0_16 = this.j;
        if ((v0_16 != null) && (!android.text.TextUtils.isEmpty(v0_16.getContent()))) {
            this.b.setText(this.j.getContent());
            this.b.setSelection(this.j.getContent().length());
        }
        java.util.List v0_22 = com.yunke.material.PublishIndividualMaterialActivity$e.a[this.i.ordinal()];
        if (v0_22 == 1) {
            this.s.setImageResource(com.yunke.helper.material.R$drawable.bg_material_default_file);
            this.o.setText("上传封面");
            this.p.setText("请上传jpg/png格式的图片");
            this.b.setVisibility(8);
            this.k.setVisibility(0);
            return;
        } else {
            if (v0_22 == 2) {
                this.s.setImageResource(com.yunke.helper.material.R$drawable.bg_material_default_video);
                this.o.setText("上传视频");
                this.p.setText("支持5分钟内视频，视频大小不超过100MB");
                this.b.setVisibility(8);
                this.e.setVisibility(0);
                java.util.List v0_34 = this.j;
                if ((v0_34 != null) && (!android.text.TextUtils.isEmpty(v0_34.getVideoUrl()))) {
                    this.f = i3.d.c(this.j.getVideoUrl());
                }
            } else {
                if (v0_22 == 3) {
                    this.s.setImageResource(com.yunke.helper.material.R$drawable.bg_material_defaul_pic);
                    this.o.setText("上传图片");
                    this.p.setText("支持上传jpg/png，图片大小不超过10M");
                    this.b.setVisibility(8);
                    this.e.setVisibility(0);
                    java.util.List v0_46 = this.j;
                    if ((v0_46 != null) && (v0_46.getPics() != null)) {
                        this.V(this.j.getPics());
                        return;
                    }
                } else {
                    if (v0_22 == 4) {
                        this.b.setVisibility(0);
                        this.e.setVisibility(8);
                        return;
                    } else {
                        if (v0_22 == 5) {
                            this.s.setImageResource(com.yunke.helper.material.R$drawable.bg_material_default_file);
                            this.o.setText("上传文件");
                            this.p.setText("文件大小不超过100M");
                            this.b.setVisibility(8);
                            this.e.setVisibility(0);
                            return;
                        }
                    }
                }
            }
            return;
        }
    }

    protected void onActivityResult(int p5, int p6, android.content.Intent p7)
    {
        super.onActivityResult(p5, p6, p7);
        if (p7 != null) {
            if (p5 != com.yunke.material.PublishIndividualMaterialActivity.z) {
                com.luck.picture.lib.entity.LocalMedia v3_1 = 0;
                if (p5 != com.yunke.material.PublishIndividualMaterialActivity.B) {
                    if (p5 != com.yunke.material.PublishIndividualMaterialActivity.A) {
                        if ((p5 == com.yunke.material.PublishIndividualMaterialActivity.C) && ((p6 == -1) && (p7.getData() != null))) {
                            this.n = com.yunke.common.utils.m.m(this, p7.getData());
                            if (android.text.TextUtils.isEmpty(this.n)) {
                                this.n = com.yunke.common.utils.m.o(this, p7.getData());
                            }
                            if (!android.text.TextUtils.isEmpty(this.n)) {
                                this.q.setVisibility(0);
                                this.o.setText(new java.io.File(this.n).getName());
                                android.widget.TextView v5_25 = this.n;
                                android.widget.TextView v5_26 = v5_25.substring((v5_25.lastIndexOf(".") + 1));
                                String v6_13 = ((Integer) com.yunke.material.card.MaterialWindowCard.r.get(v5_26));
                                if (v6_13 == null) {
                                    this.s.setImageResource(com.yunke.helper.material.R$drawable.icon_unknown);
                                    this.p.setText(String.format("%s", new Object[] {com.yunke.common.utils.m.d(new java.io.File(this.n))})));
                                } else {
                                    v5_26.toUpperCase();
                                    com.yunke.common.utils.m.d(new java.io.File(this.n));
                                    this.s.setImageResource(v6_13.intValue());
                                    this.p.setText(String.format("%s %s", new Object[] {v5_26.toUpperCase(), com.yunke.common.utils.m.d(new java.io.File(this.n))})));
                                    return;
                                }
                            }
                        }
                    } else {
                        android.widget.TextView v5_32 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p7);
                        if ((v5_32 != null) && (v5_32.size() > 0)) {
                            v3_1 = ((com.luck.picture.lib.entity.LocalMedia) v5_32.get(0));
                        }
                        if (v3_1 != null) {
                            this.a0(v3_1.getCutPath());
                            return;
                        }
                    }
                } else {
                    android.widget.TextView v5_3 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p7);
                    if ((v5_3 != null) && (v5_3.size() > 0)) {
                        v3_1 = ((com.luck.picture.lib.entity.LocalMedia) v5_3.get(0));
                    }
                    if (v3_1 != null) {
                        this.f = v3_1.getRealPath();
                        com.yunke.common.h.a().l(this, this.f, this.s);
                        this.o.setText("更换视频");
                        this.t.setVisibility(0);
                        return;
                    }
                }
            } else {
                if (p6 == -1) {
                    android.widget.TextView v5_9 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p7);
                    if ((v5_9 != null) && (v5_9.size() > 0)) {
                        com.yunke.common.utils.f.c(this);
                        this.a0(com.yunke.common.utils.z.b(this, ((com.luck.picture.lib.entity.LocalMedia) v5_9.get(0)).getPath()));
                        return;
                    }
                }
            }
        }
        return;
    }

    public void onClick(android.view.View p2)
    {
        String v2_1 = p2.getId();
        if (v2_1 != com.yunke.helper.material.R$id.ll_select_container) {
            if (v2_1 != com.yunke.helper.material.R$id.ll_link_container) {
                if (v2_1 == com.yunke.helper.material.R$id.tv_save) {
                    this.b0();
                }
                return;
            } else {
                String v2_4;
                if (!android.text.TextUtils.isEmpty(this.h)) {
                    v2_4 = this.h;
                } else {
                    v2_4 = this.j.getLinkUrl();
                }
                com.yunke.material.d.a(this, v2_4);
                return;
            }
        } else {
            this.U();
            return;
        }
    }

    protected void onDestroy()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        super.onDestroy();
        return;
    }

    public void onLableSelectedEvent(com.yunke.common.net.entity.PublishLabelGroupEntity p2)
    {
        this.w = p2;
        ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv_group)).setText(p2.getContent());
        return;
    }

    protected void refresh()
    {
        this.X();
        return;
    }

    protected int setContentId()
    {
        return com.yunke.helper.material.R$layout.activity_publish_individual_event;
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
        this.T();
        return;
    }
}
