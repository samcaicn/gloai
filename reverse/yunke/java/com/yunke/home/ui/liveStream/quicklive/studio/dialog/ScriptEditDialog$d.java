package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class ScriptEditDialog$d implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog a;

    public ScriptEditDialog$d(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p6, int p7, boolean p8)
    {
        long v6_1 = (((long) p7) * 50);
        android.widget.TextView v0_3 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.S(this.a);
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        android.widget.TextView v0_1 = v0_3.tvParagraphPauseValue;
        String v1_5 = String.format("%.1f秒", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) v6_1) / 4652007308841189376))}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "format(...)");
        v0_1.setText(v1_5);
        if (p8 != null) {
            com.yunke.api.studio.model.ScriptComponent v8_3 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.a0(this.a).q();
            if (v8_3 != null) {
                v8_3.setParagraphPauseMs(v6_1);
            }
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.V(this.a).invoke();
        }
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p1)
    {
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p1)
    {
        return;
    }
}
