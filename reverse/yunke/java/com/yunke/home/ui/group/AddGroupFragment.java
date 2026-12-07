package com.yunke.home.ui.group;
public final class AddGroupFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.group.AddGroupFragment$Companion Companion;
    public com.yunke.home.model.vo.GroupVO a;

    static AddGroupFragment()
    {
        com.yunke.home.ui.group.AddGroupFragment.Companion = new com.yunke.home.ui.group.AddGroupFragment$Companion(0);
        return;
    }

    public AddGroupFragment()
    {
        return;
    }

    private final void initView()
    {
        com.yunke.home.ui.group.AddGroupFragment$a v1_3;
        com.hjq.bar.TitleBar v0_5 = ((com.yunke.home.databinding.FragmentAddGroupBinding) this.getVb()).etGroup;
        com.yunke.home.ui.group.AddGroupFragment$a v1_2 = this.a;
        if (v1_2 == null) {
            v1_3 = "";
        } else {
            v1_3 = v1_2.getName();
            if (v1_3 == null) {
            }
        }
        v0_5.setText(v1_3);
        ((com.yunke.home.databinding.FragmentAddGroupBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.group.AddGroupFragment$a(this));
        return;
    }

    public static final synthetic void z(com.yunke.home.ui.group.AddGroupFragment p0)
    {
        p0.A();
        return;
    }

    public final void A()
    {
        int v0_0 = this.a;
        if (v0_0 != 0) {
            if (v0_0 != 0) {
                v0_0.setName(((com.yunke.home.databinding.FragmentAddGroupBinding) this.getVb()).etGroup.getText().toString());
            }
        } else {
            this.a = new com.yunke.home.model.vo.GroupVO(((com.yunke.home.databinding.FragmentAddGroupBinding) this.getVb()).etGroup.getText().toString(), "", 0, 4, 0);
        }
        int v0_5 = this.requireActivity();
        String v1_4 = new android.content.Intent();
        v1_4.putExtra("result", this.a);
        v0_5.setResult(-1, v1_4);
        com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        com.hjq.bar.TitleBar v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        com.hjq.bar.TitleBar v2_8 = this.getArguments();
        if (v2_8 == null) {
            v2_1 = 0;
        } else {
            v2_1 = ((com.yunke.home.model.vo.GroupVO) v2_8.getParcelable("group_vo"));
        }
        String v3_2;
        this.a = v2_1;
        com.hjq.bar.TitleBar v2_2 = this.getVb();
        if (this.a != null) {
            v3_2 = 8;
        } else {
            v3_2 = 0;
        }
        String v3_4;
        ((com.yunke.home.databinding.FragmentAddGroupBinding) v2_2).slGroup.setVisibility(v3_2);
        com.hjq.bar.TitleBar v2_5 = this.getVb();
        if (this.a != null) {
            v3_4 = "编辑分组";
        } else {
            v3_4 = "新建分组";
        }
        ((com.yunke.home.databinding.FragmentAddGroupBinding) v2_5).titleBar.H(v3_4);
        this.initView();
        return;
    }
}
