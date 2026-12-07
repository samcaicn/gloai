package com.yunke.home.ui.interactionbank.add.remote;
public final class AddInteractionDetailsFragment$h implements com.yunke.home.ui.dialog.ChooseSinglePlatformDialog$a {
    public final synthetic com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment a;

    public AddInteractionDetailsFragment$h(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.api.live.model.LivePlatform p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "livePlatform");
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.T(this.a, p6);
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.a.getVb()).tvChoosePlatform.setText(com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(p6));
        int v6_1 = a3.g.a.a(p6);
        com.android.lib.base.utils.l v0_4 = com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.H(this.a).g();
        if ((v0_4 == null) || (!v0_4.isEmpty())) {
            com.android.lib.base.utils.l v0_6 = v0_4.iterator();
            while (v0_6.hasNext()) {
                if (((com.yunke.home.ui.interactionbank.add.m) v0_6.next()).a().length() > v6_1) {
                    android.content.Context v1_8 = this.a.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "requireContext(...)");
                    String v2_1 = (v6_1 + 1);
                    StringBuilder v3_1 = new StringBuilder();
                    v3_1.append("文字回复需小于");
                    v3_1.append(v2_1);
                    v3_1.append("个字符");
                    com.android.lib.base.utils.l.a.d(v1_8, v3_1.toString());
                    break;
                }
            }
        }
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.H(this.a).y(v6_1);
        return;
    }
}
