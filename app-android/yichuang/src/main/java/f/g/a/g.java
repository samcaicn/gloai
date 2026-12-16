package f.g.a;

import f.g.a.g;

/* compiled from: TransitionOptions.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class g<CHILD extends g<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    public f.g.a.n.i.c<? super TranscodeType> a = f.g.a.n.i.a.b();

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final f.g.a.n.i.c<? super TranscodeType> c() {
        return this.a;
    }
}
