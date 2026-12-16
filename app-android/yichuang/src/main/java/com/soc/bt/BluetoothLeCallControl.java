package com.soc.bt;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeCall;
import android.bluetooth.BluetoothProfile;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.ParcelUuid;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.bt.IBluetoothLeCallControl;
import com.oplus.bt.IBluetoothLeCallControlCallback;
import com.soc.bt.BluetoothLeCallControl;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public final class BluetoothLeCallControl implements BluetoothProfile, AutoCloseable {
    public static final String ACTION_ACTIVE_DEVICE_CHANGED = "com.mediatek.bt.action.ACTIVE_DEVICE_CHANGED";
    public static final String ACTION_AUDIO_STATE_CHANGED = "com.mediatek.bt.action.AUDIO_STATE_CHANGED";
    public static final int CAPABILITY_HOLD_CALL = 1;
    public static final int CAPABILITY_JOIN_CALLS = 2;
    private static final boolean DBG = true;
    private static final int REG_TIMEOUT = 10000;
    public static final int RESULT_ERROR_APPLICATION = 3;
    public static final int RESULT_ERROR_INVALID_URI = 2;
    public static final int RESULT_ERROR_UNKNOWN_CALL_ID = 1;
    public static final int RESULT_SUCCESS = 0;
    public static final int STATE_AUDIO_CONNECTED = 12;
    public static final int STATE_AUDIO_CONNECTING = 11;
    public static final int STATE_AUDIO_DISCONNECTED = 10;
    private static final Duration SYNC_CALLS_TIMEOUT = Duration.ofSeconds(5);
    private static final String TAG = "OplusBluetoothLeCallControl";
    public static final int TERMINATION_REASON_CLIENT_HANGUP = 6;
    public static final int TERMINATION_REASON_FAIL = 1;
    public static final int TERMINATION_REASON_INVALID_URI = 0;
    public static final int TERMINATION_REASON_LINE_BUSY = 4;
    public static final int TERMINATION_REASON_NETWORK_CONGESTION = 5;
    public static final int TERMINATION_REASON_NO_ANSWER = 8;
    public static final int TERMINATION_REASON_NO_SERVICE = 7;
    public static final int TERMINATION_REASON_REMOTE_HANGUP = 2;
    public static final int TERMINATION_REASON_SERVER_HANGUP = 3;
    private static final boolean VDBG = true;
    private BluetoothAdapter mAdapter;
    private final AttributionSource mAttributionSource;
    private String mToken;
    private int mCcid = 0;
    private Callback mCallback = null;
    private IBluetoothLeCallControl mService = null;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public @interface Result {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public @interface TerminationReason {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Callback {
        private static final String TAG = "BluetoothLeCallControl.Callback";

        public abstract void onAcceptCall(int i, UUID uuid);

        public abstract void onPlaceCall(int i, UUID uuid, String str);

        public abstract void onTerminateCall(int i, UUID uuid);

        public void onHoldCall(int requestId, UUID callId) {
            Log.e(TAG, "onHoldCall: unimplemented, however CAPABILITY_HOLD_CALL is set!");
        }

        public void onUnholdCall(int requestId, UUID callId) {
            Log.e(TAG, "onUnholdCall: unimplemented, however CAPABILITY_HOLD_CALL is set!");
        }

        public void onJoinCalls(int requestId, List<UUID> callIds) {
            Log.e(TAG, "onJoinCalls: unimplemented, however CAPABILITY_JOIN_CALLS is set!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public class CallbackWrapper extends IBluetoothLeCallControlCallback.Stub {
        private final Callback mCallback;
        private final Executor mExecutor;

        CallbackWrapper(Executor executor, Callback callback) {
            this.mExecutor = executor;
            this.mCallback = callback;
        }

        @Override // com.oplus.bt.IBluetoothLeCallControlCallback
        public void onBearerRegistered(int ccid) {
            Log.d(BluetoothLeCallControl.TAG, "onBearerRegistered(): ccid=" + ccid);
            if (this.mCallback != null) {
                BluetoothLeCallControl.this.mCcid = ccid;
            } else {
                Log.e(BluetoothLeCallControl.TAG, "onBearerRegistered: mCallback is null");
            }
        }

        @Override // com.oplus.bt.IBluetoothLeCallControlCallback
        public void onAcceptCall(final int requestId, final ParcelUuid uuid) {
            Log.d(BluetoothLeCallControl.TAG, "onAcceptCall(): requestId=" + requestId);
            long identityToken = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: com.soc.bt.BluetoothLeCallControl$CallbackWrapper$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeCallControl.CallbackWrapper.this.lambda$onAcceptCall$0(requestId, uuid);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identityToken);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAcceptCall$0(int requestId, ParcelUuid uuid) {
            this.mCallback.onAcceptCall(requestId, uuid.getUuid());
        }

        @Override // com.oplus.bt.IBluetoothLeCallControlCallback
        public void onTerminateCall(final int requestId, final ParcelUuid uuid) {
            Log.d(BluetoothLeCallControl.TAG, "onTerminateCall(): requestId=" + requestId);
            long identityToken = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: com.soc.bt.BluetoothLeCallControl$CallbackWrapper$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeCallControl.CallbackWrapper.this.lambda$onTerminateCall$1(requestId, uuid);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identityToken);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTerminateCall$1(int requestId, ParcelUuid uuid) {
            this.mCallback.onTerminateCall(requestId, uuid.getUuid());
        }

        @Override // com.oplus.bt.IBluetoothLeCallControlCallback
        public void onHoldCall(final int requestId, final ParcelUuid uuid) {
            Log.d(BluetoothLeCallControl.TAG, "onHoldCall(): requestId=" + requestId);
            long identityToken = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: com.soc.bt.BluetoothLeCallControl$CallbackWrapper$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeCallControl.CallbackWrapper.this.lambda$onHoldCall$2(requestId, uuid);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identityToken);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onHoldCall$2(int requestId, ParcelUuid uuid) {
            this.mCallback.onHoldCall(requestId, uuid.getUuid());
        }

        @Override // com.oplus.bt.IBluetoothLeCallControlCallback
        public void onUnholdCall(final int requestId, final ParcelUuid uuid) {
            Log.d(BluetoothLeCallControl.TAG, "onUnholdCall(): requestId=" + requestId);
            long identityToken = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: com.soc.bt.BluetoothLeCallControl$CallbackWrapper$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeCallControl.CallbackWrapper.this.lambda$onUnholdCall$3(requestId, uuid);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identityToken);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUnholdCall$3(int requestId, ParcelUuid uuid) {
            this.mCallback.onUnholdCall(requestId, uuid.getUuid());
        }

        @Override // com.oplus.bt.IBluetoothLeCallControlCallback
        public void onPlaceCall(final int requestId, final ParcelUuid uuid, final String uri) {
            Log.d(BluetoothLeCallControl.TAG, "onPlaceCall(): requestId=" + requestId);
            long identityToken = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: com.soc.bt.BluetoothLeCallControl$CallbackWrapper$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeCallControl.CallbackWrapper.this.lambda$onPlaceCall$4(requestId, uuid, uri);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identityToken);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPlaceCall$4(int requestId, ParcelUuid uuid, String uri) {
            this.mCallback.onPlaceCall(requestId, uuid.getUuid(), uri);
        }

        @Override // com.oplus.bt.IBluetoothLeCallControlCallback
        public void onJoinCalls(final int requestId, List<ParcelUuid> parcelUuids) {
            Log.d(BluetoothLeCallControl.TAG, "onJoinCalls(): requestId=" + requestId);
            final List<UUID> uuids = new ArrayList<>();
            for (ParcelUuid parcelUuid : parcelUuids) {
                uuids.add(parcelUuid.getUuid());
            }
            long identityToken = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: com.soc.bt.BluetoothLeCallControl$CallbackWrapper$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeCallControl.CallbackWrapper.this.lambda$onJoinCalls$5(requestId, uuids);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identityToken);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onJoinCalls$5(int requestId, List uuids) {
            this.mCallback.onJoinCalls(requestId, uuids);
        }
    }

    public BluetoothLeCallControl(Context context, BluetoothAdapter adapter) {
        this.mAdapter = adapter;
        this.mAttributionSource = this.mAdapter.getAttributionSource();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        log("close()");
        this.mAdapter.closeProfileProxy(this);
    }

    public void onServiceConnected(IBinder service) {
        this.mService = IBluetoothLeCallControl.Stub.asInterface(service);
    }

    public void onServiceDisconnected() {
        this.mService = null;
    }

    private IBluetoothLeCallControl getService() {
        return this.mService;
    }

    public BluetoothAdapter getAdapter() {
        return this.mAdapter;
    }

    @Override // android.bluetooth.BluetoothProfile
    public int getConnectionState(BluetoothDevice device) {
        throw new UnsupportedOperationException("not supported");
    }

    @Override // android.bluetooth.BluetoothProfile
    public List<BluetoothDevice> getConnectedDevices() {
        throw new UnsupportedOperationException("not supported");
    }

    @Override // android.bluetooth.BluetoothProfile
    public List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] states) {
        throw new UnsupportedOperationException("not supported");
    }

    public boolean registerBearer(String uci, List<String> uriSchemes, int capabilities, String provider, int technology, Executor executor, Callback callback) {
        Callback callback2;
        CallbackWrapper callbackWrapper;
        Log.d(TAG, "registerBearer");
        if (callback == null) {
            throw new IllegalArgumentException("null parameter: " + callback);
        }
        if (this.mCcid != 0) {
            return false;
        }
        this.mToken = uci;
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return false;
        }
        if (this.mCallback != null) {
            Log.e(TAG, "Bearer can be opened only once");
            return false;
        }
        this.mCallback = callback;
        try {
            callbackWrapper = new CallbackWrapper(executor, callback);
            callback2 = null;
        } catch (RemoteException e) {
            e = e;
            callback2 = null;
        }
        try {
            service.registerBearer(this.mToken, callbackWrapper, uci, uriSchemes, capabilities, provider, technology, this.mAttributionSource);
            Log.d(TAG, "registerBearer out: mCcid=" + this.mCcid);
            if (this.mCcid == 0) {
                this.mCallback = null;
                return false;
            }
            return true;
        } catch (RemoteException e2) {
            e = e2;
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            this.mCallback = callback2;
            return false;
        }
    }

    public void unregisterBearer() {
        Log.d(TAG, "unregisterBearer mCcid=" + this.mCcid);
        if (this.mCcid == 0) {
            return;
        }
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return;
        }
        int i = this.mCcid;
        this.mCcid = 0;
        this.mCallback = null;
        try {
            service.unregisterBearer(this.mToken, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
        }
    }

    public int getContentControlId() {
        return this.mCcid;
    }

    public void onCallAdded(BluetoothLeCall call) {
        Log.d(TAG, "onCallAdded: call=" + call + " mCcid=" + this.mCcid);
        if (this.mCcid == 0) {
            return;
        }
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return;
        }
        try {
            service.callAdded(this.mCcid, call, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
        }
    }

    public void onCallRemoved(UUID callId, int reason) {
        Log.d(TAG, "callRemoved: callId=" + callId + " mCcid=" + this.mCcid);
        if (this.mCcid == 0) {
            return;
        }
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return;
        }
        try {
            service.callRemoved(this.mCcid, new ParcelUuid(callId), reason, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
        }
    }

    public void onCallStateChanged(UUID callId, int state) {
        Log.d(TAG, "callStateChanged: callId=" + callId + " state=" + state + " mCcid=" + this.mCcid);
        if (this.mCcid == 0) {
            return;
        }
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return;
        }
        try {
            service.callStateChanged(this.mCcid, new ParcelUuid(callId), state, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
        }
    }

    public void currentCallsList(List<BluetoothLeCall> calls) {
        Log.d(TAG, "currentCallsList() mCcid=" + this.mCcid);
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return;
        }
        try {
            service.currentCallsList(this.mCcid, calls, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
        }
    }

    public void networkStateChanged(String provider, int technology) {
        Log.d(TAG, "networkStateChanged: provider=" + provider + ", technology=" + technology + ", mCcid=" + this.mCcid);
        if (this.mCcid == 0) {
            return;
        }
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return;
        }
        try {
            service.networkStateChanged(this.mCcid, provider, technology, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
        }
    }

    public void requestResult(int requestId, int result) {
        Log.d(TAG, "requestResult: requestId=" + requestId + " result=" + result + " mCcid=" + this.mCcid);
        if (this.mCcid == 0) {
            return;
        }
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return;
        }
        try {
            service.requestResult(this.mCcid, requestId, result, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
        }
    }

    public void phoneStateChanged(int numActive, int numHeld, int callState, String number, int type, String name) {
        Log.d(TAG, "phoneStateChanged: numActive=" + numActive + ", numHeld=" + numHeld + ", callState=" + callState + ", type=" + type);
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return;
        }
        try {
            service.phoneStateChanged(numActive, numHeld, callState, number, type, name, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
        }
    }

    public boolean isInbandRingingEnabled() {
        Log.d(TAG, "isInbandRingingEnabled()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled()) {
            try {
                return service.isInbandRingingEnabled(this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public boolean isAudioOn() {
        log("isAudioOn()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled()) {
            try {
                return service.isAudioOn(this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public boolean connectAudio() {
        log("connectAudio()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled()) {
            try {
                return service.connectAudio(this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public boolean disconnectAudio() {
        log("disconnectAudio()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled()) {
            try {
                return service.disconnectAudio(this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public boolean startVoiceRecognition(BluetoothDevice device) {
        log("startVoiceRecognition()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.startVoiceRecognition(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public boolean stopVoiceRecognition(BluetoothDevice device) {
        log("stopVoiceRecognition()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.stopVoiceRecognition(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public boolean startIsoUsingVirtualVoiceCall() {
        log("startIsoUsingVirtualVoiceCall()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                return service.startIsoUsingVirtualVoiceCall(0, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return false;
    }

    public boolean startIsoUsingVirtualVoiceCall(int sampleRate) {
        log("startIsoUsingVirtualVoiceCall()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled()) {
            try {
                return service.startIsoUsingVirtualVoiceCall(sampleRate, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public boolean stopIsoUsingVirtualVoiceCall() {
        log("stopIsoUsingVirtualVoiceCall()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                return service.stopIsoUsingVirtualVoiceCall(0, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return false;
    }

    public boolean stopIsoUsingVirtualVoiceCall(int sampleRate) {
        log("stopIsoUsingVirtualVoiceCall()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled()) {
            try {
                return service.stopIsoUsingVirtualVoiceCall(sampleRate, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public int getAudioState(BluetoothDevice device) {
        log("getAudioState()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return 10;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getAudioState(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return 10;
            }
        }
        return 10;
    }

    public boolean connectCgAudio() {
        log("connectCgAudio()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled()) {
            try {
                return service.connectCgAudio(this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public boolean disconnectCgAudio() {
        log("disconnectCgAudio()" + getUidPidString());
        IBluetoothLeCallControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled()) {
            try {
                return service.disconnectCgAudio(this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    private boolean isEnabled() {
        return this.mAdapter.getState() == 12;
    }

    private boolean isDisabled() {
        return this.mAdapter.getState() == 10;
    }

    private static boolean isValidDevice(BluetoothDevice device) {
        return device != null && BluetoothAdapter.checkBluetoothAddress(device.getAddress());
    }

    private static void log(String msg) {
        Log.d(TAG, msg);
    }

    private String getUidPidString() {
        return ":uid/pid=" + Binder.getCallingUid() + "/" + Binder.getCallingPid();
    }

    private Duration getSyncTimeout() {
        return SYNC_CALLS_TIMEOUT;
    }
}
