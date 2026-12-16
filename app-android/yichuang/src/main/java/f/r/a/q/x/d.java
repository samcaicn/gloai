package f.r.a.q.x;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* compiled from: DrawableResourceSticker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d extends f {
    public Drawable k;
    public Rect l = new Rect(0, 0, q(), i());

    public d(Drawable drawable) {
        this.k = drawable;
    }

    @Override // f.r.a.q.x.f
    public void e(@NonNull Canvas canvas) {
        canvas.save();
        canvas.concat(l());
        this.k.setBounds(this.l);
        this.k.draw(canvas);
        canvas.restore();
    }

    @Override // f.r.a.q.x.f
    public int i() {
        return this.k.getIntrinsicHeight();
    }

    @Override // f.r.a.q.x.f
    public int q() {
        return this.k.getIntrinsicWidth();
    }
}
