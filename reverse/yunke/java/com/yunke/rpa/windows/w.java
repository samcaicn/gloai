package com.yunke.rpa.windows;
public final class w implements android.widget.SeekBar$OnSeekBarChangeListener {
    public final synthetic com.yunke.live.databinding.FloatWindowBinding a;

    public w(com.yunke.live.databinding.FloatWindowBinding p1)
    {
        this.a = p1;
        return;
    }

    public final void onProgressChanged(android.widget.SeekBar p3, int p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "seekBar");
        StringBuilder v4_4 = new android.icu.text.DecimalFormat("#.##");
        String v5_2 = com.yunke.api.live.LiveConfig.a;
        v5_2.e0(((((float) p3.getProgress()) / 1120403456) + 1056964608));
        if (p3.getProgress() != 50) {
            android.widget.TextView v2_2 = this.a.tvContrastProgress;
            String v3_4 = v4_4.format(Float.valueOf(v5_2.j()));
            StringBuilder v4_3 = new StringBuilder();
            v4_3.append("对比度：");
            v4_3.append(v3_4);
            v2_2.setText(v4_3.toString());
            return;
        } else {
            this.a.tvContrastProgress.setText("对比度：默认");
            return;
        }
    }

    public final void onStartTrackingTouch(android.widget.SeekBar p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "seekBar");
        return;
    }

    public final void onStopTrackingTouch(android.widget.SeekBar p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "seekBar");
        int v1_2 = com.yunke.api.live.LiveConfig.a;
        v1_2.e0(((((float) p2.getProgress()) / 1120403456) + 1056964608));
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putInt("app_contrast_factor", ((int) (v1_2.j() * ((float) 10))));
        return;
    }
}
