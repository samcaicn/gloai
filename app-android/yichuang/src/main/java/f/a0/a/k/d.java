package f.a0.a.k;

import android.os.Build;
import androidx.annotation.NonNull;
import com.volcengine.zeus.log.ZeusLogger;
import f.a0.a.h;
import f.a0.a.k.e;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class d implements e.c {
    public static boolean b(@NonNull String str, @NonNull String str2) {
        try {
            return a.b(b.g(str, str2, b.b));
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // f.a0.a.k.e.c
    public final boolean a(String str, int i2) {
        String g2 = h.d.g(str, i2);
        ZeusLogger.d(ZeusLogger.TAG_INSTALL, "full DexOpt:".concat(String.valueOf(g2)));
        String i3 = h.d.i(str, i2);
        StringBuilder sb = new StringBuilder();
        sb.append(i3);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("compFully");
        sb.append(b.h(g2));
        String sb2 = sb.toString();
        String str3 = i3 + str2 + b.c(g2);
        if (!b(g2, sb2)) {
            return false;
        }
        File file = new File(sb2);
        if (file.exists()) {
            file.renameTo(new File(str3));
        }
        String str4 = Build.VERSION.SDK_INT >= 26 ? ".odex" : ".dex";
        File file2 = new File(sb2.replace(str4, ".vdex"));
        if (file2.exists()) {
            file2.renameTo(new File(str3.replace(str4, ".vdex")));
        }
        boolean f2 = b.f(str3);
        ZeusLogger.i(ZeusLogger.TAG_INSTALL, "full DexOpt result:".concat(String.valueOf(f2)));
        return f2;
    }
}
