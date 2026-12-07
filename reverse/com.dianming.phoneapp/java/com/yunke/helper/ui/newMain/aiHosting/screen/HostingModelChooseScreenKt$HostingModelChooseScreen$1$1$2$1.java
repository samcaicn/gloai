package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingModelChooseScreenKt$HostingModelChooseScreen$1$1$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.runtime.State a;
    final synthetic kotlin.jvm.functions.Function3 b;

    HostingModelChooseScreenKt$HostingModelChooseScreen$1$1$2$1(androidx.compose.runtime.State p1, kotlin.jvm.functions.Function3 p2)
    {
        this.a = p1;
        this.b = p2;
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
        String v1_1 = this.a;
        kotlin.jvm.functions.Function3 v0_4 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.access$HostingModelChooseScreen$lambda$0(this.a).g().iterator();
        while (v0_4.hasNext()) {
            String v2_0 = v0_4.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseAiListModel) v2_0).getId(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.access$HostingModelChooseScreen$lambda$0(v1_1).h())) {
            }
            String v2_1 = ((com.yunke.repository.model.GetEnterpriseAiListModel) v2_0);
            if (v2_1 != null) {
                kotlin.jvm.functions.Function3 v0_2 = this.b;
                String v1_0 = v2_1.getId();
                String v3_4 = v2_1.getName();
                if (kotlin.text.StringsKt.isBlank(v3_4)) {
                    v3_4 = v2_1.getModel_name();
                }
                String v2_2 = v2_1.getLogo();
                if (v2_2 == null) {
                    v2_2 = "";
                }
                v0_2.invoke(v1_0, v3_4, v2_2);
            }
            return;
        }
        v2_0 = 0;
    }
}
