package com.yunke.helper.card;
public class CustomeFiledTextCard1 extends com.yunke.helper.card.CustomeFiledCard {
    public static final String i = "key_to_qixin_2017!";
    private android.widget.TextView d;
    private android.widget.EditText e;
    private androidx.recyclerview.widget.RecyclerView f;
    private android.text.TextWatcher g;
    private com.yunke.view.BaseRecyclerAdapter h;

    public CustomeFiledTextCard1(android.view.ViewGroup p2, android.content.Context p3)
    {
        super(2131558942, p2, p3);
        super.d = ((android.widget.TextView) super.itemView.findViewById(2131365437));
        super.e = ((android.widget.EditText) super.itemView.findViewById(2131363119));
        super.f = ((androidx.recyclerview.widget.RecyclerView) super.itemView.findViewById(2131363936));
        return;
    }

    static bridge synthetic com.yunke.view.BaseRecyclerAdapter f(com.yunke.helper.card.CustomeFiledTextCard1 p0)
    {
        return p0.h;
    }

    static bridge synthetic void g(com.yunke.helper.card.CustomeFiledTextCard1 p0, String p1)
    {
        p0.j(p1);
        return;
    }

    private void j(String p4)
    {
        try {
            retrofit2.Call v4_1 = java.net.URLEncoder.encode(p4, "UTF-8");
        } catch (java.io.UnsupportedEncodingException) {
            v4_1 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            com.yunke.helper.card.CustomeFiledTextCard1$c v0_8 = new StringBuilder();
            com.yunke.common.net.g v1_0 = new StringBuilder();
            v1_0.append("key_to_qixin_2017!");
            v1_0.append(v4_1);
            v0_8.append(com.yunke.common.utils.r.a(v1_0.toString()).toLowerCase());
            v0_8.append("key_to_qixin_2017!");
            com.yunke.common.net.d.with().L(new com.yunke.common.net.request.QueryCompanyNameBody().keyword(v4_1).security(com.yunke.common.utils.r.a(v0_8.toString()).toLowerCase())).enqueue(new com.yunke.helper.card.CustomeFiledTextCard1$c(this));
        }
        return;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.h(((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.i(p1, ((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) p2));
        return;
    }

    protected void h(com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p7)
    {
        this.e(this.e);
        String v0_6 = this.g;
        if (v0_6 != null) {
            this.e.removeTextChangedListener(v0_6);
        }
        if (!"company".equals(p7.getFieldCode())) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
        }
        String v0_7;
        String v0_5 = new StringBuilder();
        if (p7.getValues() == null) {
            v0_7 = "";
        } else {
            int v2_3 = p7.getValues().iterator();
            while (v2_3.hasNext()) {
                v0_5.append(((String) v2_3.next()));
                v0_5.append(",");
            }
            if (!v0_5.toString().endsWith(",")) {
                v0_7 = v0_5.toString();
            } else {
                v0_7 = v0_5.substring(0, (v0_5.length() - 1));
            }
        }
        this.e.setText(v0_7);
        this.d.setText(String.format("%s", new Object[] {p7.getShowName()})));
        this.h = new com.yunke.helper.card.CustomeFiledTextCard1$a(this, this.b);
        this.f.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.b));
        String v0_13 = new com.yunke.view.DividerLine(1);
        v0_13.b(1);
        v0_13.a(-2236963);
        this.f.addItemDecoration(v0_13);
        this.f.setAdapter(this.h);
        String v0_17 = new com.yunke.helper.card.CustomeFiledTextCard1$b(this, p7);
        this.g = v0_17;
        this.e.addTextChangedListener(v0_17);
        return;
    }

    protected void i(android.view.View p1, com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p2)
    {
        return;
    }
}
