package com.yunke.helper.ui.newMain.aiHosting;
final class HostingTaskChooseActivity$setContentId$view$1$1$onSaveClick$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity a;

    HostingTaskChooseActivity$setContentId$view$1$1$onSaveClick$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity v0 = this.a;
        com.demon.corektx.ActivityResultApiKt.finishResult(v0, new kotlin.Pair[] {kotlin.TuplesKt.to("data", com.yunke.util.GsonUtils.a.d(com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity.J(v0).j()))}));
        return;
    }
}
