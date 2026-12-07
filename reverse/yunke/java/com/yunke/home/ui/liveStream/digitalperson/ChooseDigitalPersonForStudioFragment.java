package com.yunke.home.ui.liveStream.digitalperson;
public final class ChooseDigitalPersonForStudioFragment extends com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment {

    public ChooseDigitalPersonForStudioFragment()
    {
        return;
    }

    public boolean o0()
    {
        if (this.r0() != null) {
            return 1;
        } else {
            int v2_3 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v2_3, "请选择直播间");
            return 0;
        }
    }

    public void v0()
    {
        com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
        return;
    }

    public void w0(com.yunke.home.model.response.DigitalStreamInfoData p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "streamInfoData");
        p4.setHbxUseInteractionType(this.p0());
        int v0_4 = new android.content.Intent();
        v0_4.putExtra("type", this.p0());
        v0_4.putExtra("data", p4);
        this.requireActivity().setResult(-1, v0_4);
        com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
        return;
    }
}
