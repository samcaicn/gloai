package com.yunke.helper.ui.home.viewmodel;
public final class MainShareViewModel$checkUpdateVersion$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel a;
    final synthetic boolean b;
    final synthetic String c;
    final synthetic int d;

    MainShareViewModel$checkUpdateVersion$1(com.yunke.helper.ui.home.viewmodel.MainShareViewModel p1, boolean p2, String p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a(com.yunke.common.net.entity.UpdateAppEntity p2)
    {
        super.onError(p2);
        if ((p2 != null) && ((!android.text.TextUtils.isEmpty(p2.getMessage())) && ((kotlin.jvm.internal.Intrinsics.areEqual("暂无新版本", p2.getMessage())) && (!this.b)))) {
            com.yunke.helper.util.f.a("暂无新版本!");
        }
        return;
    }

    public void b(com.yunke.common.net.entity.UpdateAppEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        this.a.M().setValue(p2);
        if ((!this.b) && ((p2.getData() != null) && ((!android.text.TextUtils.isEmpty(this.c)) && ((!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.UpdateEntity) p2.getData()).getVersion())) && ((((com.yunke.common.net.entity.UpdateEntity) p2.getData()).getVersionCode() > 0) && (this.d >= ((com.yunke.common.net.entity.UpdateEntity) p2.getData()).getVersionCode())))))) {
            com.yunke.helper.util.f.a("暂无新版本!");
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.UpdateAppEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.UpdateAppEntity) p1));
        return;
    }
}
