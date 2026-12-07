package com.yunke.home.ui.liveStream.digitalperson;
public final class ChooseDigitalPersonFragment extends com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment {
    public final kotlin.c t;

    public ChooseDigitalPersonFragment()
    {
        this.t = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.QuickLiveViewModel), new com.yunke.home.ui.liveStream.digitalperson.ChooseDigitalPersonFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.digitalperson.ChooseDigitalPersonFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.digitalperson.ChooseDigitalPersonFragment$special$$inlined$activityViewModels$default$3(this));
        return;
    }

    public final com.yunke.home.ui.liveStream.QuickLiveViewModel D0()
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel) this.t.getValue());
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.yunke.home.model.response.DigitalStreamInfoData v2_1;
        super.onCreate(p2);
        com.yunke.home.model.response.DigitalStreamInfoData v2_9 = this.D0().T();
        String v0 = 0;
        if (v2_9 == null) {
            v2_1 = 0;
        } else {
            v2_1 = Integer.valueOf(v2_9.getScript_id());
        }
        com.yunke.home.model.response.DigitalStreamInfoData v2_4;
        this.y0(v2_1);
        com.yunke.home.model.response.DigitalStreamInfoData v2_3 = this.D0().T();
        if (v2_3 == null) {
            v2_4 = 0;
        } else {
            v2_4 = Integer.valueOf(v2_3.getRoom_id());
        }
        this.x0(v2_4);
        com.yunke.home.model.response.DigitalStreamInfoData v2_8 = this.D0().T();
        if (v2_8 != null) {
            v0 = v2_8.getSelectScriptTitle();
        }
        this.z0(v0);
        return;
    }

    public int t0()
    {
        return this.D0().U();
    }

    public void v0()
    {
        com.yunke.home.ui.liveStream.QuickLiveViewModel.E0(this.D0(), kotlin.collections.o.j(), 1, 0, 0, 0, 28, 0);
        com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
        return;
    }

    public void w0(com.yunke.home.model.response.DigitalStreamInfoData p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "streamInfoData");
        com.yunke.home.ui.liveStream.QuickLiveViewModel v1 = this.D0();
        int v3_1 = String.valueOf(p14.getRoom_id());
        int v0_1 = this.s0();
        if (v0_1 == 0) {
            v0_1 = "未设置";
        }
        int v4_0 = v0_1;
        int v0_2 = p14.getPull_url();
        if (v0_2 == 0) {
            v0_2 = "";
        }
        v1.D0(kotlin.collections.n.e(new com.yunke.home.model.response.VideoLibrary(v3_1, v4_0, v0_2, 86400000, 0, 0, 0, 112, 0)), 1, (this.u0() ^ 1), p14, this.p0());
        com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
        return;
    }
}
