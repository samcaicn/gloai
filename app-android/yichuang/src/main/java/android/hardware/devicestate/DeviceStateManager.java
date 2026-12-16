package android.hardware.devicestate;

import android.R;
import android.annotation.SystemApi;
import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.devicestate.DeviceStateRequest;
import com.android.internal.hidden_from_bootclasspath.android.hardware.devicestate.feature.flags.FeatureFlags;
import com.android.internal.hidden_from_bootclasspath.android.hardware.devicestate.feature.flags.FeatureFlagsImpl;
import com.android.internal.util.ArrayUtils;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public final class DeviceStateManager {
    public static final String ACTION_SHOW_REAR_DISPLAY_OVERLAY = "com.android.intent.action.SHOW_REAR_DISPLAY_OVERLAY";
    public static final int DEVICE_STATE_CLOSE = 0;
    public static final int DEVICE_STATE_CLOSE_ALL = 100;
    public static final int DEVICE_STATE_HALFOPEN = 2;
    public static final int DEVICE_STATE_OPEN = 3;
    public static final int DEVICE_STATE_OPEN_ALL = 99;
    public static final int DEVICE_STATE_SUB_SCREEN_OPEN_DEFAULT = 102;
    public static final int DEVICE_STATE_SUB_SCREEN_OPEN_ONLY = 101;
    public static final int DEVICE_STATE_TENT = 1;
    public static final String EXTRA_ORIGINAL_DEVICE_BASE_STATE = "original_device_base_state";
    public static final int INVALID_DEVICE_STATE_IDENTIFIER = -1;
    public static final int MAXIMUM_DEVICE_STATE_IDENTIFIER = 10000;
    public static final int MINIMUM_DEVICE_STATE_IDENTIFIER = 0;
    private final DeviceStateManagerGlobal mGlobal;

    public DeviceStateManager() {
        DeviceStateManagerGlobal global = DeviceStateManagerGlobal.getInstance();
        if (global == null) {
            throw new IllegalStateException("Failed to get instance of global device state manager.");
        }
        this.mGlobal = global;
    }

    public static boolean isFoldedDeviceState(int deviceState) {
        return deviceState == 0 || deviceState == 1 || deviceState == 100 || deviceState == 102;
    }

    public List<DeviceState> getSupportedDeviceStates() {
        return this.mGlobal.getSupportedDeviceStates();
    }

    public void requestState(DeviceStateRequest request, Executor executor, DeviceStateRequest.Callback callback) {
        this.mGlobal.requestState(request, executor, callback);
    }

    public void cancelStateRequest() {
        this.mGlobal.cancelStateRequest();
    }

    public void requestBaseStateOverride(DeviceStateRequest request, Executor executor, DeviceStateRequest.Callback callback) {
        this.mGlobal.requestBaseStateOverride(request, executor, callback);
    }

    public void cancelBaseStateOverride() {
        this.mGlobal.cancelBaseStateOverride();
    }

    public void registerCallback(Executor executor, DeviceStateCallback callback) {
        this.mGlobal.registerDeviceStateCallback(callback, executor);
    }

    public void unregisterCallback(DeviceStateCallback callback) {
        this.mGlobal.unregisterDeviceStateCallback(callback);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public interface DeviceStateCallback {
        void onDeviceStateChanged(DeviceState deviceState);

        default void onSupportedStatesChanged(List<DeviceState> supportedStates) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static class FoldStateListener implements DeviceStateCallback {
        private Boolean lastResult;
        private final Consumer<Boolean> mDelegate;
        private final FeatureFlags mFeatureFlags;
        private final int[] mFoldedDeviceStates;

        public FoldStateListener(Context context) {
            this(context, new Consumer() { // from class: android.hardware.devicestate.DeviceStateManager$FoldStateListener$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DeviceStateManager.FoldStateListener.lambda$new$0((Boolean) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$new$0(Boolean folded) {
        }

        public FoldStateListener(Context context, Consumer<Boolean> listener) {
            this.mFoldedDeviceStates = context.getResources().getIntArray(R.array.config_tether_usb_regexs);
            this.mDelegate = listener;
            this.mFeatureFlags = new FeatureFlagsImpl();
        }

        @Override // android.hardware.devicestate.DeviceStateManager.DeviceStateCallback
        public final void onDeviceStateChanged(DeviceState deviceState) {
            boolean folded;
            if (this.mFeatureFlags.deviceStatePropertyApi()) {
                folded = deviceState.hasProperty(11) || ArrayUtils.contains(this.mFoldedDeviceStates, deviceState.getIdentifier());
            } else {
                folded = ArrayUtils.contains(this.mFoldedDeviceStates, deviceState.getIdentifier());
            }
            if (this.lastResult == null || !this.lastResult.equals(Boolean.valueOf(folded))) {
                this.lastResult = Boolean.valueOf(folded);
                this.mDelegate.accept(Boolean.valueOf(folded));
            }
        }

        public Boolean getFolded() {
            return this.lastResult;
        }
    }
}
