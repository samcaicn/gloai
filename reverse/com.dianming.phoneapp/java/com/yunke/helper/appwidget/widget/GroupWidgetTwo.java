package com.yunke.helper.appwidget.widget;
public final class GroupWidgetTwo extends android.appwidget.AppWidgetProvider {
    public static final com.yunke.helper.appwidget.widget.GroupWidgetTwo$Companion a = None;
    public static final int b = 0;
    public static final String c = "ACTION_TOGGLE_GROUP";
    public static final String d = "GROUP_ID";
    public static final String e = "GroupWidgetTwo";
    private static final java.util.Map f;

    static GroupWidgetTwo()
    {
        com.yunke.helper.appwidget.widget.GroupWidgetTwo.a = new com.yunke.helper.appwidget.widget.GroupWidgetTwo$Companion(0);
        com.yunke.helper.appwidget.widget.GroupWidgetTwo.f = new java.util.LinkedHashMap();
        return;
    }

    public GroupWidgetTwo()
    {
        return;
    }

    public static final synthetic android.widget.RemoteViews a(com.yunke.helper.appwidget.widget.GroupWidgetTwo p0, android.content.Context p1, java.util.List p2, int p3)
    {
        return p0.e(p1, p2, p3);
    }

    public static final synthetic String b(com.yunke.helper.appwidget.widget.GroupWidgetTwo p0, java.util.List p1)
    {
        return p0.f(p1);
    }

    public static final synthetic java.util.Map c()
    {
        return com.yunke.helper.appwidget.widget.GroupWidgetTwo.f;
    }

    private final void d(android.widget.RemoteViews p11, android.content.Context p12, com.yunke.common.module.AppConfigItem p13, int p14)
    {
        android.widget.RemoteViews v14_1 = new android.widget.RemoteViews(p12.getPackageName(), 2131560510);
        v14_1.setTextViewText(2131365390, p13.getName());
        android.widget.RemoteViews v0_0 = p13.getWidgets();
        if (!p13.isExpanded()) {
            v0_0 = 0;
        }
        int v3 = 0;
        if (v0_0 != null) {
            android.widget.RemoteViews v0_2 = v0_0.iterator();
            int v4_0 = 0;
            while (v0_2.hasNext()) {
                com.yunke.common.module.AppWidgetSubItem v5_1 = v0_2.next();
                int v6 = (v4_0 + 1);
                if (v4_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                int v8_4;
                com.yunke.common.module.AppWidgetSubItem v5_2 = ((com.yunke.common.module.AppWidgetSubItem) v5_1);
                android.widget.RemoteViews v7_1 = new android.widget.RemoteViews(p12.getPackageName(), 2131560511);
                v7_1.setTextViewText(2131365446, v5_2.getName());
                int v8_3 = this.j(p12, v5_2.getIcon());
                if (v8_3 == 0) {
                    v8_4 = 0;
                } else {
                    v7_1.setImageViewBitmap(2131363583, v8_3);
                    v8_4 = kotlin.Unit.INSTANCE;
                }
                if (v8_4 == 0) {
                    v7_1.setImageViewResource(2131363583, 2131755017);
                }
                v7_1.setOnClickPendingIntent(2131362439, this.g(p12, v5_2, v4_0));
                v14_1.addView(2131363271, v7_1);
                v4_0 = v6;
            }
        }
        int v13_3 = (p13.getWidgets().size() % 4);
        if (v13_3 != 0) {
            int v13_4 = (4 - v13_3);
            while (v3 < v13_4) {
                v14_1.addView(2131363271, new android.widget.RemoteViews(p12.getPackageName(), 2131560512));
                v3++;
            }
        }
        p11.addView(2131363312, v14_1);
        return;
    }

    private final android.widget.RemoteViews e(android.content.Context p4, java.util.List p5, int p6)
    {
        android.widget.RemoteViews v0_1 = new android.widget.RemoteViews(p4.getPackageName(), 2131560498);
        v0_1.removeAllViews(2131363312);
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            this.d(v0_1, p4, ((com.yunke.common.module.AppConfigItem) v5_1.next()), p6);
        }
        return v0_1;
    }

    private final String f(java.util.List p11)
    {
        return com.yunke.helper.appwidget.widget.GroupWidgetTwo.a.b(kotlin.collections.CollectionsKt.joinToString$default(p11, "|", 0, 0, 0, 0, com.yunke.helper.appwidget.widget.GroupWidgetTwo$a.a, 30, 0));
    }

