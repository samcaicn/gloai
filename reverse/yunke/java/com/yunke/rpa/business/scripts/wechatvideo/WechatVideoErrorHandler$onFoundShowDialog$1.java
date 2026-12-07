package com.yunke.rpa.business.scripts.wechatvideo;
final class WechatVideoErrorHandler$onFoundShowDialog$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $text;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.scripts.wechatvideo.e this$0;

    public WechatVideoErrorHandler$onFoundShowDialog$1(com.yunke.rpa.business.scripts.wechatvideo.e p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$text = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundShowDialog$1 v0_1 = new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundShowDialog$1(this.this$0, this.$text, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundShowDialog$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        String v13_2;
        kotlinx.coroutines.m0 v0_0 = kotlin.coroutines.intrinsics.a.e();
        kotlin.text.Regex v1_3 = this.label;
        try {
            if (v1_3 == null) {
                kotlin.e.b(p14);
                com.yunke.api.live.model.LiveInfo v14_2 = this.this$0;
                int v11_0 = this.$text;
                Class vtmp2 = v14_2.getClass();
                if (v11_0 == 0) {
                    if (!kotlin.text.t.F(v11_0, "[直播处罚通知", 0, 2, 0)) {
                        if (!kotlin.text.t.F(v11_0, "[回放生成后将展示在个人主页", 0, 2, 0)) {
                            kotlinx.coroutines.m0 v6_7 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                            int v7_1 = com.yunke.base.YKAppContext.Companion.getContext();
                            int v8_1 = v14_2.a;
                            this.label = 3;
                            if (v6_7.i(v7_1, v8_1, com.yunke.api.live.model.LivePlatform.WX_VIDEO, "platform_unknown_page", v11_0, this) != v0_0) {
                                kotlin.Result.constructor-impl(kotlin.l.a);
                            }
                        } else {
                            com.yunke.api.live.model.LiveInfo v14_7 = new StringBuilder();
                            v14_7.append("found:");
                            v14_7.append(v11_0);
                            kotlinx.coroutines.m0 v0_7 = new Object[0];
                            timber.log.Timber.a.a(v14_7.toString(), v0_7);
                            return kotlin.l.a;
                        }
                    } else {
                        int v8_2;
                        kotlin.text.Regex v1_6 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                        if (v1_6 == null) {
                            v8_2 = 0;
                        } else {
                            v8_2 = v1_6.getRealRoomCode();
                        }
                        kotlinx.coroutines.m0 v6_9 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                        int v7_2 = com.yunke.base.YKAppContext.Companion.getContext();
                        kotlin.text.Regex v1_10 = new StringBuilder();
                        v1_10.append("本人出镜播报时间提醒：");
                        v1_10.append(v11_0);
                        int v11_2 = v1_10.toString();
                        this.L$0 = v14_2;
                        this.label = 2;
                        if (v6_9.i(v7_2, v8_2, com.yunke.api.live.model.LivePlatform.WX_VIDEO, "platform_warning", v11_2, this) != v0_0) {
                            v13_2 = v14_2;
                            com.yunke.api.live.model.LiveInfo v14_1 = com.yunke.live.YKLiveService.Companion;
                            kotlinx.coroutines.m0 v0_2 = v14_1.getInstance().getLivingInfo();
                            if (v0_2 != null) {
                                kotlinx.coroutines.m0 v0_3 = v0_2.getHumanRoomId();
                                if (v0_3 != null) {
                                    if (v0_3.length() != 0) {
                                        com.yunke.api.live.model.LiveInfo v14_4 = v14_1.getInstance().getLivingInfo();
                                        if (v14_4 != null) {
                                            Class vtmp33 = v13_2.getClass();
                                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$pushSpeakContent$1(v14_4, v0_3, i.b.a(), 0), 3, 0);
                                        } else {
                                            return kotlin.l.a;
                                        }
                                    } else {
                                    }
                                }
                            }
                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundShowDialog$1$1$2(0), 3, 0);
                            return kotlin.l.a;
                        } else {
                        }
                    }
                } else {
                    if (v11_0.length() != 0) {
                        if ((!kotlin.text.StringsKt__StringsKt.K(v11_0, "真人出镜", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(v11_0, "口述以下内容", 0, 2, 0))) {
                        } else {
                            this.label = 1;
                            if (v14_2.a(v11_0, this) != v0_0) {
                                return kotlin.l.a;
                            } else {
                            }
                        }
                    } else {
                    }
                }
                return v0_0;
            } else {
                if (v1_3 == 1) {
                    kotlin.e.b(p14);
                    return kotlin.l.a;
                } else {
                    if (v1_3 == 2) {
                        v13_2 = ((com.yunke.rpa.business.scripts.wechatvideo.e) this.L$0);
                        kotlin.e.b(p14);
                    } else {
                        if (v1_3 != 3) {
                            String v13_6 = new IllegalStateException;
                            v13_6("call to \'resume\' before \'invoke\' with coroutine");
                            throw v13_6;
                        } else {
                            kotlin.e.b(p14);
                        }
                    }
                }
            }
        } catch (kotlinx.coroutines.m0 v0_5) {
            kotlin.Result.constructor-impl(kotlin.e.a(v0_5));
        }
        return kotlin.l.a;
    }
}
