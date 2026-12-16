package com.oplus.vrr;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.vrr.IDisplayEventCallback;
import com.oplus.vrr.IOPlusDirectorStateCallback;
import com.oplus.vrr.IOPlusInfoMonitorListener;
import com.oplus.vrr.IOPlusPixelWorksCallback;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOPlusRefreshRate extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.vrr.IOPlusRefreshRate";

    int findDisplayModeIdByPolicy(int i, int i2, int i3) throws RemoteException;

    boolean getAppLimitFpsCapability() throws RemoteException;

    int getDisplayFeature(String str) throws RemoteException;

    int getFRTCInfo(String str) throws RemoteException;

    int getIrisCapability(String str) throws RemoteException;

    List<String> getList(int i) throws RemoteException;

    int getModeType(int i) throws RemoteException;

    float getPreferredFrameRate(String str, String str2) throws RemoteException;

    int getRefreshRatePolicy(float f) throws RemoteException;

    int getSrState() throws RemoteException;

    boolean hasFlickerRisk() throws RemoteException;

    boolean inFRCWhiteList(String str) throws RemoteException;

    boolean inSrWhiteList(String str) throws RemoteException;

    boolean isGameAccelerationScene() throws RemoteException;

    boolean isInCVTBlackList(String str) throws RemoteException;

    boolean isWhiteListGame(String str) throws RemoteException;

    void notifyBrightnessChange(int i, float f) throws RemoteException;

    void notifyDisableAdfrOtiPwStatus(int i) throws RemoteException;

    void notifyLauncherEvent(int i) throws RemoteException;

    void notifyNitsChange(float f) throws RemoteException;

    void notifyPWMode(boolean z) throws RemoteException;

    void registerDirectorStateCallback(IOPlusDirectorStateCallback iOPlusDirectorStateCallback) throws RemoteException;

    void registerDisplayEventCallback(IDisplayEventCallback iDisplayEventCallback) throws RemoteException;

    void registerOplusPixelWorksCallback(IOPlusPixelWorksCallback iOPlusPixelWorksCallback) throws RemoteException;

    void registerSfEvent(IOPlusInfoMonitorListener iOPlusInfoMonitorListener, int i, String str) throws RemoteException;

    void screenStateChange(int i, int i2) throws RemoteException;

    void screenStateChangeWarning(int i, int i2) throws RemoteException;

    void setAppFrameRate(int i, String str, boolean z, String str2) throws RemoteException;

    void setDirectorStates(int i, int i2) throws RemoteException;

    boolean setDisplayFrameRateControl(float f, String str, int i, int i2) throws RemoteException;

    void setDynamicAppVsyncEnable(boolean z) throws RemoteException;

    void setExternalRefreshRateStatus(int i) throws RemoteException;

    boolean setFrameRate(float f, String str, String str2, int i) throws RemoteException;

    boolean setFrameRateTargetControl(float f, String str, boolean z, String str2) throws RemoteException;

    void setFrameRateTargetControlAsynchronous(float f, String str, boolean z, String str2) throws RemoteException;

    boolean setFrameRateWithToken(float f, String str, String str2, int i, IBinder iBinder) throws RemoteException;

    void setGameLayerSpeedUpEnable(boolean z, String str, int i) throws RemoteException;

    int setIrisFunctionState(String str, int i, int i2, int i3) throws RemoteException;

    void setLowFreqVideo(boolean z) throws RemoteException;

    int setOplusGameFeature(String str, int i, int i2, int i3, int i4) throws RemoteException;

    boolean setOsyncTargetFps(int i) throws RemoteException;

    void setRefreshRatePolicy(int i, float f, int i2, boolean z) throws RemoteException;

    void setSinglePulseStatus(int i) throws RemoteException;

    int setSrState(String str, int i) throws RemoteException;

    boolean setSystemFrameRateControl(float f, String str) throws RemoteException;

    void setTgpaGameData(Bundle bundle) throws RemoteException;

    boolean setVsyncConfig(int i, float f, float f2, String str) throws RemoteException;

    void unRegisterDisplayEventCallback(IDisplayEventCallback iDisplayEventCallback) throws RemoteException;

    void unRegisterOplusPixelWorksCallback(IOPlusPixelWorksCallback iOPlusPixelWorksCallback) throws RemoteException;

    void unRegisterSfEvent(IOPlusInfoMonitorListener iOPlusInfoMonitorListener, int i, String str) throws RemoteException;

    void unregisterDirectorStateCallback(IOPlusDirectorStateCallback iOPlusDirectorStateCallback) throws RemoteException;

    void updateAccelerationPkgName(String str, int i, int i2) throws RemoteException;

    void updateDisplayModes(long j) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Default implements IOPlusRefreshRate {
        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void setExternalRefreshRateStatus(int status) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void updateDisplayModes(long physicalDisplayId) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public int findDisplayModeIdByPolicy(int policy, int displayId, int baseModeId) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void screenStateChange(int displayId, int state) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void notifyNitsChange(float nits) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void notifyBrightnessChange(int displayId, float brightness) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void setRefreshRatePolicy(int displayId, float rate, int policy, boolean statusOn) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public int getRefreshRatePolicy(float rate) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean setVsyncConfig(int status, float appOffset, float sfOffset, String identity) throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public int getModeType(int modeId) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void setLowFreqVideo(boolean enable) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public float getPreferredFrameRate(String pkgName, String winName) throws RemoteException {
            return 0.0f;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean hasFlickerRisk() throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void updateAccelerationPkgName(String pkgName, int targetFps, int currentFps) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void setTgpaGameData(Bundle bundle) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean isGameAccelerationScene() throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean isWhiteListGame(String pkgName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public List<String> getList(int listType) throws RemoteException {
            return null;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean setFrameRate(float frameRate, String windowTile, String pkgName, int pid) throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean setFrameRateTargetControl(float frameRate, String pkgName, boolean strictMode, String keyDescription) throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean setDisplayFrameRateControl(float frameRate, String displayName, int layerStack, int flags) throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean setSystemFrameRateControl(float frameRate, String pkgName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void screenStateChangeWarning(int displayId, int state) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public int getFRTCInfo(String pkgName) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void notifyPWMode(boolean mode) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void notifyDisableAdfrOtiPwStatus(int status) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public int setSrState(String pkgname, int state) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public int getSrState() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void registerOplusPixelWorksCallback(IOPlusPixelWorksCallback Callback) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void unRegisterOplusPixelWorksCallback(IOPlusPixelWorksCallback Callback) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void setFrameRateTargetControlAsynchronous(float frameRate, String pkgName, boolean strictMode, String keyDescription) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public int getIrisCapability(String pkgname) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public int setIrisFunctionState(String pkgname, int functionType, int state, int rate) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void setAppFrameRate(int frameRate, String pkgName, boolean strictMode, String keyDescription) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void notifyLauncherEvent(int event) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean setOsyncTargetFps(int fps) throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void setDynamicAppVsyncEnable(boolean enable) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public int getDisplayFeature(String pkgname) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void registerDisplayEventCallback(IDisplayEventCallback callback) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void unRegisterDisplayEventCallback(IDisplayEventCallback callback) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void setSinglePulseStatus(int status) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean isInCVTBlackList(String pkgName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void setGameLayerSpeedUpEnable(boolean enable, String pkgName, int proportion) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public int setOplusGameFeature(String pkgname, int functionType, int state, int baseRate, int targetRate) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean inFRCWhiteList(String pkgName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void registerSfEvent(IOPlusInfoMonitorListener listener, int type, String message) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void unRegisterSfEvent(IOPlusInfoMonitorListener listener, int type, String message) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void setDirectorStates(int flag, int state) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void registerDirectorStateCallback(IOPlusDirectorStateCallback Callback) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public void unregisterDirectorStateCallback(IOPlusDirectorStateCallback Callback) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean inSrWhiteList(String pkgName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean getAppLimitFpsCapability() throws RemoteException {
            return false;
        }

        @Override // com.oplus.vrr.IOPlusRefreshRate
        public boolean setFrameRateWithToken(float frameRate, String windowTile, String pkgName, int pid, IBinder token) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Stub extends Binder implements IOPlusRefreshRate {
        static final int TRANSACTION_findDisplayModeIdByPolicy = 3;
        static final int TRANSACTION_getAppLimitFpsCapability = 52;
        static final int TRANSACTION_getDisplayFeature = 38;
        static final int TRANSACTION_getFRTCInfo = 24;
        static final int TRANSACTION_getIrisCapability = 32;
        static final int TRANSACTION_getList = 18;
        static final int TRANSACTION_getModeType = 10;
        static final int TRANSACTION_getPreferredFrameRate = 12;
        static final int TRANSACTION_getRefreshRatePolicy = 8;
        static final int TRANSACTION_getSrState = 28;
        static final int TRANSACTION_hasFlickerRisk = 13;
        static final int TRANSACTION_inFRCWhiteList = 45;
        static final int TRANSACTION_inSrWhiteList = 51;
        static final int TRANSACTION_isGameAccelerationScene = 16;
        static final int TRANSACTION_isInCVTBlackList = 42;
        static final int TRANSACTION_isWhiteListGame = 17;
        static final int TRANSACTION_notifyBrightnessChange = 6;
        static final int TRANSACTION_notifyDisableAdfrOtiPwStatus = 26;
        static final int TRANSACTION_notifyLauncherEvent = 35;
        static final int TRANSACTION_notifyNitsChange = 5;
        static final int TRANSACTION_notifyPWMode = 25;
        static final int TRANSACTION_registerDirectorStateCallback = 49;
        static final int TRANSACTION_registerDisplayEventCallback = 39;
        static final int TRANSACTION_registerOplusPixelWorksCallback = 29;
        static final int TRANSACTION_registerSfEvent = 46;
        static final int TRANSACTION_screenStateChange = 4;
        static final int TRANSACTION_screenStateChangeWarning = 23;
        static final int TRANSACTION_setAppFrameRate = 34;
        static final int TRANSACTION_setDirectorStates = 48;
        static final int TRANSACTION_setDisplayFrameRateControl = 21;
        static final int TRANSACTION_setDynamicAppVsyncEnable = 37;
        static final int TRANSACTION_setExternalRefreshRateStatus = 1;
        static final int TRANSACTION_setFrameRate = 19;
        static final int TRANSACTION_setFrameRateTargetControl = 20;
        static final int TRANSACTION_setFrameRateTargetControlAsynchronous = 31;
        static final int TRANSACTION_setFrameRateWithToken = 53;
        static final int TRANSACTION_setGameLayerSpeedUpEnable = 43;
        static final int TRANSACTION_setIrisFunctionState = 33;
        static final int TRANSACTION_setLowFreqVideo = 11;
        static final int TRANSACTION_setOplusGameFeature = 44;
        static final int TRANSACTION_setOsyncTargetFps = 36;
        static final int TRANSACTION_setRefreshRatePolicy = 7;
        static final int TRANSACTION_setSinglePulseStatus = 41;
        static final int TRANSACTION_setSrState = 27;
        static final int TRANSACTION_setSystemFrameRateControl = 22;
        static final int TRANSACTION_setTgpaGameData = 15;
        static final int TRANSACTION_setVsyncConfig = 9;
        static final int TRANSACTION_unRegisterDisplayEventCallback = 40;
        static final int TRANSACTION_unRegisterOplusPixelWorksCallback = 30;
        static final int TRANSACTION_unRegisterSfEvent = 47;
        static final int TRANSACTION_unregisterDirectorStateCallback = 50;
        static final int TRANSACTION_updateAccelerationPkgName = 14;
        static final int TRANSACTION_updateDisplayModes = 2;

        public Stub() {
            attachInterface(this, IOPlusRefreshRate.DESCRIPTOR);
        }

        public static IOPlusRefreshRate asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOPlusRefreshRate.DESCRIPTOR);
            if (iin != null && (iin instanceof IOPlusRefreshRate)) {
                return (IOPlusRefreshRate) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "setExternalRefreshRateStatus";
                case 2:
                    return "updateDisplayModes";
                case 3:
                    return "findDisplayModeIdByPolicy";
                case 4:
                    return "screenStateChange";
                case 5:
                    return "notifyNitsChange";
                case 6:
                    return "notifyBrightnessChange";
                case 7:
                    return "setRefreshRatePolicy";
                case 8:
                    return "getRefreshRatePolicy";
                case 9:
                    return "setVsyncConfig";
                case 10:
                    return "getModeType";
                case 11:
                    return "setLowFreqVideo";
                case 12:
                    return "getPreferredFrameRate";
                case 13:
                    return "hasFlickerRisk";
                case 14:
                    return "updateAccelerationPkgName";
                case 15:
                    return "setTgpaGameData";
                case 16:
                    return "isGameAccelerationScene";
                case 17:
                    return "isWhiteListGame";
                case 18:
                    return "getList";
                case 19:
                    return "setFrameRate";
                case 20:
                    return "setFrameRateTargetControl";
                case 21:
                    return "setDisplayFrameRateControl";
                case 22:
                    return "setSystemFrameRateControl";
                case 23:
                    return "screenStateChangeWarning";
                case 24:
                    return "getFRTCInfo";
                case 25:
                    return "notifyPWMode";
                case 26:
                    return "notifyDisableAdfrOtiPwStatus";
                case 27:
                    return "setSrState";
                case 28:
                    return "getSrState";
                case 29:
                    return "registerOplusPixelWorksCallback";
                case 30:
                    return "unRegisterOplusPixelWorksCallback";
                case 31:
                    return "setFrameRateTargetControlAsynchronous";
                case 32:
                    return "getIrisCapability";
                case 33:
                    return "setIrisFunctionState";
                case 34:
                    return "setAppFrameRate";
                case 35:
                    return "notifyLauncherEvent";
                case 36:
                    return "setOsyncTargetFps";
                case 37:
                    return "setDynamicAppVsyncEnable";
                case 38:
                    return "getDisplayFeature";
                case 39:
                    return "registerDisplayEventCallback";
                case 40:
                    return "unRegisterDisplayEventCallback";
                case 41:
                    return "setSinglePulseStatus";
                case 42:
                    return "isInCVTBlackList";
                case 43:
                    return "setGameLayerSpeedUpEnable";
                case 44:
                    return "setOplusGameFeature";
                case 45:
                    return "inFRCWhiteList";
                case 46:
                    return "registerSfEvent";
                case 47:
                    return "unRegisterSfEvent";
                case 48:
                    return "setDirectorStates";
                case 49:
                    return "registerDirectorStateCallback";
                case 50:
                    return "unregisterDirectorStateCallback";
                case 51:
                    return "inSrWhiteList";
                case 52:
                    return "getAppLimitFpsCapability";
                case 53:
                    return "setFrameRateWithToken";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IOPlusRefreshRate.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOPlusRefreshRate.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    setExternalRefreshRateStatus(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    long _arg02 = data.readLong();
                    data.enforceNoDataAvail();
                    updateDisplayModes(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result = findDisplayModeIdByPolicy(_arg03, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    screenStateChange(_arg04, _arg12);
                    reply.writeNoException();
                    return true;
                case 5:
                    float _arg05 = data.readFloat();
                    data.enforceNoDataAvail();
                    notifyNitsChange(_arg05);
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    float _arg13 = data.readFloat();
                    data.enforceNoDataAvail();
                    notifyBrightnessChange(_arg06, _arg13);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    float _arg14 = data.readFloat();
                    int _arg22 = data.readInt();
                    boolean _arg3 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setRefreshRatePolicy(_arg07, _arg14, _arg22, _arg3);
                    reply.writeNoException();
                    return true;
                case 8:
                    float _arg08 = data.readFloat();
                    data.enforceNoDataAvail();
                    int _result2 = getRefreshRatePolicy(_arg08);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    float _arg15 = data.readFloat();
                    float _arg23 = data.readFloat();
                    String _arg32 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result3 = setVsyncConfig(_arg09, _arg15, _arg23, _arg32);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result4 = getModeType(_arg010);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 11:
                    boolean _arg011 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setLowFreqVideo(_arg011);
                    reply.writeNoException();
                    return true;
                case 12:
                    String _arg012 = data.readString();
                    String _arg16 = data.readString();
                    data.enforceNoDataAvail();
                    float _result5 = getPreferredFrameRate(_arg012, _arg16);
                    reply.writeNoException();
                    reply.writeFloat(_result5);
                    return true;
                case 13:
                    boolean _result6 = hasFlickerRisk();
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 14:
                    String _arg013 = data.readString();
                    int _arg17 = data.readInt();
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    updateAccelerationPkgName(_arg013, _arg17, _arg24);
                    reply.writeNoException();
                    return true;
                case 15:
                    Bundle _arg014 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    setTgpaGameData(_arg014);
                    reply.writeNoException();
                    return true;
                case 16:
                    boolean _result7 = isGameAccelerationScene();
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 17:
                    String _arg015 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result8 = isWhiteListGame(_arg015);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 18:
                    int _arg016 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result9 = getList(_arg016);
                    reply.writeNoException();
                    reply.writeStringList(_result9);
                    return true;
                case 19:
                    float _arg017 = data.readFloat();
                    String _arg18 = data.readString();
                    String _arg25 = data.readString();
                    int _arg33 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result10 = setFrameRate(_arg017, _arg18, _arg25, _arg33);
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 20:
                    float _arg018 = data.readFloat();
                    String _arg19 = data.readString();
                    boolean _arg26 = data.readBoolean();
                    String _arg34 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result11 = setFrameRateTargetControl(_arg018, _arg19, _arg26, _arg34);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 21:
                    float _arg019 = data.readFloat();
                    String _arg110 = data.readString();
                    int _arg27 = data.readInt();
                    int _arg35 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result12 = setDisplayFrameRateControl(_arg019, _arg110, _arg27, _arg35);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 22:
                    float _arg020 = data.readFloat();
                    String _arg111 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result13 = setSystemFrameRateControl(_arg020, _arg111);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 23:
                    int _arg021 = data.readInt();
                    int _arg112 = data.readInt();
                    data.enforceNoDataAvail();
                    screenStateChangeWarning(_arg021, _arg112);
                    reply.writeNoException();
                    return true;
                case 24:
                    String _arg022 = data.readString();
                    data.enforceNoDataAvail();
                    int _result14 = getFRTCInfo(_arg022);
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 25:
                    boolean _arg023 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyPWMode(_arg023);
                    reply.writeNoException();
                    return true;
                case 26:
                    int _arg024 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyDisableAdfrOtiPwStatus(_arg024);
                    reply.writeNoException();
                    return true;
                case 27:
                    String _arg025 = data.readString();
                    int _arg113 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result15 = setSrState(_arg025, _arg113);
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 28:
                    int _result16 = getSrState();
                    reply.writeNoException();
                    reply.writeInt(_result16);
                    return true;
                case 29:
                    IOPlusPixelWorksCallback _arg026 = IOPlusPixelWorksCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerOplusPixelWorksCallback(_arg026);
                    reply.writeNoException();
                    return true;
                case 30:
                    IOPlusPixelWorksCallback _arg027 = IOPlusPixelWorksCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unRegisterOplusPixelWorksCallback(_arg027);
                    reply.writeNoException();
                    return true;
                case 31:
                    float _arg028 = data.readFloat();
                    String _arg114 = data.readString();
                    boolean _arg28 = data.readBoolean();
                    String _arg36 = data.readString();
                    data.enforceNoDataAvail();
                    setFrameRateTargetControlAsynchronous(_arg028, _arg114, _arg28, _arg36);
                    return true;
                case 32:
                    String _arg029 = data.readString();
                    data.enforceNoDataAvail();
                    int _result17 = getIrisCapability(_arg029);
                    reply.writeNoException();
                    reply.writeInt(_result17);
                    return true;
                case 33:
                    String _arg030 = data.readString();
                    int _arg115 = data.readInt();
                    int _arg29 = data.readInt();
                    int _arg37 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result18 = setIrisFunctionState(_arg030, _arg115, _arg29, _arg37);
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 34:
                    int _arg031 = data.readInt();
                    String _arg116 = data.readString();
                    boolean _arg210 = data.readBoolean();
                    String _arg38 = data.readString();
                    data.enforceNoDataAvail();
                    setAppFrameRate(_arg031, _arg116, _arg210, _arg38);
                    reply.writeNoException();
                    return true;
                case 35:
                    int _arg032 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyLauncherEvent(_arg032);
                    reply.writeNoException();
                    return true;
                case 36:
                    int _arg033 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result19 = setOsyncTargetFps(_arg033);
                    reply.writeNoException();
                    reply.writeBoolean(_result19);
                    return true;
                case 37:
                    boolean _arg034 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setDynamicAppVsyncEnable(_arg034);
                    reply.writeNoException();
                    return true;
                case 38:
                    String _arg035 = data.readString();
                    data.enforceNoDataAvail();
                    int _result20 = getDisplayFeature(_arg035);
                    reply.writeNoException();
                    reply.writeInt(_result20);
                    return true;
                case 39:
                    IDisplayEventCallback _arg036 = IDisplayEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerDisplayEventCallback(_arg036);
                    reply.writeNoException();
                    return true;
                case 40:
                    IDisplayEventCallback _arg037 = IDisplayEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unRegisterDisplayEventCallback(_arg037);
                    reply.writeNoException();
                    return true;
                case 41:
                    int _arg038 = data.readInt();
                    data.enforceNoDataAvail();
                    setSinglePulseStatus(_arg038);
                    reply.writeNoException();
                    return true;
                case 42:
                    String _arg039 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result21 = isInCVTBlackList(_arg039);
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case 43:
                    boolean _arg040 = data.readBoolean();
                    String _arg117 = data.readString();
                    int _arg211 = data.readInt();
                    data.enforceNoDataAvail();
                    setGameLayerSpeedUpEnable(_arg040, _arg117, _arg211);
                    reply.writeNoException();
                    return true;
                case 44:
                    String _arg041 = data.readString();
                    int _arg118 = data.readInt();
                    int _arg212 = data.readInt();
                    int _arg39 = data.readInt();
                    int _arg4 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result22 = setOplusGameFeature(_arg041, _arg118, _arg212, _arg39, _arg4);
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    return true;
                case 45:
                    String _arg042 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result23 = inFRCWhiteList(_arg042);
                    reply.writeNoException();
                    reply.writeBoolean(_result23);
                    return true;
                case 46:
                    IOPlusInfoMonitorListener _arg043 = IOPlusInfoMonitorListener.Stub.asInterface(data.readStrongBinder());
                    int _arg119 = data.readInt();
                    String _arg213 = data.readString();
                    data.enforceNoDataAvail();
                    registerSfEvent(_arg043, _arg119, _arg213);
                    reply.writeNoException();
                    return true;
                case 47:
                    IOPlusInfoMonitorListener _arg044 = IOPlusInfoMonitorListener.Stub.asInterface(data.readStrongBinder());
                    int _arg120 = data.readInt();
                    String _arg214 = data.readString();
                    data.enforceNoDataAvail();
                    unRegisterSfEvent(_arg044, _arg120, _arg214);
                    reply.writeNoException();
                    return true;
                case 48:
                    int _arg045 = data.readInt();
                    int _arg121 = data.readInt();
                    data.enforceNoDataAvail();
                    setDirectorStates(_arg045, _arg121);
                    reply.writeNoException();
                    return true;
                case 49:
                    IOPlusDirectorStateCallback _arg046 = IOPlusDirectorStateCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerDirectorStateCallback(_arg046);
                    reply.writeNoException();
                    return true;
                case 50:
                    IOPlusDirectorStateCallback _arg047 = IOPlusDirectorStateCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterDirectorStateCallback(_arg047);
                    reply.writeNoException();
                    return true;
                case 51:
                    String _arg048 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result24 = inSrWhiteList(_arg048);
                    reply.writeNoException();
                    reply.writeBoolean(_result24);
                    return true;
                case 52:
                    boolean _result25 = getAppLimitFpsCapability();
                    reply.writeNoException();
                    reply.writeBoolean(_result25);
                    return true;
                case 53:
                    float _arg049 = data.readFloat();
                    String _arg122 = data.readString();
                    String _arg215 = data.readString();
                    int _arg310 = data.readInt();
                    IBinder _arg42 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result26 = setFrameRateWithToken(_arg049, _arg122, _arg215, _arg310, _arg42);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        private static class Proxy implements IOPlusRefreshRate {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOPlusRefreshRate.DESCRIPTOR;
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void setExternalRefreshRateStatus(int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(status);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void updateDisplayModes(long physicalDisplayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeLong(physicalDisplayId);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public int findDisplayModeIdByPolicy(int policy, int displayId, int baseModeId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(policy);
                    _data.writeInt(displayId);
                    _data.writeInt(baseModeId);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void screenStateChange(int displayId, int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(state);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void notifyNitsChange(float nits) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeFloat(nits);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void notifyBrightnessChange(int displayId, float brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeFloat(brightness);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void setRefreshRatePolicy(int displayId, float rate, int policy, boolean statusOn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeFloat(rate);
                    _data.writeInt(policy);
                    _data.writeBoolean(statusOn);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public int getRefreshRatePolicy(float rate) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeFloat(rate);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean setVsyncConfig(int status, float appOffset, float sfOffset, String identity) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(status);
                    _data.writeFloat(appOffset);
                    _data.writeFloat(sfOffset);
                    _data.writeString(identity);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public int getModeType(int modeId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(modeId);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void setLowFreqVideo(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public float getPreferredFrameRate(String pkgName, String winName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeString(winName);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean hasFlickerRisk() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void updateAccelerationPkgName(String pkgName, int targetFps, int currentFps) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(targetFps);
                    _data.writeInt(currentFps);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void setTgpaGameData(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean isGameAccelerationScene() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean isWhiteListGame(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public List<String> getList(int listType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(listType);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean setFrameRate(float frameRate, String windowTile, String pkgName, int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeFloat(frameRate);
                    _data.writeString(windowTile);
                    _data.writeString(pkgName);
                    _data.writeInt(pid);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean setFrameRateTargetControl(float frameRate, String pkgName, boolean strictMode, String keyDescription) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeFloat(frameRate);
                    _data.writeString(pkgName);
                    _data.writeBoolean(strictMode);
                    _data.writeString(keyDescription);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean setDisplayFrameRateControl(float frameRate, String displayName, int layerStack, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeFloat(frameRate);
                    _data.writeString(displayName);
                    _data.writeInt(layerStack);
                    _data.writeInt(flags);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean setSystemFrameRateControl(float frameRate, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeFloat(frameRate);
                    _data.writeString(pkgName);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void screenStateChangeWarning(int displayId, int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(state);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public int getFRTCInfo(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void notifyPWMode(boolean mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeBoolean(mode);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void notifyDisableAdfrOtiPwStatus(int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(status);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public int setSrState(String pkgname, int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeString(pkgname);
                    _data.writeInt(state);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public int getSrState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void registerOplusPixelWorksCallback(IOPlusPixelWorksCallback Callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeStrongInterface(Callback);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void unRegisterOplusPixelWorksCallback(IOPlusPixelWorksCallback Callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeStrongInterface(Callback);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void setFrameRateTargetControlAsynchronous(float frameRate, String pkgName, boolean strictMode, String keyDescription) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeFloat(frameRate);
                    _data.writeString(pkgName);
                    _data.writeBoolean(strictMode);
                    _data.writeString(keyDescription);
                    this.mRemote.transact(31, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public int getIrisCapability(String pkgname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeString(pkgname);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public int setIrisFunctionState(String pkgname, int functionType, int state, int rate) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeString(pkgname);
                    _data.writeInt(functionType);
                    _data.writeInt(state);
                    _data.writeInt(rate);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void setAppFrameRate(int frameRate, String pkgName, boolean strictMode, String keyDescription) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(frameRate);
                    _data.writeString(pkgName);
                    _data.writeBoolean(strictMode);
                    _data.writeString(keyDescription);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void notifyLauncherEvent(int event) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(event);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean setOsyncTargetFps(int fps) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(fps);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void setDynamicAppVsyncEnable(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public int getDisplayFeature(String pkgname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeString(pkgname);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void registerDisplayEventCallback(IDisplayEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void unRegisterDisplayEventCallback(IDisplayEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void setSinglePulseStatus(int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(status);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean isInCVTBlackList(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void setGameLayerSpeedUpEnable(boolean enable, String pkgName, int proportion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    _data.writeString(pkgName);
                    _data.writeInt(proportion);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public int setOplusGameFeature(String pkgname, int functionType, int state, int baseRate, int targetRate) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeString(pkgname);
                    _data.writeInt(functionType);
                    _data.writeInt(state);
                    _data.writeInt(baseRate);
                    _data.writeInt(targetRate);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean inFRCWhiteList(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void registerSfEvent(IOPlusInfoMonitorListener listener, int type, String message) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(type);
                    _data.writeString(message);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void unRegisterSfEvent(IOPlusInfoMonitorListener listener, int type, String message) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeInt(type);
                    _data.writeString(message);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void setDirectorStates(int flag, int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeInt(flag);
                    _data.writeInt(state);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void registerDirectorStateCallback(IOPlusDirectorStateCallback Callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeStrongInterface(Callback);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public void unregisterDirectorStateCallback(IOPlusDirectorStateCallback Callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeStrongInterface(Callback);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean inSrWhiteList(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean getAppLimitFpsCapability() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusRefreshRate
            public boolean setFrameRateWithToken(float frameRate, String windowTile, String pkgName, int pid, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusRefreshRate.DESCRIPTOR);
                    _data.writeFloat(frameRate);
                    _data.writeString(windowTile);
                    _data.writeString(pkgName);
                    _data.writeInt(pid);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 52;
        }
    }
}
