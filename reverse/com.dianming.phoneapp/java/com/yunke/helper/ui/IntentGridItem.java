package com.yunke.helper.ui;
public class IntentGridItem extends android.widget.FrameLayout implements android.view.View$OnClickListener {
    private android.app.Activity a;
    private com.yunke.helper.ui.ActivityIntentEntity b;
    private android.widget.TextView c;
    private android.widget.ImageView d;
    private android.widget.ImageView e;

    public IntentGridItem(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public IntentGridItem(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public IntentGridItem(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.c();
        return;
    }

    public IntentGridItem(com.yunke.helper.ui.ActivityIntentEntity p1, android.app.Activity p2)
    {
        this(p2);
        this.b = p1;
        this.a = p2;
        if (!android.text.TextUtils.isEmpty(p1.c())) {
            this.c.setText(this.b.c());
            this.d.setImageResource(this.b.b());
            this.setOnClickListener(this);
        }
        if (this.b.o() != 0) {
            this.e.setVisibility(0);
            this.e.setImageResource(this.b.o());
        }
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.IntentGridItem p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.helper.ui.BrowserUtil.d(p0.a);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.IntentGridItem p1, android.content.DialogInterface p2, int p3)
    {
        p1.a.startActivity(new android.content.Intent(p1.a, com.yunke.helper.ui.web.PayVipWebView));
        return;
    }

    private void c()
    {
        android.view.LayoutInflater.from(this.getContext()).inflate(2131559634, this);
        this.c = ((android.widget.TextView) this.findViewById(2131365595));
        this.d = ((android.widget.ImageView) this.findViewById(2131363583));
        this.e = ((android.widget.ImageView) this.findViewById(2131363650));
        return;
    }

    public boolean d()
    {
        int v0_4 = com.yunke.common.utils.b0.h("key_vip_info", "");
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            int v0_2 = ((com.yunke.common.net.entity.VipInfoEntity) new com.google.gson.Gson().fromJson(v0_4, com.yunke.common.net.entity.VipInfoEntity));
            if ("1".equals(v0_2.getIsVip())) {
                if (!android.text.TextUtils.isEmpty(v0_2.getVipType())) {
                    if ((v0_2.getMemberType() != null) && (v0_2.getMemberType().getType() == 2)) {
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
        }
        return 0;
    }

    public void onClick(android.view.View p4)
    {
        if ((!this.b.j()) || (com.yunke.common.utils.b0.n())) {
            if ((!this.b.i()) || (this.d())) {
                if (this.b.g() == null) {
                    if (this.b.d() != null) {
                        this.b.d().run();
                    }
                    return;
                } else {
                    this.a.startActivity(new android.content.Intent(this.a, this.b.g()));
                    return;
                }
            } else {
                this.a.startActivity(new android.content.Intent(this.a, com.yunke.helper.ui.web.PayVipWebView));
                return;
            }
        } else {
            new androidx.appcompat.app.AlertDialog$Builder(this.a).setTitle("会员特权").setMessage("开通会员才有全功能使用特权，如需使用，请先开通会员。").setPositiveButton("开通会员", new com.yunke.helper.ui.o4(this)).setNegativeButton("了解会员特权", new com.yunke.helper.ui.p4(this)).show();
            return;
        }
    }
}
