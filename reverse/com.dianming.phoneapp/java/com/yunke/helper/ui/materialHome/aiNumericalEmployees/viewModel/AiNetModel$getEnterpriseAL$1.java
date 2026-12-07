package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$getEnterpriseAL$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel a;

    AiNetModel$getEnterpriseAL$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1)
    {
        this.a = p1;
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        this.a.I().setValueState(new java.util.ArrayList());
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        this.a.I().setValueState(new java.util.ArrayList());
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
        this.a.I().setValueState(new java.util.ArrayList());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "body");
        if (p6.getData() != null) {
            java.util.List v0_3;
            java.util.List v0_8 = ((com.yunke.repository.model.GetALRoodModel) p6.getData());
            if (v0_8 == null) {
                v0_3 = new java.util.ArrayList();
            } else {
                java.util.List v0_1 = v0_8.getList();
                if (v0_1 == null) {
                } else {
                    com.yunke.helper.utils.MutableLiveDataStatus v1_1 = new java.util.ArrayList();
                    java.util.List v0_2 = v0_1.iterator();
                    while (v0_2.hasNext()) {
                        com.yunke.common.net.entity.EnterpriseEntity v3_2;
                        String v2_3 = ((com.yunke.repository.model.GetALRoodItemModel) v0_2.next());
                        if ((v2_3.getRobotId() == null) || (v2_3.getRobotName() == null)) {
                            v3_2 = 0;
                        } else {
                            v3_2 = new com.yunke.common.net.entity.EnterpriseEntity();
                            v3_2.setId(v2_3.getRobotId());
                            v3_2.setName(v2_3.getRobotName());
                        }
                        if (v3_2 != null) {
                            v1_1.add(v3_2);
                        }
                    }
                    v0_3 = kotlin.collections.CollectionsKt.toMutableList(v1_1);
                    if (v0_3 == null) {
                    }
                }
            }
            this.a.I().setValueState(v0_3);
        }
        String v6_1 = p6.getData();
        com.yunke.helper.utils.MutableLiveDataStatus v1_5 = new StringBuilder();
        v1_5.append("enterpriseALList===");
        v1_5.append(v6_1);
        com.yunke.util.LogUtils.a.c(v1_5.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
