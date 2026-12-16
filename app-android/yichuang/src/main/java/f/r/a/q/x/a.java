package f.r.a.q.x;

import android.view.MotionEvent;
import com.luxin.yichuang.view.stickerview.StickerView;

/* compiled from: AbstractFlipEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class a implements g {
    @Override // f.r.a.q.x.g
    public void a(StickerView stickerView, MotionEvent motionEvent) {
    }

    @Override // f.r.a.q.x.g
    public void b(StickerView stickerView, MotionEvent motionEvent) {
        stickerView.n(d());
    }

    @Override // f.r.a.q.x.g
    public void c(StickerView stickerView, MotionEvent motionEvent) {
    }

    public abstract int d();
}
