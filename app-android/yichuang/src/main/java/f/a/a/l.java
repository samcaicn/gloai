package f.a.a;

import android.content.Context;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import f.a.c.s;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class l {
    public boolean a = false;
    public byte[] b = null;

    static {
        System.loadLibrary("VisionSDKPixel");
    }

    public static void b(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        String absolutePath = context.getFilesDir().getAbsolutePath();
        String str7 = absolutePath + "/lansongCacheV1/";
        String str8 = absolutePath + "/lansongCacheV2/";
        String str9 = absolutePath + "/lansongCacheV6/";
        File file = new File(str7);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str8);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(str9);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        LSONativeShaderLib.setModelPathAI(str3, str4, str5, str6, str, str2, str7, str8, str9);
    }

    public final int a() {
        if (this.a) {
            return LSONativeShaderLib.textureAiGetWidth();
        }
        return 0;
    }

    public final boolean c(int i) {
        this.a = LSONativeShaderLib.textureMattingInit(i) == 0;
        byte[] bArr = new byte[(a() * e()) << 2];
        d(bArr);
        d(bArr);
        return this.a;
    }

    public final byte[] d(byte[] bArr) {
        if (!this.a) {
            return null;
        }
        if (this.b == null) {
            this.b = new byte[a() * e()];
        }
        LSONativeShaderLib.textureAiMattingData(bArr, this.b);
        return this.b;
    }

    public final int e() {
        if (this.a) {
            return LSONativeShaderLib.textureAiGetHeight();
        }
        return 0;
    }

    public final void f() {
        this.a = false;
        this.b = null;
        if (System.currentTimeMillis() < 1500) {
            try {
                Thread.sleep(System.currentTimeMillis());
                s.f("init to release time <1500ms, sleep to 15000..");
            } catch (InterruptedException e2) {
                s.e("sleep ...", e2);
            }
        }
        LSONativeShaderLib.textureAiRelease();
        s.f("GoodSegment release...");
    }
}
