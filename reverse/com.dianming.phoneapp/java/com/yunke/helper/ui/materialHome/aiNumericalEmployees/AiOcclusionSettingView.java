package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiOcclusionSettingView extends android.widget.LinearLayout {
    public static final int c = 8;
    private final com.yunke.helper.ui.databinding.ViewAiOcclusionSettingBinding a;
    private int b;

    static AiOcclusionSettingView()
    {
        return;
    }

    public AiOcclusionSettingView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        int v2_3 = com.yunke.helper.ui.databinding.ViewAiOcclusionSettingBinding.inflate(android.view.LayoutInflater.from(p2), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "inflate(LayoutInflater.from(context), this, true)");
        super.a = v2_3;
        super.c();
        super.setOcclusionStatus(0);
        return;
    }

    public synthetic AiOcclusionSettingView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiOcclusionSettingView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiOcclusionSettingView.d(p0, p1);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiOcclusionSettingView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiOcclusionSettingView.e(p0, p1);
        return;
    }

    private final void c()
    {
        this.a.clOcclusionOn.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.j0(this));
        this.a.clOcclusionOff.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.k0(this));
        return;
    }

    private static final void d(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiOcclusionSettingView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.setOcclusionStatus(1);
        return;
    }

    private static final void e(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiOcclusionSettingView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.setOcclusionStatus(0);
        return;
    }

    public final int getOcclusionStatus()
    {
        return this.b;
    }

    public final void setOcclusionStatus(int p5)
    {
        this.b = p5;
        int v0 = 0;
        int v1 = 1;
        if (p5 != 1) {
            v1 = 0;
        }
        int v3_0;
        this.a.clOcclusionOn.setSelected(v1);
        this.a.tvOcclusionOn.setSelected(v1);
        if (v1 == 0) {
            v3_0 = 8;
        } else {
            v3_0 = 0;
        }
        this.a.ivOcclusionOn.setVisibility(v3_0);
        this.a.clOcclusionOff.setSelected((v1 ^ 1));
        this.a.tvOcclusionOff.setSelected((v1 ^ 1));
        if (v1 != 0) {
            v0 = 8;
        }
        this.a.ivOcclusionOff.setVisibility(v0);
        return;
    }
}
