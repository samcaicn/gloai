package com.yunke.helper.appwidget.service;
public final class WidgetUpdateService$getQuickMsgConfigSetting$2$1 extends com.yunke.net.a {

    WidgetUpdateService$getQuickMsgConfigSetting$2$1()
    {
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
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        if (p4.getData() != null) {
            String v0_5 = com.yunke.util.GsonUtils.a;
            com.yunke.common.utils.b0.s("KEY_PLATFORMS_MORE_SEND_GET_SETTING", v0_5.d(p4.getData()));
            String v4_1 = v0_5.d(p4);
            String v0_2 = new StringBuilder();
            v0_2.append("body==");
            v0_2.append(v4_1);
            com.yunke.util.j.a("配置更新1", v0_2.toString());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
