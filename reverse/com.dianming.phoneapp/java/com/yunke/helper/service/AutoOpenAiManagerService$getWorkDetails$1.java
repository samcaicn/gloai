package com.yunke.helper.service;
public final class AutoOpenAiManagerService$getWorkDetails$1 extends com.yunke.net.a {
    final synthetic boolean a;
    final synthetic com.yunke.helper.service.AutoOpenAiManagerService b;
    final synthetic String c;

    AutoOpenAiManagerService$getWorkDetails$1(boolean p1, com.yunke.helper.service.AutoOpenAiManagerService p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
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

    public void onSuccess(com.yunke.entity.DataEntity p6)
    {
        if (!com.yunke.helper.service.AutoOpenAiManagerService$Companion.a(com.yunke.helper.service.AutoOpenAiManagerService.c)) {
            if ((p6 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "10000"))) {
                com.yunke.util.j.a("AutoOpenAiManagerService", com.yunke.util.GsonUtils.a.d(p6));
                if (p6.getData() != null) {
                    com.yunke.common.utils.b0.p("key_last_message_robot", 1);
                    if ((!android.text.TextUtils.isEmpty(((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p6.getData()).getRobotName())) && (!android.text.TextUtils.isEmpty(((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p6.getData()).getRobotId()))) {
                        if (!this.a) {
                            if (!com.yunke.helper.service.AutoOpenAiManagerService.d(this.b, this.c)) {
                                if (((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p6.getData()).getStatus() != 1) {
                                    if (((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p6.getData()).isForceEnable() == 1) {
                                        if ((com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) || (com.yunke.helper.utils.k.d(this.b))) {
                                            com.yunke.helper.service.AutoOpenAiManagerService v0_29 = this.b;
                                            int v1_3 = (com.yunke.helper.service.AutoOpenAiManagerService.c(v0_29) ^ 1);
                                            String v6_4 = p6.getData();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "body.data");
                                            v0_29.s(v1_3, ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v6_4), this.c);
                                        } else {
                                            com.yunke.util.j.a("AutoOpenAiManagerService", "没有权限");
                                            return;
                                        }
                                    }
                                } else {
                                    com.yunke.helper.service.AutoOpenAiManagerService v0_31 = this.b;
                                    String v6_7 = p6.getData();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_7, "body.data");
                                    com.yunke.helper.service.AutoOpenAiManagerService.f(v0_31, 1, ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v6_7), "update");
                                    return;
                                }
                            } else {
                                if (((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p6.getData()).getStatus() == 1) {
                                    com.yunke.helper.service.AutoOpenAiManagerService v0_35 = this.b;
                                    String v6_9 = p6.getData();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_9, "body.data");
                                    com.yunke.helper.service.AutoOpenAiManagerService.f(v0_35, 1, ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v6_9), this.c);
                                    return;
                                }
                            }
                        } else {
                            com.yunke.helper.service.AutoOpenAiManagerService v0_2 = this.b;
                            String v6_1 = p6.getData();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "body.data");
                            v0_2.s(0, ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v6_1), this.c);
                            return;
                        }
                    }
                }
            }
            return;
        } else {
            com.yunke.util.j.a("AutoOpenAiManagerService", "服务已停止，忽略回调");
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
