package WV;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.DragEvent;
import android.view.View;
import android.widget.ImageView;
import org.chromium.ui.dragdrop.DropDataProviderImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ViewOnDragListenerC1816rk implements View.OnDragListener {
    public int a;
    public int b;
    public boolean c;
    public boolean d;
    public int e;
    public float f;
    public float g;
    public long h;
    public ImageView i;

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        String str;
        if (this.c) {
            int action = dragEvent.getAction();
            if (action != 1) {
                if (action != 3) {
                    if (action == 4) {
                        boolean result = dragEvent.getResult();
                        if (!this.d) {
                            long elapsedRealtime = SystemClock.elapsedRealtime() - this.h;
                            if (result) {
                                str = "Success";
                            } else {
                                str = "Canceled";
                            }
                            AbstractC1663pK.b(elapsedRealtime, "Android.DragDrop.FromWebContent.Duration.".concat(str));
                            AbstractC1663pK.h(this.e, 5, "Android.DragDrop.FromWebContent.TargetType");
                        }
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("imageIsInUse", result);
                        try {
                            AbstractC0721ah.a.getContentResolver().call(DropDataProviderImpl.n, "onDragEnd", "", bundle);
                        } catch (IllegalArgumentException | NullPointerException unused) {
                        }
                        this.b = 0;
                        this.a = 0;
                        this.e = 0;
                        this.c = false;
                        this.d = false;
                        this.h = -1L;
                        this.i = null;
                    }
                } else {
                    this.d = true;
                    float f = this.f;
                    float f2 = this.g;
                    float x = dragEvent.getX() - f;
                    float y = dragEvent.getY() - f2;
                    AbstractC1663pK.h(Math.round((float) Math.sqrt((y * y) + (x * x))), 51, "Android.DragDrop.FromWebContent.DropInWebContent.DistanceDip");
                    AbstractC1663pK.b(SystemClock.elapsedRealtime() - this.h, "Android.DragDrop.FromWebContent.DropInWebContent.Duration");
                    return false;
                }
            } else {
                this.f = dragEvent.getX();
                this.g = dragEvent.getY();
                return false;
            }
        }
        return false;
    }
}
