package f.g.a.o;

import android.content.Context;
import androidx.annotation.NonNull;
import f.g.a.p.j;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: AndroidResourceSignature.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a implements f.g.a.j.c {
    public final int b;

    /* renamed from: c, reason: collision with root package name */
    public final f.g.a.j.c f1291c;

    public a(int i, f.g.a.j.c cVar) {
        this.b = i;
        this.f1291c = cVar;
    }

    @NonNull
    public static f.g.a.j.c c(@NonNull Context context) {
        return new a(context.getResources().getConfiguration().uiMode & 48, b.c(context));
    }

    @Override // f.g.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        this.f1291c.a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // f.g.a.j.c
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.b == aVar.b && this.f1291c.equals(aVar.f1291c);
    }

    @Override // f.g.a.j.c
    public int hashCode() {
        return j.n(this.f1291c, this.b);
    }
}
