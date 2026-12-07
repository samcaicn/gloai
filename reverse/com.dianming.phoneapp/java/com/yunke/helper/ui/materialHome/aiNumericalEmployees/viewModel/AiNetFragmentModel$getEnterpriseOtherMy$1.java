package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetFragmentModel$getEnterpriseOtherMy$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetFragmentModel a;

    AiNetFragmentModel$getEnterpriseOtherMy$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetFragmentModel p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        this.a.d().setError("");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.d().setError("");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "body");
        if (p6.getData() != null) {
            java.util.List v0_2;
            java.util.List v0_7 = ((java.util.List) p6.getData());
            if (v0_7 == null) {
                v0_2 = new java.util.ArrayList();
            } else {
                com.yunke.helper.utils.MutableLiveDataStatus v1_0 = new java.util.ArrayList();
                java.util.List v0_1 = v0_7.iterator();
                while (v0_1.hasNext()) {
                    com.yunke.common.net.entity.EnterpriseEntity v3_2;
                    String v2_3 = ((com.yunke.repository.model.GetALRoodItemModel) v0_1.next());
                    if ((v2_3.getId() == null) || (v2_3.getRobotName() == null)) {
                        v3_2 = 0;
                    } else {
                        v3_2 = new com.yunke.common.net.entity.EnterpriseEntity();
                        v3_2.setId(v2_3.getId());
                        v3_2.setName(v2_3.getRobotName());
                    }
                    if (v3_2 != null) {
                        v1_0.add(v3_2);
                    }
                    String v6_1 = p6.getData();
                    com.yunke.helper.utils.MutableLiveDataStatus v1_4 = new StringBuilder();
                    v1_4.append("getEnterprise===");
                    v1_4.append(v6_1);
                    com.yunke.util.LogUtils.a.c(v1_4.toString());
                    return;
                }
                v0_2 = kotlin.collections.CollectionsKt.toMutableList(v1_0);
                if (v0_2 == null) {
                }
            }
            this.a.d().setValueState(v0_2);
        }
        v6_1 = p6.getData();
        v1_4 = new StringBuilder();
        v1_4.append("getEnterprise===");
        v1_4.append(v6_1);
        com.yunke.util.LogUtils.a.c(v1_4.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
