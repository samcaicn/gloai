package com.yunke.home.ui.newai.agents.create;
public final class ALCreateAgentFragment$c implements com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog$a {
    public final synthetic com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment a;

    public ALCreateAgentFragment$c(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.L(this.a, p2);
        if (p2.length() > 0) {
            com.bumptech.glide.Glide.with(this.a.requireContext()).load(p2).into(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.a.getVb()).ivPhoto);
        }
        return;
    }
}
