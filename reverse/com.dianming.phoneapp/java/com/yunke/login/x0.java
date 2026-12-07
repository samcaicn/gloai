package com.yunke.login;
public class x0 extends android.app.Dialog implements android.view.View$OnClickListener {
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 4;
    public int a;
    private android.content.Context b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.Button e;
    private android.widget.LinearLayout f;
    private android.widget.LinearLayout g;
    private int h;
    private android.widget.TextView i;
    private android.widget.TextView j;
    com.yunke.login.x0$a k;

    public x0(android.content.Context p2, int p3, com.yunke.login.x0$a p4)
    {
        super(p2, com.yunke.login.R$style.FullHeightDialog);
        super.a = 1;
        super.b = p2;
        super.h = p3;
        super.k = p4;
        return;
    }

    private void a()
    {
        this.i = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.dialog_title));
        this.j = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.dialog_content));
        this.c = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.dialog_confirm));
        this.d = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.dialog_cancel));
        this.e = ((android.widget.Button) this.findViewById(com.yunke.login.R$id.update_version));
        this.g = ((android.widget.LinearLayout) this.findViewById(com.yunke.login.R$id.one_button));
        this.f = ((android.widget.LinearLayout) this.findViewById(com.yunke.login.R$id.two_button));
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        android.widget.TextView v0_21 = this.h;
        if (v0_21 == 1) {
            this.i.setText("平台将以电话的形式告知您验证码");
            this.j.setText("电话开头025，请您放心接听");
            this.c.setText("确定");
            return;
        } else {
            if (v0_21 == 2) {
                this.g.setVisibility(8);
                this.f.setVisibility(0);
                this.i.setText("该手机号码尚未注册");
                this.j.setText("是否去注册该手机号码");
                this.c.setText("去注册");
                return;
            } else {
                if (v0_21 == 3) {
                    this.g.setVisibility(8);
                    this.f.setVisibility(0);
                    this.i.setText("提示信息");
                    this.j.setText("更新描述");
                    this.c.setText("确定");
                    return;
                } else {
                    if (v0_21 == 4) {
                        this.g.setVisibility(0);
                        this.f.setVisibility(8);
                        this.i.setText("提示信息");
                        this.j.setText("更新描述");
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public void b(String p3)
    {
        android.widget.TextView v0_0 = this.h;
        if ((v0_0 != 4) && (v0_0 != 3)) {
            this.j.setText(p3);
            return;
        } else {
            this.j.setText(android.text.Html.fromHtml(p3));
            return;
        }
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.login.x0$a v3_1 = p3.getId();
        if (v3_1 != com.yunke.login.R$id.dialog_confirm) {
            if (v3_1 != com.yunke.login.R$id.dialog_cancel) {
                if (v3_1 == com.yunke.login.R$id.update_version) {
                    this.k.B(this.h, 0);
                }
                return;
            } else {
                this.k.q(this.h);
                this.dismiss();
                return;
            }
        } else {
            this.dismiss();
            this.k.B(this.h, 0);
            return;
        }
    }

    protected void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.setContentView(com.yunke.login.R$layout.dialog_view);
        this.a();
        return;
    }
}
