package com.bytedance.android.livesdkapi.roomplayer;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: ILivePlayerException.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerException;", "", "Companion", "Observers", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerException {
    public static final String ABNORMAL_LAYOUT = "abnormal_layout";
    public static final String ABNORMAL_MUTE = "abnormal_mute";
    public static final String BLACK_SCREEN = "black_screen";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String KEY_EXCEPTION_REASON = "exception_reason";
    public static final String KEY_EXCEPTION_TYPE = "exception_type";
    public static final String MIXED_AUDIO = "mixed_audio";
    public static final String PULL_STREAM_ERROR = "pull_stream_error";
    public static final String STALL = "stall";
    public static final String TRAFFIC_CONSUMPTION = "traffic_consumption";

    /* compiled from: ILivePlayerException.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0007H&¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerException$Observers;", "", "observeException", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "observer", "Landroidx/lifecycle/Observer;", "", "", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Observers {
        void observeException(LifecycleOwner lifecycleOwner, Observer<Map<String, String>> observer);
    }

    /* compiled from: ILivePlayerException.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerException$Companion;", "", "()V", "ABNORMAL_LAYOUT", "", "ABNORMAL_MUTE", "BLACK_SCREEN", "KEY_EXCEPTION_REASON", "KEY_EXCEPTION_TYPE", "MIXED_AUDIO", "PULL_STREAM_ERROR", "STALL", "TRAFFIC_CONSUMPTION", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ABNORMAL_LAYOUT = "abnormal_layout";
        public static final String ABNORMAL_MUTE = "abnormal_mute";
        public static final String BLACK_SCREEN = "black_screen";
        public static final String KEY_EXCEPTION_REASON = "exception_reason";
        public static final String KEY_EXCEPTION_TYPE = "exception_type";
        public static final String MIXED_AUDIO = "mixed_audio";
        public static final String PULL_STREAM_ERROR = "pull_stream_error";
        public static final String STALL = "stall";
        public static final String TRAFFIC_CONSUMPTION = "traffic_consumption";

        private Companion() {
        }
    }
}
