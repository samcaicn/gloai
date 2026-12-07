package com.yunke.home.ui.pasterbank.add.local.layer;
public final class PasterViewModel extends androidx.lifecycle.ViewModel {
    public final com.android.lib.base.utils.common.SingleLiveData a;
    public final com.android.lib.base.utils.common.SingleLiveData b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final kotlin.c e;
    public final com.android.lib.base.utils.common.SingleLiveData f;

    public PasterViewModel()
    {
        this.a = new com.android.lib.base.utils.common.SingleLiveData();
        this.b = new com.android.lib.base.utils.common.SingleLiveData();
        this.c = kotlin.d.a(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$pasterLayerConfigRepository$2.INSTANCE);
        this.d = kotlin.d.a(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$gson$2.INSTANCE);
        this.e = kotlin.d.a(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$localTaskFileRepository$2.INSTANCE);
        this.f = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic Object a(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel p0, com.luck.picture.lib.entity.LocalMedia p1, kotlin.coroutines.c p2)
    {
        return p0.i(p1, p2);
    }

    public static final synthetic com.google.gson.Gson b(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel p0)
    {
        return p0.k();
    }

    public static final synthetic com.yunke.home.data.PasterLayerConfigRepository c(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel p0)
    {
        return p0.n();
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData d(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData e(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData f(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel p0)
    {
        return p0.b;
    }

    private final Object i(com.luck.picture.lib.entity.LocalMedia p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$copyLocalFileAndTranscode$1 v0_2;
        if (!(p7 instanceof com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$copyLocalFileAndTranscode$1)) {
            v0_2 = new com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$copyLocalFileAndTranscode$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$copyLocalFileAndTranscode$1) p7);
            Object v1_2 = ((com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$copyLocalFileAndTranscode$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$copyLocalFileAndTranscode$1) p7).label = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v7_1);
                Boolean v5_1 = this.l();
                String v2_1 = p6.getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getRealPath(...)");
                v0_2.L$0 = p6;
                v0_2.label = 1;
                v7_1 = v5_1.b("paster", v2_1, v0_2);
                if (v7_1 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    Boolean v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    p6 = ((com.luck.picture.lib.entity.LocalMedia) v0_2.L$0);
                    kotlin.e.b(v7_1);
                }
            }
        } catch (Boolean v5_4) {
            timber.log.Timber.a.s(v5_4);
            return d4.a.a(0);
        }
        p6.setRealPath(((String) v7_1));
        return d4.a.a(1);
    }

    private final com.yunke.home.data.LocalTaskFileRepository l()
    {
        return ((com.yunke.home.data.LocalTaskFileRepository) this.e.getValue());
    }

    private final com.yunke.home.data.PasterLayerConfigRepository n()
    {
        return ((com.yunke.home.data.PasterLayerConfigRepository) this.c.getValue());
    }

    public final void g(com.luck.picture.lib.entity.LocalMedia p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "localMedia");
        this.f.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$checkFile$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final void h()
    {
        this.a.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$checkLsAuthStatus$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.f;
    }

    public final com.google.gson.Gson k()
    {
        return ((com.google.gson.Gson) this.d.getValue());
    }

    public final androidx.lifecycle.LiveData m()
    {
        return this.a;
    }

    public final androidx.lifecycle.LiveData o()
    {
        return this.b;
    }

    public final java.util.List p(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "configJson");
        try {
            java.util.List v2_1 = ((java.util.List) this.k().fromJson(p3, new com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$parseLayerConfigs$type$1().getType()));
        } catch (java.util.List v2_2) {
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.f(v2_2, "解析图层配置失败", v0_2);
            return kotlin.collections.o.j();
        }
        if (v2_1 == null) {
            v2_1 = kotlin.collections.o.j();
        }
        return v2_1;
    }

    public final void q(String p12, long p13, java.util.List p15, int p16, int p17, com.yunke.api.live.model.RatioType p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "pasterName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "layerItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "ratioType");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$savePasterConfig$1(this, p12, p15, p13, p16, p17, p18, 0), 3, 0);
        return;
    }

    public final void r(com.yunke.home.model.db.table.PasterLayerConfigEntity p11, java.util.List p12, int p13, int p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "configEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "layerItems");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$updatePasterConfig$1(this, p11, p12, p13, p14, 0), 3, 0);
        return;
    }
}
