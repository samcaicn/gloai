package com.yunke.home.view;
public final class ChooseMaterialEnterView extends androidx.constraintlayout.widget.ConstraintLayout {
    public final com.yunke.home.databinding.ViewChooseMaterialEnterBinding a;

    public ChooseMaterialEnterView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public ChooseMaterialEnterView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public ChooseMaterialEnterView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        com.yunke.home.databinding.ViewChooseMaterialEnterBinding v2_2 = com.yunke.home.databinding.ViewChooseMaterialEnterBinding.inflate(android.view.LayoutInflater.from(p2), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "inflate(...)");
        super.a = v2_2;
        return;
    }

    public synthetic ChooseMaterialEnterView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic void d(com.yunke.home.view.ChooseMaterialEnterView p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.c(p1, p2);
        return;
    }

    public final void a(int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        this.a.tvTitle.setText(p3);
        this.a.ivIcon.setImageResource(p2);
        return;
    }

    public final void b(int p3)
    {
        int v3_1;
        this.a.tvBadgeCount.setText(String.valueOf(p3));
        if (p3 <= 0) {
            v3_1 = 8;
        } else {
            v3_1 = 0;
        }
        this.a.tvBadgeCount.setVisibility(v3_1);
        return;
    }

    public final void c(String p2, boolean p3)
    {
        int v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.a.tvBadgeCount.setText(p2);
        if (!p3) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        this.a.tvBadgeCount.setVisibility(v2_1);
        return;
    }

    public final void setBadgeClickListener(android.view.View$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "clickListener");
        this.a.tvBadgeCount.setOnClickListener(p2);
        return;
    }

    public void setEnabled(boolean p2)
    {
        android.content.res.ColorStateList v1_1;
        super.setEnabled(p2);
        this.a.ivIcon.setEnabled(p2);
        androidx.appcompat.widget.AppCompatImageView v0_3 = this.a.ivIcon;
        if (p2 == 0) {
            v1_1 = android.content.res.ColorStateList.valueOf(w.d.a(this, com.yunke.base.R$color.opacity50_white));
        } else {
            v1_1 = 0;
        }
        v0_3.setImageTintList(v1_1);
        return;
    }
}
