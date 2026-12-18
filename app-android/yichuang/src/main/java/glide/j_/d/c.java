package glide.j_.d;

import cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter;
import com.contrarywind.view.WheelView;
import java.util.TimerTask;

/* compiled from: SmoothScrollTimerTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c extends TimerTask {
    public int a = Integer.MAX_VALUE;
    public int b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f1386c;

    /* renamed from: d, reason: collision with root package name */
    public final WheelView f1387d;

    public c(WheelView wheelView, int i) {
        this.f1387d = wheelView;
        this.f1386c = i;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.a == Integer.MAX_VALUE) {
            this.a = this.f1386c;
        }
        int i = this.a;
        int i2 = (int) (i * 0.1f);
        this.b = i2;
        if (i2 == 0) {
            if (i < 0) {
                this.b = -1;
            } else {
                this.b = 1;
            }
        }
        if (Math.abs(i) <= 1) {
            this.f1387d.b();
            this.f1387d.getHandler().sendEmptyMessage(3000);
            return;
        }
        WheelView wheelView = this.f1387d;
        wheelView.setTotalScrollY(wheelView.getTotalScrollY() + this.b);
        if (!this.f1387d.j()) {
            float itemHeight = this.f1387d.getItemHeight();
            float itemsCount = ((this.f1387d.getItemsCount() - 1) - this.f1387d.getInitPosition()) * itemHeight;
            if (this.f1387d.getTotalScrollY() <= (-this.f1387d.getInitPosition()) * itemHeight || this.f1387d.getTotalScrollY() >= itemsCount) {
                WheelView wheelView2 = this.f1387d;
                wheelView2.setTotalScrollY(wheelView2.getTotalScrollY() - this.b);
                this.f1387d.b();
                this.f1387d.getHandler().sendEmptyMessage(3000);
                return;
            }
        }
        this.f1387d.getHandler().sendEmptyMessage(PlatformPageAdapter.MIN_CLICK_INTERVAL);
        this.a -= this.b;
    }
}
