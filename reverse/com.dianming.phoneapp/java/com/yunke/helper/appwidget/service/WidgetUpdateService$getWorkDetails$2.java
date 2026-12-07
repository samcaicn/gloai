package com.yunke.helper.appwidget.service;
public final class WidgetUpdateService$getWorkDetails$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.appwidget.service.WidgetUpdateService a;

    WidgetUpdateService$getWorkDetails$2(com.yunke.helper.appwidget.service.WidgetUpdateService p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p1)
    {
        super.onError(p1);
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
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p4)
    {
        if ((p4 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p4.getCode(), "10000"))) {
            com.yunke.util.GsonUtils v0_2 = com.yunke.util.GsonUtils.a;
            com.yunke.util.j.a("widget-----", v0_2.d(p4));
            if (p4.getData() != null) {
                com.yunke.common.utils.b0.p("key_last_message_robot", 1);
                if ((!android.text.TextUtils.isEmpty(((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p4.getData()).getRobotName())) && ((!android.text.TextUtils.isEmpty(((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p4.getData()).getRobotId())) && ((((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p4.getData()).isForceEnable() == 1) && (((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p4.getData()).getStatus() != 1)))) {
                    this.a.openAi(v0_2.d(p4.getData()));
                }
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
