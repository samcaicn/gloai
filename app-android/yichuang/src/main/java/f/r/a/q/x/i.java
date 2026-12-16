package f.r.a.q.x;

import android.view.MotionEvent;
import com.luxin.yichuang.view.stickerview.StickerView;

/* compiled from: ZoomIconEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class i implements g {
    @Override // f.r.a.q.x.g
    public void a(StickerView stickerView, MotionEvent motionEvent) {
        stickerView.v(motionEvent);
    }

    @Override // f.r.a.q.x.g
    public void b(StickerView stickerView, MotionEvent motionEvent) {
        if (stickerView.getOnStickerOperationListener() != null) {
            stickerView.getOnStickerOperationListener().h(stickerView.getCurrentSticker());
        }
    }

    @Override // f.r.a.q.x.g
    public void c(StickerView stickerView, MotionEvent motionEvent) {
        if (stickerView.getOnStickerOperationListener() != null) {
            stickerView.getOnStickerOperationListener().d(stickerView.getCurrentSticker());
        }
    }
}
