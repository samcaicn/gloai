package WV;

import android.content.Intent;
import android.view.KeyEvent;
import android.view.MotionEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1567nq implements Y6 {
    public final /* synthetic */ C1631oq a;

    public C1567nq(C1631oq c1631oq) {
        this.a = c1631oq;
    }

    @Override // WV.Y6
    public final int a() {
        return this.a.getScrollBarStyle();
    }

    @Override // WV.DY
    public final boolean b(KeyEvent keyEvent) {
        boolean dispatchKeyEvent;
        dispatchKeyEvent = super/*android.view.View*/.dispatchKeyEvent(keyEvent);
        return dispatchKeyEvent;
    }

    @Override // WV.Y6
    public final void c(int i, int i2) {
        this.a.setMeasuredDimension(i, i2);
    }

    @Override // WV.DY
    public final boolean d(MotionEvent motionEvent) {
        boolean onGenericMotionEvent;
        onGenericMotionEvent = super/*android.view.View*/.onGenericMotionEvent(motionEvent);
        return onGenericMotionEvent;
    }

    @Override // WV.Y6
    public final void e(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        this.a.overScrollBy(i, i2, i3, i4, i5, i6, 0, 0, z);
    }

    @Override // WV.Y6
    public final void f(Intent intent) {
        throw new RuntimeException("FullScreenView InternalAccessAdapter shouldn't call startActivityForResult. See AwContents#startActivityForResult");
    }

    @Override // WV.DY
    public final boolean g(int i, KeyEvent keyEvent) {
        boolean onKeyUp;
        onKeyUp = super/*android.view.View*/.onKeyUp(i, keyEvent);
        return onKeyUp;
    }

    @Override // WV.Y6
    public final void h(int i, int i2) {
        this.a.scrollTo(i, i2);
    }

    @Override // WV.DY
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        this.a.onScrollChanged(i, i2, i3, i4);
    }
}
