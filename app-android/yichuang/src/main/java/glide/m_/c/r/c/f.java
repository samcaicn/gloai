package glide.m_.c.r.c;

/* compiled from: QRCodeDecoderMetaData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class f {
    public final boolean a;

    public f(boolean z) {
        this.a = z;
    }

    public void a(glide.m_.c.g[] gVarArr) {
        if (!this.a || gVarArr == null || gVarArr.length < 3) {
            return;
        }
        glide.m_.c.g gVar = gVarArr[0];
        gVarArr[0] = gVarArr[2];
        gVarArr[2] = gVar;
    }
}
