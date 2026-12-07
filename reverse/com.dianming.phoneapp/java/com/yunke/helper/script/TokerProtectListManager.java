package com.yunke.helper.script;
public final class TokerProtectListManager {
    public static final com.yunke.helper.script.TokerProtectListManager a = None;
    private static final String b = "TokerProtectList";
    public static final int c = 1;
    public static final int d = 2;
    private static final int e = 3;
    private static final long f = 1500;
    private static volatile java.util.Set g;
    private static volatile java.util.Set h;
    private static volatile int i;
    private static volatile int j;
    private static volatile boolean k;
    private static volatile int l;
    public static final int m;

    static TokerProtectListManager()
    {
        com.yunke.helper.script.TokerProtectListManager.a = new com.yunke.helper.script.TokerProtectListManager();
        com.yunke.helper.script.TokerProtectListManager.g = kotlin.collections.SetsKt.emptySet();
        com.yunke.helper.script.TokerProtectListManager.h = kotlin.collections.SetsKt.emptySet();
        com.yunke.helper.script.TokerProtectListManager.m = 8;
        return;
    }

    private TokerProtectListManager()
    {
        return;
    }

    public static final synthetic void a(com.yunke.helper.script.TokerProtectListManager p0, int p1, com.yunke.common.net.entity.TokerProtectListEntity p2)
    {
        p0.f(p1, p2);
        return;
    }

    public static final synthetic int b()
    {
        return com.yunke.helper.script.TokerProtectListManager.l;
    }

    public static final synthetic boolean c()
    {
        return com.yunke.helper.script.TokerProtectListManager.k;
    }

    public static final synthetic void d(com.yunke.helper.script.TokerProtectListManager p0, int p1, int p2, int p3)
    {
        p0.k(p1, p2, p3);
        return;
    }

    public static final synthetic void e(com.yunke.helper.script.TokerProtectListManager p0, int p1, int p2, int p3, String p4)
    {
        p0.l(p1, p2, p3, p4);
        return;
    }

