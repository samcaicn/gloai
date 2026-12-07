package com.yunke.helper.card;
public class RecoverFriendCard extends com.yunke.view.YunkeCard {
    private android.widget.CheckBox c;
    private android.widget.TextView d;
    private android.widget.TextView e;
    private android.widget.TextView f;

    public RecoverFriendCard(android.view.ViewGroup p2, android.app.Activity p3)
    {
        super(2131558951, p2, p3);
        super.c = ((android.widget.CheckBox) super.itemView.findViewById(2131362073));
        super.d = ((android.widget.TextView) super.itemView.findViewById(2131365595));
        super.e = ((android.widget.TextView) super.itemView.findViewById(2131366162));
        super.f = ((android.widget.TextView) super.itemView.findViewById(2131365624));
        return;
    }

    static bridge synthetic android.widget.CheckBox e(com.yunke.helper.card.RecoverFriendCard p0)
    {
        return p0.c;
    }

    public bridge synthetic void a(x2.b p1)
    {
        this.f(((com.yunke.common.net.entity.RecoverFriendListEntity) p1));
        return;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.g(((com.yunke.common.net.entity.RecoverFriendListEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.h(p1, ((com.yunke.common.net.entity.RecoverFriendListEntity) p2));
        return;
    }

    public void f(com.yunke.common.net.entity.RecoverFriendListEntity p1)
    {
        super.a(p1);
        return;
    }

    protected void g(com.yunke.common.net.entity.RecoverFriendListEntity p3)
    {
        this.c.setChecked(p3.isSelect());
        this.d.setText(p3.getCustomerWechatNickname());
        this.e.setText(p3.getCustomerWechatAlias());
        this.f.setText(p3.getCustomerWechatRemark());
        this.c.setOnClickListener(new com.yunke.helper.card.RecoverFriendCard$a(this, p3));
        return;
    }

    protected void h(android.view.View p1, com.yunke.common.net.entity.RecoverFriendListEntity p2)
    {
        return;
    }
}
