package f.a.b;

import android.opengl.GLES20;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class i implements Runnable {
    public /* synthetic */ int a;
    public /* synthetic */ float[] b;

    public i(c cVar, int i, float[] fArr) {
        this.a = i;
        this.b = fArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GLES20.glUniform2fv(this.a, 1, FloatBuffer.wrap(this.b));
    }
}
