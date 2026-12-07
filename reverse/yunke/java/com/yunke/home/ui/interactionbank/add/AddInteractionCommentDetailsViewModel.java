package com.yunke.home.ui.interactionbank.add;
public final class AddInteractionCommentDetailsViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.InteractionMaterialRepository a;
    public final kotlin.c b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final com.android.lib.base.utils.common.SingleLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final com.android.lib.base.utils.common.SingleLiveData h;
    public final com.android.lib.base.utils.common.SingleLiveData i;

    public AddInteractionCommentDetailsViewModel()
    {
        this.a = new com.yunke.home.data.InteractionMaterialRepository();
        this.b = kotlin.d.a(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$homeRepository$2.INSTANCE);
        this.c = kotlin.d.a(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$interactionRepository$2.INSTANCE);
        this.d = kotlin.d.a(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$localTaskFileRepository$2.INSTANCE);
        this.e = new com.android.lib.base.utils.common.SingleLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = new com.android.lib.base.utils.common.SingleLiveData();
        this.i = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic Object a(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p0, com.luck.picture.lib.entity.LocalMedia p1, kotlin.coroutines.c p2)
    {
        return p0.k(p1, p2);
    }

    public static final synthetic com.yunke.home.data.InteractionMaterialRepository b(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.home.data.InteractionRepository c(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p0)
    {
        return p0.t();
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData d(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p0)
    {
        return p0.h;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData e(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData g(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData h(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p0)
    {
        return p0.i;
    }

    public static synthetic void r(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.q(p1);
        return;
    }

    private final com.yunke.home.data.InteractionRepository t()
    {
        return ((com.yunke.home.data.InteractionRepository) this.c.getValue());
    }

    private final com.yunke.home.data.LocalTaskFileRepository u()
    {
        return ((com.yunke.home.data.LocalTaskFileRepository) this.d.getValue());
    }

    public final void i(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        this.h.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$addKeyWord$1(p9, this, 0), 3, 0);
        return;
    }

    public final void j(com.luck.picture.lib.entity.LocalMedia p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "localMedia");
        this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$checkAudio$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final Object k(com.luck.picture.lib.entity.LocalMedia p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$copyLocalFileAndTranscode$1 v0_2;
        if (!(p7 instanceof com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$copyLocalFileAndTranscode$1)) {
            v0_2 = new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$copyLocalFileAndTranscode$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$copyLocalFileAndTranscode$1) p7);
            Object v1_2 = ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$copyLocalFileAndTranscode$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$copyLocalFileAndTranscode$1) p7).label = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v7_1);
                Boolean v5_1 = this.u();
                String v2_1 = p6.getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getRealPath(...)");
                v0_2.L$0 = p6;
                v0_2.label = 1;
                v7_1 = v5_1.b("interaction", v2_1, v0_2);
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

    public final void l(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "filePath");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.x0.b(), 0, new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$deleteFile$1(p8, 0), 2, 0);
        return;
    }

    public final androidx.lifecycle.LiveData m()
    {
        return this.h;
    }

    public final void n()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData o()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData p()
    {
        return this.g;
    }

    public final void q(java.util.List p9)
    {
        this.g.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$getChooseLabelList$1(this, p9, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData s()
    {
        return this.f;
    }

    public final androidx.lifecycle.LiveData v()
    {
        return this.i;
    }

    public final void w(long p7)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$getVoiceEntities$1(this, p7, 0), 3, 0);
        return;
    }

    public final void x(com.yunke.home.model.db.table.InteractionMaterialEntity p7, String p8, java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "interactionMaterialEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "typeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "interactionMaterialVoiceEntities");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$saveInteraction$1(this, p7, p9, 0), 3, 0);
        return;
    }
}
