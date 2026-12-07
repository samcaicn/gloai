package com.yunke.aioutbound.view.wxqueue;
public final class WxQueueViewModel extends androidx.lifecycle.ViewModel {
    public final String a;
    public final kotlinx.coroutines.CoroutineScope b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.MutableLiveData h;
    public final androidx.lifecycle.MutableLiveData i;
    public final androidx.lifecycle.MutableLiveData j;
    public final androidx.lifecycle.MutableLiveData k;
    public final androidx.lifecycle.MutableLiveData l;
    public volatile boolean m;
    public kotlinx.coroutines.Job n;

    public WxQueueViewModel()
    {
        this.a = "WxQueueViewModel";
        this.b = ax3.y(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0));
        androidx.lifecycle.MutableLiveData v0_2 = new androidx.lifecycle.MutableLiveData();
        this.c = v0_2;
        this.d = v0_2;
        androidx.lifecycle.MutableLiveData v0_4 = new androidx.lifecycle.MutableLiveData();
        this.e = v0_4;
        this.f = v0_4;
        androidx.lifecycle.MutableLiveData v0_6 = new androidx.lifecycle.MutableLiveData();
        this.g = v0_6;
        this.h = v0_6;
        Boolean v1_0 = Boolean.FALSE;
        androidx.lifecycle.MutableLiveData v0_8 = new androidx.lifecycle.MutableLiveData(v1_0);
        this.i = v0_8;
        this.j = v0_8;
        androidx.lifecycle.MutableLiveData v0_10 = new androidx.lifecycle.MutableLiveData(v1_0);
        this.k = v0_10;
        this.l = v0_10;
        return;
    }

    public static final synthetic boolean a(com.yunke.aioutbound.view.wxqueue.WxQueueViewModel p0)
    {
        return p0.m;
    }

    public static final synthetic String b(com.yunke.aioutbound.view.wxqueue.WxQueueViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.aioutbound.view.wxqueue.WxQueueViewModel p0)
    {
        return p0.k;
    }

    public static final kotlin.Unit d(com.yunke.aioutbound.view.wxqueue.WxQueueViewModel p1, String p2)
    {
        p1.getClass();
        java.util.List v2_1 = com.yunke.module_db.manage.WxQueueDbManage.INSTANCE.queryByTask(p2);
        p1.c.postValue(v2_1);
        p1.f(v2_1);
        return kotlin.Unit.INSTANCE;
    }

    public final void e(com.yunke.aioutbound.view.wxqueue.WxQueueActivity p9, String p10)
    {
        p9.getClass();
        p10.getClass();
        Boolean v1_1 = Boolean.TRUE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.i.getValue(), v1_1)) {
            this.m = 0;
            this.i.postValue(v1_1);
            this.k.postValue(Boolean.FALSE);
            this.n = kotlinx.coroutines.BuildersKt.launch$default(this.b, 0, 0, new x35(p10, this, p9, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void f(java.util.List p6)
    {
        int v3;
        int v0_0 = (((Iterable) p6) instanceof java.util.Collection);
        int v1 = 0;
        if ((v0_0 == 0) || (!((java.util.Collection) ((Iterable) p6)).isEmpty())) {
            int v2_0 = ((Iterable) p6).iterator();
            v3 = 0;
            while (v2_0.hasNext()) {
                if (((com.yunke.module_db.bean.WxQueueItemDbBean) v2_0.next()).getStatus() == 0) {
                    v3++;
                    if (v3 < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        } else {
            v3 = 0;
        }
        if ((v0_0 == 0) || (!((java.util.Collection) ((Iterable) p6)).isEmpty())) {
            String v6_2 = ((Iterable) p6).iterator();
            while (v6_2.hasNext()) {
                if (((com.yunke.module_db.bean.WxQueueItemDbBean) v6_2.next()).getStatus() == 2) {
                    v1++;
                    if (v1 < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        String v6_4 = new StringBuilder("待处理：");
        v6_4.append(v3);
        v6_4.append("  已完成：");
        v6_4.append(v1);
        this.e.postValue(v6_4.toString());
        return;
    }

    public final void onCleared()
    {
        this.m = 1;
        kotlinx.coroutines.Job v1 = this.n;
        if (v1 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v1, 0, 1, 0);
        }
        super.onCleared();
        return;
    }
}
