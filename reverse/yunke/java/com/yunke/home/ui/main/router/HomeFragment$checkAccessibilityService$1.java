package com.yunke.home.ui.main.router;
final class HomeFragment$checkAccessibilityService$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.router.HomeFragment this$0;

    public HomeFragment$checkAccessibilityService$1(com.yunke.home.ui.main.router.HomeFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.router.HomeFragment$checkAccessibilityService$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.router.HomeFragment$checkAccessibilityService$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p17)
    {
        Boolean v1_1 = kotlin.coroutines.intrinsics.a.e();
        Boolean v2_2 = this.label;
        if (v2_2 == null) {
            kotlin.e.b(p17);
            com.yunke.base.utils.WorkPhonePermissionsUtil.a.b();
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(2500, this) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p17);
            }
        }
        Boolean v1_2 = com.yunke.base.YKAppContext.Companion;
        if (!com.android.lib.base.utils.a.g(v1_2.getContext(), i2.a.a.a(v1_2.getContext()))) {
            android.content.Context v5 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "requireContext(...)");
            new y1.a$a(this.this$0.requireContext()).i(d4.a.a(1)).p(d4.a.a(0)).h(0).n(1).o(0).k(0).j(d4.a.a(0)).d(new com.yunke.home.ui.dialog.CommonAlignLeftDialog(v5, "辅助功能未开启", "1、系统设置->其他设置->无障碍->已下载应用->点击【导播台】\n\n2、系统设置->应用->导播台，点击右上角3个点，点击【允许受限制的设置】\n\n 若还未恢复，请重启手机。", 1, 0, 0, 0, 0, 0, 496, 0)).J();
        }
        return kotlin.l.a;
    }
}
