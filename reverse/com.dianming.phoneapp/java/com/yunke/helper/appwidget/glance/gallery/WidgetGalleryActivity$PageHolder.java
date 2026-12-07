package com.yunke.helper.appwidget.glance.gallery;
final class WidgetGalleryActivity$PageHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private final android.view.View dot1;
    private final android.view.View dot2;
    private final android.view.View dot3;
    private final android.widget.ImageView image;
    private final android.widget.TextView line1;
    private final android.widget.TextView line2;

    public WidgetGalleryActivity$PageHolder(android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super(p3);
        String v0_14 = p3.findViewById(2131366089);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "view.findViewById(com.yu…i.R.id.tv_tut_page_line1)");
        super.line1 = ((android.widget.TextView) v0_14);
        String v0_2 = p3.findViewById(2131366090);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "view.findViewById(com.yu…i.R.id.tv_tut_page_line2)");
        super.line2 = ((android.widget.TextView) v0_2);
        String v0_5 = p3.findViewById(2131363813);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "view.findViewById(com.yu…i.R.id.iv_tut_page_image)");
        super.image = ((android.widget.ImageView) v0_5);
        String v0_8 = p3.findViewById(2131362924);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "view.findViewById(com.yu…r.ui.R.id.dot_tut_page_1)");
        super.dot1 = v0_8;
        String v0_11 = p3.findViewById(2131362925);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "view.findViewById(com.yu…r.ui.R.id.dot_tut_page_2)");
        super.dot2 = v0_11;
        android.view.View v3_1 = p3.findViewById(2131362926);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "view.findViewById(com.yu…r.ui.R.id.dot_tut_page_3)");
        super.dot3 = v3_1;
        return;
    }

    public final android.view.View getDot1()
    {
        return this.dot1;
    }

    public final android.view.View getDot2()
    {
        return this.dot2;
    }

    public final android.view.View getDot3()
    {
        return this.dot3;
    }

    public final android.widget.ImageView getImage()
    {
        return this.image;
    }

    public final android.widget.TextView getLine1()
    {
        return this.line1;
    }

    public final android.widget.TextView getLine2()
    {
        return this.line2;
    }
}
