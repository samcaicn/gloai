package com.yunke.helper.card;
public class AddressBookCard extends com.yunke.view.YunkeCard {
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.RadioButton e;
    private android.widget.RelativeLayout f;
    private int g;
    private java.util.ArrayList h;

    public AddressBookCard(android.view.ViewGroup p2, android.app.Activity p3)
    {
        super(2131558720, p2, p3);
        super.c = ((android.widget.TextView) super.itemView.findViewById(2131362879));
        super.d = ((android.widget.TextView) super.itemView.findViewById(2131364234));
        super.e = ((android.widget.RadioButton) super.itemView.findViewById(2131364291));
        super.f = ((android.widget.RelativeLayout) super.itemView.findViewById(2131363390));
        return;
    }

    static bridge synthetic android.widget.RadioButton e(com.yunke.helper.card.AddressBookCard p0)
    {
        return p0.e;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.g(((com.yunke.common.net.request.AddressBookEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.h(p1, ((com.yunke.common.net.request.AddressBookEntity) p2));
        return;
    }

    public void f(com.yunke.common.net.request.AddressBookEntity p1, int p2, java.util.ArrayList p3)
    {
        this.g = p2;
        this.h = p3;
        super.a(p1);
        return;
    }

    protected void g(com.yunke.common.net.request.AddressBookEntity p5)
    {
        p5.isFlag();
        this.d.setText(p5.getPhone());
        this.c.setText(p5.getCreateTime().substring(0, 10));
        this.e.setChecked(p5.isFlag());
        this.f.setOnClickListener(new com.yunke.helper.card.AddressBookCard$a(this, p5));
        this.e.setOnClickListener(new com.yunke.helper.card.AddressBookCard$b(this, p5));
        return;
    }

    protected void h(android.view.View p1, com.yunke.common.net.request.AddressBookEntity p2)
    {
        return;
    }

    public void onClick(android.view.View p1)
    {
        super.onClick(p1);
        return;
    }
}
