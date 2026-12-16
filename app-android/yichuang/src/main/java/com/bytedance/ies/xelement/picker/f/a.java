package com.bytedance.ies.xelement.picker.f;

import com.bytedance.ies.xelement.picker.view.WheelView;
import java.util.TimerTask;

/* compiled from: InertiaTimerTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a extends TimerTask {
    private float a = 2.14748365E9f;
    private final float b;
    private final WheelView c;

    public a(WheelView wheelView, float f) {
        this.c = wheelView;
        this.b = f;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.a == 2.14748365E9f) {
            if (Math.abs(this.b) > 2000.0f) {
                this.a = this.b <= 0.0f ? -2000.0f : 2000.0f;
            } else {
                this.a = this.b;
            }
        }
        if (Math.abs(this.a) >= 0.0f && Math.abs(this.a) <= 20.0f) {
            this.c.a();
            this.c.getHandler().sendEmptyMessage(2000);
            return;
        }
        int i = (int) (this.a / 100.0f);
        WheelView wheelView = this.c;
        float f = i;
        wheelView.setTotalScrollY(wheelView.getTotalScrollY() - f);
        if (!this.c.c()) {
            float itemHeight = this.c.getItemHeight();
            float f2 = (-this.c.getInitPosition()) * itemHeight;
            float itemsCount = ((this.c.getItemsCount() - 1) - this.c.getInitPosition()) * itemHeight;
            double d = itemHeight * 0.25d;
            if (this.c.getTotalScrollY() - d < f2) {
                f2 = this.c.getTotalScrollY() + f;
            } else if (this.c.getTotalScrollY() + d > itemsCount) {
                itemsCount = this.c.getTotalScrollY() + f;
            }
            if (this.c.getTotalScrollY() <= f2) {
                this.a = 40.0f;
                this.c.setTotalScrollY((int) f2);
            } else if (this.c.getTotalScrollY() >= itemsCount) {
                this.c.setTotalScrollY((int) itemsCount);
                this.a = -40.0f;
            }
        }
        float f3 = this.a;
        if (f3 < 0.0f) {
            this.a = f3 + 20.0f;
        } else {
            this.a = f3 - 20.0f;
        }
        this.c.getHandler().sendEmptyMessage(1000);
    }
}