    private final void f(int p10, com.yunke.common.net.entity.TokerProtectListEntity p11)
    {
        StringBuilder v0_1 = new java.util.HashSet();
        String v1_1 = new java.util.HashSet();
        int v2_2 = new java.util.ArrayList();
        int v3_0 = p11.getEmployeeList();
        if (v3_0 == 0) {
            v3_0 = kotlin.collections.CollectionsKt.emptyList();
        }
        v2_2.addAll(v3_0);
        String v11_1 = p11.getCustomList();
        if (v11_1 == null) {
            v11_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        v2_2.addAll(v11_1);
        String v11_2 = v2_2.iterator();
        int v3_1 = 0;
        while (v11_2.hasNext()) {
            Integer v4_2 = ((com.yunke.common.net.entity.TokerProtectItemEntity) v11_2.next());
            if (v4_2 != null) {
                kotlin.Pair v5_1;
                kotlin.Pair v5_0 = v4_2.getThirdUserId();
                kotlin.Pair v6_0 = 0;
                if (v5_0 == null) {
                    v5_1 = 0;
                } else {
                    v5_1 = kotlin.text.StringsKt.trim(v5_0).toString();
                }
                String v7 = "";
                if (v5_1 == null) {
                    v5_1 = "";
                }
                Integer v8_0 = v4_2.getNickName();
                if (v8_0 != null) {
                    v6_0 = kotlin.text.StringsKt.trim(v8_0).toString();
                }
                if (v6_0 != null) {
                    v7 = v6_0;
                }
                if ((v5_1.length() != 0) && (v7.length() != 0)) {
                    v0_1.add(new kotlin.Pair(Integer.valueOf(v4_2.getSource()), v5_1));
                    v1_1.add(new kotlin.Pair(Integer.valueOf(v4_2.getSource()), v7));
                } else {
                    v3_1++;
                }
            }
        }
        com.yunke.helper.script.TokerProtectListManager.g = v0_1;
        com.yunke.helper.script.TokerProtectListManager.h = v1_1;
        com.yunke.helper.script.TokerProtectListManager.i = p10;
        com.yunke.helper.script.TokerProtectListManager.k = 0;
        String v11_3 = v0_1.size();
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("保护名单拉取成功 source=");
        v0_3.append(p10);
        v0_3.append(" 有效条目=");
        v0_3.append(v11_3);
        v0_3.append(" 空字段忽略=");
        v0_3.append(v3_1);
        com.yunke.util.j.a("TokerProtectList", v0_3.toString());
        return;
    }

    private final void k(int p3, int p4, int p5)
    {
        com.yunke.common.net.d.witchNewWxz().p2(new com.yunke.common.net.request.ProtectListBody(p3)).enqueue(new com.yunke.helper.script.TokerProtectListManager$request$1(p5, p3, p4));
        return;
    }

    private final void l(int p7, int p8, int p9, String p10)
    {
        kotlinx.coroutines.CoroutineScope v0_0 = (p8 + 1);
        if (v0_0 >= 3) {
            com.yunke.helper.script.TokerProtectListManager.k = 0;
            com.yunke.helper.script.TokerProtectListManager.j = p7;
            StringBuilder v8_3 = new StringBuilder();
            v8_3.append("保护名单重试耗尽放弃，本任务按空名单执行 source=");
            v8_3.append(p7);
            v8_3.append(" (");
            v8_3.append(p10);
            v8_3.append(")");
            com.yunke.util.j.c("TokerProtectList", v8_3.toString());
            return;
        } else {
            int v1_2 = new StringBuilder();
            v1_2.append("保护名单第");
            v1_2.append(v0_0);
            v1_2.append("次拉取失败 source=");
            v1_2.append(p7);
            v1_2.append(" (");
            v1_2.append(p10);
            v1_2.append(")，1500ms后重试");
            com.yunke.util.j.c("TokerProtectList", v1_2.toString());
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getDefault()), 0, 0, new com.yunke.helper.script.TokerProtectListManager$a(p9, p7, p8, 0), 3, 0);
            return;
        }
    }

    public final void g()
    {
        com.yunke.helper.script.TokerProtectListManager.g = kotlin.collections.SetsKt.emptySet();
        com.yunke.helper.script.TokerProtectListManager.h = kotlin.collections.SetsKt.emptySet();
        com.yunke.helper.script.TokerProtectListManager.i = 0;
        com.yunke.helper.script.TokerProtectListManager.j = 0;
        com.yunke.helper.script.TokerProtectListManager.k = 0;
        com.yunke.helper.script.TokerProtectListManager.l = (com.yunke.helper.script.TokerProtectListManager.l + 1);
        return;
    }

    public final void h(int p4)
    {
        if (com.yunke.helper.script.TokerProtectListManager.i != p4) {
            if (com.yunke.helper.script.TokerProtectListManager.j != p4) {
                if (!com.yunke.helper.script.TokerProtectListManager.k) {
                    com.yunke.helper.script.TokerProtectListManager.k = 1;
                    this.k(p4, 0, com.yunke.helper.script.TokerProtectListManager.l);
                    return;
                } else {
                    int v0_2 = new StringBuilder();
                    v0_2.append("保护名单拉取进行中，跳过 source=");
                    v0_2.append(p4);
                    com.yunke.util.j.a("TokerProtectList", v0_2.toString());
                    return;
                }
            } else {
                int v0_4 = new StringBuilder();
                v0_4.append("保护名单重试已耗尽放弃，跳过 source=");
                v0_4.append(p4);
                com.yunke.util.j.a("TokerProtectList", v0_4.toString());
                return;
            }
        } else {
            int v0_7 = new StringBuilder();
            v0_7.append("保护名单已拉取过，跳过 source=");
            v0_7.append(p4);
            com.yunke.util.j.a("TokerProtectList", v0_7.toString());
            return;
        }
    }

    public final boolean i(int p3, String p4)
    {
        if (p4 == null) {
            p4 = "";
        }
        String v4_2 = kotlin.text.StringsKt.trim(p4).toString();
        if ((!com.yunke.helper.script.TokerProtectListManager.h.isEmpty()) && (v4_2.length() != 0)) {
            return com.yunke.helper.script.TokerProtectListManager.h.contains(new kotlin.Pair(Integer.valueOf(p3), v4_2));
        } else {
            return 0;
        }
    }

    public final boolean j(int p3, String p4)
    {
        if (p4 == null) {
            p4 = "";
        }
        String v4_2 = kotlin.text.StringsKt.trim(p4).toString();
        if ((!com.yunke.helper.script.TokerProtectListManager.g.isEmpty()) && (v4_2.length() != 0)) {
            return com.yunke.helper.script.TokerProtectListManager.g.contains(new kotlin.Pair(Integer.valueOf(p3), v4_2));
        } else {
            return 0;
        }
    }
}
