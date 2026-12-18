package glide.x_.a;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import glide.x_.a.f;

/* compiled from: EnumAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class a<E extends f> extends ProtoAdapter<E> {
    public a(Class<E> cls) {
        super(FieldEncoding.VARINT, cls);
    }

    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final E c(c cVar) {
        int l = cVar.l();
        E u = u(l);
        if (u != null) {
            return u;
        }
        throw new ProtoAdapter.EnumConstantNotFoundException(l, ((ProtoAdapter) this).b);
    }

    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void g(d dVar, E e) {
        dVar.m(e.getValue());
    }

    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final int l(E e) {
        return d.e(e.getValue());
    }

    public abstract E u(int i);
}
