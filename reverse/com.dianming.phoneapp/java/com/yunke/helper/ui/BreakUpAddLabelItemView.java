package com.yunke.helper.ui;
public final class BreakUpAddLabelItemView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int h = 8;
    private com.yunke.helper.ui.BreakUpAddLabelItemView$OnSelectedListener a;
    private com.yunke.common.net.entity.BreakUpLabelItemEntity b;
    private android.widget.EditText c;
    private android.widget.EditText d;
    private androidx.constraintlayout.widget.ConstraintLayout e;
    private android.widget.TextView f;
    private android.widget.TextView g;

    static BreakUpAddLabelItemView()
    {
        return;
    }

    public BreakUpAddLabelItemView(android.content.Context p2, com.yunke.common.net.entity.BreakUpLabelItemEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "entity");
        super(p2);
        super.b = p3;
        super.e(p2);
        super.initView();
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.BreakUpAddLabelItemView p0, android.view.View p1)
    {
        com.yunke.helper.ui.BreakUpAddLabelItemView.f(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.BreakUpAddLabelItemView p0, android.view.View p1)
    {
        com.yunke.helper.ui.BreakUpAddLabelItemView.g(p0, p1);
        return;
    }

    public static final synthetic com.yunke.common.net.entity.BreakUpLabelItemEntity d(com.yunke.helper.ui.BreakUpAddLabelItemView p0)
    {
        return p0.b;
    }

    private static final void f(com.yunke.helper.ui.BreakUpAddLabelItemView p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if ((!android.text.TextUtils.isEmpty(p2.b.getStartText())) || (!android.text.TextUtils.isEmpty(p2.b.getEndText()))) {
            int v3_7 = Integer.valueOf(p2.b.getEndText()).intValue();
            int v0_2 = Integer.valueOf(p2.b.getStartText());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "valueOf(mData.startText)");
            if ((v3_7 - v0_2.intValue()) >= 1) {
                com.yunke.helper.ui.BreakUpAddLabelItemView$OnSelectedListener v2_1 = p2.a;
                if (v2_1 != null) {
                    v2_1.a();
                }
                return;
            } else {
                com.yunke.helper.util.f.a("开始数量必须小于结束数量");
                return;
            }
        } else {
            com.yunke.helper.util.f.a("请输入开始和结束数量");
            return;
        }
    }

    private static final void g(com.yunke.helper.ui.BreakUpAddLabelItemView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.ui.BreakUpAddLabelItemView$OnSelectedListener v0_1 = p0.a;
        if (v0_1 != null) {
            v0_1.b();
        }
        return;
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
                int v2_5 = 0;
            } else {
                v2_5 = 1;
            }
            v0_1.setEnabled(v2_5);
        }
        android.widget.TextView v0_2 = this.e;
        if (v0_2 != null) {
            boolean v3_2;
            if (!this.b.isEnd()) {
                v3_2 = 8;
            } else {
                v3_2 = 0;
            }
            v0_2.setVisibility(v3_2);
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

    public final void e(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.widget.TextView v2_9 = android.view.LayoutInflater.from(this.getContext()).inflate(2131559563, this);
        this.d = ((android.widget.EditText) v2_9.findViewById(2131362993));
        this.c = ((android.widget.EditText) v2_9.findViewById(2131362991));
        this.g = ((android.widget.TextView) v2_9.findViewById(2131364967));
        this.f = ((android.widget.TextView) v2_9.findViewById(2131365278));
        this.e = ((androidx.constraintlayout.widget.ConstraintLayout) v2_9.findViewById(2131362433));
        this.initView();
        android.widget.TextView v2_4 = this.c;
        if (v2_4 != null) {
            v2_4.addTextChangedListener(new com.yunke.helper.ui.BreakUpAddLabelItemView$init11$1(this));
        }
        android.widget.TextView v2_5 = this.d;
        if (v2_5 != null) {
            v2_5.addTextChangedListener(new com.yunke.helper.ui.BreakUpAddLabelItemView$init11$2(this));
        }
        android.widget.TextView v2_6 = this.g;
        if (v2_6 != null) {
            v2_6.setOnClickListener(new com.yunke.helper.ui.l0(this));
        }
        android.widget.TextView v2_8 = this.f;
        if (v2_8 != null) {
            v2_8.setOnClickListener(new com.yunke.helper.ui.m0(this));
        }
        return;
    }

    public final com.yunke.common.net.entity.BreakUpLabelItemEntity getData()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.BreakUpAddLabelItemView h(com.yunke.helper.ui.BreakUpAddLabelItemView$OnSelectedListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.a = p2;
        return this;
    }

    public final void i(com.yunke.common.net.entity.BreakUpLabelItemEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "entity");
        this.b = p2;
        this.initView();
        return;
    }
}
