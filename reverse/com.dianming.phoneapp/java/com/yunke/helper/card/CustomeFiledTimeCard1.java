package com.yunke.helper.card;
public class CustomeFiledTimeCard1 extends com.yunke.helper.card.CustomeFiledCard {
    private android.widget.LinearLayout d;
    private android.widget.LinearLayout e;
    private android.widget.TextView f;
    private android.widget.TextView g;
    private android.widget.ImageView h;
    private com.aigestudio.wheelpicker.widgets.WheelDatePicker i;
    private android.text.TextWatcher j;

    public CustomeFiledTimeCard1(android.view.ViewGroup p2, android.content.Context p3)
    {
        super(2131558946, p2, p3);
        super.f = ((android.widget.TextView) super.itemView.findViewById(2131365437));
        super.g = ((android.widget.TextView) super.itemView.findViewById(2131366113));
        super.h = ((android.widget.ImageView) super.itemView.findViewById(2131363450));
        super.i = ((com.aigestudio.wheelpicker.widgets.WheelDatePicker) super.itemView.findViewById(2131362880));
        super.e = ((android.widget.LinearLayout) super.itemView.findViewById(2131364025));
        super.d = ((android.widget.LinearLayout) super.itemView.findViewById(2131364003));
        return;
    }

    public static synthetic void f(com.yunke.helper.card.CustomeFiledTimeCard1 p2, com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p3, android.transition.TransitionSet p4, android.view.View p5)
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

    public static synthetic void g(com.yunke.helper.card.CustomeFiledTimeCard1 p2, com.aigestudio.wheelpicker.widgets.WheelDatePicker p3, java.util.Date p4)
    {
        p2.g.setText(new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(p4));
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
        String v0_11 = this.j;
        if (v0_11 != null) {
            this.g.removeTextChangedListener(v0_11);
        }
        if (!p7.isDetailExtend()) {
            this.i.setVisibility(8);
        } else {
            this.i.setVisibility(0);
        }
        String v0_12;
        String v0_10 = new StringBuilder();
        if (p7.getValues() == null) {
            v0_12 = "";
        } else {
            int v2_5 = p7.getValues().iterator();
            while (v2_5.hasNext()) {
                v0_10.append(((String) v2_5.next()));
                v0_10.append(",");
            }
            if (!v0_10.toString().endsWith(",")) {
                v0_12 = v0_10.toString();
            } else {
                v0_12 = v0_10.substring(0, (v0_10.length() - 1));
            }
        }
        this.g.setText(v0_12);
        this.f.setText(String.format("%s", new Object[] {p7.getShowName()})));
        try {
            if (!android.text.TextUtils.isEmpty(p7.getItemValue())) {
                String v0_18 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).parse(p7.getItemValue());
                long v4_6 = java.util.Calendar.getInstance();
                v4_6.setTime(v0_18);
                this.i.setSelectedYear(v4_6.get(1));
                this.i.setSelectedMonth(v4_6.get(2));
                this.i.setSelectedDay(v4_6.get(5));
            }
        } catch (java.text.ParseException) {
        }
        this.i.setVisibleItemCount(3);
        this.i.setOnDateSelectedListener(new com.yunke.helper.card.k(this));
        this.e.setOnClickListener(new com.yunke.helper.card.l(this, p7, new android.transition.TransitionSet().setOrdering(0).setDuration(200).setInterpolator(new android.view.animation.AccelerateDecelerateInterpolator()).addTransition(new android.transition.ChangeBounds()).addTransition(new android.transition.Fade(2)).addTransition(new android.transition.Fade(1))));
        String v0_7 = new com.yunke.helper.card.CustomeFiledTimeCard1$a(this, p7);
        this.j = v0_7;
        this.g.addTextChangedListener(v0_7);
        return;
    }

    protected void i(android.view.View p1, com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p2)
    {
        return;
    }
}
