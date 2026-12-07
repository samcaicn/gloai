package com.yunke.helper.card;
public class MultiGenjinCard extends com.yunke.view.YunkeCard {
    private final android.widget.TextView c;
    private final android.widget.TextView d;
    private final android.widget.TextView e;
    private final android.widget.TextView f;
    private final android.widget.TextView g;

    public MultiGenjinCard(android.view.ViewGroup p3)
    {
        super(2131558948, p3, 0);
        super.c = ((android.widget.TextView) super.itemView.findViewById(2131365595));
        super.d = ((android.widget.TextView) super.itemView.findViewById(2131365688));
        super.e = ((android.widget.TextView) super.itemView.findViewById(2131366199));
        super.f = ((android.widget.TextView) super.itemView.findViewById(2131366194));
        super.g = ((android.widget.TextView) super.itemView.findViewById(2131365770));
        return;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.f(((com.yunke.common.net.entity.MultiGenjinEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.g(p1, ((com.yunke.common.net.entity.MultiGenjinEntity) p2));
        return;
    }

    public void e(com.yunke.common.net.entity.MultiGenjinEntity p1)
    {
        this.a(p1);
        return;
    }

    protected void f(com.yunke.common.net.entity.MultiGenjinEntity p3)
    {
        this.c.setText(p3.getUserName());
        this.d.setText(p3.getUserPhone());
        this.e.setText(p3.getWechatNickname());
        this.f.setText(p3.getWechatAlias());
        this.g.setText(p3.getRemark());
        return;
    }

    protected void g(android.view.View p1, com.yunke.common.net.entity.MultiGenjinEntity p2)
    {
        return;
    }
}
