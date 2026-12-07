package com.yunke.helper.ui.windows;
public final class Windows$windowDepositAiNew$1$2$onWindowShow$1 extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {

    Windows$windowDepositAiNew$1$2$onWindowShow$1()
    {
        return;
    }

    public void getItemOffsets(android.graphics.Rect p2, android.view.View p3, androidx.recyclerview.widget.RecyclerView p4, androidx.recyclerview.widget.RecyclerView$State p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "outRect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "state");
        super.getItemOffsets(p2, p3, p4, p5);
        if (p4.getChildAdapterPosition(p3) != (p5.getItemCount() - 1)) {
            p2.bottom = com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 10);
        }
        return;
    }
}
