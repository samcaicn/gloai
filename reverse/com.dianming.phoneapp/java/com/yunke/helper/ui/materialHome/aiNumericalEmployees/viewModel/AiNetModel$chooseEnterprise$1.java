package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$chooseEnterprise$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel a;
    final synthetic String b;
    final synthetic String c;

    AiNetModel$chooseEnterprise$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1, String p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p9)
    {
        super.onError(p9);
        String v0_0 = 0;
        if ((p9 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(p9.getCode(), "10001"))) {
            androidx.lifecycle.MutableLiveData v1_0 = this.a.m0();
            com.yunke.repository.model.IsChooseEmployeesErrorModel v2_1 = new com.yunke.repository.model.IsChooseEmployeesModel(0, 0, 0, 7, 0);
            int v3_1 = this.b;
            String v4_1 = this.c;
            v2_1.setChoose(0);
            v2_1.setRoodId(v3_1);
            v2_1.setRoodType(v4_1);
            v1_0.setValue(v2_1);
            if (p9 != null) {
                v0_0 = p9.getMessage();
            }
            com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, v0_0);
            return;
        } else {
            androidx.lifecycle.MutableLiveData v1_3 = this.a.m0();
            com.yunke.repository.model.IsChooseEmployeesErrorModel v2_3 = new com.yunke.repository.model.IsChooseEmployeesModel(0, 0, 0, 7, 0);
            int v3_3 = this.b;
            String v4_3 = this.c;
            v2_3.setChoose(1);
            v2_3.setRoodId(v3_3);
            v2_3.setRoodType(v4_3);
            v1_3.setValue(v2_3);
            androidx.lifecycle.MutableLiveData v1_6 = this.a.W();
            com.yunke.repository.model.IsChooseEmployeesErrorModel v2_6 = new com.yunke.repository.model.IsChooseEmployeesErrorModel(0, 0, 3, 0);
            v2_6.setRoodType(this.c);
            String v9_1 = p9.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "body.message");
            v2_6.setErrorMsg(v9_1);
            v1_6.setValue(v2_6);
            return;
        }
    }

    public void b(com.yunke.entity.YunkeStatusEntity p9)
    {
        if ((p9 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(p9.getCode(), "10000"))) {
            if ((p9 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p9.getCode(), "10001"))) {
                com.yunke.repository.model.IsChooseEmployeesErrorModel v1_3 = this.a.m0();
                String v2_2 = new com.yunke.repository.model.IsChooseEmployeesModel(0, 0, 0, 7, 0);
                int v3_1 = this.b;
                String v4_1 = this.c;
                v2_2.setChoose(1);
                v2_2.setRoodId(v3_1);
                v2_2.setRoodType(v4_1);
                v1_3.setValue(v2_2);
                androidx.lifecycle.MutableLiveData v0_2 = this.a.W();
                com.yunke.repository.model.IsChooseEmployeesErrorModel v1_6 = new com.yunke.repository.model.IsChooseEmployeesErrorModel(0, 0, 3, 0);
                v1_6.setRoodType(this.c);
                String v9_1 = p9.getMessage();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "body.message");
                v1_6.setErrorMsg(v9_1);
                v0_2.setValue(v1_6);
            }
            return;
        } else {
            String v9_3 = this.a.m0();
            com.yunke.repository.model.IsChooseEmployeesErrorModel v1_8 = new com.yunke.repository.model.IsChooseEmployeesModel(0, 0, 0, 7, 0);
            String v2_8 = this.b;
            int v3_4 = this.c;
            v1_8.setChoose(1);
            v1_8.setRoodId(v2_8);
            v1_8.setRoodType(v3_4);
            v9_3.setValue(v1_8);
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p7, Throwable p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "t");
        super.onFailure(p7, p8);
        androidx.lifecycle.MutableLiveData v7_2 = this.a.m0();
        com.yunke.repository.model.IsChooseEmployeesModel v0_1 = new com.yunke.repository.model.IsChooseEmployeesModel(0, 0, 0, 7, 0);
        String v8_1 = this.b;
        String v1_1 = this.c;
        v0_1.setChoose(0);
        v0_1.setRoodId(v8_1);
        v0_1.setRoodType(v1_1);
        v7_2.setValue(v0_1);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
