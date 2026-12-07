package com.yunke.helper.ui.tiktok.view;
public final class CommentFilterWordView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int c = 8;
    private final android.content.Context a;
    private final com.yunke.helper.ui.tiktok.view.CommentFilterWordView$OnViewClickListener b;

    static CommentFilterWordView()
    {
        return;
    }

    public CommentFilterWordView(android.content.Context p6, com.yunke.helper.ui.tiktok.view.CommentFilterWordView$OnViewClickListener p7, com.yunke.helper.ui.tiktok.view.CommentFilterWordView$CommentFileterWordModel p8)
    {
        int v1_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "mListener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
        super(p6);
        super.a = p6;
        super.b = p7;
        com.yunke.helper.ui.tiktok.view.a v7_4 = com.yunke.helper.ui.databinding.ItemCommentFilterWordBinding.inflate(android.view.LayoutInflater.from(p6), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "inflate(LayoutInflater.from(mContext), this, true)");
        int v2 = 8;
        if ((!p8.f()) || (kotlin.jvm.internal.Intrinsics.areEqual(p8.h(), "add"))) {
            v1_3 = 8;
        } else {
            v1_3 = 0;
        }
        int v1_6;
        v7_4.ivRemove.setVisibility(v1_3);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8.h(), "add")) {
            v1_6 = 8;
        } else {
            v1_6 = 0;
        }
        int v1_9;
        v7_4.ivAdd.setVisibility(v1_6);
        androidx.constraintlayout.widget.ConstraintLayout v0_7 = v7_4.tvTitle;
        if (kotlin.jvm.internal.Intrinsics.areEqual(p8.h(), "add")) {
            v1_9 = "";
        } else {
            v1_9 = p8.h();
        }
        v0_7.setText(v1_9);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8.h(), "add")) {
            v7_4.tvTitle.setText(p8.h());
            if (!p8.f()) {
                v2 = 0;
            }
            int v1_13;
            v7_4.ivSelected.setVisibility(v2);
            if (!p8.g()) {
                v1_13 = 2131232149;
            } else {
                v1_13 = 2131231391;
            }
            v7_4.ivSelected.setImageResource(v1_13);
            if ((!p8.g()) && (!p8.f())) {
                v7_4.tvTitle.setTextColor(android.graphics.Color.parseColor("#FF999999"));
                v7_4.clItem.setBackground(p6.getDrawable(2131233123));
            } else {
                v7_4.tvTitle.setTextColor(android.graphics.Color.parseColor("#FF1677FF"));
                v7_4.clItem.setBackground(p6.getDrawable(2131233124));
            }
        } else {
            v7_4.clItem.setBackground(p6.getDrawable(2131233122));
        }
        v7_4.clItem.setOnClickListener(new com.yunke.helper.ui.tiktok.view.a(p8, super));
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.tiktok.view.CommentFilterWordView$CommentFileterWordModel p0, com.yunke.helper.ui.tiktok.view.CommentFilterWordView p1, android.view.View p2)
    {
        com.yunke.helper.ui.tiktok.view.CommentFilterWordView.c(p0, p1, p2);
        return;
    }

    private static final void c(com.yunke.helper.ui.tiktok.view.CommentFilterWordView$CommentFileterWordModel p1, com.yunke.helper.ui.tiktok.view.CommentFilterWordView p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p1.h(), "add")) {
            if (!p1.f()) {
                p2.b.b();
                return;
            } else {
                p2.b.onDelete();
                return;
            }
        } else {
            p2.b.a();
            return;
        }
    }

    public final android.content.Context getMContext()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.tiktok.view.CommentFilterWordView$OnViewClickListener getMListener()
    {
        return this.b;
    }
}
