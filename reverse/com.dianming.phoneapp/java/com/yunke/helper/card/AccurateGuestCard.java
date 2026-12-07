package com.yunke.helper.card;
public class AccurateGuestCard extends com.yunke.view.YunkeCard {
    private android.widget.TextView c;
    private android.widget.TextView d;
    private com.yunke.common.widget.CircleImageView e;
    private android.widget.CheckBox f;

    public AccurateGuestCard(android.view.ViewGroup p2, android.app.Activity p3)
    {
        super(2131558934, p2, p3);
        super.c = ((android.widget.TextView) super.itemView.findViewById(2131364149));
        super.d = ((android.widget.TextView) super.itemView.findViewById(2131364097));
        super.e = ((com.yunke.common.widget.CircleImageView) super.itemView.findViewById(2131362175));
        super.f = ((android.widget.CheckBox) super.itemView.findViewById(2131363351));
        return;
    }

    public bridge synthetic void a(x2.b p1)
    {
        this.e(((com.yunke.common.net.entity.GuestEntity) p1));
        return;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.f(((com.yunke.common.net.entity.GuestEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.g(p1, ((com.yunke.common.net.entity.GuestEntity) p2));
        return;
    }

    public void e(com.yunke.common.net.entity.GuestEntity p1)
    {
        super.a(p1);
        return;
    }

    protected void f(com.yunke.common.net.entity.GuestEntity p5)
    {
        try {
            android.widget.CheckBox v0_5 = com.yunke.common.utils.d.b(p5.getWxcode());
        } catch (android.widget.CheckBox v0_6) {
            android.util.Log.getStackTraceString(v0_6);
            v0_5 = "";
        }
        this.f.setChecked(p5.isSelected());
        this.c.setText(com.yunke.common.utils.g0.a(v0_5));
        this.d.setText(p5.getIntroduce());
        com.yunke.common.h.a().i(this.b, p5.getHeadurl(), this.e);
        this.f.setOnClickListener(new com.yunke.helper.card.AccurateGuestCard$a(this, p5));
        return;
    }

    protected void g(android.view.View p1, com.yunke.common.net.entity.GuestEntity p2)
    {
        return;
    }
}
