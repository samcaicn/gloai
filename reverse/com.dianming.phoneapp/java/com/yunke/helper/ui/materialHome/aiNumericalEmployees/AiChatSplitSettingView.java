package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiChatSplitSettingView extends android.widget.LinearLayout {
    public static final int c = 8;
    private final com.yunke.helper.ui.databinding.ViewAiChatSplitSettingBinding a;
    private int b;

    static AiChatSplitSettingView()
    {
        return;
    }

    public AiChatSplitSettingView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        int v2_3 = com.yunke.helper.ui.databinding.ViewAiChatSplitSettingBinding.inflate(android.view.LayoutInflater.from(p2), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "inflate(LayoutInflater.from(context), this, true)");
        super.a = v2_3;
        super.c();
        super.setChooseNumber(0);
        return;
    }

    public synthetic AiChatSplitSettingView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView.e(p0, p1);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView.d(p0, p1);
        return;
    }

    private final void c()
    {
        this.a.clSplitSession.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.a(this));
        this.a.clSplitPerson.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.b(this));
        return;
    }

    private static final void d(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.setChooseNumber(0);
        return;
    }

    private static final void e(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.setChooseNumber(1);
        return;
    }

    public final int getSelectedIndex()
    {
        return this.b;
    }

    public final void setChooseNumber(int p8)
    {
        this.b = p8;
        int v1_2 = this.a;
        int v2_5 = this.a;
        java.util.Iterator v0_3 = kotlin.collections.CollectionsKt.listOf(new kotlin.Triple[] {new kotlin.Triple(v1_2.clSplitSession, v1_2.tvSplitSession, v1_2.ivSplitSession), new kotlin.Triple(v2_5.clSplitPerson, v2_5.tvSplitPerson, v2_5.ivSplitPerson)})).iterator();
        int v2_1 = 0;
        while (v0_3.hasNext()) {
            android.widget.ImageView v3_1 = v0_3.next();
            int v4_1 = (v2_1 + 1);
            if (v2_1 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v2_3;
            android.widget.ImageView v3_2 = ((kotlin.Triple) v3_1);
            android.widget.TextView v6_1 = ((android.widget.TextView) v3_2.component2());
            android.widget.ImageView v3_4 = ((android.widget.ImageView) v3_2.component3());
            if (v2_1 != p8) {
                v2_3 = 0;
            } else {
                v2_3 = 1;
            }
            int v2_4;
            ((androidx.constraintlayout.widget.ConstraintLayout) v3_2.component1()).setSelected(v2_3);
            v6_1.setSelected(v2_3);
            if (v2_3 == 0) {
                v2_4 = 8;
            } else {
                v2_4 = 0;
            }
            v3_4.setVisibility(v2_4);
            v2_1 = v4_1;
        }
        return;
    }
}
