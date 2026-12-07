package com.yunke.helper.service;
public final class ScriptLibrarySyncService extends android.app.IntentService {
    public static final com.yunke.helper.service.ScriptLibrarySyncService$Companion e;
    public static final int f;
    private static final java.util.concurrent.ExecutorService g;
    private int a;
    private int b;
    private int c;
    private final String d;

    static ScriptLibrarySyncService()
    {
        com.yunke.helper.service.ScriptLibrarySyncService.e = new com.yunke.helper.service.ScriptLibrarySyncService$Companion(0);
        com.yunke.helper.service.ScriptLibrarySyncService.f = 8;
        com.yunke.helper.service.ScriptLibrarySyncService.g = java.util.concurrent.Executors.newSingleThreadExecutor(new com.yunke.helper.service.e());
        return;
    }

    public ScriptLibrarySyncService()
    {
        super("javaClass");
        super.c = 1;
        super.d = com.yunke.login.l0.C().userId;
        return;
    }

    public static synthetic Thread a(Runnable p0)
    {
        return com.yunke.helper.service.ScriptLibrarySyncService.b(p0);
    }

    private static final Thread b(Runnable p2)
    {
        return new Thread(p2, "script-lib-db");
    }

    public static final synthetic void c(com.yunke.helper.service.ScriptLibrarySyncService p0)
    {
        p0.e();
        return;
    }

    public static final synthetic java.util.concurrent.ExecutorService d()
    {
        return com.yunke.helper.service.ScriptLibrarySyncService.g;
    }

    private final void e()
    {
        if (this.b >= this.a) {
            com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil.a.c(this);
            String v0_6 = this.a;
            String v1_2 = this.b;
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("----同步完成，当前总数--");
            v2_1.append(v0_6);
            v2_1.append("---当前同步数量---");
            v2_1.append(v1_2);
            com.yunke.util.j.c("ScriptLibrary", v2_1.toString());
            return;
        } else {
            String v0_4 = (this.c + 1);
            this.c = v0_4;
            this.h(v0_4);
            return;
        }
    }

    public final int f()
    {
        return this.a;
    }

    public final int g()
    {
        return this.c;
    }

    public final void h(int p4)
    {
        if (this.d != null) {
            retrofit2.Call v0_4 = new StringBuilder();
            v0_4.append("----getScriptList---");
            v0_4.append(p4);
            com.yunke.util.j.c("ScriptLibrary", v0_4.toString());
            com.yunke.common.net.d.witchNewWxz().h2(new com.yunke.common.net.request.ScriptLibraryBody().setPageNum(p4).setPageSize(1000)).enqueue(new com.yunke.helper.service.ScriptLibrarySyncService$getScriptList$1(this, p4));
            return;
        } else {
            com.yunke.util.j.c("ScriptLibrary", "---getScriptList---用户ID为空，无法同步");
            return;
        }
    }

    public final int i()
    {
        return this.b;
    }

    public final String j()
    {
        return this.d;
    }

    public final void k(int p1)
    {
        this.a = p1;
        return;
    }

    public final void l(int p1)
    {
        this.c = p1;
        return;
    }

    public final void m(int p1)
    {
        this.b = p1;
        return;
    }

    public final void n(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        if (this.d != null) {
            retrofit2.Call v0_6 = new StringBuilder();
            v0_6.append("---updateScript---开始更新话术库，id=");
            v0_6.append(p4);
            com.yunke.util.j.c("ScriptLibrary", v0_6.toString());
            com.yunke.common.net.d.witchNewWxz().h2(new com.yunke.common.net.request.ScriptLibraryBody().setPageNum(1).setPageSize(1).ids(kotlin.collections.ArraysKt.asList(new String[] {p4})))).enqueue(new com.yunke.helper.service.ScriptLibrarySyncService$updateScript$1(p4, this));
            return;
        } else {
            com.yunke.util.j.c("ScriptLibrary", "---updateScript---用户ID为空，无法更新");
            return;
        }
    }

    protected void onHandleIntent(android.content.Intent p5)
    {
        StringBuilder v2_6;
        com.yunke.util.j.c("ScriptLibrary", "-----ScriptLibrarySyncService-----");
        String v0_2 = 0;
        if (p5 == null) {
            v2_6 = 0;
        } else {
            v2_6 = p5.getStringExtra("type");
        }
        if (p5 != null) {
            v0_2 = p5.getStringExtra("id");
        }
        if (this.d != null) {
            if ((v2_6 != null) && (v2_6.length() != 0)) {
                String v5_3 = v2_6.toString();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_3, "au")) {
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v5_3, "delete")) && (!android.text.TextUtils.isEmpty(v0_2))) {
                        String v5_8 = com.yunke.repository.db.AppDB.Companion.get(this).getScriptLibraryDao();
                        StringBuilder v2_3 = this.d;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "userId");
                        String v5_9 = v5_8.deleteGroup(v2_3, String.valueOf(v0_2));
                        StringBuilder v2_5 = new StringBuilder();
                        v2_5.append("---删除话术库组---id=");
                        v2_5.append(v0_2);
                        v2_5.append(", 删除数量=");
                        v2_5.append(v5_9);
                        com.yunke.util.j.c("ScriptLibrary", v2_5.toString());
                    }
                } else {
                    if (!android.text.TextUtils.isEmpty(v0_2)) {
                        this.n(String.valueOf(v0_2));
                        return;
                    }
                }
                return;
            } else {
                this.h(this.c);
                return;
            }
        } else {
            com.yunke.util.j.c("ScriptLibrary", "---ScriptLibrarySyncService---用户ID为空，无法执行同步");
            return;
        }
    }
}
