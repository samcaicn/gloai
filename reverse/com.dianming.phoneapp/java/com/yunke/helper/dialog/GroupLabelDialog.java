package com.yunke.helper.dialog;
public final class GroupLabelDialog extends com.lxj.xpopup.core.BottomPopupView implements android.view.View$OnClickListener {
    public static final int M = 8;
    private android.widget.ImageView A;
    private android.widget.EditText B;
    private android.widget.CheckBox C;
    private String D;
    private String E;
    private java.util.Set F;
    private java.util.ArrayList G;
    private java.util.List H;
    private String I;
    private int J;
    private com.yunke.helper.dialog.GroupLabelDialog$OnSelectLabelBtnClickListener K;
    private com.chad.library.adapter.base.listener.OnItemClickListener L;
    private com.yunke.helper.dialog.adapter.GroupLabelAdapter w;
    private androidx.recyclerview.widget.RecyclerView x;
    private android.widget.TextView y;
    private android.widget.TextView z;

    static GroupLabelDialog()
    {
        return;
    }

    public GroupLabelDialog(android.app.Activity p2, String p3, String p4, java.util.Set p5, java.util.List p6)
    {
        com.yunke.helper.dialog.p0 v2_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "neutralButtonText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "currentLabels");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "labelList");
        super(p2);
        super.D = p3;
        super.E = p4;
        super.F = p5;
        super.G = ((java.util.ArrayList) p6);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "选择微信群组")) {
            v2_3 = "标签";
        } else {
            v2_3 = "群组";
        }
        super.I = v2_3;
        super.L = new com.yunke.helper.dialog.p0(super);
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.GroupLabelDialog p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.dialog.GroupLabelDialog.b0(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void W(com.yunke.helper.dialog.GroupLabelDialog p0)
    {
        p0.Y();
        return;
    }

    public static final synthetic void X(com.yunke.helper.dialog.GroupLabelDialog p0, String p1)
    {
        p0.d0(p1);
        return;
    }

    private final void Y()
    {
        com.yunke.helper.dialog.adapter.GroupLabelAdapter v0_0 = this.A;
        if (v0_0 != null) {
            v0_0.setVisibility(4);
        }
        com.yunke.helper.dialog.adapter.GroupLabelAdapter v0_2 = this.H;
        if (v0_2 != null) {
            v0_2.clear();
        }
        com.yunke.helper.dialog.adapter.GroupLabelAdapter v0_3 = this.H;
        if (v0_3 != null) {
            v0_3.addAll(this.G);
        }
        com.yunke.helper.dialog.adapter.GroupLabelAdapter v0_1 = this.w;
        if (v0_1 != null) {
            v0_1.notifyDataSetChanged();
        }
        return;
    }

    private final void Z()
    {
        android.widget.TextView v0_1 = new com.yunke.helper.dialog.adapter.GroupLabelAdapter();
        this.w = v0_1;
        v0_1.setOnItemClickListener(this.L);
        android.widget.TextView v0_12 = this.x;
        if (v0_12 != null) {
            v0_12.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext(), 1, 0));
        }
        android.widget.TextView v0_2 = this.x;
        if (v0_2 != null) {
            v0_2.setAdapter(this.w);
        }
        this.H = new java.util.ArrayList();
        if (!this.F.isEmpty()) {
            android.widget.TextView v0_8 = this.G.iterator();
            while (v0_8.hasNext()) {
                String v2_5 = ((com.yunke.helper.task.data.LabelEntity) v0_8.next());
                if (this.F.contains(v2_5.getLabelName())) {
                    v2_5.setFlag(Boolean.TRUE);
                    this.J = (this.J + 1);
                }
            }
        }
        android.widget.TextView v0_9 = this.H;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
        v0_9.addAll(this.G);
        android.widget.TextView v0_10 = this.w;
        if (v0_10 != null) {
            v0_10.setNewInstance(this.H);
        }
        android.widget.TextView v0_11 = this.y;
        if (v0_11 != null) {
            String v1_4;
            String v1_3 = this.J;
            if (v1_3 <= null) {
                v1_4 = "";
            } else {
                String v2_3 = this.I;
                StringBuilder v3_2 = new StringBuilder();
                v3_2.append("已选中");
                v3_2.append(v1_3);
                v3_2.append("个");
                v3_2.append(v2_3);
                v1_4 = v3_2.toString();
            }
            v0_11.setText(v1_4);
            return;
        } else {
            return;
        }
    }

    private final void a0()
    {
        int v0_0 = this.H;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        int v0_2 = v0_0.iterator();
        while (v0_2.hasNext()) {
            if (!((com.yunke.helper.task.data.LabelEntity) v0_2.next()).getFlag().booleanValue()) {
                int v0_1 = 0;
            }
            android.widget.CheckBox v1_3 = this.C;
            if (v1_3 != null) {
                v1_3.setChecked(v0_1);
                return;
            } else {
                return;
            }
        }
        v0_1 = 1;
    }

    private static final void b0(com.yunke.helper.dialog.GroupLabelDialog p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.widget.TextView v4_6 = p3.w;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_6);
        if (!android.text.TextUtils.isEmpty(((com.yunke.helper.task.data.LabelEntity) v4_6.getData().get(p6)).getLabelName())) {
            android.widget.TextView v4_3 = p3.w;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_3);
            android.widget.TextView v4_9 = ((com.yunke.helper.task.data.LabelEntity) v4_3.getData().get(p6)).getFlag().booleanValue();
            String v5_0 = (v4_9 ^ 1);
            String v0_0 = p3.w;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            ((com.yunke.helper.task.data.LabelEntity) v0_0.getData().get(p6)).setFlag(Boolean.valueOf(v5_0));
            if (v4_9 != null) {
                p3.J = (p3.J - 1);
            } else {
                p3.J = (p3.J + 1);
            }
            android.widget.TextView v4_15 = p3.G.iterator();
            while (v4_15.hasNext()) {
                String v0_7 = ((com.yunke.helper.task.data.LabelEntity) v4_15.next());
                Boolean v1_1 = v0_7.getLabelName();
                String v2_0 = p3.w;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
                if (v1_1.equals(((com.yunke.helper.task.data.LabelEntity) v2_0.getData().get(p6)).getLabelName())) {
                    v0_7.setFlag(Boolean.valueOf(v5_0));
                }
            }
            android.widget.TextView v4_16 = p3.w;
            if (v4_16 != null) {
                v4_16.notifyItemChanged(p6);
            }
            String v3_1 = p3.a0();
            android.widget.TextView v4_18 = v3_1.y;
            if (v4_18 != null) {
                String v3_2;
                String v5_1 = v3_1.J;
                if (v5_1 <= null) {
                    v3_2 = "";
                } else {
                    String v3_3 = v3_1.I;
                    StringBuilder v6_2 = new StringBuilder();
                    v6_2.append("已选中");
                    v6_2.append(v5_1);
                    v6_2.append("个");
                    v6_2.append(v3_3);
                    v3_2 = v6_2.toString();
                }
                v4_18.setText(v3_2);
                return;
            }
        }
        return;
    }

    private final void d0(String p7)
    {
        com.yunke.util.LogUtils.a.c(p7);
        java.util.Iterator v0_2 = this.A;
        if (v0_2 != null) {
            v0_2.setVisibility(0);
        }
        java.util.Iterator v0_3 = this.H;
        if (v0_3 != null) {
            v0_3.clear();
        }
        java.util.Iterator v0_1 = this.G.iterator();
        while (v0_1.hasNext()) {
            com.yunke.helper.task.data.LabelEntity v2_2 = ((com.yunke.helper.task.data.LabelEntity) v0_1.next());
            java.util.List v3_0 = v2_2.getLabelName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mAllDatum.labelName");
            if (kotlin.text.StringsKt.contains$default(v3_0, p7, 0, 2, 0)) {
                java.util.List v3_2 = this.H;
                if (v3_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "mAllDatum");
                    v3_2.add(v2_2);
                }
            }
        }
        com.yunke.helper.dialog.adapter.GroupLabelAdapter v7_1 = this.w;
        if (v7_1 != null) {
            v7_1.notifyDataSetChanged();
        }
        return;
    }

    private final void setAllData(boolean p5)
    {
        String v0_0 = this.H;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        String v0_5 = v0_0.iterator();
        while (v0_5.hasNext()) {
            ((com.yunke.helper.task.data.LabelEntity) v0_5.next()).setFlag(Boolean.valueOf(p5));
        }
        this.J = 0;
        String v0_1 = this.G.iterator();
        while (v0_1.hasNext()) {
            String v1_3 = ((com.yunke.helper.task.data.LabelEntity) v0_1.next());
            StringBuilder v2_2 = this.H;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
            if (v2_2.contains(v1_3)) {
                v1_3.setFlag(Boolean.valueOf(p5));
            }
            if (!android.text.TextUtils.isEmpty(v1_3.getLabelName())) {
                String v1_5 = v1_3.getFlag();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "mAllDatum.flag");
                if (v1_5.booleanValue()) {
                    this.J = (this.J + 1);
                }
            }
        }
        android.widget.TextView v5_1 = this.w;
        if (v5_1 != null) {
            v5_1.notifyDataSetChanged();
        }
        android.widget.TextView v5_2 = this.y;
        if (v5_2 != null) {
            String v0_3;
            String v0_2 = this.J;
            if (v0_2 <= null) {
                v0_3 = "";
            } else {
                String v1_1 = this.I;
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("已选中");
                v2_1.append(v0_2);
                v2_1.append("个");
                v2_1.append(v1_1);
                v0_3 = v2_1.toString();
            }
            v5_2.setText(v0_3);
            return;
        } else {
            return;
        }
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131366050)).setText(this.D);
        this.A = ((android.widget.ImageView) this.findViewById(2131363610));
        this.z = ((android.widget.TextView) this.findViewById(2131361952));
        this.B = ((android.widget.EditText) this.findViewById(2131363104));
        this.C = ((android.widget.CheckBox) this.findViewById(2131362078));
        this.y = ((android.widget.TextView) this.findViewById(2131365380));
        this.x = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        android.widget.EditText v0_18 = this.z;
        if (v0_18 != null) {
            v0_18.setText(this.E);
        }
        android.widget.EditText v0_20 = this.y;
        if (v0_20 != null) {
            v0_20.setText("");
        }
        this.Z();
        android.widget.EditText v0_21 = this.z;
        if (v0_21 != null) {
            v0_21.setOnClickListener(this);
        }
        ((android.widget.RelativeLayout) this.findViewById(2131362037)).setOnClickListener(this);
        ((android.widget.TextView) this.findViewById(2131364194)).setOnClickListener(this);
        android.widget.EditText v0_28 = this.A;
        if (v0_28 != null) {
            v0_28.setOnClickListener(this);
        }
        android.widget.EditText v0_29 = this.C;
        if (v0_29 != null) {
            v0_29.setOnClickListener(this);
        }
        android.widget.EditText v0_30 = this.B;
        if (v0_30 != null) {
            v0_30.addTextChangedListener(new com.yunke.helper.dialog.GroupLabelDialog$onCreate$1(this));
        }
        return;
    }

    public final com.yunke.helper.dialog.GroupLabelDialog c0(com.yunke.helper.dialog.GroupLabelDialog$OnSelectLabelBtnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.K = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559131;
    }

    protected int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.h.A(this.getContext())) * 1060320051));
    }

    protected int getMaxWidth()
    {
        return -1;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener getOnItemClickListener()
    {
        return this.L;
    }

    public void onClick(android.view.View p5)
    {
        boolean v5_1;
        if (!p5) {
            v5_1 = 0;
        } else {
            v5_1 = Integer.valueOf(p5.getId());
        }
        if ((!v5_1) || (v5_1.intValue() != 2131362037)) {
            if ((!v5_1) || (v5_1.intValue() != 2131364194)) {
                if ((!v5_1) || (v5_1.intValue() != 2131361952)) {
                    if ((!v5_1) || (v5_1.intValue() != 2131363610)) {
                        if ((v5_1) && (v5_1.intValue() == 2131362078)) {
                            boolean v5_12 = this.C;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_12);
                            this.setAllData(v5_12.isChecked());
                        }
                    } else {
                        boolean v5_9 = this.B;
                        if (v5_9) {
                            v5_9.setText("");
                        }
                        this.Y();
                        boolean v5_10 = this.A;
                        if (v5_10) {
                            v5_10.setVisibility(4);
                            return;
                        }
                    }
                    return;
                } else {
                    boolean v5_8 = this.K;
                    if ((v5_8) && (v5_8)) {
                        v5_8.b();
                    }
                    this.t();
                    return;
                }
            } else {
                boolean v5_4 = new StringBuilder();
                int v0_2 = this.G.iterator();
                while (v0_2.hasNext()) {
                    int v1_5 = ((com.yunke.helper.task.data.LabelEntity) v0_2.next());
                    int v2_1 = v1_5.getFlag();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "datum.flag");
                    if (v2_1.booleanValue()) {
                        v5_4.append(v1_5.getLabelName());
                        v5_4.append(",");
                    }
                }
                if (this.K != null) {
                    if (!android.text.TextUtils.isEmpty(v5_4)) {
                        int v0_5 = this.K;
                        if (v0_5 != 0) {
                            v0_5.a(v5_4.substring(0, (v5_4.length() - 1)));
                        }
                    } else {
                        boolean v5_7 = this.K;
                        if (v5_7) {
                            v5_7.c();
                        }
                    }
                }
                this.t();
                return;
            }
        } else {
            boolean v5_2 = this.K;
            if ((v5_2) && (v5_2)) {
                v5_2.onSelectCancel();
            }
            this.t();
            return;
        }
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.L = p2;
        return;
    }
}
