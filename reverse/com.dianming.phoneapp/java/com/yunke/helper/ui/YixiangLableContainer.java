package com.yunke.helper.ui;
public class YixiangLableContainer extends android.widget.LinearLayout implements android.view.View$OnClickListener {
    private final java.util.Map a;
    private String b;

    public YixiangLableContainer(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public YixiangLableContainer(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public YixiangLableContainer(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.a = new java.util.HashMap();
        super.setOrientation(1);
        return;
    }

    public void a(java.util.List p12, String p13, CharSequence p14)
    {
        this.b = p13;
        this.removeAllViews();
        this.a.clear();
        java.util.Iterator v12_1 = p12.iterator();
        while (v12_1.hasNext()) {
            com.yunke.common.net.entity.YixiangLableEntity v13_2 = ((com.yunke.common.net.entity.YixiangLableEntity) v12_1.next());
            if ((v13_2.getCallTips() != null) && (!v13_2.getCallTips().isEmpty())) {
                android.view.View v0_5 = android.view.LayoutInflater.from(this.getContext()).inflate(2131560572, this, 0);
                this.addView(v0_5);
                ((android.widget.TextView) v0_5.findViewById(2131365595)).setText(v13_2.getTipSuperName());
                int v1_0 = 0;
                while (v1_0 < v13_2.getCallTips().size()) {
                    android.widget.TextView v3_7 = android.view.LayoutInflater.from(this.getContext()).inflate(2131560573, ((android.view.ViewGroup) v0_5.findViewById(2131363984)), 0);
                    ((android.view.ViewGroup) v0_5.findViewById(2131363984)).addView(v3_7);
                    com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean v4_13 = ((android.widget.TextView) v3_7.findViewById(2131365459));
                    v4_13.setText(((com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean) v13_2.getCallTips().get(v1_0)).getTipName());
                    v4_13.setOnClickListener(this);
                    if ((!android.text.TextUtils.isEmpty(p14)) && (android.text.TextUtils.equals(v4_13.getText(), p14))) {
                        v4_13.setBackgroundResource(2131233161);
                        v4_13.setTextColor(-1);
                        ((com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean) v13_2.getCallTips().get(v1_0)).setChecked(1);
                    }
                    this.a.put(v4_13, ((com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean) v13_2.getCallTips().get(v1_0)).orderFlag(v13_2.getOrderFlag()));
                    com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean v4_0 = (v1_0 + 1);
                    if (v4_0 < v13_2.getCallTips().size()) {
                        v3_7.findViewById(2131365460).setVisibility(0);
                        com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean v5_4 = ((android.widget.TextView) v3_7.findViewById(2131365460));
                        v5_4.setText(((com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean) v13_2.getCallTips().get(v4_0)).getTipName());
                        v5_4.setOnClickListener(this);
                        if ((!android.text.TextUtils.isEmpty(p14)) && (android.text.TextUtils.equals(v5_4.getText(), p14))) {
                            v5_4.setBackgroundResource(2131233161);
                            v5_4.setTextColor(-1);
                            ((com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean) v13_2.getCallTips().get(v4_0)).setChecked(1);
                        }
                        this.a.put(v5_4, ((com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean) v13_2.getCallTips().get(v4_0)).orderFlag(v13_2.getOrderFlag()));
                    }
                    com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean v4_4 = (v1_0 + 2);
                    if (v4_4 < v13_2.getCallTips().size()) {
                        v3_7.findViewById(2131365461).setVisibility(0);
                        android.widget.TextView v3_1 = ((android.widget.TextView) v3_7.findViewById(2131365461));
                        v3_1.setText(((com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean) v13_2.getCallTips().get(v4_4)).getTipName());
                        v3_1.setOnClickListener(this);
                        if ((!android.text.TextUtils.isEmpty(p14)) && (android.text.TextUtils.equals(v3_1.getText(), p14))) {
                            v3_1.setBackgroundResource(2131233161);
                            v3_1.setTextColor(-1);
                            ((com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean) v13_2.getCallTips().get(v4_4)).setChecked(1);
                        }
                        this.a.put(v3_1, ((com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean) v13_2.getCallTips().get(v4_4)).orderFlag(v13_2.getOrderFlag()));
                    }
                    v1_0 += 3;
                }
            }
        }
        return;
    }

    public void onClick(android.view.View p5)
    {
        com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean v0_2 = ((com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean) this.a.get(p5));
        if (v0_2 != null) {
            com.yunke.helper.ui.YixiangLableContainer$1 v1_0 = this.a.keySet().iterator();
            while (v1_0.hasNext()) {
                com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean v2_5 = ((android.widget.TextView) v1_0.next());
                if ((v2_5 != ((android.widget.TextView) p5)) && (((com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean) this.a.get(v2_5)).isChecked())) {
                    v2_5.setBackgroundResource(2131233160);
                    v2_5.setTextColor(android.graphics.Color.parseColor("#333333"));
                    ((com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean) this.a.get(v2_5)).setChecked(0);
                }
            }
            ((android.widget.TextView) p5).setBackgroundResource(2131233161);
            ((android.widget.TextView) p5).setTextColor(-1);
            v0_2.setChecked(1);
            com.yunke.common.net.d.with().l1(new com.yunke.common.net.request.EditSaleLableBody().actionType(v0_2.getOrderFlag()).lastAction(v0_2.getTipName()).customerId(this.b)).enqueue(new com.yunke.helper.ui.YixiangLableContainer$1(this, v0_2));
        }
        return;
    }
}
