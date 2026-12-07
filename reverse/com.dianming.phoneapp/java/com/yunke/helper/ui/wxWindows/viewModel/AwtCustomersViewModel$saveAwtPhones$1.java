package com.yunke.helper.ui.wxWindows.viewModel;
public final class AwtCustomersViewModel$saveAwtPhones$1 extends com.yunke.net.a {
    final synthetic boolean a;
    final synthetic com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel b;
    final synthetic android.content.Context c;

    AwtCustomersViewModel$saveAwtPhones$1(boolean p1, com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel p2, android.content.Context p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        com.yunke.util.LogUtils.a.c("---失败，请稍后重试！");
        com.yunke.common.util.a.b(this.c, "失败，请稍后重试！");
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("WindowContactInfo--saveAwtPhones onError");
        v0_2.append(v3_2);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.LogUtils.a.c("---网络异常");
        com.yunke.common.util.a.b(this.c, "网络异常，请检查网络设置");
        com.yunke.util.j.d("WindowContactInfo--saveAwtPhones 网络异常");
        this.b.c().setValue(Boolean.FALSE);
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        StringBuilder v2_1;
        if (p5 == null) {
            v2_1 = 0;
        } else {
            v2_1 = ((com.yunke.common.net.entity.AwtSaveInfoEntity) p5.getData());
        }
        androidx.lifecycle.MutableLiveData v0_8 = com.yunke.util.GsonUtils.a.d(v2_1);
        StringBuilder v2_0 = new StringBuilder();
        v2_0.append("WindowContactInfo--onSuccess ");
        v2_0.append(v0_8);
        com.yunke.util.j.d(v2_0.toString());
        if (this.a) {
            com.yunke.util.LogUtils.a.c("删除的不管了");
            com.yunke.common.util.a.b(this.c, "删除成功");
            return;
        } else {
            if ((p5 == null) || (p5.getData() == null)) {
                this.b.d().setValue(0);
                return;
            } else {
                this.b.d().setValue(p5.getData());
                return;
            }
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
