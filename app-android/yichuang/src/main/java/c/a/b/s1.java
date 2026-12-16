package c.a.b;

import android.media.MediaCodec;
import androidx.camera.core.VideoCapture;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class s1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ MediaCodec b;

    public /* synthetic */ s1(boolean z, MediaCodec mediaCodec) {
        this.a = z;
        this.b = mediaCodec;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoCapture.c(this.a, this.b);
    }
}
