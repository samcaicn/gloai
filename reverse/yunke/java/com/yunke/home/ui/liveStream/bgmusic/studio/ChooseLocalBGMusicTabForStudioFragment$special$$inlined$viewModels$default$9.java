package com.yunke.home.ui.liveStream.bgmusic.studio;
public final class ChooseLocalBGMusicTabForStudioFragment$special$$inlined$viewModels$default$9 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic j4.a $extrasProducer;
    final synthetic kotlin.c $owner$delegate;

    public ChooseLocalBGMusicTabForStudioFragment$special$$inlined$viewModels$default$9(j4.a p1, kotlin.c p2)
    {
        this.$extrasProducer = p1;
        this.$owner$delegate = p2;
        super(0);
        return;
    }

    public final androidx.lifecycle.viewmodel.CreationExtras invoke()
    {
        boolean v0_0 = this.$extrasProducer;
        if (v0_0) {
            boolean v0_3 = ((androidx.lifecycle.viewmodel.CreationExtras) v0_0.invoke());
            if (v0_3) {
                return v0_3;
            }
        }
        androidx.lifecycle.viewmodel.CreationExtras$Empty v1_1;
        androidx.lifecycle.viewmodel.CreationExtras$Empty v1_5 = androidx.fragment.app.FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
        if (!(v1_5 instanceof androidx.lifecycle.HasDefaultViewModelProviderFactory)) {
            v1_1 = 0;
        } else {
            v1_1 = ((androidx.lifecycle.HasDefaultViewModelProviderFactory) v1_5);
        }
        if (v1_1 == null) {
            return androidx.lifecycle.viewmodel.CreationExtras$Empty.INSTANCE;
        } else {
            return v1_1.getDefaultViewModelCreationExtras();
        }
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
