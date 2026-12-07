package com.yunke.home.ui.script.create;
public final class ScriptGenerateViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.NewAiRepository a;
    public kotlinx.coroutines.u1 b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.LiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.LiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.LiveData h;

    public ScriptGenerateViewModel()
    {
        this.a = new com.yunke.home.data.NewAiRepository();
        androidx.lifecycle.MutableLiveData v0_6 = new androidx.lifecycle.MutableLiveData(Boolean.FALSE);
        this.c = v0_6;
        this.d = v0_6;
        androidx.lifecycle.MutableLiveData v0_1 = new androidx.lifecycle.MutableLiveData("");
        this.e = v0_1;
        this.f = v0_1;
        androidx.lifecycle.MutableLiveData v0_3 = new androidx.lifecycle.MutableLiveData(0);
        this.g = v0_3;
        this.h = v0_3;
        return;
    }

    public static final synthetic com.yunke.home.data.NewAiRepository a(com.yunke.home.ui.script.create.ScriptGenerateViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.script.create.ScriptGenerateViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.script.create.ScriptGenerateViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.script.create.ScriptGenerateViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic void e(com.yunke.home.ui.script.create.ScriptGenerateViewModel p0, kotlinx.coroutines.u1 p1)
    {
        p0.b = p1;
        return;
    }

    public final void f()
    {
        Boolean v0_0 = this.b;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.b = 0;
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c.getValue(), Boolean.TRUE)) {
            this.c.setValue(Boolean.FALSE);
        }
        return;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.h;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.f;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.d;
    }

    public final void j(String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "prompt");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "model");
        if ((!kotlin.text.StringsKt__StringsKt.W(p10)) && (!kotlin.text.StringsKt__StringsKt.W(p11))) {
            int v1_0 = Boolean.TRUE;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c.getValue(), v1_0)) {
                this.c.setValue(v1_0);
                this.g.setValue(0);
                this.e.setValue("");
                this.b = kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.create.ScriptGenerateViewModel$startGeneration$1(p10, this, p11, 0), 3, 0);
            }
        }
        return;
    }
}
