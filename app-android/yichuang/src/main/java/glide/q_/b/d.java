package glide.q_.b;

import android.media.SoundPool;
import java.io.FileDescriptor;
import java.util.LinkedHashMap;
import java.util.Map;
import l.m.b.f;

/* compiled from: SVGASoundManager.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d {
    public static final String a = "d";
    public static SoundPool b;
    public static final d d = new d();
    public static final Map<Integer, a> c = new LinkedHashMap();

    /* compiled from: SVGASoundManager.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
    }

    public final boolean a() {
        boolean b2 = b();
        if (!b2) {
            glide.q_.b.j.f.c cVar = glide.q_.b.j.f.c_.a;
            String str = a;
            glide.b(str, "TAG");
            cVar.b(str, "soundPool is null, you need call init() !!!");
        }
        return b2;
    }

    public final boolean b() {
        return b != null;
    }

    public final int c(a aVar, FileDescriptor fileDescriptor, long j, long j2, int i) {
        if (!a()) {
            return -1;
        }
        SoundPool soundPool = b;
        if (soundPool != null) {
            int load = soundPool.load(fileDescriptor, j, j2, i);
            glide.q_.b.j.f.c cVar = glide.q_.b.j.f.c_.a;
            String str = a;
            glide.b(str, "TAG");
            cVar.a(str, "load soundId=" + load + " callBack=" + aVar);
            if (aVar != null) {
                Map<Integer, a> map = c;
                if (!map.containsKey(Integer.valueOf(load))) {
                    map.put(Integer.valueOf(load), aVar);
                }
            }
            return load;
        }
        glide.k();
        throw null;
    }
}
