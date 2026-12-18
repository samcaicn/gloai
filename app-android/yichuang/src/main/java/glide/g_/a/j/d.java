package glide.g_.a.j;

import android.content.Context;
import androidx.annotation.NonNull;
import glide.g_.a.j.k.s;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: MultiTransformation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d<T> implements i<T> {
    public final Collection<? extends i<T>> b;

    @SafeVarargs
    public d(@NonNull i<T>... iVarArr) {
        if (iVarArr.length != 0) {
            this.b = Arrays.asList(iVarArr);
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @Override // glide.g_.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        Iterator<? extends i<T>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(messageDigest);
        }
    }

    @Override // glide.g_.a.j.i
    @NonNull
    public s<T> b(@NonNull Context context, @NonNull s<T> sVar, int i, int i2) {
        Iterator<? extends i<T>> it = this.b.iterator();
        s<T> sVar2 = sVar;
        while (it.hasNext()) {
            s<T> b = it.next().b(context, sVar2, i, i2);
            if (sVar2 != null && !sVar2.equals(sVar) && !sVar2.equals(b)) {
                sVar2.a();
            }
            sVar2 = b;
        }
        return sVar2;
    }

    @Override // glide.g_.a.j.c
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.b.equals(((d) obj).b);
        }
        return false;
    }

    @Override // glide.g_.a.j.c
    public int hashCode() {
        return this.b.hashCode();
    }
}
