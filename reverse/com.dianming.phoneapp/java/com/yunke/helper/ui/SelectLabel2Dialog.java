package com.yunke.helper.ui;
public class SelectLabel2Dialog extends android.app.Dialog implements android.view.View$OnClickListener {
    private final android.app.Activity a;
    private final android.view.ViewGroup b;
    private final android.view.WindowManager$LayoutParams c;
    private final com.yunke.helper.ui.LabelSelectAdapter d;
    private final androidx.recyclerview.widget.RecyclerView e;
    private final android.widget.TextView f;
    private final android.widget.Button g;
    private final android.widget.TextView h;
    private final android.widget.EditText i;
    private final android.widget.CheckBox j;
    private final java.util.ArrayList k;
    private final String l;
    private com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener m;
    private final android.view.View n;

    public SelectLabel2Dialog(String p9, String p10, android.app.Activity p11, java.util.Set p12, java.util.List p13)
    {
        Boolean v0_1;
        super(p11, 2132082974);
        org.greenrobot.eventbus.EventBus.getDefault().register(super);
        super.a = p11;
        if (!p9.equals("选择微信群组")) {
            v0_1 = "标签";
        } else {
            v0_1 = "群组";
        }
        super.l = v0_1;
        Boolean v0_8 = ((android.view.ViewGroup) android.view.LayoutInflater.from(p11).inflate(2131559131, 0));
        super.b = v0_8;
        super.setContentView(v0_8);
        int v1_3 = super.getWindow().getAttributes();
        super.c = v1_3;
        v1_3.gravity = 80;
        v1_3.width = -1;
        v1_3.height = ((com.yunke.common.utils.e0.b(p11) * 3) / 4);
        v1_3.dimAmount = 1053609165;
        super.getWindow().setAttributes(v1_3);
        super.getWindow().setSoftInputMode(18);
        int v1_7 = ((android.widget.TextView) v0_8.findViewById(2131366050));
        super.f = v1_7;
        android.widget.Button v2_11 = ((android.widget.TextView) v0_8.findViewById(2131365380));
        super.h = v2_11;
        String v4 = "";
        v2_11.setText("");
        android.widget.Button v2_14 = ((android.widget.Button) v0_8.findViewById(2131361952));
        super.g = v2_14;
        android.widget.CheckBox v5_2 = ((android.widget.CheckBox) v0_8.findViewById(2131362078));
        super.j = v5_2;
        super.i = ((android.widget.EditText) v0_8.findViewById(2131363104));
        android.view.View v6_4 = v0_8.findViewById(2131363610);
        super.n = v6_4;
        v0_8.findViewById(2131364194).setOnClickListener(super);
        v0_8.findViewById(2131362037).setOnClickListener(super);
        v0_8.findViewById(2131363389).setOnClickListener(super);
        v5_2.setOnClickListener(super);
        v6_4.setOnClickListener(super);
        v1_7.setText(p9);
        v2_14.setText(p10);
        v6_4.setVisibility(4);
        android.widget.TextView v9_13 = ((androidx.recyclerview.widget.RecyclerView) v0_8.findViewById(2131364389));
        super.e = v9_13;
        int v1_0 = 0;
        v9_13.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(p11, 1, 0));
        super.k = new java.util.ArrayList();
        if (p13.size() > 0) {
            android.widget.TextView v9_4 = p13.iterator();
            while (v9_4.hasNext()) {
                StringBuilder v10_12 = ((com.yunke.helper.task.data.LabelEntity) v9_4.next());
                if (p12.contains(v10_12.getLabelName())) {
                    v10_12.setFlag(Boolean.TRUE);
                    v1_0++;
                }
            }
            super.k.addAll(p13);
            android.widget.TextView v9_6 = super.h;
            if (v1_0 > 0) {
                StringBuilder v10_4 = new StringBuilder();
                v10_4.append("已选中");
                v10_4.append(v1_0);
                v10_4.append("个");
                v10_4.append(super.l);
                v4 = v10_4.toString();
            }
            v9_6.setText(v4);
        }
        android.widget.TextView v9_8 = new com.yunke.helper.ui.SelectLabel2Dialog$1(super, p11, p11);
        super.d = v9_8;
        v9_8.j(super.k);
        super.e.setAdapter(v9_8);
        super.g.setOnClickListener(new com.yunke.helper.ui.SelectLabel2Dialog$2(super));
        super.i.addTextChangedListener(new com.yunke.helper.ui.SelectLabel2Dialog$3(super));
        return;
    }

    static bridge synthetic com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener a(com.yunke.helper.ui.SelectLabel2Dialog p0)
    {
        return p0.m;
    }

    static bridge synthetic void b(com.yunke.helper.ui.SelectLabel2Dialog p0)
    {
        p0.d();
        return;
    }

    static bridge synthetic void c(com.yunke.helper.ui.SelectLabel2Dialog p0, String p1)
    {
        p0.h(p1);
        return;
    }

    private void d()
    {
        this.n.setVisibility(4);
        com.yunke.helper.ui.LabelSelectAdapter v0_5 = new androidx.transition.AutoTransition();
        v0_5.setDuration(200);
        int v1_1 = 1;
        v0_5.setOrdering(1);
        androidx.transition.TransitionManager.beginDelayedTransition(this.b, v0_5);
        this.d.i();
        if (this.d.c.size() != this.f()) {
            v1_1 = 0;
        }
        this.j.setChecked(v1_1);
        this.d.notifyDataSetChanged();
        return;
    }

    private java.util.ArrayList e()
    {
        return this.d.b();
    }

    private int f()
    {
        java.util.Iterator v0_2 = this.d.c.iterator();
        int v1 = 0;
        while (v0_2.hasNext()) {
            if (((com.yunke.helper.task.data.LabelEntity) v0_2.next()).getFlag().booleanValue()) {
                v1++;
            }
        }
        return v1;
    }

    private void h(String p6)
    {
        this.n.setVisibility(0);
        this.e.setVisibility(4);
        java.util.ArrayList v0_5 = new androidx.transition.AutoTransition();
        v0_5.setDuration(200);
        v0_5.setOrdering(1);
        androidx.transition.TransitionManager.beginDelayedTransition(this.b, v0_5);
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v2_3 = this.e().iterator();
        while (v2_3.hasNext()) {
            com.yunke.helper.task.data.LabelEntity v3_2 = ((com.yunke.helper.task.data.LabelEntity) v2_3.next());
            if ((!android.text.TextUtils.isEmpty(v3_2.getLabelName())) && (v3_2.getLabelName().contains(p6))) {
                v0_2.add(v3_2);
            }
        }
        this.d.h(v0_2);
        this.d.notifyDataSetChanged();
        this.e.setVisibility(0);
        return;
    }

    public void SelectAllLabel(com.yunke.material.LabelSelectEvent p4)
    {
        this.j.setChecked(p4.isFlag());
        android.widget.TextView v4_5 = this.d.c.iterator();
        String v0_4 = 0;
        while (v4_5.hasNext()) {
            if (((com.yunke.helper.task.data.LabelEntity) v4_5.next()).getFlag().booleanValue()) {
                v0_4++;
            }
        }
        String v0_0;
        android.widget.TextView v4_2 = this.h;
        if (v0_4 <= null) {
            v0_0 = "";
        } else {
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("已选中");
            v1_2.append(v0_4);
            v1_2.append("个");
            v1_2.append(this.l);
            v0_0 = v1_2.toString();
        }
        v4_2.setText(v0_0);
        return;
    }

    public com.yunke.helper.ui.SelectLabel2Dialog g(com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener p1)
    {
        this.m = p1;
        return this;
    }

    public void onClick(android.view.View p6)
    {
        com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener v0_1 = "";
        switch (p6.getId()) {
            case 2131362037:
                com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener v6_3 = this.m;
                if (v6_3 != null) {
                    v6_3.onSelectCancel();
                }
                this.dismiss();
                return;
            case 2131362078:
                com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener v0_11;
                this.d.a(this.j.isChecked());
                com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener v6_14 = this.f();
                android.widget.TextView v3_7 = this.h;
                if (!this.j.isChecked()) {
                    if (v6_14 > null) {
                        v0_11 = new StringBuilder();
                        v0_11.append("已选中");
                        v0_11.append(v6_14);
                        v0_11.append("个");
                        v0_11.append(this.l);
                        v0_1 = v0_11.toString();
                    }
                } else {
                    v0_11 = new StringBuilder();
                }
                v3_7.setText(v0_1);
                return;
            case 2131363389:
                com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener v0_8;
                com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener v6_7 = this.j;
                v6_7.setChecked((v6_7.isChecked() ^ 1));
                this.d.a(this.j.isChecked());
                com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener v6_10 = this.f();
                android.widget.TextView v3_4 = this.h;
                if (!this.j.isChecked()) {
                    if (v6_10 > null) {
                        v0_8 = new StringBuilder();
                        v0_8.append("已选中");
                        v0_8.append(v6_10);
                        v0_8.append("个");
                        v0_8.append(this.l);
                        v0_1 = v0_8.toString();
                    }
                } else {
                    v0_8 = new StringBuilder();
                }
                v3_4.setText(v0_1);
                return;
            case 2131363610:
                this.i.setText(0);
                return;
            case 2131364194:
                if (this.m != null) {
                    com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener v6_15 = new StringBuilder();
                    com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener v0_3 = this.d.c.iterator();
                    while (v0_3.hasNext()) {
                        int v1_5 = ((com.yunke.helper.task.data.LabelEntity) v0_3.next());
                        if (v1_5.getFlag().booleanValue()) {
                            v1_5.getLabelName();
                            v6_15.append(v1_5.getLabelName());
                            v6_15.append(",");
                        }
                    }
                    if (android.text.TextUtils.isEmpty(v6_15)) {
                        this.m.c();
                    } else {
                        this.m.a(v6_15.substring(0, (v6_15.length() - 1)));
                    }
                }
                this.dismiss();
                return;
            default:
                return;
        }
    }

    public void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }
}
