package com.bytedance.android.livesdkapi.roomplayer;

import android.view.MotionEvent;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.applog.server.Api;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ILivePlayerVRController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0016J\b\u0010\u0002\u001a\u00020\u0003H&J@\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H&J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVRController;", "", "isVrLive", "", "onHeadPoseUpdate", "", "quatX", "", "quatY", "quatZ", "quatW", "posX", "posY", "posZ", "onTouchEvent", Api.KEY_V1, "Landroid/view/MotionEvent;", "setVrDirectMode", "mode", "", "vrWatchMode", "Companion", "VREvent", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerVRController {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: ILivePlayerVRController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVRController$VREvent;", "", "vrLive", "Landroidx/lifecycle/MutableLiveData;", "", "getVrLive", "()Landroid/arch/lifecycle/MutableLiveData;", "vrViewAngleChange", "", "", "getVrViewAngleChange", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface VREvent {
        MutableLiveData<Boolean> getVrLive();

        MutableLiveData<List<Float>> getVrViewAngleChange();
    }

    boolean isVrLive();

    void onHeadPoseUpdate(float quatX, float quatY, float quatZ, float quatW, float posX, float posY, float posZ);

    void onTouchEvent(MotionEvent event);

    void setVrDirectMode(int mode);

    void vrWatchMode(int mode);

    /* compiled from: ILivePlayerVRController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVRController$Companion;", "", "()V", "PANORAMA_DIRECT_MODE_BOTH_SENSOR_TOUCH", "", "getPANORAMA_DIRECT_MODE_BOTH_SENSOR_TOUCH", "()I", "PANORAMA_DIRECT_MODE_SENSOR", "getPANORAMA_DIRECT_MODE_SENSOR", "PANORAMA_DIRECT_MODE_TOUCH", "getPANORAMA_DIRECT_MODE_TOUCH", "PANORAMA_WATCH_MODE_FULLSCREEN", "getPANORAMA_WATCH_MODE_FULLSCREEN", "PANORAMA_WATCH_MODE_NORMAL", "getPANORAMA_WATCH_MODE_NORMAL", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        private static final int PANORAMA_WATCH_MODE_NORMAL = 0;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final int PANORAMA_DIRECT_MODE_SENSOR = 1;
        private static final int PANORAMA_DIRECT_MODE_TOUCH = 2;
        private static final int PANORAMA_DIRECT_MODE_BOTH_SENSOR_TOUCH = 2 | 1;
        private static final int PANORAMA_WATCH_MODE_FULLSCREEN = 1;

        private Companion() {
        }

        public final int getPANORAMA_DIRECT_MODE_SENSOR() {
            return PANORAMA_DIRECT_MODE_SENSOR;
        }

        public final int getPANORAMA_DIRECT_MODE_TOUCH() {
            return PANORAMA_DIRECT_MODE_TOUCH;
        }

        public final int getPANORAMA_DIRECT_MODE_BOTH_SENSOR_TOUCH() {
            return PANORAMA_DIRECT_MODE_BOTH_SENSOR_TOUCH;
        }

        public final int getPANORAMA_WATCH_MODE_NORMAL() {
            return PANORAMA_WATCH_MODE_NORMAL;
        }

        public final int getPANORAMA_WATCH_MODE_FULLSCREEN() {
            return PANORAMA_WATCH_MODE_FULLSCREEN;
        }
    }
}
