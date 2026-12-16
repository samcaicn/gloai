package f.a.c;

import android.graphics.Bitmap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class m4 implements Runnable {
    public /* synthetic */ l4 a;

    public m4(l4 l4Var) {
        this.a = l4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (Bitmap bitmap : this.a.a) {
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        this.a.a.clear();
    }
}
