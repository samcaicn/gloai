package glide.j_.d;

import cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter;
import com.contrarywind.view.WheelView;
import com.faceunity.fulivedemo.utils.CameraUtils;
import java.util.TimerTask;

/* compiled from: InertiaTimerTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a extends TimerTask {
    public float a = 2.14748365E9f;
    public final float b;

    /* renamed from: c, reason: collision with root package name */
    public final WheelView f1385c;

    public a(WheelView wheelView, float f2) {
        this.f1385c = wheelView;
        this.b = f2;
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
            this.f1385c.b();
            this.f1385c.getHandler().sendEmptyMessage(CameraUtils.FOCUS_TIME);
            return;
        }
        int i = (int) (this.a / 100.0f);
        WheelView wheelView = this.f1385c;
        float f2 = i;
        wheelView.setTotalScrollY(wheelView.getTotalScrollY() - f2);
        if (!this.f1385c.j()) {
            float itemHeight = this.f1385c.getItemHeight();
            float f3 = (-this.f1385c.getInitPosition()) * itemHeight;
            float itemsCount = ((this.f1385c.getItemsCount() - 1) - this.f1385c.getInitPosition()) * itemHeight;
            double d2 = itemHeight * 0.25d;
            if (this.f1385c.getTotalScrollY() - d2 < f3) {
                f3 = this.f1385c.getTotalScrollY() + f2;
            } else if (this.f1385c.getTotalScrollY() + d2 > itemsCount) {
                itemsCount = this.f1385c.getTotalScrollY() + f2;
            }
            if (this.f1385c.getTotalScrollY() <= f3) {
                this.a = 40.0f;
                this.f1385c.setTotalScrollY((int) f3);
            } else if (this.f1385c.getTotalScrollY() >= itemsCount) {
                this.f1385c.setTotalScrollY((int) itemsCount);
                this.a = -40.0f;
            }
        }
        float f4 = this.a;
        if (f4 < 0.0f) {
            this.a = f4 + 20.0f;
        } else {
            this.a = f4 - 20.0f;
        }
        this.f1385c.getHandler().sendEmptyMessage(PlatformPageAdapter.MIN_CLICK_INTERVAL);
    }
}
