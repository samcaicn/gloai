package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$uploadFileForType5$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel a;
    final synthetic com.yunke.common.net.entity.MaterialMsgsEntity b;

    AiNetModel$uploadFileForType5$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1, com.yunke.common.net.entity.MaterialMsgsEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeGetDataEntity p5)
    {
        super.onError(p5);
        if (p5 != null) {
            String v0_5 = this.a.j0();
            String v1_2 = new com.yunke.common.net.entity.MaterialMsgsEntity();
            String v2_1 = this.b;
            v1_2.setError(1);
            v1_2.setContent(v2_1.getContent());
            v1_2.setErrorMsg(p5.getMsg());
            v1_2.setFileName(v2_1.getFileName());
            v0_5.setValue(v1_2);
            String v5_1 = com.yunke.util.GsonUtils.a.d(p5);
            String v0_3 = new StringBuilder();
            v0_3.append("失败");
            v0_3.append(v5_1);
            com.yunke.util.j.a("uploadFileForType5===", v0_3.toString());
            return;
        } else {
            return;
        }
    }

    public void b(com.yunke.entity.YunkeGetDataEntity p5)
    {
        if (p5 != null) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "10000")) {
                androidx.lifecycle.MediatorLiveData v0_7 = this.a.j0();
                com.yunke.common.net.entity.MaterialMsgsEntity v1_1 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                String v2_0 = this.b;
                v1_1.setError(1);
                v1_1.setContent(v2_0.getContent());
                v1_1.setErrorMsg(p5.getMsg());
                v1_1.setFileName(v2_0.getFileName());
                v0_7.setValue(v1_1);
            } else {
                androidx.lifecycle.MediatorLiveData v0_2 = this.a.j0();
                com.yunke.common.net.entity.MaterialMsgsEntity v1_3 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                String v2_2 = this.b;
                v1_3.setError(0);
                v1_3.setFileId(p5.getData());
                v1_3.setContent(v2_2.getContent());
                v1_3.setFileName(v2_2.getFileName());
                v0_2.setValue(v1_3);
            }
        }
        com.yunke.util.j.a("uploadFileForType5===", com.yunke.util.GsonUtils.a.d(p5));
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeGetDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p4, Throwable p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "t");
        super.onFailure(p4, p5);
        String v4_5 = this.a.j0();
        String v0_4 = new com.yunke.common.net.entity.MaterialMsgsEntity();
        String v1_0 = this.b;
        v0_4.setError(1);
        v0_4.setContent(v1_0.getContent());
        v0_4.setErrorMsg("上传异常，请查看相关存储权限");
        v0_4.setFileName(v1_0.getFileName());
        v4_5.setValue(v0_4);
        String v4_2 = new StringBuilder();
        v4_2.append("异常");
        v4_2.append(p5);
        com.yunke.util.j.a("uploadFileForType5===", v4_2.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeGetDataEntity) p1));
        return;
    }
}
