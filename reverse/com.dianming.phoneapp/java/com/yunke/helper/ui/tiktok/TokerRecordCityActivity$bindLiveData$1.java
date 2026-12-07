package com.yunke.helper.ui.tiktok;
final class TokerRecordCityActivity$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.tiktok.TokerRecordCityActivity a;

    TokerRecordCityActivity$bindLiveData$1(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.WebViewJcUrlModel p5)
    {
        if ((p5 != null) && (!android.text.TextUtils.isEmpty(p5.getContent()))) {
            com.yunke.helper.ui.WebviewView v0_0 = com.yunke.helper.ui.tiktok.TokerRecordCityActivity.M(this.a);
            com.yunke.helper.ui.databinding.ActivityTiktokTokerCityRecordBinding v1 = 0;
            if (v0_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_0 = 0;
            }
            v0_0.webView.setBg(3);
            com.yunke.helper.ui.WebviewView v0_3 = com.yunke.helper.ui.tiktok.TokerRecordCityActivity.M(this.a);
            if (v0_3 != null) {
                v1 = v0_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.webView.b(p5.getContent());
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.WebViewJcUrlModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
