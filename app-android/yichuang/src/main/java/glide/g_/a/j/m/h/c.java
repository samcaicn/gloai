package glide.g_.a.j.m.h;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import glide.g_.a.j.k.s;
import java.io.File;
import java.io.IOException;

/* compiled from: GifDrawableEncoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c implements glide.g_.a.j.h<GifDrawable> {
    @Override // glide.g_.a.j.h
    @NonNull
    public EncodeStrategy b(@NonNull glide.g_.a.j.f fVar) {
        return EncodeStrategy.SOURCE;
    }

    @Override // glide.g_.a.j.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull s<GifDrawable> sVar, @NonNull File file, @NonNull glide.g_.a.j.f fVar) {
        try {
            glide.g_.a.p.a.e(sVar.get().c(), file);
            return true;
        } catch (IOException e2) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e2);
            }
            return false;
        }
    }
}
