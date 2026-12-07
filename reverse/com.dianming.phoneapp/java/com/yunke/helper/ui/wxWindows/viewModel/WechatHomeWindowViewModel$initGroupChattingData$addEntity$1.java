package com.yunke.helper.ui.wxWindows.viewModel;
final class WechatHomeWindowViewModel$initGroupChattingData$addEntity$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel a;
    final synthetic java.util.ArrayList b;

    WechatHomeWindowViewModel$initGroupChattingData$addEntity$1(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel p1, java.util.ArrayList p2)
    {
        this.a = p1;
        this.b = p2;
        super(2);
        return;
    }

    public final void a(String p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "name");
        if (this.a.p(p8, "key_windown_chat_menu") != null) {
            this.b.add(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel.e(this.a, p8, p9, 0, 4, 0));
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
