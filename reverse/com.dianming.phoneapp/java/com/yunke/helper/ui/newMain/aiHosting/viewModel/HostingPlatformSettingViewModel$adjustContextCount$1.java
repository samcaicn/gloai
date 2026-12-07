package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingPlatformSettingViewModel$adjustContextCount$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic int a;

    HostingPlatformSettingViewModel$adjustContextCount$1(int p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState a(com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "it");
        return com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.r(p21, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, kotlin.ranges.RangesKt.coerceIn((p21.t() + this.a), 0, 100), 0, 49151, 0);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p1));
    }
}
