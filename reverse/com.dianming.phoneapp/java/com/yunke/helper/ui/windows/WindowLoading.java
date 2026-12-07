package com.yunke.helper.ui.windows;
public final class WindowLoading extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.FlLoadingBinding a;
    private com.yunke.common.net.entity.TaskEntity b;

    static WindowLoading()
    {
        return;
    }

    public WindowLoading(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.c(p2);
        return;
    }

    private final void b()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_latest_task");
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_latest_task");
        return;
    }

    private final void c(android.content.Context p1)
    {
        return;
    }

    public final com.yunke.common.net.entity.TaskEntity getTaskData()
    {
        return this.b;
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

    public final void setTaskData(com.yunke.common.net.entity.TaskEntity p1)
    {
        this.b = p1;
        return;
    }
}
