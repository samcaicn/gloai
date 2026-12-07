package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryUtil$downloadScriptLibrary$2 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic android.app.Activity a;

    ScriptLibraryUtil$downloadScriptLibrary$2(android.app.Activity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void c(android.app.Activity p0, java.util.ArrayList p1)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$downloadScriptLibrary$2.f(p0, p1);
        return;
    }

    public static synthetic void d(android.app.Activity p0, String p1)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$downloadScriptLibrary$2.e(p0, p1);
        return;
    }

    private static final void e(android.app.Activity p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$activity");
        if (p2 == null) {
            p2 = "下载失败，请稍后重试";
        }
        com.yunke.common.util.a.b(p1, p2);
        return;
    }

    private static final void f(android.app.Activity p1, java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$data");
        com.yunke.common.util.a.b(p1, com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a.d(p2));
        return;
    }

    public void a(String p3)
    {
        android.app.Activity v0 = this.a;
        v0.runOnUiThread(new com.yunke.helper.ui.wxWindows.scriptLibrary.k(v0, p3));
        return;
    }

    public void b(java.util.ArrayList p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        android.app.Activity v0_1 = this.a;
        v0_1.runOnUiThread(new com.yunke.helper.ui.wxWindows.scriptLibrary.l(v0_1, p3));
        return;
    }
}
