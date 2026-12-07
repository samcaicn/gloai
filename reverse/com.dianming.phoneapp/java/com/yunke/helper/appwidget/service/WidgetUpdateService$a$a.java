package com.yunke.helper.appwidget.service;
final class WidgetUpdateService$a$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    int b;
    int c;
    final synthetic java.util.List d;
    final synthetic android.appwidget.AppWidgetManager e;
    final synthetic android.content.Context f;
    final synthetic java.util.List g;
    final synthetic java.util.List h;
    final synthetic com.yunke.helper.appwidget.service.WidgetUpdateService i;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef j;

    WidgetUpdateService$a$a(java.util.List p1, android.appwidget.AppWidgetManager p2, android.content.Context p3, java.util.List p4, java.util.List p5, com.yunke.helper.appwidget.service.WidgetUpdateService p6, kotlin.jvm.internal.Ref$BooleanRef p7, kotlin.coroutines.Continuation p8)
    {
        this.d = p1;
        this.e = p2;
        this.f = p3;
        this.g = p4;
        this.h = p5;
        this.i = p6;
        this.j = p7;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p10, kotlin.coroutines.Continuation p11)
    {
        return new com.yunke.helper.appwidget.service.WidgetUpdateService$a$a(this.d, this.e, this.f, this.g, this.h, this.i, this.j, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.service.WidgetUpdateService$a$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        String v1_0;
        long v6_0;
        String v1_1;
        StringBuilder v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_3 = this.c;
        int v2 = 0;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(p13);
            v1_1 = this.d.size();
            v6_0 = 0;
            while (v6_0 < v1_1) {
                android.appwidget.AppWidgetManager v8_7;
                Object v13_33 = ((Class) this.d.get(v6_0));
                java.util.Map v7_5 = this.e.getAppWidgetIds(new android.content.ComponentName(this.f, v13_33));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_5, "existingIds");
                if (v7_5.length != 0) {
                    v8_7 = 0;
                } else {
                    v8_7 = 1;
                }
                if (v8_7 != null) {
                    if (v6_0 == 0) {
                        com.yunke.helper.appwidget.widget.GroupWidget.a.a().clear();
                    } else {
                        if (v6_0 == 1) {
                            com.yunke.helper.appwidget.widget.GroupWidgetTwo.a.a().clear();
                        } else {
                            if (v6_0 == 2) {
                                com.yunke.helper.appwidget.widget.GroupWidgetThree.a.a().clear();
                            }
                        }
                    }
                    this.e.requestPinAppWidget(new android.content.ComponentName(this.f, v13_33), 0, android.app.PendingIntent.getBroadcast(this.f, (v6_0 + 102), new android.content.Intent(this.f, v13_33), 33554432));
                    Object v13_38 = new StringBuilder();
                    v13_38.append("createWidget--index--");
                    v13_38.append(v6_0);
                    com.yunke.util.j.a("widget-----", v13_38.toString());
                    Object v13_40 = this.i;
                    java.util.Map v7_17 = this.j.element;
                    this.a = v6_0;
                    this.b = v1_1;
                    this.c = 1;
                    p13 = com.yunke.helper.appwidget.service.WidgetUpdateService.access$open(v13_40, v7_17, this);
                    if (p13 == v0_0) {
                    }
                } else {
                    this.g.add(kotlin.coroutines.jvm.internal.Boxing.boxInt(v6_0));
                    this.h.addAll(kotlin.collections.ArraysKt.toList(v7_5));
                    v6_0++;
                }
            }
            if (this.g.isEmpty()) {
                return kotlin.Unit.INSTANCE;
            } else {
                v1_0 = this.g.size();
                if (v2 >= v1_0) {
                    Object v13_7 = com.yunke.util.GsonUtils.a.d(this.g);
                    StringBuilder v0_4 = new StringBuilder();
                    v0_4.append("createWidget--toList---");
                    v0_4.append(v13_7);
                    v0_4.append("---");
                    com.yunke.util.j.a("widget-----", v0_4.toString());
                    return kotlin.Unit.INSTANCE;
                } else {
                    if (v2 == 0) {
                        long v6_2 = new com.yunke.helper.appwidget.widget.GroupWidget();
                        java.util.Map v7_1 = this.i;
                        android.appwidget.AppWidgetManager v8_1 = this.e;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "appWidgetManager");
                        v6_2.onUpdate(v7_1, v8_1, kotlin.collections.CollectionsKt.toIntArray(kotlin.collections.CollectionsKt.listOf(this.h.get(v2))));
                    } else {
                        if (v2 == 1) {
                            long v6_4 = new com.yunke.helper.appwidget.widget.GroupWidgetTwo();
                            java.util.Map v7_2 = this.i;
                            android.appwidget.AppWidgetManager v8_2 = this.e;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "appWidgetManager");
                            v6_4.onUpdate(v7_2, v8_2, kotlin.collections.CollectionsKt.toIntArray(kotlin.collections.CollectionsKt.listOf(this.h.get(v2))));
                        }
                    }
                    this.a = v2;
                    this.b = v1_0;
                    this.c = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1500, this) == v0_0) {
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                v1_1 = this.b;
                v6_0 = this.a;
                kotlin.ResultKt.throwOnFailure(p13);
                Object v13_22 = ((Number) p13).intValue();
                this.j.element = 1;
                if (v13_22 != null) {
                    if (v13_22 >= null) {
                        com.yunke.util.j.a("widget-----", "createWidget--添加--失败");
                    } else {
                        com.yunke.util.j.a("widget-----", "createWidget--创建--添加--没权限");
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    com.yunke.util.j.a("widget-----", "createWidget--添加");
                }
            } else {
                if (v1_3 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_0 = this.b;
                    v2 = this.a;
                    kotlin.ResultKt.throwOnFailure(p13);
                    v2++;
                }
            }
        }
        return v0_0;
    }
}
