package com.yunke.helper.card;
public class SaleProgressCard extends com.yunke.view.YunkeCard {
    private final android.widget.TextView c;
    private final android.widget.ImageView d;

    public SaleProgressCard(android.view.ViewGroup p3)
    {
        super(2131558952, p3, 0);
        super.c = ((android.widget.TextView) super.itemView.findViewById(2131365595));
        super.d = ((android.widget.ImageView) super.itemView.findViewById(2131363478));
        return;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.f(((com.yunke.common.net.entity.SaleProgressEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.g(p1, ((com.yunke.common.net.entity.SaleProgressEntity) p2));
        return;
    }

    public void e(com.yunke.common.net.entity.SaleProgressEntity p1)
    {
        this.a(p1);
        return;
    }

    protected void f(com.yunke.common.net.entity.SaleProgressEntity p3)
    {
        int v3_2;
        this.c.setSelected(p3.isChecked());
        this.c.setText(p3.getName());
        if (!p3.isChecked()) {
            v3_2 = 8;
        } else {
            v3_2 = 0;
        }
        this.d.setVisibility(v3_2);
        return;
    }

    protected void g(android.view.View p3, com.yunke.common.net.entity.SaleProgressEntity p4)
    {
        com.yunke.common.net.d.with().Q0(new com.yunke.common.net.request.EditSaleProgressBody().customerId(p4.getCustomerId()).progresses(String.valueOf(p4.getId()))).enqueue(new com.yunke.helper.card.SaleProgressCard$a(this, p4));
        return;
    }
}
