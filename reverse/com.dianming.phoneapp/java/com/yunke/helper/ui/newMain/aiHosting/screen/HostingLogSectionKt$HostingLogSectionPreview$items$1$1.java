package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingLogSectionKt$HostingLogSectionPreview$items$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogSectionPreview$items$1$1 a;

    static HostingLogSectionKt$HostingLogSectionPreview$items$1$1()
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogSectionPreview$items$1$1.a = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogSectionPreview$items$1$1();
        return;
    }

    HostingLogSectionKt$HostingLogSectionPreview$items$1$1()
    {
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        return new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogStaticPagingSource(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$previewLogRows());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
