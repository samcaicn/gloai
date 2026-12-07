package com.yunke.helper.card;
public class SearchAddFriendCard extends com.yunke.view.YunkeCard {
    private android.widget.CheckBox c;
    private android.widget.TextView d;
    private android.widget.TextView e;
    private android.widget.TextView f;

    public SearchAddFriendCard(android.view.ViewGroup p2, android.app.Activity p3)
    {
        super(2131558953, p2, p3);
        super.c = ((android.widget.CheckBox) super.itemView.findViewById(2131362044));
        super.d = ((android.widget.TextView) super.itemView.findViewById(2131365595));
        super.e = ((android.widget.TextView) super.itemView.findViewById(2131365688));
        super.f = ((android.widget.TextView) super.itemView.findViewById(2131365139));
        return;
    }

    public static synthetic void e(com.yunke.helper.card.SearchAddFriendCard p0, android.widget.CompoundButton p1, boolean p2)
    {
        ((com.yunke.common.net.entity.ClueFriendEntity) p0.a).setSelected(p2);
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.ItemSelectEvent());
        return;
    }

    public bridge synthetic void a(x2.b p1)
    {
        this.f(((com.yunke.common.net.entity.ClueFriendEntity) p1));
        return;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.g(((com.yunke.common.net.entity.ClueFriendEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.h(p1, ((com.yunke.common.net.entity.ClueFriendEntity) p2));
        return;
    }

    public void f(com.yunke.common.net.entity.ClueFriendEntity p1)
    {
        super.a(p1);
        return;
    }

    protected void g(com.yunke.common.net.entity.ClueFriendEntity p4)
    {
        try {
            com.yunke.helper.card.n v0_5 = com.yunke.common.utils.d.b(p4.getPhone());
        } catch (com.yunke.helper.card.n v0_8) {
            android.util.Log.getStackTraceString(v0_8);
            v0_5 = "";
        }
        String v1_3;
        this.d.setText(p4.getUserName());
        this.e.setText(com.yunke.common.utils.g0.a(v0_5));
        if (!android.text.TextUtils.isEmpty(p4.getRegion())) {
            v1_3 = 0;
        } else {
            v1_3 = 4;
        }
        this.f.setVisibility(v1_3);
        this.f.setText(p4.getRegion());
        this.c.setChecked(p4.isSelected());
        this.c.setOnCheckedChangeListener(new com.yunke.helper.card.n(this));
        return;
    }

    protected void h(android.view.View p1, com.yunke.common.net.entity.ClueFriendEntity p2)
    {
        return;
    }
}
