package com.yunke.helper.ui.home.viewmodel;
public final class MainShareViewModel$getADModel$1 extends com.yunke.net.a {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel b;

    MainShareViewModel$getADModel$1(int p1, com.yunke.helper.ui.home.viewmodel.MainShareViewModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("-----onError--");
        v0_2.append(v3_2);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.d("-----onSuccess--");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        if ((p3 != null) && (p3.getData() != null)) {
            androidx.lifecycle.MutableLiveData v0_9 = this.a;
            if (v0_9 != 1) {
                if (v0_9 != null) {
                    if (v0_9 == 2) {
                        this.b.x().setValue(p3.getData());
                    }
                } else {
                    this.b.x().setValue(p3.getData());
                    this.b.y().setValue(p3.getData());
                    return;
                }
            } else {
                this.b.y().setValue(p3.getData());
                return;
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
