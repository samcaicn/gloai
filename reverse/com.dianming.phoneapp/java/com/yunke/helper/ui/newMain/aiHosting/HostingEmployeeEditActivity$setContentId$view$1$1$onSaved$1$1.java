package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeEditActivity$setContentId$view$1$1$onSaved$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity a;

    HostingEmployeeEditActivity$setContentId$view$1$1$onSaved$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p1)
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
        if (!com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.O(this.a).t()) {
            com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity v0_4 = this.a;
            com.demon.corektx.ActivityResultApiKt.finishResult(v0_4, new kotlin.Pair[] {kotlin.TuplesKt.to("robotName", kotlin.text.StringsKt.trim(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.O(v0_4).r().getValue()).w()).toString())}));
            return;
        } else {
            this.a.finish();
            return;
        }
    }
}
