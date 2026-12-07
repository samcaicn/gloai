package com.yunke.helper.ui.followersWork.view;
public final class FollowersTiktokChooseNumberView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ViewTiktokFollowersChooseItemBinding a;
    private int b;
    private int c;

    static FollowersTiktokChooseNumberView()
    {
        return;
    }

    public FollowersTiktokChooseNumberView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.c = 200;
        super.initView();
        return;
    }

    public synthetic FollowersTiktokChooseNumberView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.followersWork.view.FollowersTiktokChooseNumberView p0, float p1, float p2)
    {
        com.yunke.helper.ui.followersWork.view.FollowersTiktokChooseNumberView.c(p0, p1, p2);
        return;
    }

    private static final void c(com.yunke.helper.ui.followersWork.view.FollowersTiktokChooseNumberView p1, float p2, float p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.b = ((int) p2);
        p1.c = ((int) p3);
        return;
    }

    private final void initView()
    {
        com.yunke.helper.DoubleSlideSeekBar v0_2 = com.yunke.helper.ui.databinding.ViewTiktokFollowersChooseItemBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_2;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.seekBar.setOnRangeListener(new com.yunke.helper.ui.followersWork.view.a(this));
        return;
    }

    public final void d(int p2, int p3)
    {
        this.b = p2;
        this.c = p3;
        com.yunke.helper.DoubleSlideSeekBar v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.seekBar.g(p2, p3);
        return;
    }

    public final int getMaxAge()
    {
        return this.c;
    }

    public final int getMinAge()
    {
        return this.b;
    }
}
