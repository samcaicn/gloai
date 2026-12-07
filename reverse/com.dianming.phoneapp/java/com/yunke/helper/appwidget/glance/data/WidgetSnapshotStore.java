package com.yunke.helper.appwidget.glance.data;
public final class WidgetSnapshotStore {
    public static final int $stable = 0;
    public static final com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore INSTANCE = None;
    private static final String KEY_GLANCE_WIDGET_HOSTING = "KEY_GLANCE_WIDGET_HOSTING";
    private static final String KEY_GLANCE_WIDGET_LAST_RENDERED = "KEY_GLANCE_WIDGET_LAST_RENDERED";
    private static final String KEY_GLANCE_WIDGET_MATERIAL = "KEY_GLANCE_WIDGET_MATERIAL";
    private static final String KEY_GLANCE_WIDGET_OVERVIEW = "KEY_GLANCE_WIDGET_OVERVIEW";
    private static final String KEY_GLANCE_WIDGET_QUICK_TOOLS = "KEY_GLANCE_WIDGET_QUICK_TOOLS";
    private static final String KEY_GLANCE_WIDGET_TODO = "KEY_GLANCE_WIDGET_TODO";
    private static final String KEY_GLANCE_WIDGET_TODO_LAST_REFRESH = "KEY_GLANCE_WIDGET_TODO_LAST_REFRESH";
    private static final String TAG = "GlanceWidgetSnapshot";
    private static final java.util.List allKeys;
    private static final java.util.concurrent.atomic.AtomicLong writtenGen;

    static WidgetSnapshotStore()
    {
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE = new com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore();
        String v3 = "KEY_GLANCE_WIDGET_TODO";
        String v5 = "KEY_GLANCE_WIDGET_TODO_LAST_REFRESH";
        String v7 = "KEY_GLANCE_WIDGET_LAST_RENDERED";
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.allKeys = kotlin.collections.CollectionsKt.listOf(new String[] {"KEY_GLANCE_WIDGET_OVERVIEW", "KEY_GLANCE_WIDGET_HOME_ENTER_REFRESH_AT"}));
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.writtenGen = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.$stable = 8;
        return;
    }

    private WidgetSnapshotStore()
    {
        return;
    }

    private final boolean acquireWrite(long p5)
    {
        do {
            boolean v0_0 = com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.writtenGen;
            long v1 = v0_0.get();
            if (p5 >= v1) {
            } else {
                boolean v0_2 = new StringBuilder();
                v0_2.append("stale snapshot drop: gen=");
                v0_2.append(p5);
                v0_2.append(" < written=");
                v0_2.append(v1);
                com.yunke.util.j.a("GlanceWidgetSnapshot", v0_2.toString());
                return 0;
            }
        } while(!v0_0.compareAndSet(v1, p5));
        return 1;
    }

    private final Object load(String p3, Class p4)
    {
        int v0 = 0;
        Object v3_1 = com.yunke.common.utils.b0.h(p3, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "it");
        if (v3_1.length() <= 0) {
            v3_1 = 0;
        } else {
        }
        Object v3_2;
        if (v3_1 == null) {
            v3_2 = 0;
        } else {
            v3_2 = com.yunke.util.GsonUtils.a.a(v3_1, p4);
        }
        Object v3_5 = kotlin.Result.constructor-impl(v3_2);
        if (!kotlin.Result.isFailure-impl(v3_5)) {
            v0 = v3_5;
        }
        return v0;
    }

    public final void clearAll()
    {
        java.util.Iterator v0_1 = com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.allKeys.iterator();
        while (v0_1.hasNext()) {
            com.yunke.common.utils.b0.t(((String) v0_1.next()));
        }
        return;
    }

    public final long lastRenderedAt()
    {
        return com.yunke.common.utils.b0.f("KEY_GLANCE_WIDGET_LAST_RENDERED", 0);
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot loadHosting()
    {
        return ((com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot) this.load("KEY_GLANCE_WIDGET_HOSTING", com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot));
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot loadMaterial()
    {
        return ((com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot) this.load("KEY_GLANCE_WIDGET_MATERIAL", com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot));
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot loadOverview()
    {
        return ((com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot) this.load("KEY_GLANCE_WIDGET_OVERVIEW", com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot));
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot loadQuickTools()
    {
        return ((com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot) this.load("KEY_GLANCE_WIDGET_QUICK_TOOLS", com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot));
    }

    public final com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot loadTodo()
    {
        return ((com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot) this.load("KEY_GLANCE_WIDGET_TODO", com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot));
    }

    public final String loadTodoRefreshTime()
    {
        String v0_1 = com.yunke.common.utils.b0.h("KEY_GLANCE_WIDGET_TODO_LAST_REFRESH", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getString(KEY_GLANCE_WIDGET_TODO_LAST_REFRESH, \"\")");
        return v0_1;
    }

    public final long nextGeneration()
    {
        return com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.writtenGen.incrementAndGet();
    }

    public final void noteRendered()
    {
        com.yunke.common.utils.b0.r("KEY_GLANCE_WIDGET_LAST_RENDERED", System.currentTimeMillis());
        return;
    }

    public final String nowTimeText()
    {
        String v0_2 = new java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(new java.util.Date());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "SimpleDateFormat(\"HH:mm\"…Default()).format(Date())");
        return v0_2;
    }

    public final void saveHosting(com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "snapshot");
        if (this.acquireWrite(p3)) {
            com.yunke.common.utils.b0.s("KEY_GLANCE_WIDGET_HOSTING", com.yunke.util.GsonUtils.a.d(p2));
            return;
        } else {
            return;
        }
    }

    public final void saveMaterial(com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "snapshot");
        if (this.acquireWrite(p3)) {
            com.yunke.common.utils.b0.s("KEY_GLANCE_WIDGET_MATERIAL", com.yunke.util.GsonUtils.a.d(p2));
            return;
        } else {
            return;
        }
    }

    public final void saveOverview(com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "snapshot");
        if (this.acquireWrite(p3)) {
            com.yunke.common.utils.b0.s("KEY_GLANCE_WIDGET_OVERVIEW", com.yunke.util.GsonUtils.a.d(p2));
            return;
        } else {
            return;
        }
    }

    public final void saveQuickTools(com.yunke.helper.appwidget.glance.data.WidgetQuickToolsSnapshot p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "snapshot");
        if (this.acquireWrite(p3)) {
            com.yunke.common.utils.b0.s("KEY_GLANCE_WIDGET_QUICK_TOOLS", com.yunke.util.GsonUtils.a.d(p2));
            return;
        } else {
            return;
        }
    }

    public final void saveTodo(com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "snapshot");
        if (this.acquireWrite(p3)) {
            com.yunke.common.utils.b0.s("KEY_GLANCE_WIDGET_TODO", com.yunke.util.GsonUtils.a.d(p2));
            com.yunke.common.utils.b0.s("KEY_GLANCE_WIDGET_TODO_LAST_REFRESH", p2.getLastRefreshTime());
            return;
        } else {
            return;
        }
    }
}
