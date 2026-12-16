package com.android.ttcjpaysdk.base.timer;

import android.os.CountDownTimer;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayTimer extends CountDownTimer {
    private TickListener tickListener;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface TickListener {
        void onFinish();

        void tick(long j);
    }

    public CJPayTimer(long j, long j2) {
        super(j, j2);
    }

    public TickListener getTickListener() {
        return this.tickListener;
    }

    public void setTickListener(TickListener tickListener) {
        this.tickListener = (TickListener) ZeusTransformUtils.wrapperContextForParams(tickListener, TickListener.class, "com.byted.broadcast.lite");
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) {
        TickListener tickListener = this.tickListener;
        if (tickListener != null) {
            tickListener.tick(j);
        }
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        TickListener tickListener = this.tickListener;
        if (tickListener != null) {
            tickListener.onFinish();
        }
    }
}
