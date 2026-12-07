package com.yunke.home.ui.timbre;
final class RecordSoundActivity$showRecordDialog$dialog$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.timbre.RecordSoundActivity this$0;

    public RecordSoundActivity$showRecordDialog$dialog$1(com.yunke.home.ui.timbre.RecordSoundActivity p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p3, Object p4)
    {
        this.invoke(((java.io.File) p3), ((Number) p4).longValue());
        return kotlin.l.a;
    }

    public final void invoke(java.io.File p1, long p2)
    {
        if ((p1 != null) && (p1.exists())) {
            com.yunke.home.ui.timbre.RecordSoundActivity.C(this.this$0, p1);
            com.yunke.home.ui.timbre.RecordSoundActivity v0_1 = this.this$0;
            String v2_0 = v0_1.getString(com.yunke.home.R$string.record_finish_tips);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "getString(...)");
            com.android.lib.base.utils.l.a.d(v0_1, v2_0);
        }
        return;
    }
}
