package com.yunke.home.ui.liveStream.bgmusic.studio;
public final class ChooseLocalBGMusicTabForStudioFragment$special$$inlined$viewModels$default$10 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic kotlin.c $owner$delegate;
    final synthetic androidx.fragment.app.Fragment $this_viewModels;

    public ChooseLocalBGMusicTabForStudioFragment$special$$inlined$viewModels$default$10(androidx.fragment.app.Fragment p1, kotlin.c p2)
    {
        this.$this_viewModels = p1;
        this.$owner$delegate = p2;
        super(0);
        return;
    }

    public final androidx.lifecycle.ViewModelProvider$Factory invoke()
    {
        String v0_3;
        String v0_2 = androidx.fragment.app.FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
        if (!(v0_2 instanceof androidx.lifecycle.HasDefaultViewModelProviderFactory)) {
            v0_3 = 0;
        } else {
            v0_3 = ((androidx.lifecycle.HasDefaultViewModelProviderFactory) v0_2);
        }
        if (v0_3 != null) {
            String v0_4 = v0_3.getDefaultViewModelProviderFactory();
            if (v0_4 != null) {
                return v0_4;
            }
        }
        androidx.lifecycle.ViewModelProvider$Factory v2_2 = this.$this_viewModels.getDefaultViewModelProviderFactory();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "defaultViewModelProviderFactory");
        return v2_2;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
