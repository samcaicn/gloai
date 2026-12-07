package com.yunke.helper.ui;
public class TakingPicturesAddActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int j = 0;
    public static final int k = 1;
    private android.widget.TextView a;
    private android.widget.TextView b;
    private android.widget.Button c;
    private android.widget.Button d;
    private com.yunke.view.TitlebarUI e;
    private android.widget.ImageView f;
    private String g;
    private String h;
    private java.util.List i;

    public TakingPicturesAddActivity()
    {
        this.i = new java.util.ArrayList();
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.TakingPicturesAddActivity p4, String p5)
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
        p4.h = top.zibin.luban.f.n(p4).p(v0_2).w(p4.g).j(p5).getAbsolutePath();
        return;
    }

    public static synthetic void K(String p0)
    {
        android.text.TextUtils.isEmpty(p0);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.TakingPicturesAddActivity p1, Void p2)
    {
        if (!android.text.TextUtils.isEmpty(p1.h)) {
            com.bumptech.glide.b.I(p1).O(p1.h).p1(p1.f);
            com.yunke.common.utils.f.c(p1);
            p1.Q(p1.h);
        }
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.TakingPicturesAddActivity p1, String p2, Void p3)
    {
        if (p1.i.size() <= 0) {
            p1.S(0);
        } else {
            com.yunke.common.net.d.with().F(p1.i).enqueue(new com.yunke.helper.ui.TakingPicturesAddActivity$2(p1));
        }
        com.yunke.helper.e.b(p2);
        return;
    }

    static bridge synthetic void N(com.yunke.helper.ui.TakingPicturesAddActivity p0, int p1)
    {
        p0.S(p1);
        return;
    }

    public static java.util.List O(java.util.List p2, String p3)
    {
        if ((p3 != null) && (p3.length() >= 11)) {
            java.util.regex.Matcher v3_1 = java.util.regex.Pattern.compile("((13[0-9])|(14[5|7])|(15([0-3]|[5-9]))|(17[013678])|(18[0,5-9]))\\d{8}").matcher(p3.replaceAll("[\r\n]", ""));
            while (v3_1.find()) {
                v3_1.group();
                p2.add(new com.yunke.common.net.request.AddPhoneBody().setPhone(v3_1.group()));
            }
        }
        return p2;
    }

    private void P()
    {
        int v1_0 = 1;
        com.luck.picture.lib.PictureSelector.create(this).openGallery(com.luck.picture.lib.config.PictureMimeType.ofImage()).imageEngine(com.yunke.common.g.a()).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(v1_0).previewImage(v1_0).previewVideo(v1_0).withAspectRatio(5, 2).enablePreviewAudio(v1_0).isCamera(1).isZoomAnim(1).enableCrop(1).compress(1).synOrAsy(1).glideOverride(160, 160).isGif(0).freeStyleCropEnabled(1).openClickSound(0).minimumCompressSize(32).forResult(1);
        return;
    }

    private void Q(String p3)
    {
        com.yunke.material.g1.a().c(new com.yunke.helper.ui.w6(p3)).c(new com.yunke.helper.ui.x6(this, p3));
        return;
    }

    private void R(String p3)
    {
        if (!new java.io.File(this.g).exists()) {
            new java.io.File(this.g).mkdirs();
        }
        com.yunke.material.g1.a().c(new com.yunke.helper.ui.u6(this, p3)).c(new com.yunke.helper.ui.v6(this));
        return;
    }

    private void S(int p3)
    {
        android.app.AlertDialog v3_1;
        com.yunke.common.utils.f.a();
        if (p3 <= null) {
            v3_1 = "暂未发现新的手机号码";
        } else {
            com.yunke.helper.ui.TakingPicturesAddActivity$1 v0_6 = new StringBuilder();
            v0_6.append("系统识别到了");
            v0_6.append(p3);
            v0_6.append("个号码，已经帮您保存在通讯录!");
            v3_1 = v0_6.toString();
        }
        new android.app.AlertDialog$Builder(this).setTitle("提示").setMessage(v3_1).setPositiveButton("确定", new com.yunke.helper.ui.TakingPicturesAddActivity$1(this)).create().show();
        return;
    }

    protected void initView()
    {
        String v0_14 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.e = v0_14;
        v0_14.a(this, "拍照加好友");
        this.a = ((android.widget.TextView) this.findViewById(2131361891));
        this.b = ((android.widget.TextView) this.findViewById(2131366220));
        this.c = ((android.widget.Button) this.findViewById(2131361953));
        this.d = ((android.widget.Button) this.findViewById(2131361954));
        this.f = ((android.widget.ImageView) this.findViewById(2131363351));
        this.a.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.g = this.getExternalCacheDir().getAbsolutePath();
        return;
    }

    protected void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        super.onActivityResult(p2, p3, p4);
        if ((p3 == -1) && ((p2 == null) || (p2 == 1))) {
            String v2_1;
            String v2_4 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p4);
            if ((v2_4 == null) || (v2_4.size() <= 0)) {
                v2_1 = 0;
            } else {
                v2_1 = ((com.luck.picture.lib.entity.LocalMedia) v2_4.get(0));
            }
            if (v2_1 != null) {
                this.R(v2_1.getCutPath());
            }
        }
        return;
    }

    public void onClick(android.view.View p1)
    {
        switch (p1.getId()) {
            case 2131361953:
                com.yunke.helper.e.c(this, 0);
                return;
            case 2131361954:
                this.P();
                return;
            default:
                return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558670;
    }
}
