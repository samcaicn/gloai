package com.yunke.helper.ui.newMain.material;
public final class MaterialDownloadBridge$startWithGate$started$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic kotlin.jvm.functions.Function1 b;

    MaterialDownloadBridge$startWithGate$started$1(kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.b().set(0);
        this.b.invoke(p3);
        return;
    }

    public void b(java.util.ArrayList p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.b().set(0);
        this.a.invoke(p3);
        return;
    }
}
