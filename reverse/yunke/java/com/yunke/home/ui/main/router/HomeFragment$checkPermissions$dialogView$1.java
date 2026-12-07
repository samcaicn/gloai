package com.yunke.home.ui.main.router;
final class HomeFragment$checkPermissions$dialogView$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.router.HomeFragment this$0;

    public HomeFragment$checkPermissions$dialogView$1(com.yunke.home.ui.main.router.HomeFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.lxj.xpopup.core.BasePopupView) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.lxj.xpopup.core.BasePopupView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        this.this$0.requireActivity().startActivity(new android.content.Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM"));
        return;
    }
}
