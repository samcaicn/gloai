package com.yunke.helper.card;
public class SimpleTextCard extends com.yunke.view.YunkeCard {
    private final android.widget.TextView c;

    public SimpleTextCard(android.view.ViewGroup p2, android.app.Activity p3)
    {
        super(2131558730, p2, p3);
        super.c = ((android.widget.TextView) super.itemView.findViewById(2131365595));
        return;
    }

    private void g(String p4)
    {
        try {
            retrofit2.Call v4_1 = java.net.URLEncoder.encode(p4, "UTF-8");
        } catch (java.io.UnsupportedEncodingException) {
            v4_1 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            com.yunke.helper.card.SimpleTextCard$a v0_8 = new StringBuilder();
            com.yunke.common.net.g v1_0 = new StringBuilder();
            v1_0.append("key_to_qixin_2017!");
            v1_0.append(v4_1);
            v0_8.append(com.yunke.common.utils.r.a(v1_0.toString()).toLowerCase());
            v0_8.append("key_to_qixin_2017!");
            com.yunke.common.net.d.with().K0(new com.yunke.common.net.request.QueryCompanyNameBody().keyword(v4_1).security(com.yunke.common.utils.r.a(v0_8.toString()).toLowerCase())).enqueue(new com.yunke.helper.card.SimpleTextCard$a(this));
        }
        return;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.e(((com.yunke.common.net.entity.QueryCompanyListItemEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.f(p1, ((com.yunke.common.net.entity.QueryCompanyListItemEntity) p2));
        return;
    }

    protected void e(com.yunke.common.net.entity.QueryCompanyListItemEntity p2)
    {
        this.c.setText(p2.getName());
        return;
    }

    protected void f(android.view.View p1, com.yunke.common.net.entity.QueryCompanyListItemEntity p2)
    {
        this.g(p2.getName());
        return;
    }
}
