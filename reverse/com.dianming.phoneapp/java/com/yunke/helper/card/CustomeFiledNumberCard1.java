package com.yunke.helper.card;
public class CustomeFiledNumberCard1 extends com.yunke.helper.card.CustomeFiledCard {
    private android.widget.TextView d;
    private android.widget.EditText e;
    private android.text.TextWatcher f;

    public CustomeFiledNumberCard1(android.view.ViewGroup p2, android.content.Context p3)
    {
        super(2131558938, p2, p3);
        super.d = ((android.widget.TextView) super.itemView.findViewById(2131365437));
        super.e = ((android.widget.EditText) super.itemView.findViewById(2131363119));
        return;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.f(((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.g(p1, ((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) p2));
        return;
    }

    protected void f(com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p5)
    {
        this.e(this.e);
        String v0_2 = this.f;
        if (v0_2 != null) {
            this.e.removeTextChangedListener(v0_2);
        }
        String v0_1;
        String v0_7 = new StringBuilder();
        if (p5.getValues() == null) {
            v0_1 = "";
        } else {
            int v1_1 = p5.getValues().iterator();
            while (v1_1.hasNext()) {
                v0_7.append(((String) v1_1.next()));
                v0_7.append(",");
            }
            if (!v0_7.toString().endsWith(",")) {
                v0_1 = v0_7.toString();
            } else {
                v0_1 = v0_7.substring(0, (v0_7.length() - 1));
            }
        }
        this.e.setText(v0_1);
        this.d.setText(String.format("%s", new Object[] {p5.getShowName()})));
        String v0_5 = new com.yunke.helper.card.CustomeFiledNumberCard1$a(this, p5);
        this.f = v0_5;
        this.e.addTextChangedListener(v0_5);
        return;
    }

    protected void g(android.view.View p1, com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p2)
    {
        return;
    }
}
