package com.yunke.home.ui.newai.agents.chat;
public final class DigitalEmployeeChatViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.NewAiRepository a;
    public final java.util.concurrent.atomic.AtomicLong b;
    public int c;
    public String d;
    public String e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.LiveData g;
    public final androidx.lifecycle.MutableLiveData h;
    public final androidx.lifecycle.LiveData i;
    public final androidx.lifecycle.MutableLiveData j;
    public final androidx.lifecycle.LiveData k;

    public DigitalEmployeeChatViewModel()
    {
        this.a = new com.yunke.home.data.NewAiRepository();
        this.b = new java.util.concurrent.atomic.AtomicLong(0);
        this.d = "";
        androidx.lifecycle.MutableLiveData v0_2 = new androidx.lifecycle.MutableLiveData(kotlin.collections.o.j());
        this.f = v0_2;
        this.g = v0_2;
        androidx.lifecycle.MutableLiveData v0_4 = new androidx.lifecycle.MutableLiveData(Boolean.FALSE);
        this.h = v0_4;
        this.i = v0_4;
        androidx.lifecycle.MutableLiveData v0_7 = new androidx.lifecycle.MutableLiveData(0);
        this.j = v0_7;
        this.k = v0_7;
        return;
    }

    public static final synthetic int a(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicLong b(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic String c(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.data.NewAiRepository d(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel p0)
    {
        return p0.j;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel p0)
    {
        return p0.h;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData g(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic void h(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel p0, String p1)
    {
        p0.e = p1;
        return;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.k;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.i;
    }

    public final androidx.lifecycle.LiveData k()
    {
        return this.g;
    }

    public final void l(int p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "agentName");
        this.c = p4;
        this.d = p5;
        this.e = 0;
        androidx.lifecycle.MutableLiveData v4_2 = this.f;
        long v1_2 = new StringBuilder();
        v1_2.append("你好，我是 ");
        v1_2.append(p5);
        v1_2.append("，很高兴为你服务。");
        v4_2.setValue(kotlin.collections.n.e(new com.yunke.home.ui.newai.agents.chat.a$a(v1_2.toString(), this.b.incrementAndGet())));
        return;
    }

    public final void m(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "input");
        if (!kotlin.text.StringsKt__StringsKt.W(p9)) {
            int v1_1 = Boolean.TRUE;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.h.getValue(), v1_1)) {
                androidx.lifecycle.MutableLiveData v0_4 = ((java.util.List) this.f.getValue());
                if (v0_4 == null) {
                    v0_4 = kotlin.collections.o.j();
                }
                androidx.lifecycle.MutableLiveData v0_5 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v0_4);
                v0_5.add(new com.yunke.home.ui.newai.agents.chat.a$c(kotlin.text.StringsKt__StringsKt.T0(p9).toString(), this.b.incrementAndGet()));
                v0_5.add(com.yunke.home.ui.newai.agents.chat.a$b.a);
                this.f.setValue(new java.util.ArrayList(v0_5));
                this.h.setValue(v1_1);
                this.j.setValue(0);
                kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel$send$1(this, p9, 0), 3, 0);
            }
        }
        return;
    }
}
