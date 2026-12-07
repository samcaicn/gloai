package com.yunke.helper.ui.newMain.aiHosting;
final class HostingTaskChooseActivity$setContentId$view$1$1$onSettingClick$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity a;

    HostingTaskChooseActivity$setContentId$view$1$1$onSettingClick$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskType");
        Class v4_1 = com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity.b.b(p4);
        if (v4_1 != null) {
            this.a.startActivity(new android.content.Intent(this.a, v4_1));
        }
        return;
    }
}
