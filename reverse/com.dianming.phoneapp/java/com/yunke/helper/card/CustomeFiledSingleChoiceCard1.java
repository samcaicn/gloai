package com.yunke.helper.card;
public class CustomeFiledSingleChoiceCard1 extends com.yunke.helper.card.CustomeFiledCard {
    private android.widget.LinearLayout d;
    private android.widget.LinearLayout e;
    private android.widget.TextView f;
    private android.widget.TextView g;
    private android.widget.ImageView h;
    private com.zhy.view.flowlayout.TagFlowLayout i;
    private android.text.TextWatcher j;
    private com.zhy.view.flowlayout.b k;

    public CustomeFiledSingleChoiceCard1(android.view.ViewGroup p2, android.content.Context p3)
    {
        super(2131558940, p2, p3);
        super.f = ((android.widget.TextView) super.itemView.findViewById(2131365437));
        super.g = ((android.widget.TextView) super.itemView.findViewById(2131366113));
        super.h = ((android.widget.ImageView) super.itemView.findViewById(2131363450));
        super.i = ((com.zhy.view.flowlayout.TagFlowLayout) super.itemView.findViewById(2131363210));
        super.e = ((android.widget.LinearLayout) super.itemView.findViewById(2131364025));
        super.d = ((android.widget.LinearLayout) super.itemView.findViewById(2131364003));
        return;
    }

    public static synthetic void f(com.yunke.helper.card.CustomeFiledSingleChoiceCard1 p5, java.util.List p6, java.util.Set p7)
    {
        p5.getClass();
        StringBuilder v0_1 = new StringBuilder();
        int v7_2 = p7.iterator();
        while (v7_2.hasNext()) {
            String v1_1 = ((Integer) v7_2.next());
            if ((p6 != null) && ((v1_1.intValue() < p6.size()) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.YunkeContactInfoEntity$OptinBean) p6.get(v1_1.intValue())).getOptionName())))) {
                v0_1.append(((com.yunke.common.net.entity.YunkeContactInfoEntity$OptinBean) p6.get(v1_1.intValue())).getOptionName());
                v0_1.append(",");
            }
        }
        if (!v0_1.toString().endsWith(",")) {
            p5.g.setText(v0_1);
            return;
        } else {
            p5.g.setText(v0_1.substring(0, (v0_1.length() - 1)));
            return;
        }
    }

    public static synthetic void g(com.yunke.helper.card.CustomeFiledSingleChoiceCard1 p2, com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p3, android.transition.TransitionSet p4, android.view.View p5)
    {
        if (p2.i.getVisibility() != 8) {
            if (p2.i.getVisibility() == 0) {
                p3.setDetailExtend(0);
                android.transition.TransitionManager.beginDelayedTransition(p2.d, p4);
                p2.i.setVisibility(8);
                p2.h.setRotation(0);
                android.view.ViewGroup$LayoutParams v3_5 = p2.i.getLayoutParams();
                v3_5.height = 0;
                p2.i.setLayoutParams(v3_5);
            }
            return;
        } else {
            p3.setDetailExtend(1);
            android.transition.TransitionManager.beginDelayedTransition(p2.d, p4);
            p2.i.setVisibility(0);
            p2.h.setRotation(1119092736);
            android.view.ViewGroup$LayoutParams v3_10 = p2.i.getLayoutParams();
            v3_10.height = -2;
            p2.i.setLayoutParams(v3_10);
            return;
        }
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

    protected void h(com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p11)
    {
        this.e(this.e);
        com.yunke.helper.card.CustomeFiledSingleChoiceCard1$b v0_9 = this.j;
        if (v0_9 != null) {
            this.g.removeTextChangedListener(v0_9);
        }
        if (!p11.isDetailExtend()) {
            this.i.setVisibility(8);
        } else {
            this.i.setVisibility(0);
        }
        com.yunke.helper.card.CustomeFiledSingleChoiceCard1$b v0_10;
        com.yunke.helper.card.CustomeFiledSingleChoiceCard1$b v0_8 = new StringBuilder();
        if (p11.getValues() == null) {
            v0_10 = "";
        } else {
            com.yunke.helper.card.h v2_6 = p11.getValues().iterator();
            while (v2_6.hasNext()) {
                v0_8.append(((String) v2_6.next()));
                v0_8.append(",");
            }
            if (!v0_8.toString().endsWith(",")) {
                v0_10 = v0_8.toString();
            } else {
                v0_10 = v0_8.substring(0, (v0_8.length() - 1));
            }
        }
        int v5_5;
        this.g.setText(v0_10);
        this.f.setText(String.format("%s", new Object[] {p11.getShowName()})));
        com.yunke.helper.card.CustomeFiledSingleChoiceCard1$b v0_12 = p11.getOptions();
        if (v0_12 == null) {
            v5_5 = new java.util.ArrayList();
        } else {
            v5_5 = v0_12;
        }
        com.yunke.helper.card.h v2_16 = new com.yunke.helper.card.CustomeFiledSingleChoiceCard1$a(this, v5_5);
        this.k = v2_16;
        this.i.setAdapter(v2_16);
        if (!android.text.TextUtils.isEmpty(p11.getItemValue())) {
            com.yunke.helper.card.h v2_20 = new java.util.HashSet();
            com.zhy.view.flowlayout.b v3_1 = p11.getItemValue().split(",");
            int v5_8 = v3_1.length;
            int v6 = 0;
            while (v6 < v5_8) {
                int v8 = 0;
                while ((v0_12 != null) && (v8 < v0_12.size())) {
                    if (!android.text.TextUtils.equals(((com.yunke.common.net.entity.YunkeContactInfoEntity$OptinBean) v0_12.get(v8)).getOptionName(), v3_1[v6])) {
                        v8++;
                    } else {
                        v2_20.add(Integer.valueOf(v8));
                        break;
                    }
                }
                v6++;
            }
            this.k.h(v2_20);
        }
        this.i.setOnSelectListener(new com.yunke.helper.card.g(this, v0_12));
        this.e.setOnClickListener(new com.yunke.helper.card.h(this, p11, new android.transition.TransitionSet().setOrdering(0).setDuration(200).setInterpolator(new android.view.animation.AccelerateDecelerateInterpolator()).addTransition(new android.transition.ChangeBounds()).addTransition(new android.transition.Fade(2)).addTransition(new android.transition.Fade(1))));
        com.yunke.helper.card.CustomeFiledSingleChoiceCard1$b v0_5 = new com.yunke.helper.card.CustomeFiledSingleChoiceCard1$b(this, p11);
        this.j = v0_5;
        this.g.addTextChangedListener(v0_5);
        return;
    }

    protected void i(android.view.View p1, com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p2)
    {
        return;
    }
}
