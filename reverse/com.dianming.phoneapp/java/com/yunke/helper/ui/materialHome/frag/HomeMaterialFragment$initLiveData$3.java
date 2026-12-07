package com.yunke.helper.ui.materialHome.frag;
final class HomeMaterialFragment$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment a;

    HomeMaterialFragment$initLiveData$3(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p7)
    {
        if ((p7 == null) || (p7.intValue() != 0)) {
            if ((p7 == null) || (p7.intValue() != 1)) {
                if (((p7 == null) || (p7.intValue() != 2)) && ((p7 == null) || (p7.intValue() != 3))) {
                    if ((p7 == null) || (p7.intValue() != -1)) {
                        if ((p7 != null) && (p7.intValue() == -2)) {
                            com.yunke.common.util.a.b(this.a.requireContext(), "保存失败");
                        }
                    } else {
                        com.yunke.common.util.a.b(this.a.requireContext(), "网络异常");
                    }
                } else {
                    android.content.Context v7_4;
                    android.content.Intent v3_3 = new android.content.Intent(this.a.getContext(), com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity);
                    v3_3.putExtra("identity_type", (p7.intValue() - 1));
                    if (p7.intValue() != 2) {
                        v7_4 = "企业分组管理";
                    } else {
                        v7_4 = "个人分组管理";
                    }
                    v3_3.putExtra("title", v7_4);
                    android.content.Context v7_5 = this.a;
                    String v1_2 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v7_5);
                    if (v1_2 != null) {
                        v1_2.c(v3_3, 0, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initLiveData$3$invoke$$inlined$forActivityResult$default$1(v7_5));
                    }
                }
            } else {
                com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.w(this.a).b(2);
            }
            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.w(this.a).f().setValue(Integer.valueOf(0));
            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.A(this.a);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
