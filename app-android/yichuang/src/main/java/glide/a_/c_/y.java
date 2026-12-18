package glide.a_.c_;

import android.content.Context;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class y {
    public static String a = glide.a_.c_.f6.a.a;
    public static Context b;

    static {
        new AtomicBoolean(false);
    }

    public static void a() {
        m3.f();
    }

    public static String b(Context context, String str) {
        return context.getFilesDir().getPath() + File.separator + str;
    }

    public static void c(Context context) {
        b = context;
        LSONativeShaderLib.setNativeLog(context.getFilesDir().getAbsolutePath());
        m3.c(b.getFilesDir().getAbsolutePath());
        m3.f499e = b(b, "lansongSDKVideo");
    }

    public static void d(String str) {
        m3.c(str);
    }
}
