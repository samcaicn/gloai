package WV;

import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Nl, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0348Nl {
    public static void a(RuntimeException runtimeException, C0662Zn c0662Zn, String str) {
        EnumC2157x3 enumC2157x3 = EnumC2157x3.c;
        EnumC2157x3 enumC2157x32 = c0662Zn.a;
        if (enumC2157x32 != enumC2157x3 && enumC2157x32 != EnumC2157x3.d) {
            throw runtimeException;
        }
        try {
            Log.e("ExceptionUtil", "RuntimeException while safely performing function: " + str, runtimeException);
        } catch (RuntimeException unused) {
        }
    }
}
