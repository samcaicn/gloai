package f.s.a.c.b;

import android.util.Log;
import com.meicam.effect.sdk.NvsEffectSdkContext;
import com.meicam.effect.sdk.NvsVideoEffect;
import com.meicam.sdk.NvsARSceneManipulate;
import com.meicam.sdk.NvsRational;

/* compiled from: ArSceneController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public NvsVideoEffect a;
    public NvsARSceneManipulate b;

    /* compiled from: ArSceneController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final a a = new a();
    }

    public static a e() {
        return b.a;
    }

    public void a() {
        if (this.a != null) {
            this.a = null;
        }
    }

    public final void b(boolean z) {
        this.a.setBooleanVal("Beauty Effect", z);
        this.a.setBooleanVal("Advanced Beauty Enable", z);
    }

    public final void c(boolean z) {
        this.a.setBooleanVal("Beauty Shape", z);
        this.a.setBooleanVal("Face Mesh Internal Enabled", z);
    }

    public NvsVideoEffect d() {
        return this.a;
    }

    public void f(int i, NvsARSceneManipulate.NvsARSceneManipulateCallback nvsARSceneManipulateCallback) {
        if (this.a == null) {
            NvsVideoEffect createVideoEffect = NvsEffectSdkContext.getInstance().createVideoEffect("AR Scene", new NvsRational(9, 16));
            this.a = createVideoEffect;
            createVideoEffect.setBooleanVal("Single Buffer Mode", false);
            this.a.setBooleanVal("Max Faces Respect Min", true);
            int deviceCpuLevel = NvsEffectSdkContext.getInstance().getDeviceCpuLevel();
            Log.e("meicam", "---Device Cpu Level:" + deviceCpuLevel);
            if (deviceCpuLevel == 2) {
                this.a.setBooleanVal("AI Face Occlusion Enabled", true);
            }
            NvsARSceneManipulate aRSceneManipulate = this.a.getARSceneManipulate();
            this.b = aRSceneManipulate;
            if (aRSceneManipulate != null) {
                aRSceneManipulate.setDetectionMode(8);
                this.b.isFunctionAvailable(0);
                if (nvsARSceneManipulateCallback != null) {
                    this.b.setARSceneCallback(nvsARSceneManipulateCallback);
                }
            }
        }
        b(false);
        c(false);
        if (i - 8 >= 0) {
            b(true);
            c(true);
            if ((i - 8) - 2 < 0) {
                this.a.setFloatVal("Advanced Beauty Intensity", 0.0d);
                return;
            }
            return;
        }
        if (i - 4 < 0) {
            if (i - 2 >= 0) {
                b(true);
            }
        } else {
            c(true);
            if ((i - 4) - 2 >= 0) {
                b(true);
            }
        }
    }

    public a() {
    }
}
