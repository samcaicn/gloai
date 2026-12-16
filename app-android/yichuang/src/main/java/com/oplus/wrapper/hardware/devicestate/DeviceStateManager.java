package com.oplus.wrapper.hardware.devicestate;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DeviceStateManager {
    private final Map<DeviceStateCallback, DeviceStateCallbackProxy> mCallbackProxyCache = new ConcurrentHashMap(0);
    private final android.hardware.devicestate.DeviceStateManager mDeviceStateManager;

    public DeviceStateManager(Context context) {
        this.mDeviceStateManager = (android.hardware.devicestate.DeviceStateManager) context.getSystemService(android.hardware.devicestate.DeviceStateManager.class);
    }

    public void registerCallback(Executor executor, DeviceStateCallback callback) {
        if (callback == null) {
            return;
        }
        DeviceStateCallbackProxy stateCallbackProxy = this.mCallbackProxyCache.get(callback);
        if (stateCallbackProxy == null) {
            stateCallbackProxy = new DeviceStateCallbackProxy(callback);
            this.mCallbackProxyCache.put(callback, stateCallbackProxy);
        }
        this.mDeviceStateManager.registerCallback(executor, stateCallbackProxy.getDeviceStateCallback());
    }

    public void unregisterCallback(DeviceStateCallback callback) {
        DeviceStateCallbackProxy stateCallbackProxy;
        if (callback == null || (stateCallbackProxy = this.mCallbackProxyCache.get(callback)) == null) {
            return;
        }
        this.mDeviceStateManager.unregisterCallback(stateCallbackProxy.getDeviceStateCallback());
        this.mCallbackProxyCache.remove(callback);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface DeviceStateCallback {
        void onDeviceStateChanged(DeviceState deviceState);

        @Deprecated
        void onStateChanged(int i);

        @Deprecated
        default void onSupportedStatesChanged(int[] supportedStates) {
        }

        @Deprecated
        default void onBaseStateChanged(int state) {
        }

        default void onSupportedStatesChanged(List<DeviceState> supportedStates) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class FoldStateListener implements DeviceStateCallback {
        private final DeviceStateManager.FoldStateListener mFoldStateListener;

        public FoldStateListener(Context context, Consumer<Boolean> listener) {
            this.mFoldStateListener = new DeviceStateManager.FoldStateListener(context, listener);
        }

        @Override // com.oplus.wrapper.hardware.devicestate.DeviceStateManager.DeviceStateCallback
        @Deprecated
        public void onSupportedStatesChanged(int[] supportedStates) {
        }

        @Override // com.oplus.wrapper.hardware.devicestate.DeviceStateManager.DeviceStateCallback
        @Deprecated
        public void onBaseStateChanged(int state) {
        }

        @Override // com.oplus.wrapper.hardware.devicestate.DeviceStateManager.DeviceStateCallback
        @Deprecated
        public void onStateChanged(int state) {
        }

        @Override // com.oplus.wrapper.hardware.devicestate.DeviceStateManager.DeviceStateCallback
        public void onDeviceStateChanged(DeviceState deviceState) {
            this.mFoldStateListener.onDeviceStateChanged(deviceState.getDeviceState());
        }

        @Override // com.oplus.wrapper.hardware.devicestate.DeviceStateManager.DeviceStateCallback
        public void onSupportedStatesChanged(List<DeviceState> supportedStates) {
            List<android.hardware.devicestate.DeviceState> supportedDeviceStates = new ArrayList<>();
            for (DeviceState ostate : supportedStates) {
                supportedDeviceStates.add(ostate.getDeviceState());
            }
            this.mFoldStateListener.onSupportedStatesChanged(supportedDeviceStates);
        }

        public Boolean getFolded() {
            return this.mFoldStateListener.getFolded();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class DeviceStateCallbackProxy {
        private final DeviceStateManager.DeviceStateCallback mDeviceStateCallback;

        private DeviceStateCallbackProxy(final DeviceStateCallback deviceStateCallback) {
            this.mDeviceStateCallback = new DeviceStateManager.DeviceStateCallback() { // from class: com.oplus.wrapper.hardware.devicestate.DeviceStateManager.DeviceStateCallbackProxy.1
                public void onDeviceStateChanged(android.hardware.devicestate.DeviceState state) {
                    deviceStateCallback.onDeviceStateChanged(new DeviceState(state));
                }

                public void onSupportedStatesChanged(List<android.hardware.devicestate.DeviceState> supportedStates) {
                    List<DeviceState> supportedODeviceStates = new ArrayList<>();
                    for (android.hardware.devicestate.DeviceState state : supportedStates) {
                        supportedODeviceStates.add(new DeviceState(state));
                    }
                    deviceStateCallback.onSupportedStatesChanged(supportedODeviceStates);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DeviceStateManager.DeviceStateCallback getDeviceStateCallback() {
            return this.mDeviceStateCallback;
        }
    }
}
