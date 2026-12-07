package com.yunke.home.ui.pasterbank.add.local.detail;
public final class RemotePasterPreviewDetailsFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public String a;

    public RemotePasterPreviewDetailsFragment()
    {
        return;
    }

    private final void initView()
    {
        com.bumptech.glide.Glide.with(this.requireContext()).load(this.a).into(((com.yunke.home.databinding.FragmentRemotePreviewDetailsBinding) this.getVb()).ivShowImg);
        ((com.yunke.home.databinding.FragmentRemotePreviewDetailsBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.pasterbank.add.local.detail.RemotePasterPreviewDetailsFragment$a(this));
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        int v2_2;
        super.onCreate(p2);
        int v2_1 = this.getArguments();
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.getString("data");
        }
        this.a = v2_2;
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public void onDestroyView()
    {
        super.onDestroyView();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.initView();
        return;
    }
}
