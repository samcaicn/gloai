package com.yunke.helper.ui.wxWindows.viewModel;
public final class WechatHomeWindowViewModel$getGptChattingNews$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel a;

    WechatHomeWindowViewModel$getGptChattingNews$1(com.yunke.helper.ui.wxWindows.viewModel.WechatHomeWindowViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataIntEntity p2)
    {
        super.onError(p2);
        this.a.o().setValue(Integer.valueOf(0));
        return;
    }

    public void b(com.yunke.common.net.entity.DataIntEntity p2)
    {
        if (p2 == null) {
            this.a.o().setValue(Integer.valueOf(0));
            return;
        } else {
            this.a.o().setValue(Integer.valueOf(p2.getData()));
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataIntEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.o().setValue(Integer.valueOf(0));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.DataIntEntity) p1));
        return;
    }
}
