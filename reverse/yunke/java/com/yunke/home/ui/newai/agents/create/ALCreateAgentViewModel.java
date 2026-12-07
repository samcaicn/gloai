package com.yunke.home.ui.newai.agents.create;
public final class ALCreateAgentViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.ALRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;

    public ALCreateAgentViewModel()
    {
        this.a = new com.yunke.home.data.ALRepository();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.model.request.CreateAgentRequest a(com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel p0, String p1, String p2, String p3, String p4, String p5, java.util.List p6)
    {
        return p0.c(p1, p2, p3, p4, p5, p6);
    }

    public static final synthetic com.yunke.home.data.ALRepository b(com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel p0)
    {
        return p0.a;
    }

    public final com.yunke.home.model.request.CreateAgentRequest c(String p22, String p23, String p24, String p25, String p26, java.util.List p27)
    {
        String v6;
        String v2 = kotlin.text.StringsKt__StringsKt.T0(p22).toString();
        String v3 = kotlin.text.StringsKt__StringsKt.T0(p24).toString();
        int v0_1 = kotlin.text.StringsKt__StringsKt.T0(p23).toString();
        java.util.List v4_0 = 0;
        if (v0_1.length() != 0) {
            v6 = v0_1;
        } else {
            v6 = 0;
        }
        int v0_3 = kotlin.text.StringsKt__StringsKt.T0(p25).toString();
        if (v0_3.length() == 0) {
            v0_3 = kotlin.text.StringsKt__StringsKt.T0(p23).toString();
        }
        if (v0_3.length() == 0) {
            v0_3 = 0;
        }
        com.yunke.base.data.d v5_1;
        if (p26 == null) {
            v5_1 = 0;
        } else {
            int v1_4 = kotlin.text.StringsKt__StringsKt.T0(p26).toString();
            if ((v1_4 == 0) || (v1_4.length() <= 0)) {
            } else {
                v5_1 = v1_4;
            }
        }
        int v15;
        int v1_5 = com.yunke.base.data.d.a;
        String v7_0 = v1_5.l();
        if (v7_0 == null) {
            v15 = 0;
        } else {
            v15 = v7_0.getUserId();
        }
        int v16;
        int v1_6 = v1_5.l();
        if (v1_6 == 0) {
            v16 = 0;
        } else {
            v16 = v1_6.getUserName();
        }
        if (p27 != null) {
            int v1_9;
            if (p27.isEmpty()) {
                v1_9 = 0;
            } else {
                v1_9 = p27;
            }
            if (v1_9 != 0) {
                v4_0 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v1_9);
            }
        }
        return new com.yunke.home.model.request.CreateAgentRequest(v2, v3, v0_3, v5_1, v6, "34435631-1870-484e-a637-8a7dbf2ddef8", v4_0, Boolean.FALSE, 0, 0, 0, 0, Integer.valueOf(2), v15, v16, 0, 0, 101888, 0);
    }

    public final void d(String p10, String p11, String p12, String p13, String p14, java.util.List p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "description");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "modelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "prompt");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel$createAgent$1(this, p10, p11, p12, p13, p14, p15, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.c;
    }

    public final androidx.lifecycle.MutableLiveData f()
    {
        return this.d;
    }

    public final void g()
    {
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel$loadModels$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.MutableLiveData getModelList()
    {
        return this.b;
    }

    public final void h(String p12, String p13, String p14, String p15, String p16, String p17, java.util.List p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "agentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "description");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "modelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "prompt");
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel$updateAgent$1(this, p12, p13, p14, p15, p16, p17, p18, 0), 3, 0);
        return;
    }
}
