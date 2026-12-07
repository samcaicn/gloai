package com.yunke.home.ui.script.create;
public final class ScriptGenerateActivity$special$$inlined$viewModels$default$3 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic j4.a $extrasProducer;
    final synthetic androidx.activity.ComponentActivity $this_viewModels;

    public ScriptGenerateActivity$special$$inlined$viewModels$default$3(j4.a p1, androidx.activity.ComponentActivity p2)
    {
        this.$extrasProducer = p1;
        this.$this_viewModels = p2;
        super(0);
        return;
    }

    public final androidx.lifecycle.viewmodel.CreationExtras invoke()
    {
        androidx.lifecycle.viewmodel.CreationExtras v0_0 = this.$extrasProducer;
        if (v0_0 != null) {
            androidx.lifecycle.viewmodel.CreationExtras v0_2 = ((androidx.lifecycle.viewmodel.CreationExtras) v0_0.invoke());
            if (v0_2 != null) {
                return v0_2;
            }
        }
        return this.$this_viewModels.getDefaultViewModelCreationExtras();
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
