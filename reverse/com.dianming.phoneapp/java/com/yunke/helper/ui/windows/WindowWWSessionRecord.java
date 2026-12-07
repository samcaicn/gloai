package com.yunke.helper.ui.windows;
public final class WindowWWSessionRecord extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.WindowWwSessionRecordBinding a;
    private com.yunke.helper.ui.windows.adapter.WindowWWSessionRecordAdapter b;

    static WindowWWSessionRecord()
    {
        return;
    }

    public WindowWWSessionRecord(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.b = new com.yunke.helper.ui.windows.adapter.WindowWWSessionRecordAdapter();
        super.c(p2);
        return;
    }

    public static final synthetic void b(com.yunke.helper.ui.windows.WindowWWSessionRecord p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private final void c(android.content.Context p6)
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        androidx.recyclerview.widget.DividerItemDecoration v0_9 = com.yunke.helper.ui.databinding.WindowWwSessionRecordBinding.inflate(android.view.LayoutInflater.from(p6), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_9;
        this.b.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        androidx.recyclerview.widget.DividerItemDecoration v0_2 = this.a;
        com.yunke.helper.ui.databinding.WindowWwSessionRecordBinding v2_1 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.rvSessionRecord.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(p6));
        androidx.recyclerview.widget.DividerItemDecoration v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvSessionRecord.setAdapter(this.b);
        androidx.recyclerview.widget.DividerItemDecoration v0_7 = new androidx.recyclerview.widget.DividerItemDecoration(p6, 1);
        androidx.recyclerview.widget.RecyclerView v6_1 = androidx.core.content.ContextCompat.getDrawable(p6, 2131232645);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
        v0_7.setDrawable(v6_1);
        androidx.recyclerview.widget.RecyclerView v6_2 = this.a;
        if (v6_2 != null) {
            v2_1 = v6_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_1.rvSessionRecord.addItemDecoration(v0_7);
        return;
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "event");
        return super.dispatchKeyEvent(p2);
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        this.setVisibility(0);
        return;
    }

    protected void onDetachedFromWindow()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
        return;
    }

    public final void onSessionRecord(java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "event");
        com.yunke.util.GsonUtils.a.d(p2);
        if (p2.size() > 0) {
            this.b.setNewInstance(p2);
        }
        return;
    }

    public void setVisibility(int p3)
    {
        if (p3 == null) {
            super.setVisibility(p3);
        }
        com.yunke.helper.ui.windows.WindowWWSessionRecord$setVisibility$1 v1_1;
        android.view.animation.Animation v0_0 = this.getContext();
        if (p3 != null) {
            v1_1 = 2130772006;
        } else {
            v1_1 = 2130772004;
        }
        android.view.animation.Animation v0_1 = android.view.animation.AnimationUtils.loadAnimation(v0_0, v1_1);
        v0_1.setAnimationListener(new com.yunke.helper.ui.windows.WindowWWSessionRecord$setVisibility$1(p3, this));
        androidx.constraintlayout.widget.ConstraintLayout v3_1 = this.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        v3_1.clContainer.startAnimation(v0_1);
        return;
    }
}
