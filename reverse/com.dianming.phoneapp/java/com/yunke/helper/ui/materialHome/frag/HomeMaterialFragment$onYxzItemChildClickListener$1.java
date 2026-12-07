package com.yunke.helper.ui.materialHome.frag;
public final class HomeMaterialFragment$onYxzItemChildClickListener$1 implements com.chad.library.adapter.base.listener.OnItemClickListener {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment a;

    HomeMaterialFragment$onYxzItemChildClickListener$1(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        if (!this.a.j0()) {
            String v6_1 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.u(this.a);
            if (v6_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mYxzToolAdapter");
                v6_1 = 0;
            }
            String v6_5 = ((com.yunke.common.net.entity.YxzHomeToolEntity) v6_1.getData().get(p8));
            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v7_2 = com.yunke.login.m1.a().userId;
            String v8_2 = com.yunke.login.m1.a().getToken();
            String v0_1 = com.yunke.common.net.d.n();
            String v1_0 = v6_5.getId();
            String v2_1 = new StringBuilder();
            v2_1.append(v0_1);
            v2_1.append("?userId=");
            v2_1.append(v7_2);
            v2_1.append("&token=");
            v2_1.append(v8_2);
            v2_1.append("&questionToolsId=");
            v2_1.append(v1_0);
            v2_1.append("&source=WXZ_AI_ASSISTANT");
            String v2_2 = v2_1.toString();
            if (kotlin.jvm.internal.Intrinsics.areEqual("更多工具", v6_5.getName())) {
                String v2_3 = com.yunke.common.net.d.n();
                StringBuilder v3_4 = new StringBuilder();
                v3_4.append(v2_3);
                v3_4.append("chat/helper?userId=");
                v3_4.append(v7_2);
                v3_4.append("&token=");
                v3_4.append(v8_2);
                v3_4.append("&source=WXZ_AI_ASSISTANT");
                v2_2 = v3_4.toString();
            }
            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v7_3 = this.a;
            String v6_9 = v6_5.getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_9, "item.name");
            v7_3.i0(v6_9, v2_2);
        }
        return;
    }
}
