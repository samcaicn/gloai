package com.yunke.helper.card;
public class ObtainCashCard extends com.yunke.view.YunkeCard {
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.TextView e;

    public ObtainCashCard(android.view.ViewGroup p2, android.app.Activity p3)
    {
        super(2131558949, p2, p3);
        super.c = ((android.widget.TextView) super.itemView.findViewById(2131365549));
        super.d = ((android.widget.TextView) super.itemView.findViewById(2131365944));
        super.e = ((android.widget.TextView) super.itemView.findViewById(2131365267));
        return;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.e(((com.yunke.common.net.entity.ObtainCashEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.f(p1, ((com.yunke.common.net.entity.ObtainCashEntity) p2));
        return;
    }

    protected void e(com.yunke.common.net.entity.ObtainCashEntity p4)
    {
        this.c.setText(String.format("%s元", new Object[] {Float.valueOf((((float) p4.getAmount()) / 1120403456))})));
        this.e.setText(p4.getCreatedTime());
        String v4_1 = p4.getPayStatus();
        v4_1.getClass();
        android.widget.TextView v0_2 = -1;
        switch (v4_1.hashCode()) {
            case 48:
                if (v4_1.equals("0")) {
                    v0_2 = 0;
                } else {
                }
                break;
            case 49:
                if (v4_1.equals("1")) {
                    v0_2 = 1;
                } else {
                }
                break;
            case 50:
                if (v4_1.equals("2")) {
                    v0_2 = 2;
                } else {
                }
                break;
            default:
        }
        String v4_5;
        switch (v0_2) {
            case 0:
                v4_5 = "提现中";
                break;
            case 1:
                v4_5 = "已到账";
                break;
            case 2:
                v4_5 = "提现失败";
                break;
            default:
                v4_5 = "-";
        }
        this.d.setText(v4_5);
        return;
    }

    protected void f(android.view.View p1, com.yunke.common.net.entity.ObtainCashEntity p2)
    {
        return;
    }
}
