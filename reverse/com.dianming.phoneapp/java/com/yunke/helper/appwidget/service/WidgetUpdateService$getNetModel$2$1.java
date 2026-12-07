package com.yunke.helper.appwidget.service;
public final class WidgetUpdateService$getNetModel$2$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.appwidget.service.WidgetUpdateService a;
    final synthetic boolean b;

    WidgetUpdateService$getNetModel$2$1(com.yunke.helper.appwidget.service.WidgetUpdateService p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p3)
    {
        super.onError(p3);
        String v3_1 = com.blankj.utilcode.util.k0.v(p3);
        String v0_2 = new StringBuilder();
        v0_2.append("widget-----2 ");
        v0_2.append(v3_1);
        com.yunke.util.j.a("widget-----", v0_2.toString());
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
        com.yunke.util.j.a("widget-----", "widget----- 1");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p6)
    {
        boolean v1_2;
        com.yunke.util.GsonUtils v0 = com.yunke.util.GsonUtils.a;
        if (p6 == null) {
            v1_2 = 0;
        } else {
            v1_2 = ((java.util.List) p6.getData());
        }
        boolean v1_12 = v0.d(v1_2);
        String v2_5 = new StringBuilder();
        v2_5.append("data=");
        v2_5.append(v1_12);
        v2_5.append(" ");
        com.yunke.util.j.a("widget-----", v2_5.toString());
        if ((p6 != null) && (p6.getData() != null)) {
            com.yunke.helper.appwidget.service.WidgetUpdateService.access$getShowList$p(this.a).clear();
            boolean v1_7 = com.yunke.helper.appwidget.service.WidgetUpdateService.access$getShowList$p(this.a);
            String v2_1 = p6.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "body.data");
            v1_7.addAll(((java.util.Collection) v2_1));
            if (!com.yunke.helper.appwidget.service.WidgetUpdateService.access$getShowList$p(this.a).isEmpty()) {
                com.yunke.helper.appwidget.service.WidgetUpdateService v6_1 = p6.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "body.data");
                com.yunke.common.utils.b0.s("KEY_WIDGET_MODEL_LIST", v0.d(com.yunke.helper.appwidget.service.WidgetUpdateServiceKt.paginateGroups(((java.util.List) v6_1))));
                if (!this.b) {
                    if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                        this.a.createWidget(this.a, "", "");
                    }
                } else {
                    com.yunke.helper.appwidget.service.WidgetUpdateService.access$sendBroadcastTo(this.a);
                    return;
                }
            } else {
                com.yunke.common.utils.b0.s("KEY_WIDGET_MODEL_LIST", "");
                return;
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
