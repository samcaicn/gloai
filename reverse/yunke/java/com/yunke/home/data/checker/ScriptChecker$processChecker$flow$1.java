package com.yunke.home.data.checker;
final class ScriptChecker$processChecker$flow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.data.checker.a $request;
    private synthetic Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final synthetic com.yunke.home.data.checker.ScriptChecker this$0;

    public ScriptChecker$processChecker$flow$1(com.yunke.home.data.checker.a p1, com.yunke.home.data.checker.ScriptChecker p2, kotlin.coroutines.c p3)
    {
        this.$request = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.home.data.checker.ScriptChecker$processChecker$flow$1 v0_1 = new com.yunke.home.data.checker.ScriptChecker$processChecker$flow$1(this.$request, this.this$0, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.checker.ScriptChecker$processChecker$flow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p18)
    {
        try {
            int v8_0;
            int v3_4;
            com.yunke.home.model.response.LiveScriptResponse v0_7;
            int v10_9;
            int v9_7;
            com.yunke.home.model.response.LiveScriptResponse v0_58;
            int v7_2;
            int v9_9;
            int v3_1;
            com.yunke.home.model.response.LiveScriptResponse v0_19;
            int v7_0;
            Object v2 = kotlin.coroutines.intrinsics.a.e();
            switch (this.label) {
                case 0:
                    kotlin.e.b(p18);
                    v7_2 = ((kotlinx.coroutines.flow.d) this.L$0);
                    int v8_14 = this.$request.a().getLiveTaskId();
                    v0_58 = this.$request.a().getYunkeRoomId();
                    if ((v8_14 != 0) && (!kotlin.text.StringsKt__StringsKt.W(v8_14))) {
                        if ((v0_58 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_58))) {
                            int v9_1 = timber.log.Timber.a.v("ScriptChecker");
                            int v10_2 = new StringBuilder();
                            v10_2.append("开始预加载剧本, taskId=");
                            v10_2.append(v8_14);
                            v10_2.append(", roomId=");
                            v10_2.append(v0_58);
                            int v11_1 = new Object[0];
                            v9_1.a(v10_2.toString(), v11_1);
                            try {
                                int v9_3 = com.yunke.home.data.checker.ScriptChecker.i(this.this$0);
                                this.L$0 = v7_2;
                                this.L$1 = v8_14;
                                this.L$2 = v0_58;
                                this.label = 3;
                            } catch (com.yunke.home.model.response.LiveScriptResponse v0_1) {
                                v3_1 = v8_14;
                                timber.log.Timber$b v5_0 = timber.log.Timber.a.v("ScriptChecker");
                                int v8_10 = new StringBuilder();
                                v8_10.append("剧本预加载失败, taskId=");
                                v8_10.append(v3_1);
                                String v4_0 = new Object[0];
                                v5_0.f(v0_1, v8_10.toString(), v4_0);
                                int v9_21 = this.this$0.c();
                                com.yunke.home.model.response.LiveScriptResponse v0_33 = v0_1.getMessage();
                                int v3_16 = new StringBuilder();
                                v3_16.append("剧本预加载失败: ");
                                v3_16.append(v0_33);
                                com.yunke.home.model.response.LiveScriptResponse v0_35 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, v9_21, v3_16.toString(), 0, 4, 0);
                                this.L$0 = 0;
                                this.L$1 = 0;
                                this.L$2 = 0;
                                this.L$3 = 0;
                                this.L$4 = 0;
                                this.L$5 = 0;
                                this.label = 9;
                                if (v7_2.emit(v0_35, this) != v2) {
                                    return kotlin.l.a;
                                } else {
                                    return v2;
                                }
                            }
                            if (v9_3.deleteByTaskId(v8_14, this) != v2) {
                                v8_0 = v7_2;
                                v7_0 = v8_14;
                                int v9_6 = com.yunke.home.data.checker.ScriptChecker.j(this.this$0);
                                this.L$0 = v8_0;
                                this.L$1 = v7_0;
                                this.L$2 = v0_58;
                                this.label = 4;
                                v9_7 = v9_6.m(v0_58, this);
                                if (v9_7 != v2) {
                                    int v9_8 = ((java.util.List) v9_7);
                                    if (v9_8 != 0) {
                                        if (!v9_8.isEmpty()) {
                                            int v10_8 = timber.log.Timber.a.v("ScriptChecker");
                                            int v11_2 = v9_8.size();
                                            int v12_1 = new StringBuilder();
                                            v12_1.append("获取到剧本列表, 数量=");
                                            v12_1.append(v11_2);
                                            v12_1.append(", roomId=");
                                            v12_1.append(v0_58);
                                            int v11_3 = new Object[0];
                                            v10_8.a(v12_1.toString(), v11_3);
                                            v3_4 = new java.util.ArrayList();
                                            v9_9 = v9_8.iterator();
                                            v10_9 = v0_58;
                                            if (!v9_9.hasNext()) {
                                                if (v3_4.isEmpty()) {
                                                    v3_1 = v7_0;
                                                    v7_2 = v8_0;
                                                    com.yunke.home.model.response.LiveScriptResponse v0_13 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "剧本准备就绪");
                                                    this.L$0 = v7_2;
                                                    this.L$1 = v3_1;
                                                    this.L$2 = 0;
                                                    this.L$3 = 0;
                                                    this.L$4 = 0;
                                                    this.L$5 = 0;
                                                    this.label = 8;
                                                    if (v7_2.emit(v0_13, this) != v2) {
                                                        return kotlin.l.a;
                                                    }
                                                } else {
                                                    com.yunke.home.model.response.LiveScriptResponse v0_8 = com.yunke.home.data.checker.ScriptChecker.i(this.this$0);
                                                    this.L$0 = v8_0;
                                                    this.L$1 = v7_0;
                                                    this.L$2 = v3_4;
                                                    this.L$3 = 0;
                                                    this.L$4 = 0;
                                                    this.L$5 = 0;
                                                    this.label = 7;
                                                    if (v0_8.insertAll(v3_4, this) != v2) {
                                                        v0_7 = v3_4;
                                                        v3_1 = v7_0;
                                                        v7_2 = v8_0;
                                                        int v8_2 = timber.log.Timber.a.v("ScriptChecker");
                                                        com.yunke.home.model.response.LiveScriptResponse v0_10 = v0_7.size();
                                                        int v9_12 = new StringBuilder();
                                                        v9_12.append("剧本预加载完成, taskId=");
                                                        v9_12.append(v3_1);
                                                        v9_12.append(", 数量=");
                                                        v9_12.append(v0_10);
                                                        int v9_13 = new Object[0];
                                                        v8_2.a(v9_12.toString(), v9_13);
                                                    }
                                                }
                                            } else {
                                                int v11_5 = ((com.yunke.home.model.response.LiveScriptResponse) v9_9.next());
                                                try {
                                                    com.yunke.home.model.response.LiveScriptResponse v0_17 = com.yunke.home.data.checker.ScriptChecker.j(this.this$0);
                                                    int v12_2 = v11_5.getId();
                                                    this.L$0 = v8_0;
                                                    this.L$1 = v7_0;
                                                    this.L$2 = v10_9;
                                                    this.L$3 = v3_4;
                                                    this.L$4 = v9_9;
                                                    this.L$5 = v11_5;
                                                    this.label = 6;
                                                    v0_19 = v0_17.l(v10_9, v12_2, this);
                                                } catch (com.yunke.home.model.response.LiveScriptResponse v0_24) {
                                                    int v16_1 = v8_0;
                                                    v8_0 = v3_4;
                                                    v3_4 = v11_5;
                                                    int v11_6 = v16_1;
                                                    try {
                                                        int v12_8 = timber.log.Timber.a.v("ScriptChecker");
                                                        int v3_8 = v3_4.getId();
                                                        int v13_6 = new StringBuilder();
                                                        v13_6.append("获取剧本详情失败, id=");
                                                        v13_6.append(v3_8);
                                                        int v13_7 = new Object[0];
                                                        v12_8.f(v0_24, v13_6.toString(), v13_7);
                                                        v3_4 = v8_0;
                                                        v8_0 = v11_6;
                                                    } catch (com.yunke.home.model.response.LiveScriptResponse v0_1) {
                                                        v3_1 = v7_0;
                                                        v7_2 = v11_6;
                                                    }
                                                }
                                                if (v0_19 != v2) {
                                                    com.yunke.home.model.response.LiveScriptResponse v0_20 = ((com.yunke.home.model.response.LiveScriptResponse) v0_19);
                                                    v3_4.add(com.yunke.home.data.checker.ScriptChecker.h(this.this$0, v7_0, v10_9, v0_20));
                                                    int v12_6 = timber.log.Timber.a.v("ScriptChecker");
                                                    int v13_2 = v0_20.getId();
                                                    com.yunke.home.model.response.LiveScriptResponse v0_21 = v0_20.getPage();
                                                    String v14_1 = new StringBuilder();
                                                    v14_1.append("已获取剧本详情, id=");
                                                    v14_1.append(v13_2);
                                                    v14_1.append(", order=");
                                                    v14_1.append(v0_21);
                                                    int v13_4 = new Object[0];
                                                    v12_6.a(v14_1.toString(), v13_4);
                                                } else {
                                                    return v2;
                                                }
                                            }
                                        } else {
                                        }
                                    }
                                    int v3_11 = timber.log.Timber.a.v("ScriptChecker");
                                    int v9_16 = new StringBuilder();
                                    v9_16.append("剧本列表为空, roomId=");
                                    v9_16.append(v0_58);
                                    int v9_17 = new Object[0];
                                    v3_11.r(v9_16.toString(), v9_17);
                                    com.yunke.home.model.response.LiveScriptResponse v0_29 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, this.this$0.c(), "剧本列表为空", 0, 4, 0);
                                    this.L$0 = v8_0;
                                    this.L$1 = v7_0;
                                    this.L$2 = 0;
                                    this.label = 5;
                                    if (v8_0.emit(v0_29, this) != v2) {
                                        v3_1 = v7_0;
                                        v7_2 = v8_0;
                                        return kotlin.l.a;
                                    } else {
                                        return v2;
                                    }
                                } else {
                                    return v2;
                                }
                            } else {
                                return v2;
                            }
                        } else {
                            String v4_2 = new Object[0];
                            timber.log.Timber.a.v("ScriptChecker").r("roomId 为空，跳过剧本预加载", v4_2);
                            com.yunke.home.model.response.LiveScriptResponse v0_42 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "剧本检查跳过");
                            this.label = 2;
                            if (v7_2.emit(v0_42, this) != v2) {
                                return kotlin.l.a;
                            } else {
                                return v2;
                            }
                        }
                    } else {
                        String v4_3 = new Object[0];
                        timber.log.Timber.a.v("ScriptChecker").r("taskId 为空，跳过剧本预加载", v4_3);
                        com.yunke.home.model.response.LiveScriptResponse v0_48 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "剧本检查跳过");
                        this.label = 1;
                        if (v7_2.emit(v0_48, this) != v2) {
                        } else {
                            return v2;
                        }
                    }
                case 1:
                    kotlin.e.b(p18);
                    break;
                case 2:
                    kotlin.e.b(p18);
                    return kotlin.l.a;
                case 3:
                    v0_58 = ((String) this.L$2);
                    v7_0 = ((String) this.L$1);
                    v8_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p18);
                    break;
                case 4:
                    v0_58 = ((String) this.L$2);
                    v7_0 = ((String) this.L$1);
                    v8_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p18);
                    v9_7 = p18;
                    break;
                case 5:
                    v3_1 = ((String) this.L$1);
                    v7_2 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p18);
                    return kotlin.l.a;
                case 6:
                    int v3_7 = ((com.yunke.home.model.response.LiveScriptResponse) this.L$5);
                    int v7_5 = ((java.util.Iterator) this.L$4);
                    int v8_7 = ((java.util.List) this.L$3);
                    int v9_20 = ((String) this.L$2);
                    int v10_16 = ((String) this.L$1);
                    int v11_10 = ((kotlinx.coroutines.flow.d) this.L$0);
                    try {
                        kotlin.e.b(p18);
                        v11_6 = v3_7;
                        v3_4 = v8_7;
                        v8_0 = v11_10;
                        v9_9 = v7_5;
                        v7_0 = v10_16;
                        v10_9 = v9_20;
                        v0_19 = p18;
                    } catch (com.yunke.home.model.response.LiveScriptResponse v0_24) {
                        int v16_2 = v9_9;
                        v9_9 = v7_0;
                        v7_0 = v10_9;
                        v10_9 = v16_2;
                    }
                    break;
                case 7:
                    v0_7 = ((java.util.List) this.L$2);
                    v3_1 = ((String) this.L$1);
                    v7_2 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p18);
                    break;
                case 8:
                    v3_1 = ((String) this.L$1);
                    v7_2 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p18);
                    return kotlin.l.a;
                case 9:
                    kotlin.e.b(p18);
                    return kotlin.l.a;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (com.yunke.home.model.response.LiveScriptResponse v0_1) {
            v3_1 = v7_0;
            v7_2 = v8_0;
        } catch (com.yunke.home.model.response.LiveScriptResponse v0_1) {
        }
        return kotlin.l.a;
    }
}
