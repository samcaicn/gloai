package com.yunke.helper.ui;
public class VideoWatermarkSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private static String i = "1ff8b6d9f8e48f80ab4dc7ba55355f83";
    private static String j = "69a933256d7d6409";
    private android.widget.EditText a;
    private android.widget.TextView b;
    private android.widget.GridView c;
    private com.yunke.helper.ui.VideoWatermarkAdapter d;
    private android.widget.LinearLayout e;
    private android.widget.Button f;
    private String g;
    private int h;

    static VideoWatermarkSettingActivity()
    {
        return;
    }

    public VideoWatermarkSettingActivity()
    {
        return;
    }

    static bridge synthetic android.widget.LinearLayout J(com.yunke.helper.ui.VideoWatermarkSettingActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic String K(com.yunke.helper.ui.VideoWatermarkSettingActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic void L(com.yunke.helper.ui.VideoWatermarkSettingActivity p0, int p1)
    {
        p0.h = p1;
        return;
    }

    static bridge synthetic void M(com.yunke.helper.ui.VideoWatermarkSettingActivity p0, String p1)
    {
        p0.g = p1;
        return;
    }

    static bridge synthetic void N()
    {
        com.yunke.helper.ui.VideoWatermarkSettingActivity.R();
        return;
    }

    private void O(String p5, int p6)
    {
        com.yunke.common.utils.f.c(this);
        com.yunke.helper.ui.VideoWatermarkSettingActivity$2 v0_4 = Long.valueOf(System.currentTimeMillis());
        String v1_3 = new StringBuilder();
        v1_3.append(p5);
        v1_3.append(v0_4);
        v1_3.append(com.yunke.helper.ui.VideoWatermarkSettingActivity.i);
        com.yunke.common.net.d.with().d0(p5, String.valueOf(v0_4), com.yunke.common.utils.r.a(v1_3.toString()), com.yunke.helper.ui.VideoWatermarkSettingActivity.j).enqueue(new com.yunke.helper.ui.VideoWatermarkSettingActivity$2(this, p6));
        return;
    }

    private void Q()
    {
        return;
    }

    private static void R()
    {
        com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(57).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setUse("1")).enqueue(new com.yunke.helper.ui.VideoWatermarkSettingActivity$3());
        return;
    }

    public void P(String p1)
    {
        return;
    }

    protected void initView()
    {
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "提取视频");
        this.a = ((android.widget.EditText) this.findViewById(2131362945));
        this.b = ((android.widget.TextView) this.findViewById(2131363241));
        this.e = ((android.widget.LinearLayout) this.findViewById(2131364026));
        this.f = ((android.widget.Button) this.findViewById(2131361952));
        this.e.setVisibility(8);
        this.b.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.c = ((android.widget.GridView) this.findViewById(2131363255));
        retrofit2.Call v0_19 = new com.yunke.helper.ui.VideoWatermarkAdapter(this);
        this.d = v0_19;
        this.c.setAdapter(v0_19);
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(57).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.VideoWatermarkSettingActivity$1(this));
        }
        return;
    }

    public void onClick(android.view.View p3)
    {
        if ((p3.getId() == 2131363241) && (com.yunke.helper.f0.a())) {
            if (!com.yunke.common.utils.b0.n()) {
                com.yunke.helper.r0 v3_2 = this.h;
                if (v3_2 != 1) {
                    if (v3_2 != 2) {
                        if (v3_2 != null) {
                            return;
                        } else {
                            new com.yunke.helper.r0(this).show();
                            return;
                        }
                    } else {
                        new com.yunke.helper.s0(this, 0, 57).show();
                        return;
                    }
                }
            }
            if (android.text.TextUtils.isEmpty(this.a.getText().toString().trim())) {
                com.yunke.helper.util.f.a("请输入地址");
            } else {
                int v0_3;
                com.yunke.helper.r0 v3_12 = this.a.getText().toString().trim();
                if (!com.yunke.common.utils.b0.n()) {
                    v0_3 = this.h;
                } else {
                    v0_3 = 3;
                }
                this.O(v3_12, v0_3);
                return;
            }
        }
        return;
    }

    protected void onDestroy()
    {
        this.Q();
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
        return 2131558693;
    }
}
