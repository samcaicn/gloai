package com.yunke.helper.ui;
public class ApplyObtainCashActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener, android.text.TextWatcher {
    private static final float j = 16880;
    private com.yunke.view.TitlebarUI a;
    private android.widget.EditText b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.Button e;
    private float f;
    private android.widget.ImageView g;
    private android.widget.TextView h;
    private com.yunke.common.net.entity.WxUserInfoEntity i;

    public ApplyObtainCashActivity()
    {
        return;
    }

    static bridge synthetic float J(com.yunke.helper.ui.ApplyObtainCashActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic android.widget.TextView K(com.yunke.helper.ui.ApplyObtainCashActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic void L(com.yunke.helper.ui.ApplyObtainCashActivity p0, float p1)
    {
        p0.f = p1;
        return;
    }

    private String M()
    {
        return com.yunke.common.i.c().o();
    }

    private void N()
    {
        this.R(0);
        return;
    }

    private void O()
    {
        android.widget.TextView v0_5 = com.yunke.common.utils.b0.h("key_wechat_auth_user_info", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            this.i = ((com.yunke.common.net.entity.WxUserInfoEntity) new com.google.gson.Gson().fromJson(v0_5, com.yunke.common.net.entity.WxUserInfoEntity));
            com.yunke.common.h.a().i(this, this.i.getHeadimgurl(), this.g);
            this.h.setText(this.i.getNickname());
        }
        return;
    }

    private void P()
    {
        com.yunke.common.net.d.witchNewWxz().Z1().enqueue(new com.yunke.helper.ui.ApplyObtainCashActivity$1(this));
        return;
    }

    public static void Q(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.ApplyObtainCashActivity));
        return;
    }

    private void R(float p10)
    {
        int v2 = 0;
        if (p10 <= this.f) {
            this.c.setEnabled(1);
            android.content.res.Resources v4_0 = new StringBuilder();
            v4_0.append("可用余额 ");
            v4_0.append(this.f);
            v4_0.append(" 元    最低提现");
            v4_0.append(1106247680);
            v4_0.append("元");
            android.widget.Button v0_2 = new android.text.SpannableString(v4_0.toString());
            v0_2.setSpan(new android.text.style.ForegroundColorSpan(this.getResources().getColor(2131099862, 0)), v0_2.toString().indexOf(String.valueOf(this.f)), (v0_2.toString().indexOf(String.valueOf(this.f)) + String.valueOf(this.f).length()), 17);
            this.c.setText(v0_2);
            this.c.setTextColor(this.getResources().getColor(2131099986, 0));
            if (p10 >= 1106247680) {
                v2 = 1;
            }
            this.e.setEnabled(v2);
            return;
        } else {
            this.c.setEnabled(0);
            this.c.setText("金额已超过可提现余额");
            this.c.setTextColor(this.getResources().getColor(2131099861, 0));
            this.e.setEnabled(0);
            return;
        }
    }

    private void S()
    {
        com.yunke.helper.vip.c.h(this);
        return;
    }

    public void afterTextChanged(android.text.Editable p1)
    {
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    protected void initView()
    {
        int v0_3;
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        this.f = 0;
        this.P();
        android.widget.TextView v1_26 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.a = v1_26;
        v1_26.a(this, "余额提现");
        this.b = ((android.widget.EditText) this.findViewById(2131363091));
        this.c = ((android.widget.TextView) this.findViewById(2131365553));
        this.d = ((android.widget.TextView) this.findViewById(2131365052));
        this.h = ((android.widget.TextView) this.findViewById(2131366151));
        this.e = ((android.widget.Button) this.findViewById(2131361972));
        this.g = ((android.widget.ImageView) this.findViewById(2131363833));
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.b.addTextChangedListener(this);
        this.findViewById(2131363934).setOnClickListener(this);
        if (this.f <= 0) {
            v0_3 = 4;
        } else {
            v0_3 = 0;
        }
        this.d.setVisibility(v0_3);
        this.N();
        this.O();
        return;
    }

    public void onClick(android.view.View p4)
    {
        retrofit2.Call v4_1 = p4.getId();
        if (v4_1 == 2131361972) {
            retrofit2.Call v4_4 = this.i;
            if ((v4_4 == null) || (android.text.TextUtils.isEmpty(v4_4.getOpenid()))) {
                com.yunke.helper.util.f.a("请先绑定要提现的微信");
                return;
            } else {
                com.yunke.common.utils.f.c(this);
                com.yunke.common.net.d.witchNewWxz().L0(new com.yunke.common.net.request.ObtainCashBody().appId(this.M()).openId(this.i.getOpenid()).amount(((long) (Float.valueOf(this.b.getText().toString().trim()).floatValue() * 1120403456)))).enqueue(new com.yunke.helper.ui.ApplyObtainCashActivity$2(this));
                return;
            }
        } else {
            if (v4_1 == 2131363934) {
                this.S();
                return;
            } else {
                if (v4_1 == 2131365052) {
                    this.b.setText(String.valueOf(this.f));
                    this.b.setSelection(String.valueOf(this.f).length());
                    return;
                } else {
                    return;
                }
            }
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public void onTextChanged(CharSequence p4, int p5, int p6, int p7)
    {
        if ((p4.toString().contains(".")) && (((p4.length() - 1) - p4.toString().indexOf(".")) > 2)) {
            p4 = p4.toString().subSequence(0, (p4.toString().indexOf(".") + 3));
            this.b.setText(p4);
            this.b.setSelection(p4.length());
        }
        if (p4.toString().trim().equals(".")) {
            float v5_12 = new StringBuilder();
            v5_12.append("0");
            v5_12.append(p4);
            p4 = v5_12.toString();
            this.b.setText(p4);
            this.b.setSelection(2);
        }
        if ((p4.toString().startsWith("0")) && ((p4.toString().trim().length() > 1) && (p4.toString().charAt(1) != 46))) {
            this.b.setText(p4.subSequence(0, 1));
            this.b.setSelection(1);
        }
        float v4_9 = this.b.getText().toString().trim();
        if ((!android.text.TextUtils.isEmpty(v4_9)) && (!v4_9.endsWith("."))) {
            float v4_11 = Float.valueOf(v4_9).floatValue();
            if (v4_11 > 0) {
                this.R(v4_11);
                return;
            }
        }
        this.N();
        return;
    }

    public void onWechatAuthSuccess(com.yunke.helper.event.OnObtainWechatUserSuccessEvent p1)
    {
        this.O();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558504;
    }
}
