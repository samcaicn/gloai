package com.yunke.helper.appwidget.service;
final class WidgetUpdateService$k extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    int c;
    int d;
    int e;
    int f;
    final synthetic com.yunke.helper.appwidget.service.WidgetUpdateService g;

    WidgetUpdateService$k(com.yunke.helper.appwidget.service.WidgetUpdateService p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.appwidget.service.WidgetUpdateService$k(this.g, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.service.WidgetUpdateService$k) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p18)
    {
        String v2_2;
        String v10_0;
        Object v4_18;
        int v8_2;
        String v9_2;
        int v7_4;
        String v9_3;
        String v9_1;
        int v8_1;
        kotlin.Unit v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_3 = this.f;
        if (v2_3 == null) {
            kotlin.ResultKt.throwOnFailure(p18);
            String v2_1 = kotlin.collections.CollectionsKt.listOf(new Class[] {com.yunke.helper.appwidget.widget.GroupWidget, com.yunke.helper.appwidget.widget.GroupWidgetTwo}));
            int v7_3 = ((android.appwidget.AppWidgetManager) this.g.getSystemService(android.appwidget.AppWidgetManager));
            if (v7_3.isRequestPinAppWidgetSupported()) {
                v10_0 = v2_1;
                v2_2 = v2_1.size();
                v9_3 = 0;
                v8_2 = v7_3;
                v7_4 = 0;
                if (v7_4 < v2_2) {
                    Object v4_1;
                    int v11_10 = ((Class) v10_0.get(v7_4));
                    android.content.ComponentName v12_7 = v8_2.getAppWidgetIds(new android.content.ComponentName(this.g, v11_10));
                    int v13_8 = com.yunke.util.GsonUtils.a;
                    int v14_1 = v13_8.d(v12_7);
                    StringBuilder v15_1 = new StringBuilder();
                    v15_1.append("sendBroadcastTo--existingIds---");
                    v15_1.append(v14_1);
                    v15_1.append("----");
                    v15_1.append(v7_4);
                    com.yunke.util.j.a("widget-----", v15_1.toString());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_7, "existingIds");
                    if (v12_7.length != 0) {
                        v4_1 = 0;
                    } else {
                        v4_1 = 1;
                    }
                    if (v4_1 != null) {
                        if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                            Object v4_6 = v13_8.d(v12_7);
                            android.content.ComponentName v12_1 = new StringBuilder();
                            v12_1.append("创建--existingIds---");
                            v12_1.append(v4_6);
                            com.yunke.util.j.a("widget-----", v12_1.toString());
                            if (v7_4 == 0) {
                                com.yunke.helper.appwidget.widget.GroupWidget.a.a().clear();
                            } else {
                                if (v7_4 == 1) {
                                    com.yunke.helper.appwidget.widget.GroupWidgetTwo.a.a().clear();
                                } else {
                                    if (v7_4 == 2) {
                                        com.yunke.helper.appwidget.widget.GroupWidgetThree.a.a().clear();
                                    }
                                }
                            }
                            String v9_0;
                            v8_2.requestPinAppWidget(new android.content.ComponentName(this.g, v11_10), 0, android.app.PendingIntent.getBroadcast(this.g, (v7_4 + 102), new android.content.Intent(this.g, v11_10), 33554432));
                            Object v4_17 = this.g;
                            if (v9_3 == null) {
                                v9_0 = 0;
                            } else {
                                v9_0 = 1;
                            }
                            this.a = v10_0;
                            this.b = v8_2;
                            this.c = v7_4;
                            this.d = v2_2;
                            this.f = 2;
                            v4_18 = com.yunke.helper.appwidget.service.WidgetUpdateService.access$open(v4_17, v9_0, this);
                            if (v4_18 != v1_1) {
                                v9_1 = v10_0;
                                Object v4_24 = ((Number) v4_18).intValue();
                                if (v4_24 != null) {
                                    if (v4_24 >= null) {
                                        Object v4_26 = new StringBuilder();
                                        v4_26.append("刷新---创建--添加失败");
                                        v4_26.append(v7_4);
                                        com.yunke.util.j.a("widget-----", v4_26.toString());
                                    } else {
                                        com.yunke.util.j.a("widget-----", "刷新---创建--添加--没权限");
                                        return kotlin.Unit.INSTANCE;
                                    }
                                } else {
                                    com.yunke.util.j.a("widget-----", "刷新---创建--添加");
                                }
                                v10_0 = v9_1;
                                v9_3 = 1;
                                v7_4++;
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        Object v4_19 = v13_8.d(v12_7);
                        int v11_3 = new StringBuilder();
                        v11_3.append("sendBroadcast--existingIds-");
                        v11_3.append(v7_4);
                        v11_3.append("--");
                        v11_3.append(v4_19);
                        com.yunke.util.j.a("widget-----", v11_3.toString());
                        if (v7_4 == 0) {
                            int v11_5 = new com.yunke.helper.appwidget.widget.GroupWidget();
                            int v13_5 = this.g;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "appWidgetManager");
                            v11_5.onUpdate(v13_5, v8_2, v12_7);
                        } else {
                            if (v7_4 == 1) {
                                int v11_7 = new com.yunke.helper.appwidget.widget.GroupWidgetTwo();
                                int v13_6 = this.g;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "appWidgetManager");
                                v11_7.onUpdate(v13_6, v8_2, v12_7);
                            }
                        }
                        this.a = v10_0;
                        this.b = v8_2;
                        this.c = v9_3;
                        this.d = v7_4;
                        this.e = v2_2;
                        this.f = 1;
                        if (kotlinx.coroutines.DelayKt.delay(5000, this) != v1_1) {
                            v9_2 = v8_2;
                            v8_1 = v9_3;
                            v9_3 = v8_1;
                            v8_2 = v9_2;
                        }
                    }
                    return v1_1;
                }
                return kotlin.Unit.INSTANCE;
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_3 == 1) {
                v2_2 = this.e;
                v7_4 = this.d;
                v8_1 = this.c;
                v9_2 = ((android.appwidget.AppWidgetManager) this.b);
                v10_0 = ((java.util.List) this.a);
                kotlin.ResultKt.throwOnFailure(p18);
            } else {
                if (v2_3 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_2 = this.d;
                    v7_4 = this.c;
                    v8_2 = ((android.appwidget.AppWidgetManager) this.b);
                    v9_1 = ((java.util.List) this.a);
                    kotlin.ResultKt.throwOnFailure(p18);
                    v4_18 = p18;
                }
            }
        }
    }
}
