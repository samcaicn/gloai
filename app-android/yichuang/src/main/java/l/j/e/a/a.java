package l.j.e.a;

/* compiled from: ContinuationImpl.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a implements l.j.a<Object> {
    public static final a a = new a();

    @Override // l.j.a
    public l.j.c getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // l.j.a
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
