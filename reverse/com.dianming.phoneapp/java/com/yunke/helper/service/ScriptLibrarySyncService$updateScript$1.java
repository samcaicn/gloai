package com.yunke.helper.service;
public final class ScriptLibrarySyncService$updateScript$1 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic com.yunke.helper.service.ScriptLibrarySyncService b;

    ScriptLibrarySyncService$updateScript$1(String p1, com.yunke.helper.service.ScriptLibrarySyncService p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public static synthetic void a(com.yunke.helper.service.ScriptLibrarySyncService p0, com.yunke.common.net.entity.ScriptLibraryEntity p1)
    {
        com.yunke.helper.service.ScriptLibrarySyncService$updateScript$1.b(p0, p1);
        return;
    }

    private static final void b(com.yunke.helper.service.ScriptLibrarySyncService p7, com.yunke.common.net.entity.ScriptLibraryEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil v1 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a;
        String v3 = p8.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "entity.id");
        String v4 = p7.j();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "userId");
        String v0_1 = p8.getKeywords();
        if (v0_1 == null) {
            v0_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        v1.p(p7, v3, v4, v0_1, v1.f(p8.getMsgs()));
        String v7_1 = p8.getId();
        String v8_2 = new StringBuilder();
        v8_2.append("---updateScript---更新成功，id=");
        v8_2.append(v7_1);
        com.yunke.util.j.c("ScriptLibrary", v8_2.toString());
        return;
    }

    public void onError(com.yunke.entity.DataEntity p4)
    {
        super.onError(p4);
        String v0_0 = this.a;
        String v4_2 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("---updateScript异常---id=");
        v1_2.append(v0_0);
        v1_2.append(", 响应=");
        v1_2.append(v4_2);
        com.yunke.util.j.c("ScriptLibrary", v1_2.toString());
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
        String v3_3 = this.a;
        String v4_2 = p4.getMessage();
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("---updateScript网络请求失败---id=");
        v0_3.append(v3_3);
        v0_3.append(", 错误=");
        v0_3.append(v4_2);
        com.yunke.util.j.c("ScriptLibrary", v0_3.toString());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p4)
    {
        if ((p4 == null) || (p4.getData() == null)) {
            com.yunke.common.net.entity.ScriptLibraryEntity v4_9 = this.a;
            com.yunke.helper.service.ScriptLibrarySyncService v1_9 = new StringBuilder();
            v1_9.append("---updateScript---响应体为空，id=");
            v1_9.append(v4_9);
            com.yunke.util.j.c("ScriptLibrary", v1_9.toString());
            return;
        } else {
            com.yunke.helper.service.ScriptLibrarySyncService v1_2 = ((com.yunke.entity.YunkePageListCountEntity) p4.getData()).getPageList();
            if ((v1_2 != null) && (!v1_2.isEmpty())) {
                com.yunke.helper.service.ScriptLibrarySyncService.d().execute(new com.yunke.helper.service.g(this.b, ((com.yunke.common.net.entity.ScriptLibraryEntity) ((com.yunke.entity.YunkePageListCountEntity) p4.getData()).getPageList().get(0))));
                return;
            } else {
                com.yunke.common.net.entity.ScriptLibraryEntity v4_7 = this.a;
                com.yunke.helper.service.ScriptLibrarySyncService v1_7 = new StringBuilder();
                v1_7.append("---updateScript---响应数据为空，id=");
                v1_7.append(v4_7);
                com.yunke.util.j.c("ScriptLibrary", v1_7.toString());
                return;
            }
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
