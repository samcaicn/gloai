package com.yunke.helper.ui.materialHome.frag;
public final class HomeTaskFragment$onClick$2$addWeChatSendVideoTask$$inlined$forActivityResult$default$2 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeTaskFragment a;

    public HomeTaskFragment$onClick$2$addWeChatSendVideoTask$$inlined$forActivityResult$default$2(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p7)
    {
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel v7_1 = p7.getData();
        com.yunke.util.LogUtils.a.c("----sssss-----sssss");
        if ((v7_1 != null) && (v7_1.getBooleanExtra("success", 0) == 1)) {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.q(this.a))) {
                com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel v7_5 = this.a;
                String v1_0 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(v7_5);
                int v2_0 = 0;
                if (v1_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_0 = 0;
                }
                String v1_2 = v1_0.calendarView.getCurYear();
                int v4_1 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
                if (v4_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_1 = 0;
                }
                int v4_3 = v4_1.calendarView.getCurMonth();
                com.yunke.helper.ui.databinding.FragmentHomeTaskBinding v5_1 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
                if (v5_1 != null) {
                    v2_0 = v5_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                int v2_2 = v2_0.calendarView.getCurDay();
                StringBuilder v3_2 = new StringBuilder();
                v3_2.append(v1_2);
                v3_2.append("-");
                v3_2.append(v4_3);
                v3_2.append("-");
                v3_2.append(v2_2);
                com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.v(v7_5, v3_2.toString());
            }
            com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel v7_7 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.t(this.a);
            String v1_7 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.q(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_7);
            v7_7.k(1, v1_7);
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
