package com.yunke.helper.ui.home;
final class MainActivity$bindLiveData$7 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.home.MainActivity a;

    MainActivity$bindLiveData$7(com.yunke.helper.ui.home.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.common.net.entity.UpdateAppEntity p3)
    {
        com.yunke.helper.ui.home.MainActivity v0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        com.yunke.helper.ui.home.MainActivity.R(v0, p3);
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((com.yunke.common.net.entity.UpdateAppEntity) p1));
        return;
    }
}
