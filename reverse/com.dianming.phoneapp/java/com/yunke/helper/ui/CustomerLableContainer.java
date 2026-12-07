package com.yunke.helper.ui;
public class CustomerLableContainer extends android.widget.LinearLayout implements android.view.View$OnClickListener {
    private java.util.Map a;
    private String b;
    private com.yunke.helper.ui.CustomerLableContainer$OnItemClickListener c;

    public CustomerLableContainer(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public CustomerLableContainer(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public CustomerLableContainer(android.content.Context p1, android.util.AttributeSet p2, int p3)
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
            int v2_2 = ((com.yunke.common.net.entity.CustomerLableEntity) this.a.get(v1_1));
            if (v2_2 != 0) {
                v2_2.setChecked(0);
            }
            v1_1.setBackgroundResource(2131233160);
            v1_1.setTextColor(android.graphics.Color.parseColor("#333333"));
        }
        return;
    }

    public void b(java.util.List p12, String p13, java.util.List p14)
    {
        this.b = p13;
        this.removeAllViews();
        this.a.clear();
        java.util.Iterator v12_1 = p12.iterator();
        while (v12_1.hasNext()) {
            com.yunke.common.net.entity.CustomerLableGroupEntity v13_2 = ((com.yunke.common.net.entity.CustomerLableGroupEntity) v12_1.next());
            if ((v13_2.getTags() != null) && (!v13_2.getTags().isEmpty())) {
                android.view.View v0_5 = android.view.LayoutInflater.from(this.getContext()).inflate(2131560572, this, 0);
                this.addView(v0_5);
                ((android.widget.TextView) v0_5.findViewById(2131365595)).setText(v13_2.getGroupName());
                int v1_0 = 0;
                while (v1_0 < v13_2.getTags().size()) {
                    android.widget.TextView v3_7 = android.view.LayoutInflater.from(this.getContext()).inflate(2131560573, ((android.view.ViewGroup) v0_5.findViewById(2131363984)), 0);
                    ((android.view.ViewGroup) v0_5.findViewById(2131363984)).addView(v3_7);
                    com.yunke.common.net.entity.CustomerLableEntity v4_11 = ((android.widget.TextView) v3_7.findViewById(2131365459));
                    v4_11.setText(((com.yunke.common.net.entity.CustomerLableEntity) v13_2.getTags().get(v1_0)).getTag());
                    v4_11.setOnClickListener(this);
                    if ((!p14.isEmpty()) && (p14.contains(((com.yunke.common.net.entity.CustomerLableEntity) v13_2.getTags().get(v1_0)).getId()))) {
                        v4_11.setBackgroundResource(2131233161);
                        v4_11.setTextColor(-1);
                        ((com.yunke.common.net.entity.CustomerLableEntity) v13_2.getTags().get(v1_0)).setChecked(1);
                    }
                    this.a.put(v4_11, ((com.yunke.common.net.entity.CustomerLableEntity) v13_2.getTags().get(v1_0)));
                    com.yunke.common.net.entity.CustomerLableEntity v4_0 = (v1_0 + 1);
                    if (v4_0 < v13_2.getTags().size()) {
                        v3_7.findViewById(2131365460).setVisibility(0);
                        com.yunke.common.net.entity.CustomerLableEntity v5_4 = ((android.widget.TextView) v3_7.findViewById(2131365460));
                        v5_4.setText(((com.yunke.common.net.entity.CustomerLableEntity) v13_2.getTags().get(v4_0)).getTag());
                        v5_4.setOnClickListener(this);
                        if ((!p14.isEmpty()) && (p14.contains(((com.yunke.common.net.entity.CustomerLableEntity) v13_2.getTags().get(v4_0)).getId()))) {
                            v5_4.setBackgroundResource(2131233161);
                            v5_4.setTextColor(-1);
                            ((com.yunke.common.net.entity.CustomerLableEntity) v13_2.getTags().get(v4_0)).setChecked(1);
                        }
                        this.a.put(v5_4, ((com.yunke.common.net.entity.CustomerLableEntity) v13_2.getTags().get(v4_0)));
                    }
                    com.yunke.common.net.entity.CustomerLableEntity v4_3 = (v1_0 + 2);
                    if (v4_3 < v13_2.getTags().size()) {
                        v3_7.findViewById(2131365461).setVisibility(0);
                        android.widget.TextView v3_1 = ((android.widget.TextView) v3_7.findViewById(2131365461));
                        v3_1.setText(((com.yunke.common.net.entity.CustomerLableEntity) v13_2.getTags().get(v4_3)).getTag());
                        v3_1.setOnClickListener(this);
                        if ((!p14.isEmpty()) && (p14.contains(((com.yunke.common.net.entity.CustomerLableEntity) v13_2.getTags().get(v4_3)).getId()))) {
                            v3_1.setBackgroundResource(2131233161);
                            v3_1.setTextColor(-1);
                            ((com.yunke.common.net.entity.CustomerLableEntity) v13_2.getTags().get(v4_3)).setChecked(1);
                        }
                        this.a.put(v3_1, ((com.yunke.common.net.entity.CustomerLableEntity) v13_2.getTags().get(v4_3)));
                    }
                    v1_0 += 3;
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
            com.yunke.common.net.entity.CustomerLableEntity v2_3 = ((com.yunke.common.net.entity.CustomerLableEntity) this.a.get(((android.widget.TextView) v1_2.next())));
            if ((v2_3 != null) && (v2_3.isChecked())) {
                v0_1.add(v2_3);
            }
        }
        return v0_1;
    }

    public void onClick(android.view.View p4)
    {
        boolean v0_8 = ((com.yunke.common.net.entity.CustomerLableEntity) this.a.get(p4));
        int v1 = 1;
        if (v0_8) {
            v0_8.setChecked((v0_8.isChecked() ^ 1));
            if (!v0_8.isChecked()) {
                ((android.widget.TextView) p4).setBackgroundResource(2131233160);
                ((android.widget.TextView) p4).setTextColor(android.graphics.Color.parseColor("#333333"));
            } else {
                ((android.widget.TextView) p4).setBackgroundResource(2131233161);
                ((android.widget.TextView) p4).setTextColor(-1);
            }
        }
        if (this.c != null) {
            com.yunke.helper.ui.CustomerLableContainer$OnItemClickListener v4_4 = this.a.keySet().iterator();
            while (v4_4.hasNext()) {
                boolean v0_13 = ((com.yunke.common.net.entity.CustomerLableEntity) this.a.get(((android.widget.TextView) v4_4.next())));
                if ((v0_13) && (v0_13.isChecked())) {
                }
                this.c.a(v1);
            }
            v1 = 0;
        }
        return;
    }

    public void setItemClickListener(com.yunke.helper.ui.CustomerLableContainer$OnItemClickListener p1)
    {
        this.c = p1;
        return;
    }
}
