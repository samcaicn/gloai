package com.yunke.helper.script.util;
final class WechatScriptUtil$downMoneyMaterial$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.List b;
    final synthetic boolean c;

    WechatScriptUtil$downMoneyMaterial$2(java.util.List p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.script.util.WechatScriptUtil$downMoneyMaterial$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.util.WechatScriptUtil$downMoneyMaterial$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            Boolean v10_4 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(0, 1, 0);
            java.util.ArrayList v6_0 = new java.util.ArrayList();
            String v0_5 = this.b.iterator();
            while (v0_5.hasNext()) {
                String v3_4 = ((com.yunke.repository.model.BtyxPhraseryMsgs) v0_5.next());
                com.yunke.common.net.entity.DownloadModel v4_1 = v3_4.getType();
                switch (v4_1.hashCode()) {
                    case 50:
                        if (v4_1.equals("2")) {
                            v6_0.add(new com.yunke.common.net.entity.DownloadModel(v3_4.getContent(), "image", "", "money_material"));
                        } else {
                        }
                        break;
                    case 51:
                        if (v4_1.equals("3")) {
                            v6_0.add(new com.yunke.common.net.entity.DownloadModel(v3_4.getContent(), "video", "", "money_material"));
                        } else {
                        }
                        break;
                    case 52:
                    default:
                        break;
                    case 53:
                        if (v4_1.equals("5")) {
                            v6_0.add(new com.yunke.common.net.entity.DownloadModel(v3_4.getContent(), "file", v3_4.getDesc(), "money_material"));
                        } else {
                        }
                        break;
                    case 54:
                        if (v4_1.equals("6")) {
                            v6_0.add(new com.yunke.common.net.entity.DownloadModel(v3_4.getContent(), "voice", "", "money_material"));
                        } else {
                        }
                        break;
                }
            }
            if (!v6_0.isEmpty()) {
                com.yunke.common.net.entity.DownloadModel v4_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
                com.yunke.service.DownloadResourcesService.e.g(v4_0, 1, v6_0, this.c, new com.yunke.helper.script.util.WechatScriptUtil$downMoneyMaterial$2$2(v10_4));
                this.a = 1;
                Boolean v10_1 = v10_4.await(this);
                if (v10_1 != v1) {
                    return v10_1;
                } else {
                    return v1;
                }
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("无需下载资源");
                v10_4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                return v10_4;
            }
        } else {
            if (v0_7 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
                return p10;
            }
        }
    }
}
