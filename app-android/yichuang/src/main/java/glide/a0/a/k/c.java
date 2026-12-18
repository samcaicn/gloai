package glide.a0.a.k;

import androidx.annotation.NonNull;
import com.volcengine.zeus.e.g;
import com.volcengine.zeus.log.ZeusLogger;
import dalvik.system.DexFile;
import glide.a0.a.h;
import glide.a0.a.k.e;
import java.io.File;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c implements e.c {
    public static boolean b(@NonNull String str, @NonNull String str2) {
        try {
            DexFile.loadDex(str, str2, 0);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // glide.a0.a.k.e.c
    public final boolean a(String str, int i2) {
        String c = g.c(str, i2);
        String i3 = h.d.i(str, i2);
        String[] split = c.split(":");
        ZeusLogger.i(ZeusLogger.TAG_INSTALL, "full DexOpt start:".concat(String.valueOf(c)));
        long currentTimeMillis = System.currentTimeMillis();
        int length = split.length;
        boolean z = false;
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            if (i4 >= length) {
                z = z2;
                break;
            }
            String str2 = split[i4];
            if (!b(str2, i3 + File.separator + b.c(str2))) {
                break;
            }
            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "full DexOpt result:true");
            i4++;
            z2 = true;
        }
        ZeusLogger.d(ZeusLogger.TAG_LOAD, "compile cost:" + (System.currentTimeMillis() - currentTimeMillis) + " result:" + z);
        return z;
    }
}
