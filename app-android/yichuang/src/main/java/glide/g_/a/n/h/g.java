package glide.g_.a.n.h;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: PreloadTarget.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class g<Z> extends c<Z> {

    /* renamed from: e, reason: collision with root package name */
    public static final Handler f1281e = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: d, reason: collision with root package name */
    public final glide.g_.a.f f1282d;

    /* compiled from: PreloadTarget.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((g) message.obj).h();
            return true;
        }
    }

    public g(glide.g_.a.f fVar, int i, int i2) {
        super(i, i2);
        this.f1282d = fVar;
    }

    public static <Z> g<Z> i(glide.g_.a.f fVar, int i, int i2) {
        return new g<>(fVar, i, i2);
    }

    @Override // glide.g_.a.n.h.j
    public void b(@NonNull Z z, @Nullable glide.g_.a.n.i.b<? super Z> bVar) {
        f1281e.obtainMessage(1, this).sendToTarget();
    }

    @Override // glide.g_.a.n.h.j
    public void f(@Nullable Drawable drawable) {
    }

    public void h() {
        this.f1282d.l(this);
    }
}
