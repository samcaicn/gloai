package f.a.c;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class n4 implements Runnable {
    public /* synthetic */ l4 a;

    public n4(l4 l4Var) {
        this.a = l4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (String str : this.a.f488c) {
            if (c5.l(str)) {
                Bitmap decodeFile = BitmapFactory.decodeFile(str);
                if (decodeFile == null || decodeFile.getWidth() * decodeFile.getHeight() > 921600) {
                    s.d("animation add error. must <= 720*1280");
                } else {
                    this.a.a.add(decodeFile);
                }
            }
            if (this.a.f490e) {
                break;
            }
        }
        this.a.f491f = null;
    }
}
