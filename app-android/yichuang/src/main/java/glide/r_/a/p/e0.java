package glide.r_.a.p;

import android.content.Context;
import android.os.Vibrator;

/* compiled from: VibrateHelp.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static Vibrator f80532a;

    public static void a(Context context, int i2) {
        Vibrator vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        f80532a = vibrator;
        vibrator.vibrate(i2);
    }
}
