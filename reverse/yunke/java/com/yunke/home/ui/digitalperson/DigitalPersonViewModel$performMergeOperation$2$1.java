package com.yunke.home.ui.digitalperson;
final class DigitalPersonViewModel$performMergeOperation$2$1 extends kotlin.jvm.internal.Lambda implements j4.q {
    final synthetic j4.p $onProgress;
    final synthetic com.yunke.home.model.response.HBScriptInfo $scriptInfo;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonViewModel this$0;

    public DigitalPersonViewModel$performMergeOperation$2$1(com.yunke.home.model.response.HBScriptInfo p1, j4.p p2, com.yunke.home.ui.digitalperson.DigitalPersonViewModel p3)
    {
        this.$scriptInfo = p1;
        this.$onProgress = p2;
        this.this$0 = p3;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((Number) p1).intValue(), ((String) p2), ((Boolean) p3).booleanValue());
        return kotlin.l.a;
    }

    public final void invoke(int p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "description");
        this.$scriptInfo.getExternal_room_info().setPush_status(p2);
        this.$onProgress.invoke(this.$scriptInfo, Boolean.valueOf(p4));
        if (p4) {
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel.k(this.this$0).setValue(Boolean.TRUE);
        }
        return;
    }
}
