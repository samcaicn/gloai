package com.yunke.home.ui.alai.agents;
public final class ALAgentsViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final kotlin.c b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;

    public ALAgentsViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.alai.agents.ALAgentsViewModel$alRepository$2.INSTANCE);
        this.b = kotlin.d.a(com.yunke.home.ui.alai.agents.ALAgentsViewModel$newAiRepository$2.INSTANCE);
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic void a(com.yunke.home.ui.alai.agents.ALAgentsViewModel p0, String p1, boolean p2)
    {
        p0.e(p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.data.ALRepository b(com.yunke.home.ui.alai.agents.ALAgentsViewModel p0)
    {
        return p0.i();
    }

    public static final synthetic com.yunke.home.data.NewAiRepository c(com.yunke.home.ui.alai.agents.ALAgentsViewModel p0)
    {
        return p0.k();
    }

    public final void d(com.yunke.home.model.response.Agent p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "model");
        this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.alai.agents.ALAgentsViewModel$bindAgent$1(this, p9, 0), 3, 0);
        return;
    }

    public final void e(String p3, boolean p4)
    {
        y.d v2_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("home_new_interactive_strategy_");
        v0_1.append(p3);
        v2_3.remove(v0_1.toString());
        if (p4) {
            v2_3.remove("home_new_interactive_strategy_current");
        }
        return;
    }

    public final void f(String p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "agentId");
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.alai.agents.ALAgentsViewModel$deleteAgent$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.c;
    }

    public final void h()
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.alai.agents.ALAgentsViewModel$getAgents$1(this, 0), 3, 0);
        return;
    }

    public final com.yunke.home.data.ALRepository i()
    {
        return ((com.yunke.home.data.ALRepository) this.a.getValue());
    }

    public final androidx.lifecycle.MutableLiveData j()
    {
        return this.d;
    }

    public final com.yunke.home.data.NewAiRepository k()
    {
        return ((com.yunke.home.data.NewAiRepository) this.b.getValue());
    }

    public final androidx.lifecycle.MutableLiveData l()
    {
        return this.e;
    }
}
