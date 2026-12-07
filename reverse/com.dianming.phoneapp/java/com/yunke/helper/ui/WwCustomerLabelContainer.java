package com.yunke.helper.ui;
public class WwCustomerLabelContainer extends android.widget.LinearLayout implements android.view.View$OnClickListener {
    private java.util.Map a;
    private com.yunke.helper.ui.WwCustomerLabelContainer$OnItemClickListener b;

    public WwCustomerLabelContainer(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public WwCustomerLabelContainer(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public WwCustomerLabelContainer(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.a = new java.util.HashMap();
        super.setOrientation(1);
        return;
    }

    public void a()
    {
        java.util.Iterator v0_2 = this.a.keySet().iterator();
        while (v0_2.hasNext()) {
            android.widget.TextView v1_1 = ((android.widget.TextView) v0_2.next());
            int v2_2 = ((com.yunke.common.net.entity.WwCustomerTagEntity) this.a.get(v1_1));
            if (v2_2 != 0) {
                v2_2.setChecked(0);
            }
            v1_1.setBackgroundResource(2131233160);
            v1_1.setTextColor(android.graphics.Color.parseColor("#333333"));
        }
        return;
    }

    public void b(java.util.List p13, java.util.List p14)
    {
        this.removeAllViews();
        this.a.clear();
        java.util.Iterator v13_1 = p13.iterator();
        while (v13_1.hasNext()) {
            com.yunke.common.net.entity.WwCustomerLabelsEntity v0_2 = ((com.yunke.common.net.entity.WwCustomerLabelsEntity) v13_1.next());
            if ((v0_2.getTags() != null) && (!v0_2.getTags().isEmpty())) {
                android.view.View v1_5 = android.view.LayoutInflater.from(this.getContext()).inflate(2131560574, this, 0);
                this.addView(v1_5);
                ((android.widget.TextView) v1_5.findViewById(2131365595)).setText(v0_2.getGroupName());
                int v2_0 = 0;
                while (v2_0 < v0_2.getTags().size()) {
                    android.widget.TextView v4_7 = android.view.LayoutInflater.from(this.getContext()).inflate(2131560575, ((android.view.ViewGroup) v1_5.findViewById(2131363984)), 0);
                    ((android.view.ViewGroup) v1_5.findViewById(2131363984)).addView(v4_7);
                    com.yunke.common.net.entity.WwCustomerTagEntity v5_11 = ((android.widget.TextView) v4_7.findViewById(2131365459));
                    v5_11.setText(((com.yunke.common.net.entity.WwCustomerTagEntity) v0_2.getTags().get(v2_0)).getTag());
                    v5_11.setOnClickListener(this);
                    if ((!p14.isEmpty()) && (p14.contains(((com.yunke.common.net.entity.WwCustomerTagEntity) v0_2.getTags().get(v2_0)).getId()))) {
                        v5_11.setBackgroundResource(2131233161);
                        v5_11.setTextColor(-1);
                        ((com.yunke.common.net.entity.WwCustomerTagEntity) v0_2.getTags().get(v2_0)).setChecked(1);
                    }
                    this.a.put(v5_11, ((com.yunke.common.net.entity.WwCustomerTagEntity) v0_2.getTags().get(v2_0)));
                    com.yunke.common.net.entity.WwCustomerTagEntity v5_0 = (v2_0 + 1);
                    if (v5_0 < v0_2.getTags().size()) {
                        v4_7.findViewById(2131365460).setVisibility(0);
                        com.yunke.common.net.entity.WwCustomerTagEntity v6_4 = ((android.widget.TextView) v4_7.findViewById(2131365460));
                        v6_4.setText(((com.yunke.common.net.entity.WwCustomerTagEntity) v0_2.getTags().get(v5_0)).getTag());
                        v6_4.setOnClickListener(this);
                        if ((!p14.isEmpty()) && (p14.contains(((com.yunke.common.net.entity.WwCustomerTagEntity) v0_2.getTags().get(v5_0)).getId()))) {
                            v6_4.setBackgroundResource(2131233161);
                            v6_4.setTextColor(-1);
                            ((com.yunke.common.net.entity.WwCustomerTagEntity) v0_2.getTags().get(v5_0)).setChecked(1);
                        }
                        this.a.put(v6_4, ((com.yunke.common.net.entity.WwCustomerTagEntity) v0_2.getTags().get(v5_0)));
                    }
                    com.yunke.common.net.entity.WwCustomerTagEntity v5_3 = (v2_0 + 2);
                    if (v5_3 < v0_2.getTags().size()) {
                        v4_7.findViewById(2131365461).setVisibility(0);
                        android.widget.TextView v4_1 = ((android.widget.TextView) v4_7.findViewById(2131365461));
                        v4_1.setText(((com.yunke.common.net.entity.WwCustomerTagEntity) v0_2.getTags().get(v5_3)).getTag());
                        v4_1.setOnClickListener(this);
                        if ((!p14.isEmpty()) && (p14.contains(((com.yunke.common.net.entity.WwCustomerTagEntity) v0_2.getTags().get(v5_3)).getId()))) {
                            v4_1.setBackgroundResource(2131233161);
                            v4_1.setTextColor(-1);
                            ((com.yunke.common.net.entity.WwCustomerTagEntity) v0_2.getTags().get(v5_3)).setChecked(1);
                        }
                        this.a.put(v4_1, ((com.yunke.common.net.entity.WwCustomerTagEntity) v0_2.getTags().get(v5_3)));
                    }
                    v2_0 += 3;
                }
            }
        }
        return;
    }

    public java.util.List getSelectedLables()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1_2 = this.a.keySet().iterator();
        while (v1_2.hasNext()) {
            com.yunke.common.net.entity.WwCustomerTagEntity v2_3 = ((com.yunke.common.net.entity.WwCustomerTagEntity) this.a.get(((android.widget.TextView) v1_2.next())));
            if ((v2_3 != null) && (v2_3.isChecked())) {
                v0_1.add(v2_3);
            }
        }
        return v0_1;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.common.net.entity.WwCustomerTagEntity v0_2 = ((com.yunke.common.net.entity.WwCustomerTagEntity) this.a.get(p3));
        if (v0_2 != null) {
            v0_2.setChecked((v0_2.isChecked() ^ 1));
            if (!v0_2.isChecked()) {
                ((android.widget.TextView) p3).setBackgroundResource(2131233160);
                ((android.widget.TextView) p3).setTextColor(android.graphics.Color.parseColor("#333333"));
            } else {
                ((android.widget.TextView) p3).setBackgroundResource(2131233161);
                ((android.widget.TextView) p3).setTextColor(-1);
            }
            com.yunke.helper.ui.WwCustomerLabelContainer$OnItemClickListener v3_1 = this.b;
            if (v3_1 != null) {
                v3_1.a(v0_2.isChecked(), v0_2);
            }
        }
        return;
    }

    public void setChecked(String p5)
    {
        java.util.Iterator v0_2 = this.a.keySet().iterator();
        while (v0_2.hasNext()) {
            android.widget.TextView v1_1 = ((android.widget.TextView) v0_2.next());
            int v2_2 = ((com.yunke.common.net.entity.WwCustomerTagEntity) this.a.get(v1_1));
            if ((v2_2 != 0) && (v2_2.getId().equals(p5))) {
                v2_2.setChecked(0);
                v1_1.setBackgroundResource(2131233160);
                v1_1.setTextColor(android.graphics.Color.parseColor("#333333"));
            }
        }
        return;
    }

    public void setItemClickListener(com.yunke.helper.ui.WwCustomerLabelContainer$OnItemClickListener p1)
    {
        this.b = p1;
        return;
    }
}
