package com.yunke.helper.newScript.core;
public final class NodeRegistry {
    public static final com.yunke.helper.newScript.core.NodeRegistry a;
    private static final java.util.List b;
    private static final java.util.Map c;
    public static final int d;

    static NodeRegistry()
    {
        com.yunke.helper.newScript.core.NodeRegistry.a = new com.yunke.helper.newScript.core.NodeRegistry();
        com.yunke.helper.newScript.core.NodeRegistry.b = new java.util.ArrayList();
        com.yunke.helper.newScript.core.NodeRegistry.c = new java.util.LinkedHashMap();
        com.yunke.helper.newScript.core.NodeRegistry.d = 8;
        return;
    }

    private NodeRegistry()
    {
        return;
    }

    public final void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "appName");
        java.util.List v0_1 = com.yunke.helper.newScript.core.NodeRegistry.b;
        v0_1.clear();
        java.util.List v3_2 = ((java.util.List) com.yunke.helper.newScript.core.NodeRegistry.c.get(p3));
        if (v3_2 != null) {
            v0_1.addAll(v3_2);
        }
        return;
    }

    public final void b(com.yunke.helper.newScript.core.PageNode p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "node");
        java.util.List v0_1 = com.yunke.helper.newScript.core.NodeRegistry.b;
        if (!v0_1.contains(p3)) {
            v0_1.add(p3);
        }
        return;
    }

    public final void c(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "nodes");
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            com.yunke.helper.newScript.core.NodeRegistry.a.b(((com.yunke.helper.newScript.core.PageNode) v3_1.next()));
        }
        return;
    }

    public final void d()
    {
        com.yunke.helper.newScript.core.NodeRegistry.b.clear();
        return;
    }

    public final java.util.List e()
    {
        return kotlin.collections.CollectionsKt.toList(com.yunke.helper.newScript.core.NodeRegistry.b);
    }

    public final boolean f()
    {
        return (com.yunke.helper.newScript.core.NodeRegistry.b.isEmpty() ^ 1);
    }

    public final void g(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "appName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "nodes");
        com.yunke.helper.newScript.core.NodeRegistry.c.put(p2, p3);
        return;
    }

    public final void h(com.yunke.helper.newScript.core.PageNode p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "node");
        com.yunke.helper.newScript.core.NodeRegistry.b.remove(p2);
        return;
    }

    public final void i(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nodes");
        java.util.List v0_1 = com.yunke.helper.newScript.core.NodeRegistry.b;
        v0_1.clear();
        v0_1.addAll(p2);
        return;
    }
}
