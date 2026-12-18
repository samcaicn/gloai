package glide.r_.a.n;

import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import com.mediatek.boostfwk.utils.Config;

/* compiled from: SoundEffectConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public static SoundEffectEntity f80470a = null;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f80471b = true;

    /* renamed from: c, reason: collision with root package name */
    public static int f80472c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static String f80473d = "";

    public static Long a() {
        SoundEffectEntity soundEffectEntity = f80470a;
        if (soundEffectEntity != null) {
            return soundEffectEntity.getId();
        }
        return -1L;
    }

    public static void b() {
        f80470a = null;
        f80471b = true;
        f80472c = 0;
        f80473d = "";
    }

    public static String c() {
        return String.valueOf(f80472c);
    }

    public static String d() {
        SoundEffectEntity soundEffectEntity = f80470a;
        return (soundEffectEntity == null || !soundEffectEntity.isPlay()) ? "0" : "1";
    }

    public static String e() {
        return f80471b ? "1" : "0";
    }

    public static String f() {
        SoundEffectEntity soundEffectEntity = f80470a;
        return soundEffectEntity != null ? String.valueOf(soundEffectEntity.getId()) : Config.USER_CONFIG_DEFAULT_VALUE;
    }
}
