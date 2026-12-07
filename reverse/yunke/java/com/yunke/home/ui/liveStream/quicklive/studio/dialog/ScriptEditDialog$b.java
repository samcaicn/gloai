package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class ScriptEditDialog$b implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog a;

    public ScriptEditDialog$b(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p5, int p6, boolean p7)
    {
        int v6_1 = (p6 - 50);
        com.yunke.api.studio.model.ScriptComponent v5_2 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.S(this.a);
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        com.yunke.api.studio.model.ScriptComponent v5_6 = v5_2.tvSpeechRateValue;
        String v0_5 = String.format("%.1fx", java.util.Arrays.copyOf(new Object[] {Double.valueOf(((((double) v6_1) / 4636737291354636288) + 4607182418800017408))}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "format(...)");
        v5_6.setText(v0_5);
        if (p7) {
            com.yunke.api.studio.model.ScriptComponent v5_4 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.a0(this.a).q();
            if (v5_4 != null) {
                v5_4.setSpeechRate(v6_1);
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
