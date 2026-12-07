package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$initWxId$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MainViewModel a;

    MainViewModel$initWxId$1(com.yunke.helper.ui.home.viewmodel.MainViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        if (!android.text.TextUtils.isEmpty(p3.getData())) {
            com.yunke.common.utils.b0.s("key_appid", p3.getData());
            com.yunke.helper.ui.home.viewmodel.MainViewModel v0_1 = this.a;
            String v3_1 = p3.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "body.data");
            com.yunke.helper.ui.home.viewmodel.MainViewModel.d(v0_1, v3_1);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
