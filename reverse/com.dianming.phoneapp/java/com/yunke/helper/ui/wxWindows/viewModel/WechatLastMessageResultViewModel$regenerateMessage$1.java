package com.yunke.helper.ui.wxWindows.viewModel;
public final class WechatLastMessageResultViewModel$regenerateMessage$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.viewModel.WechatLastMessageResultViewModel a;

    WechatLastMessageResultViewModel$regenerateMessage$1(com.yunke.helper.ui.wxWindows.viewModel.WechatLastMessageResultViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStringDataEntity p2)
    {
        super.onError(p2);
        this.a.b().setValue(Integer.valueOf(-1));
        return;
    }

    public void b(com.yunke.entity.YunkeStringDataEntity p4)
    {
        androidx.lifecycle.MutableLiveData v4_4;
        if (p4 == null) {
            v4_4 = 0;
        } else {
            v4_4 = p4.getData();
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("----分析---");
        v1_1.append(v4_4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        this.a.b().setValue(Integer.valueOf(1));
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStringDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.b().setValue(Integer.valueOf(-2));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStringDataEntity) p1));
        return;
    }
}
