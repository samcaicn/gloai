package com.yunke.helper.ui.materialHome.frag;
public final class HomeMaterialFragment$onClick$4 implements com.yunke.helper.dialog.MaterialAddDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment a;

    HomeMaterialFragment$onClick$4(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        com.yunke.common.net.entity.MaterialGroupNameEntity v0_4;
        com.yunke.common.net.entity.MaterialGroupNameEntity v0_15 = ((java.util.List) com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.w(this.a).e().getValue());
        String v2 = 0;
        if (v0_15 == null) {
            v0_4 = 0;
        } else {
            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v3_1 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(this.a);
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            com.yunke.common.net.entity.MaterialGroupNameEntity v0_3 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v0_15.get(v3_1.vpArticle.getCurrentItem()));
            if (v0_3 == null) {
            } else {
                v0_4 = v0_3.getName();
            }
        }
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v3_4 = this.a;
        android.content.Intent v4_1 = new android.content.Intent();
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v5 = this.a;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual("全部", v0_4)) && (!kotlin.jvm.internal.Intrinsics.areEqual("短视频", v0_4))) {
            v4_1.putExtra("groupName", v0_4);
            com.yunke.common.net.entity.MaterialGroupNameEntity v0_9 = ((java.util.List) com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.w(v5).e().getValue());
            if (v0_9 != null) {
                int v6_5 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(v5);
                if (v6_5 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_5 = 0;
                }
                com.yunke.common.net.entity.MaterialGroupNameEntity v0_12 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v0_9.get(v6_5.vpArticle.getCurrentItem()));
                if (v0_12 != null) {
                    v2 = v0_12.getId();
                }
            }
            v4_1.putExtra("id", v2);
        } else {
            v4_1.putExtra("id", "");
        }
        v4_1.setClass(v5.requireActivity(), com.yunke.helper.ui.materialHome.NewMaterialGroupActivity);
        v3_4.startActivity(v4_1);
        return;
    }

    public void b()
    {
        com.yunke.common.util.a.b(this.a.requireContext(), "陆续开放，敬请期待");
        return;
    }

    public void c()
    {
        com.yunke.common.net.entity.MaterialGroupNameEntity v3_3;
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v0 = this.a;
        android.content.Intent v1_1 = new android.content.Intent();
        androidx.fragment.app.FragmentActivity v2_0 = this.a;
        com.yunke.common.net.entity.MaterialGroupNameEntity v3_0 = ((java.util.List) com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.w(v2_0).e().getValue());
        String v5 = 0;
        if (v3_0 == null) {
            v3_3 = 0;
        } else {
            int v6_0 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(v2_0);
            if (v6_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_0 = 0;
            }
            com.yunke.common.net.entity.MaterialGroupNameEntity v3_2 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v3_0.get(v6_0.vpArticle.getCurrentItem()));
            if (v3_2 == null) {
            } else {
                v3_3 = v3_2.getName();
            }
        }
        if ((!kotlin.jvm.internal.Intrinsics.areEqual("全部", v3_3)) && (!kotlin.jvm.internal.Intrinsics.areEqual("短视频", v3_3))) {
            v1_1.putExtra("groupName", v3_3);
            com.yunke.common.net.entity.MaterialGroupNameEntity v3_7 = ((java.util.List) com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.w(v2_0).e().getValue());
            if (v3_7 != null) {
                int v6_8 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(v2_0);
                if (v6_8 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_8 = 0;
                }
                com.yunke.common.net.entity.MaterialGroupNameEntity v3_10 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v3_7.get(v6_8.vpArticle.getCurrentItem()));
                if (v3_10 != null) {
                    v5 = v3_10.getId();
                }
            }
            v1_1.putExtra("id", v5);
        } else {
            v1_1.putExtra("id", "");
        }
        v1_1.setClass(v2_0.requireActivity(), com.yunke.helper.ui.materialHome.NewSnsMaterialActivity);
        v0.startActivity(v1_1);
        return;
    }
}
