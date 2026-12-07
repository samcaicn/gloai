package com.yunke.helper.ui;
public final class CopyMoveLabelItemView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int j = 8;
    private com.yunke.helper.ui.CopyMoveLabelItemView$OnSelectedListener a;
    private com.yunke.common.net.entity.BreakUpLabelItemEntity b;
    private android.widget.EditText c;
    private android.widget.EditText d;
    private androidx.constraintlayout.widget.ConstraintLayout e;
    private android.widget.TextView f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private androidx.fragment.app.FragmentManager i;

    static CopyMoveLabelItemView()
    {
        return;
    }

    public CopyMoveLabelItemView(android.content.Context p2, com.yunke.common.net.entity.BreakUpLabelItemEntity p3, androidx.fragment.app.FragmentManager p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "entity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "manager");
        super(p2);
        super.b = p3;
        super.i = p4;
        super.h(p2);
        super.initView();
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.CopyMoveLabelItemView p0, android.view.View p1)
    {
        com.yunke.helper.ui.CopyMoveLabelItemView.k(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.CopyMoveLabelItemView p0, android.view.View p1)
    {
        com.yunke.helper.ui.CopyMoveLabelItemView.j(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.CopyMoveLabelItemView p0, android.view.View p1)
    {
        com.yunke.helper.ui.CopyMoveLabelItemView.i(p0, p1);
        return;
    }

    public static final synthetic com.yunke.common.net.entity.BreakUpLabelItemEntity e(com.yunke.helper.ui.CopyMoveLabelItemView p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.CopyMoveLabelItemView$OnSelectedListener f(com.yunke.helper.ui.CopyMoveLabelItemView p0)
    {
        return p0.a;
    }

    public static final synthetic android.widget.TextView g(com.yunke.helper.ui.CopyMoveLabelItemView p0)
    {
        return p0.g;
    }

    private static final void i(com.yunke.helper.ui.CopyMoveLabelItemView p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if ((!android.text.TextUtils.isEmpty(p2.b.getStartText())) || (!android.text.TextUtils.isEmpty(p2.b.getEndText()))) {
            boolean v3_7 = Integer.valueOf(p2.b.getEndText()).intValue();
            int v0_2 = Integer.valueOf(p2.b.getStartText());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "valueOf(mData.startText)");
            if ((v3_7 - v0_2.intValue()) >= 1) {
                if (!android.text.TextUtils.isEmpty(p2.b.getLabelName())) {
                    com.yunke.helper.ui.CopyMoveLabelItemView$OnSelectedListener v2_1 = p2.a;
                    if (v2_1 != null) {
                        v2_1.a();
                    }
                    return;
                } else {
                    com.yunke.helper.util.f.a("请选择标签");
                    return;
                }
            } else {
                com.yunke.helper.util.f.a("开始数量必须小于结束数量");
                return;
            }
        } else {
            com.yunke.helper.util.f.a("请输入开始和结束数量");
            return;
        }
    }

    private final void initView()
    {
        android.widget.TextView v0_0 = this.c;
        if (v0_0 != null) {
            v0_0.setEnabled(android.text.TextUtils.isEmpty(this.b.getStartText()));
        }
        android.widget.TextView v0_4 = this.c;
        if (v0_4 != null) {
            v0_4.setText(this.b.getStartText());
        }
        android.widget.TextView v0_1 = this.d;
        int v1_2 = 0;
        if (v0_1 != null) {
            if ((!android.text.TextUtils.isEmpty(this.b.getEndText())) && (!this.b.isEnd())) {
                boolean v2_5 = 0;
            } else {
                v2_5 = 1;
            }
            v0_1.setEnabled(v2_5);
        }
        android.widget.TextView v0_2 = this.e;
        if (v0_2 != null) {
            boolean v2_8;
            if (!this.b.isEnd()) {
                v2_8 = 4;
            } else {
                v2_8 = 0;
            }
            v0_2.setVisibility(v2_8);
        }
        android.widget.TextView v0_3 = this.f;
        if (v0_3 != null) {
            if ((!this.b.isEnd()) || (!this.b.isMax())) {
                v1_2 = 8;
            }
            v0_3.setVisibility(v1_2);
            return;
        } else {
            return;
        }
    }

    private static final void j(com.yunke.helper.ui.CopyMoveLabelItemView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.ui.CopyMoveLabelItemView$OnSelectedListener v0_1 = p0.a;
        if (v0_1 != null) {
            v0_1.b();
        }
        return;
    }

    private static final void k(com.yunke.helper.ui.CopyMoveLabelItemView p1, android.view.View p2)
    {
        String v0_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.dialog.BreakUpLabelDialogFragment v2_4 = new com.yunke.helper.dialog.BreakUpLabelDialogFragment();
        String v0_4 = p1.g;
        if (v0_4 == null) {
            v0_5 = 0;
        } else {
            v0_5 = v0_4.getText();
        }
        v2_4.q(String.valueOf(v0_5)).r(new com.yunke.helper.ui.CopyMoveLabelItemView$init11$5$1(p1)).show(p1.i, "");
        return;
    }

    public final com.yunke.common.net.entity.BreakUpLabelItemEntity getData()
    {
        return this.b;
    }

    public final void h(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.widget.TextView v2_10 = android.view.LayoutInflater.from(this.getContext()).inflate(2131559577, this);
        this.d = ((android.widget.EditText) v2_10.findViewById(2131362993));
        this.c = ((android.widget.EditText) v2_10.findViewById(2131362991));
        this.h = ((android.widget.TextView) v2_10.findViewById(2131364967));
        this.f = ((android.widget.TextView) v2_10.findViewById(2131365278));
        this.e = ((androidx.constraintlayout.widget.ConstraintLayout) v2_10.findViewById(2131362433));
        this.g = ((android.widget.TextView) v2_10.findViewById(2131365449));
        this.initView();
        android.widget.TextView v2_4 = this.c;
        if (v2_4 != null) {
            v2_4.addTextChangedListener(new com.yunke.helper.ui.CopyMoveLabelItemView$init11$1(this));
        }
        android.widget.TextView v2_5 = this.d;
        if (v2_5 != null) {
            v2_5.addTextChangedListener(new com.yunke.helper.ui.CopyMoveLabelItemView$init11$2(this));
        }
        android.widget.TextView v2_7 = this.h;
        if (v2_7 != null) {
            v2_7.setOnClickListener(new com.yunke.helper.ui.s1(this));
        }
        android.widget.TextView v2_8 = this.f;
        if (v2_8 != null) {
            v2_8.setOnClickListener(new com.yunke.helper.ui.t1(this));
        }
        android.widget.TextView v2_9 = this.g;
        if (v2_9 != null) {
            v2_9.setOnClickListener(new com.yunke.helper.ui.u1(this));
        }
        return;
    }

    public final com.yunke.helper.ui.CopyMoveLabelItemView l(com.yunke.helper.ui.CopyMoveLabelItemView$OnSelectedListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.a = p2;
        return this;
    }

    public final void m(com.yunke.common.net.entity.BreakUpLabelItemEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "entity");
        this.b = p2;
        this.initView();
        return;
    }
}
