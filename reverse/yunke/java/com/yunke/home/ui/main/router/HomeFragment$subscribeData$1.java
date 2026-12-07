package com.yunke.home.ui.main.router;
final class HomeFragment$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.router.HomeFragment this$0;

    public HomeFragment$subscribeData$1(com.yunke.home.ui.main.router.HomeFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p21)
    {
        if (!(p21 instanceof com.android.lib.base.data.a)) {
            int v3 = 0;
            if (!(p21 instanceof p.a)) {
                if ((p21 instanceof p.b)) {
                    this.this$0.dismissLoadingDialog();
                    Boolean v1_4 = ((p.b) p21).a().getMessage();
                    if (v1_4 == null) {
                        v1_4 = "图层初始化失败";
                    }
                    if ((!kotlin.text.StringsKt__StringsKt.K(v1_4, "24小时", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(v1_4, "授权失败", 0, 2, 0))) {
                        android.content.Context v8_0 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_0, "requireContext(...)");
                        com.yunke.home.ui.dialog.CommonDialog v7_1 = new com.yunke.home.ui.dialog.CommonDialog(v8_0, "错误", "图层初始化失败，请确保网络正常后，重启导播台", 0, 0, "立即重启导播台", 0, new com.yunke.home.ui.main.router.HomeFragment$subscribeData$1$dialogView$2(this.this$0), 0, 336, 0);
                    } else {
                        String v9_1 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "requireContext(...)");
                        v7_1 = new com.yunke.home.ui.dialog.CommonDialog(v9_1, "SDK授权问题", "检测到SDK授权问题，可能是24小时内重复请求导致。建议:\n\n1. 检查网络连接是否正常\n2. 等待一段时间后重试\n3. 如问题持续，请重启应用\n\n是否现在重启应用？", 1, "稍后重试", "重启应用", 0, new com.yunke.home.ui.main.router.HomeFragment$subscribeData$1$dialogView$1(this.this$0), 0, 320, 0);
                    }
                    Boolean v1_13 = Boolean.FALSE;
                    new y1.a$a(this.this$0.requireContext()).i(Boolean.TRUE).p(v1_13).h(0).n(1).o(v3).k(v3).j(v1_13).d(v7_1).J();
                }
            } else {
                this.this$0.dismissLoadingDialog();
                if (((Boolean) ((p.a) p21).c()).booleanValue()) {
                    int v2_0 = new Object[0];
                    timber.log.Timber.a.a("LanSoContext.init success", v2_0);
                    return;
                }
            }
            return;
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}
