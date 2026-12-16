package android.hardware.lights;

import android.annotation.SystemApi;
import android.os.Binder;
import android.os.IBinder;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public abstract class LightsManager {

    @SystemApi
    @Deprecated
    public static final int LIGHT_TYPE_MICROPHONE = 8;
    private static final String TAG = "LightsManager";

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public @interface LightType {
    }

    public abstract LightState getLightState(Light light);

    public abstract List<Light> getLights();

    public abstract LightsSession openSession();

    public abstract LightsSession openSession(int i);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class LightsSession implements AutoCloseable {
        private final IBinder mToken = new Binder();

        @Override // java.lang.AutoCloseable
        public abstract void close();

        public abstract void requestLights(LightsRequest lightsRequest);

        public IBinder getToken() {
            return this.mToken;
        }
    }
}
