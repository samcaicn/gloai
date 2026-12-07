package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryUtil$sendScriptLibrary$2 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic String a;
    final synthetic android.app.Activity b;
    final synthetic com.yunke.common.net.entity.ScriptLibraryEntity c;
    final synthetic int d;

    ScriptLibraryUtil$sendScriptLibrary$2(String p1, android.app.Activity p2, com.yunke.common.net.entity.ScriptLibraryEntity p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a(String p2)
    {
        com.yunke.common.util.a.b(this.b, "下载失败");
        return;
    }

    public void b(java.util.ArrayList p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        android.app.Activity v3_7 = com.yunke.util.GsonUtils.a.d(p3);
        java.util.List v0_8 = new StringBuilder();
        v0_8.append("----下载成功---");
        v0_8.append(v3_7);
        com.yunke.util.j.c("ScriptLibrary", v0_8.toString());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.a, "0")) {
            java.util.List v0_5 = this.c.getMsgs();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "entity.msgs");
            com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a.n(v0_5, this.d);
            this.b.finish();
            return;
        } else {
            com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a.m(this.b, this.c);
            return;
        }
    }
}
