package glide.g_.a.j.k;

import androidx.annotation.NonNull;
import glide.g_.a.j.k.y.a;
import java.io.File;

/* compiled from: DataCacheWriter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d<DataType> implements a.b {
    public final glide.g_.a.j.a<DataType> a;
    public final DataType b;

    /* renamed from: c, reason: collision with root package name */
    public final glide.g_.a.j.f f1108c;

    public d(glide.g_.a.j.a<DataType> aVar, DataType datatype, glide.g_.a.j.f fVar) {
        this.a = aVar;
        this.b = datatype;
        this.f1108c = fVar;
    }

    @Override // glide.g_.a.j.k.y.a.b
    public boolean a(@NonNull File file) {
        return this.a.a(this.b, file, this.f1108c);
    }
}
