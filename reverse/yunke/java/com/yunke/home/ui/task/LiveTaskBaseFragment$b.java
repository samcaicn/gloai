package com.yunke.home.ui.task;
public final class LiveTaskBaseFragment$b implements c1.b {
    public final synthetic com.yunke.home.ui.task.LiveTaskBaseFragment a;

    public LiveTaskBaseFragment$b(com.yunke.home.ui.task.LiveTaskBaseFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p1)
    {
        androidx.fragment.app.FragmentActivity v0_2 = this.a.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireActivity(...)");
        v0_2.finish();
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p1)
    {
        return;
    }
}
