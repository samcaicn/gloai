package com.yunke.helper.service;
public final class ScriptLibrarySyncService$getScriptList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.ScriptLibrarySyncService a;
    final synthetic int b;

    ScriptLibrarySyncService$getScriptList$1(com.yunke.helper.service.ScriptLibrarySyncService p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public static synthetic void a(java.util.ArrayList p0, com.yunke.helper.service.ScriptLibrarySyncService p1, int p2)
    {
        com.yunke.helper.service.ScriptLibrarySyncService$getScriptList$1.b(p0, p1, p2);
        return;
    }

    private static final void b(java.util.ArrayList p10, com.yunke.helper.service.ScriptLibrarySyncService p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "this$0");
        String v0_3 = System.currentTimeMillis();
        long v2_2 = p10.iterator();
        while (v2_2.hasNext()) {
            java.util.List v3_1 = ((com.yunke.common.net.entity.ScriptLibraryEntity) v2_2.next());
            com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil v4 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a;
            String v6 = v3_1.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6, "entity.id");
            String v7 = p11.j();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7, "userId");
            String v5_2 = v3_1.getKeywords();
            if (v5_2 == null) {
                v5_2 = kotlin.collections.CollectionsKt.emptyList();
            }
            v4.p(p11, v6, v7, v5_2, v4.f(v3_1.getMsgs()));
        }
        long v2_1 = (System.currentTimeMillis() - v0_3);
        p11.m((p11.i() + p10.size()));
        String v10_1 = p10.size();
        String v11_4 = new StringBuilder();
        v11_4.append("----同步完成---页码=");
        v11_4.append(p12);
        v11_4.append(", 数量=");
        v11_4.append(v10_1);
        v11_4.append(", 耗时=");
        v11_4.append(v2_1);
        v11_4.append("ms");
        com.yunke.util.j.c("ScriptLibrary", v11_4.toString());
        com.yunke.helper.service.ScriptLibrarySyncService.c(p11);
        return;
    }

    public void onError(com.yunke.entity.DataEntity p4)
    {
        super.onError(p4);
        com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil.a.f(this.a);
        String v0_3 = this.b;
        String v4_2 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append("---getScriptList异常---页码=");
        v1_3.append(v0_3);
        v1_3.append(", 响应=");
        v1_3.append(v4_2);
        com.yunke.util.j.c("ScriptLibrary", v1_3.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        super.onFailure(p3, p4);
        com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil.a.f(this.a);
        String v3_4 = this.b;
        String v4_1 = p4.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("---getScriptList网络请求失败---页码=");
        v0_2.append(v3_4);
        v0_2.append(", 错误=");
        v0_2.append(v4_1);
        com.yunke.util.j.c("ScriptLibrary", v0_2.toString());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        if ((p5 != null) && (p5.getData() != null)) {
            this.a.k(((com.yunke.entity.YunkePageListCountEntity) p5.getData()).getCount());
            java.util.concurrent.ExecutorService v0_2 = ((com.yunke.entity.YunkePageListCountEntity) p5.getData()).getPageList();
            if ((v0_2 != null) && (!v0_2.isEmpty())) {
                com.yunke.helper.service.ScriptLibrarySyncService.d().execute(new com.yunke.helper.service.f(((com.yunke.entity.YunkePageListCountEntity) p5.getData()).getPageList(), this.a, this.b));
                return;
            } else {
                com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil.a.f(this.a);
                com.yunke.util.j.c("ScriptLibrary", "--数据异常了，就不去同步了--");
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