    private final android.app.PendingIntent g(android.content.Context p4, com.yunke.common.module.AppWidgetSubItem p5, int p6)
    {
        android.content.Intent v0_1 = new android.content.Intent(p4, com.yunke.helper.appwidget.WidgetActivity);
        v0_1.setAction("ITEM_CLICK_ACTION");
        v0_1.putExtra("data", com.yunke.util.GsonUtils.a.d(p5));
        v0_1.setFlags(268468224);
        android.app.PendingIntent v4_1 = android.app.PendingIntent.getActivity(p4, this.h(p5, p6), v0_1, 201326592);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getActivity(\n           ….FLAG_IMMUTABLE\n        )");
        return v4_1;
    }

    private final int h(com.yunke.common.module.AppWidgetSubItem p1, int p2)
    {
        return (p1.hashCode() + p2);
    }

    private final boolean i(android.content.Context p6)
    {
        android.appwidget.AppWidgetManager v0_2 = ((android.appwidget.AppWidgetManager) p6.getSystemService(android.appwidget.AppWidgetManager));
        android.content.ComponentName v1_5 = v0_2.getAppWidgetIds(new android.content.ComponentName(p6, com.yunke.helper.appwidget.widget.GroupWidgetTwo));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "existingIds");
        if (v1_5.length != 0) {
            return 1;
        } else {
            android.content.ComponentName v1_2 = new android.content.ComponentName(p6, com.yunke.helper.appwidget.widget.GroupWidgetTwo);
            com.yunke.helper.appwidget.widget.GroupWidgetTwo.f.clear();
            v0_2.requestPinAppWidget(v1_2, 0, android.app.PendingIntent.getBroadcast(p6, 1022, new android.content.Intent(p6, com.yunke.helper.appwidget.widget.GroupWidgetTwo), 33554432));
            return 0;
        }
    }

    private final android.graphics.Bitmap j(android.content.Context p1, String p2)
    {
        try {
            return ((android.graphics.Bitmap) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p1).u().y1(p2).r(com.bumptech.glide.load.engine.j.a)).w0(150, 150)).G1().get());
        } catch (Exception) {
            return 0;
        }
    }

    public void onDeleted(android.content.Context p5, int[] p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "appWidgetIds");
        super.onDeleted(p5, p6);
        int v5_1 = p6.length;
        int v0_2 = 0;
        while (v0_2 < v5_1) {
            java.util.Map v1_2 = p6[v0_2];
            String v2_1 = new StringBuilder();
            v2_1.append("onDeleted---two---");
            v2_1.append(v1_2);
            com.yunke.util.j.a("widget-----", v2_1.toString());
            com.yunke.helper.appwidget.widget.GroupWidgetTwo.f.remove("GroupWidgetTwo");
            v0_2++;
        }
        return;
    }

    public void onReceive(android.content.Context p5, android.content.Intent p6)
    {
        String v1_2;
        super.onReceive(p5, p6);
        int[] v0_0 = 0;
        if (p6 == null) {
            v1_2 = 0;
        } else {
            v1_2 = p6.getAction();
        }
        String v2_2 = new StringBuilder();
        v2_2.append("onReceive2---");
        v2_2.append(v1_2);
        com.yunke.util.j.a("widget-----", v2_2.toString());
        if (p5 != null) {
            if (p6 != null) {
                v0_0 = p6.getAction();
            }
            if (v0_0 != null) {
                android.appwidget.AppWidgetManager v6_1 = v0_0.hashCode();
                if (v6_1 == -689938766) {
                    if (v0_0.equals("android.appwidget.action.APPWIDGET_UPDATE_OPTIONS")) {
                        com.yunke.helper.appwidget.widget.GroupWidgetTwo.f.clear();
                    }
                } else {
                    if ((v6_1 == 1619576947) && ((v0_0.equals("android.appwidget.action.APPWIDGET_UPDATE")) && (this.i(p5)))) {
                        android.appwidget.AppWidgetManager v6_5 = android.appwidget.AppWidgetManager.getInstance(p5);
                        int[] v0_3 = v6_5.getAppWidgetIds(new android.content.ComponentName(p5, com.yunke.helper.appwidget.widget.GroupWidgetTwo));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "manager");
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "widgetIds");
                        this.onUpdate(p5, v6_5, v0_3);
                        return;
                    }
                }
            }
        }
        return;
    }

    public void onUpdate(android.content.Context p9, android.appwidget.AppWidgetManager p10, int[] p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "manager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "widgetIds");
        kotlinx.coroutines.CoroutineDispatcher v0_6 = com.yunke.util.GsonUtils.a.d(p11);
        kotlinx.coroutines.CoroutineScope v1_0 = new StringBuilder();
        v1_0.append("widgetIdsTwo==");
        v1_0.append(v0_6);
        com.yunke.util.j.a("widget-----", v1_0.toString());
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.appwidget.widget.GroupWidgetTwo$b(p9, p11, this, p10, 0), 3, 0);
        return;
    }
}
