package android.hardware.input;

import android.app.ActivityThread;
import android.hardware.input.IInputDeviceBatteryListener;
import android.hardware.input.IInputDevicesChangedListener;
import android.hardware.input.IInputSensorEventListener;
import android.hardware.input.IKeyboardBacklightListener;
import android.hardware.input.IStickyModifierStateListener;
import android.hardware.input.ITabletModeChangedListener;
import android.hardware.lights.Light;
import android.hardware.lights.LightState;
import android.os.Binder;
import android.os.CombinedVibration;
import android.os.IBinder;
import android.os.IInterface;
import android.os.IVibratorStateListener;
import android.os.Parcel;
import android.os.PermissionEnforcer;
import android.os.RemoteException;
import android.os.VibrationEffect;
import android.view.InputDevice;
import android.view.InputEvent;
import android.view.InputMonitor;
import android.view.KeyCharacterMap;
import android.view.PointerIcon;
import android.view.VerifiedInputEvent;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodSubtype;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface IInputManager extends IInterface {
    void addPortAssociation(String str, int i) throws RemoteException;

    void addUniqueIdAssociationByDescriptor(String str, String str2) throws RemoteException;

    void addUniqueIdAssociationByPort(String str, String str2) throws RemoteException;

    void cancelCurrentTouch() throws RemoteException;

    void cancelVibrate(int i, IBinder iBinder) throws RemoteException;

    void clearAllModifierKeyRemappings() throws RemoteException;

    void closeLightSession(int i, IBinder iBinder) throws RemoteException;

    void disableInputDevice(int i) throws RemoteException;

    void disableSensor(int i, int i2) throws RemoteException;

    void enableInputDevice(int i) throws RemoteException;

    boolean enableSensor(int i, int i2, int i3, int i4) throws RemoteException;

    boolean flushSensor(int i, int i2) throws RemoteException;

    IInputDeviceBatteryState getBatteryState(int i) throws RemoteException;

    HostUsiVersion getHostUsiVersionFromDisplayConfig(int i) throws RemoteException;

    InputDevice getInputDevice(int i) throws RemoteException;

    String getInputDeviceBluetoothAddress(int i) throws RemoteException;

    int[] getInputDeviceIds() throws RemoteException;

    KeyCharacterMap getKeyCharacterMap(String str) throws RemoteException;

    int getKeyCodeForKeyLocation(int i, int i2) throws RemoteException;

    KeyboardLayout getKeyboardLayout(String str) throws RemoteException;

    KeyboardLayoutSelectionResult getKeyboardLayoutForInputDevice(InputDeviceIdentifier inputDeviceIdentifier, int i, InputMethodInfo inputMethodInfo, InputMethodSubtype inputMethodSubtype) throws RemoteException;

    KeyboardLayout[] getKeyboardLayoutListForInputDevice(InputDeviceIdentifier inputDeviceIdentifier, int i, InputMethodInfo inputMethodInfo, InputMethodSubtype inputMethodSubtype) throws RemoteException;

    KeyboardLayout[] getKeyboardLayouts() throws RemoteException;

    LightState getLightState(int i, int i2) throws RemoteException;

    List<Light> getLights(int i) throws RemoteException;

    Map getModifierKeyRemapping() throws RemoteException;

    int getMousePointerSpeed() throws RemoteException;

    InputSensorInfo[] getSensorList(int i) throws RemoteException;

    TouchCalibration getTouchCalibrationForInputDevice(String str, int i) throws RemoteException;

    String getVelocityTrackerStrategy() throws RemoteException;

    int[] getVibratorIds(int i) throws RemoteException;

    boolean hasKeys(int i, int i2, int[] iArr, boolean[] zArr) throws RemoteException;

    boolean injectInputEvent(InputEvent inputEvent, int i) throws RemoteException;

    boolean injectInputEventToTarget(InputEvent inputEvent, int i, int i2) throws RemoteException;

    int isInTabletMode() throws RemoteException;

    int isMicMuted() throws RemoteException;

    boolean isVibrating(int i) throws RemoteException;

    InputMonitor monitorGestureInput(IBinder iBinder, String str, int i) throws RemoteException;

    void openLightSession(int i, String str, IBinder iBinder) throws RemoteException;

    void pilferPointers(IBinder iBinder) throws RemoteException;

    void registerBatteryListener(int i, IInputDeviceBatteryListener iInputDeviceBatteryListener) throws RemoteException;

    void registerInputDevicesChangedListener(IInputDevicesChangedListener iInputDevicesChangedListener) throws RemoteException;

    void registerKeyboardBacklightListener(IKeyboardBacklightListener iKeyboardBacklightListener) throws RemoteException;

    boolean registerSensorListener(IInputSensorEventListener iInputSensorEventListener) throws RemoteException;

    void registerStickyModifierStateListener(IStickyModifierStateListener iStickyModifierStateListener) throws RemoteException;

    void registerTabletModeChangedListener(ITabletModeChangedListener iTabletModeChangedListener) throws RemoteException;

    boolean registerVibratorStateListener(int i, IVibratorStateListener iVibratorStateListener) throws RemoteException;

    void remapModifierKey(int i, int i2) throws RemoteException;

    void removePortAssociation(String str) throws RemoteException;

    void removeUniqueIdAssociationByDescriptor(String str) throws RemoteException;

    void removeUniqueIdAssociationByPort(String str) throws RemoteException;

    void requestPointerCapture(IBinder iBinder, boolean z) throws RemoteException;

    void setKeyboardLayoutForInputDevice(InputDeviceIdentifier inputDeviceIdentifier, int i, InputMethodInfo inputMethodInfo, InputMethodSubtype inputMethodSubtype, String str) throws RemoteException;

    void setLightStates(int i, int[] iArr, LightState[] lightStateArr, IBinder iBinder) throws RemoteException;

    boolean setPointerIcon(PointerIcon pointerIcon, int i, int i2, int i3, IBinder iBinder) throws RemoteException;

    void setTouchCalibrationForInputDevice(String str, int i, TouchCalibration touchCalibration) throws RemoteException;

    void tryPointerSpeed(int i) throws RemoteException;

    void unregisterBatteryListener(int i, IInputDeviceBatteryListener iInputDeviceBatteryListener) throws RemoteException;

    void unregisterKeyboardBacklightListener(IKeyboardBacklightListener iKeyboardBacklightListener) throws RemoteException;

    void unregisterSensorListener(IInputSensorEventListener iInputSensorEventListener) throws RemoteException;

    void unregisterStickyModifierStateListener(IStickyModifierStateListener iStickyModifierStateListener) throws RemoteException;

    boolean unregisterVibratorStateListener(int i, IVibratorStateListener iVibratorStateListener) throws RemoteException;

    VerifiedInputEvent verifyInputEvent(InputEvent inputEvent) throws RemoteException;

    void vibrate(int i, VibrationEffect vibrationEffect, IBinder iBinder) throws RemoteException;

    void vibrateCombined(int i, CombinedVibration combinedVibration, IBinder iBinder) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static class Default implements IInputManager {
        @Override // android.hardware.input.IInputManager
        public String getVelocityTrackerStrategy() throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public InputDevice getInputDevice(int deviceId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public int[] getInputDeviceIds() throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public void enableInputDevice(int deviceId) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void disableInputDevice(int deviceId) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public boolean hasKeys(int deviceId, int sourceMask, int[] keyCodes, boolean[] keyExists) throws RemoteException {
            return false;
        }

        @Override // android.hardware.input.IInputManager
        public int getKeyCodeForKeyLocation(int deviceId, int locationKeyCode) throws RemoteException {
            return 0;
        }

        @Override // android.hardware.input.IInputManager
        public KeyCharacterMap getKeyCharacterMap(String layoutDescriptor) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public int getMousePointerSpeed() throws RemoteException {
            return 0;
        }

        @Override // android.hardware.input.IInputManager
        public void tryPointerSpeed(int speed) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public boolean injectInputEvent(InputEvent ev, int mode) throws RemoteException {
            return false;
        }

        @Override // android.hardware.input.IInputManager
        public boolean injectInputEventToTarget(InputEvent ev, int mode, int targetUid) throws RemoteException {
            return false;
        }

        @Override // android.hardware.input.IInputManager
        public VerifiedInputEvent verifyInputEvent(InputEvent ev) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public TouchCalibration getTouchCalibrationForInputDevice(String inputDeviceDescriptor, int rotation) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public void setTouchCalibrationForInputDevice(String inputDeviceDescriptor, int rotation, TouchCalibration calibration) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public KeyboardLayout[] getKeyboardLayouts() throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public KeyboardLayout getKeyboardLayout(String keyboardLayoutDescriptor) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public KeyboardLayoutSelectionResult getKeyboardLayoutForInputDevice(InputDeviceIdentifier identifier, int userId, InputMethodInfo imeInfo, InputMethodSubtype imeSubtype) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public void setKeyboardLayoutForInputDevice(InputDeviceIdentifier identifier, int userId, InputMethodInfo imeInfo, InputMethodSubtype imeSubtype, String keyboardLayoutDescriptor) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public KeyboardLayout[] getKeyboardLayoutListForInputDevice(InputDeviceIdentifier identifier, int userId, InputMethodInfo imeInfo, InputMethodSubtype imeSubtype) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public void remapModifierKey(int fromKey, int toKey) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void clearAllModifierKeyRemappings() throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public Map getModifierKeyRemapping() throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public void registerInputDevicesChangedListener(IInputDevicesChangedListener listener) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public int isInTabletMode() throws RemoteException {
            return 0;
        }

        @Override // android.hardware.input.IInputManager
        public void registerTabletModeChangedListener(ITabletModeChangedListener listener) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public int isMicMuted() throws RemoteException {
            return 0;
        }

        @Override // android.hardware.input.IInputManager
        public void vibrate(int deviceId, VibrationEffect effect, IBinder token) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void vibrateCombined(int deviceId, CombinedVibration vibration, IBinder token) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void cancelVibrate(int deviceId, IBinder token) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public int[] getVibratorIds(int deviceId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public boolean isVibrating(int deviceId) throws RemoteException {
            return false;
        }

        @Override // android.hardware.input.IInputManager
        public boolean registerVibratorStateListener(int deviceId, IVibratorStateListener listener) throws RemoteException {
            return false;
        }

        @Override // android.hardware.input.IInputManager
        public boolean unregisterVibratorStateListener(int deviceId, IVibratorStateListener listener) throws RemoteException {
            return false;
        }

        @Override // android.hardware.input.IInputManager
        public IInputDeviceBatteryState getBatteryState(int deviceId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public boolean setPointerIcon(PointerIcon icon, int displayId, int deviceId, int pointerId, IBinder inputToken) throws RemoteException {
            return false;
        }

        @Override // android.hardware.input.IInputManager
        public void requestPointerCapture(IBinder inputChannelToken, boolean enabled) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public InputMonitor monitorGestureInput(IBinder token, String name, int displayId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public void addPortAssociation(String inputPort, int displayPort) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void removePortAssociation(String inputPort) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void addUniqueIdAssociationByDescriptor(String inputDeviceDescriptor, String displayUniqueId) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void removeUniqueIdAssociationByDescriptor(String inputDeviceDescriptor) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void addUniqueIdAssociationByPort(String inputPort, String displayUniqueId) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void removeUniqueIdAssociationByPort(String inputPort) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public InputSensorInfo[] getSensorList(int deviceId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public boolean registerSensorListener(IInputSensorEventListener listener) throws RemoteException {
            return false;
        }

        @Override // android.hardware.input.IInputManager
        public void unregisterSensorListener(IInputSensorEventListener listener) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public boolean enableSensor(int deviceId, int sensorType, int samplingPeriodUs, int maxBatchReportLatencyUs) throws RemoteException {
            return false;
        }

        @Override // android.hardware.input.IInputManager
        public void disableSensor(int deviceId, int sensorType) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public boolean flushSensor(int deviceId, int sensorType) throws RemoteException {
            return false;
        }

        @Override // android.hardware.input.IInputManager
        public List<Light> getLights(int deviceId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public LightState getLightState(int deviceId, int lightId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public void setLightStates(int deviceId, int[] lightIds, LightState[] states, IBinder token) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void openLightSession(int deviceId, String opPkg, IBinder token) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void closeLightSession(int deviceId, IBinder token) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void cancelCurrentTouch() throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void registerBatteryListener(int deviceId, IInputDeviceBatteryListener listener) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void unregisterBatteryListener(int deviceId, IInputDeviceBatteryListener listener) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public String getInputDeviceBluetoothAddress(int deviceId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public void pilferPointers(IBinder inputChannelToken) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void registerKeyboardBacklightListener(IKeyboardBacklightListener listener) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void unregisterKeyboardBacklightListener(IKeyboardBacklightListener listener) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public HostUsiVersion getHostUsiVersionFromDisplayConfig(int displayId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.input.IInputManager
        public void registerStickyModifierStateListener(IStickyModifierStateListener listener) throws RemoteException {
        }

        @Override // android.hardware.input.IInputManager
        public void unregisterStickyModifierStateListener(IStickyModifierStateListener listener) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class Stub extends Binder implements IInputManager {
        public static final String DESCRIPTOR = "android.hardware.input.IInputManager";
        static final int TRANSACTION_addPortAssociation = 39;
        static final int TRANSACTION_addUniqueIdAssociationByDescriptor = 41;
        static final int TRANSACTION_addUniqueIdAssociationByPort = 43;
        static final int TRANSACTION_cancelCurrentTouch = 56;
        static final int TRANSACTION_cancelVibrate = 30;
        static final int TRANSACTION_clearAllModifierKeyRemappings = 22;
        static final int TRANSACTION_closeLightSession = 55;
        static final int TRANSACTION_disableInputDevice = 5;
        static final int TRANSACTION_disableSensor = 49;
        static final int TRANSACTION_enableInputDevice = 4;
        static final int TRANSACTION_enableSensor = 48;
        static final int TRANSACTION_flushSensor = 50;
        static final int TRANSACTION_getBatteryState = 35;
        static final int TRANSACTION_getHostUsiVersionFromDisplayConfig = 63;
        static final int TRANSACTION_getInputDevice = 2;
        static final int TRANSACTION_getInputDeviceBluetoothAddress = 59;
        static final int TRANSACTION_getInputDeviceIds = 3;
        static final int TRANSACTION_getKeyCharacterMap = 8;
        static final int TRANSACTION_getKeyCodeForKeyLocation = 7;
        static final int TRANSACTION_getKeyboardLayout = 17;
        static final int TRANSACTION_getKeyboardLayoutForInputDevice = 18;
        static final int TRANSACTION_getKeyboardLayoutListForInputDevice = 20;
        static final int TRANSACTION_getKeyboardLayouts = 16;
        static final int TRANSACTION_getLightState = 52;
        static final int TRANSACTION_getLights = 51;
        static final int TRANSACTION_getModifierKeyRemapping = 23;
        static final int TRANSACTION_getMousePointerSpeed = 9;
        static final int TRANSACTION_getSensorList = 45;
        static final int TRANSACTION_getTouchCalibrationForInputDevice = 14;
        static final int TRANSACTION_getVelocityTrackerStrategy = 1;
        static final int TRANSACTION_getVibratorIds = 31;
        static final int TRANSACTION_hasKeys = 6;
        static final int TRANSACTION_injectInputEvent = 11;
        static final int TRANSACTION_injectInputEventToTarget = 12;
        static final int TRANSACTION_isInTabletMode = 25;
        static final int TRANSACTION_isMicMuted = 27;
        static final int TRANSACTION_isVibrating = 32;
        static final int TRANSACTION_monitorGestureInput = 38;
        static final int TRANSACTION_openLightSession = 54;
        static final int TRANSACTION_pilferPointers = 60;
        static final int TRANSACTION_registerBatteryListener = 57;
        static final int TRANSACTION_registerInputDevicesChangedListener = 24;
        static final int TRANSACTION_registerKeyboardBacklightListener = 61;
        static final int TRANSACTION_registerSensorListener = 46;
        static final int TRANSACTION_registerStickyModifierStateListener = 64;
        static final int TRANSACTION_registerTabletModeChangedListener = 26;
        static final int TRANSACTION_registerVibratorStateListener = 33;
        static final int TRANSACTION_remapModifierKey = 21;
        static final int TRANSACTION_removePortAssociation = 40;
        static final int TRANSACTION_removeUniqueIdAssociationByDescriptor = 42;
        static final int TRANSACTION_removeUniqueIdAssociationByPort = 44;
        static final int TRANSACTION_requestPointerCapture = 37;
        static final int TRANSACTION_setKeyboardLayoutForInputDevice = 19;
        static final int TRANSACTION_setLightStates = 53;
        static final int TRANSACTION_setPointerIcon = 36;
        static final int TRANSACTION_setTouchCalibrationForInputDevice = 15;
        static final int TRANSACTION_tryPointerSpeed = 10;
        static final int TRANSACTION_unregisterBatteryListener = 58;
        static final int TRANSACTION_unregisterKeyboardBacklightListener = 62;
        static final int TRANSACTION_unregisterSensorListener = 47;
        static final int TRANSACTION_unregisterStickyModifierStateListener = 65;
        static final int TRANSACTION_unregisterVibratorStateListener = 34;
        static final int TRANSACTION_verifyInputEvent = 13;
        static final int TRANSACTION_vibrate = 28;
        static final int TRANSACTION_vibrateCombined = 29;
        private final PermissionEnforcer mEnforcer;

        public Stub(PermissionEnforcer enforcer) {
            attachInterface(this, DESCRIPTOR);
            if (enforcer == null) {
                throw new IllegalArgumentException("enforcer cannot be null");
            }
            this.mEnforcer = enforcer;
        }

        @Deprecated
        public Stub() {
            this(PermissionEnforcer.fromContext(ActivityThread.currentActivityThread().getSystemContext()));
        }

        public static IInputManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IInputManager)) {
                return (IInputManager) iin;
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
                    return "getVelocityTrackerStrategy";
                case 2:
                    return "getInputDevice";
                case 3:
                    return "getInputDeviceIds";
                case 4:
                    return "enableInputDevice";
                case 5:
                    return "disableInputDevice";
                case 6:
                    return "hasKeys";
                case 7:
                    return "getKeyCodeForKeyLocation";
                case 8:
                    return "getKeyCharacterMap";
                case 9:
                    return "getMousePointerSpeed";
                case 10:
                    return "tryPointerSpeed";
                case 11:
                    return "injectInputEvent";
                case 12:
                    return "injectInputEventToTarget";
                case 13:
                    return "verifyInputEvent";
                case 14:
                    return "getTouchCalibrationForInputDevice";
                case 15:
                    return "setTouchCalibrationForInputDevice";
                case 16:
                    return "getKeyboardLayouts";
                case 17:
                    return "getKeyboardLayout";
                case 18:
                    return "getKeyboardLayoutForInputDevice";
                case 19:
                    return "setKeyboardLayoutForInputDevice";
                case 20:
                    return "getKeyboardLayoutListForInputDevice";
                case 21:
                    return "remapModifierKey";
                case 22:
                    return "clearAllModifierKeyRemappings";
                case 23:
                    return "getModifierKeyRemapping";
                case 24:
                    return "registerInputDevicesChangedListener";
                case 25:
                    return "isInTabletMode";
                case 26:
                    return "registerTabletModeChangedListener";
                case 27:
                    return "isMicMuted";
                case 28:
                    return "vibrate";
                case 29:
                    return "vibrateCombined";
                case 30:
                    return "cancelVibrate";
                case 31:
                    return "getVibratorIds";
                case 32:
                    return "isVibrating";
                case 33:
                    return "registerVibratorStateListener";
                case 34:
                    return "unregisterVibratorStateListener";
                case 35:
                    return "getBatteryState";
                case 36:
                    return "setPointerIcon";
                case 37:
                    return "requestPointerCapture";
                case 38:
                    return "monitorGestureInput";
                case 39:
                    return "addPortAssociation";
                case 40:
                    return "removePortAssociation";
                case 41:
                    return "addUniqueIdAssociationByDescriptor";
                case 42:
                    return "removeUniqueIdAssociationByDescriptor";
                case 43:
                    return "addUniqueIdAssociationByPort";
                case 44:
                    return "removeUniqueIdAssociationByPort";
                case 45:
                    return "getSensorList";
                case 46:
                    return "registerSensorListener";
                case 47:
                    return "unregisterSensorListener";
                case 48:
                    return "enableSensor";
                case 49:
                    return "disableSensor";
                case 50:
                    return "flushSensor";
                case 51:
                    return "getLights";
                case 52:
                    return "getLightState";
                case 53:
                    return "setLightStates";
                case 54:
                    return "openLightSession";
                case 55:
                    return "closeLightSession";
                case 56:
                    return "cancelCurrentTouch";
                case 57:
                    return "registerBatteryListener";
                case 58:
                    return "unregisterBatteryListener";
                case 59:
                    return "getInputDeviceBluetoothAddress";
                case 60:
                    return "pilferPointers";
                case 61:
                    return "registerKeyboardBacklightListener";
                case 62:
                    return "unregisterKeyboardBacklightListener";
                case 63:
                    return "getHostUsiVersionFromDisplayConfig";
                case 64:
                    return "registerStickyModifierStateListener";
                case 65:
                    return "unregisterStickyModifierStateListener";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            boolean[] _arg3;
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _result = getVelocityTrackerStrategy();
                    reply.writeNoException();
                    reply.writeString(_result);
                    return true;
                case 2:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    InputDevice _result2 = getInputDevice(_arg0);
                    reply.writeNoException();
                    reply.writeTypedObject(_result2, 1);
                    return true;
                case 3:
                    int[] _result3 = getInputDeviceIds();
                    reply.writeNoException();
                    reply.writeIntArray(_result3);
                    return true;
                case 4:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    enableInputDevice(_arg02);
                    reply.writeNoException();
                    return true;
                case 5:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    disableInputDevice(_arg03);
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg04 = data.readInt();
                    int _arg1 = data.readInt();
                    int[] _arg2 = data.createIntArray();
                    int _arg3_length = data.readInt();
                    if (_arg3_length < 0) {
                        _arg3 = null;
                    } else {
                        _arg3 = new boolean[_arg3_length];
                    }
                    data.enforceNoDataAvail();
                    boolean _result4 = hasKeys(_arg04, _arg1, _arg2, _arg3);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    reply.writeBooleanArray(_arg3);
                    return true;
                case 7:
                    int _arg05 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result5 = getKeyCodeForKeyLocation(_arg05, _arg12);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 8:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    KeyCharacterMap _result6 = getKeyCharacterMap(_arg06);
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 9:
                    int _result7 = getMousePointerSpeed();
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 10:
                    int _arg07 = data.readInt();
                    data.enforceNoDataAvail();
                    tryPointerSpeed(_arg07);
                    reply.writeNoException();
                    return true;
                case 11:
                    InputEvent _arg08 = (InputEvent) data.readTypedObject(InputEvent.CREATOR);
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result8 = injectInputEvent(_arg08, _arg13);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 12:
                    InputEvent _arg09 = (InputEvent) data.readTypedObject(InputEvent.CREATOR);
                    int _arg14 = data.readInt();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result9 = injectInputEventToTarget(_arg09, _arg14, _arg22);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 13:
                    InputEvent _arg010 = (InputEvent) data.readTypedObject(InputEvent.CREATOR);
                    data.enforceNoDataAvail();
                    VerifiedInputEvent _result10 = verifyInputEvent(_arg010);
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 14:
                    String _arg011 = data.readString();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    TouchCalibration _result11 = getTouchCalibrationForInputDevice(_arg011, _arg15);
                    reply.writeNoException();
                    reply.writeTypedObject(_result11, 1);
                    return true;
                case 15:
                    String _arg012 = data.readString();
                    int _arg16 = data.readInt();
                    TouchCalibration _arg23 = (TouchCalibration) data.readTypedObject(TouchCalibration.CREATOR);
                    data.enforceNoDataAvail();
                    setTouchCalibrationForInputDevice(_arg012, _arg16, _arg23);
                    reply.writeNoException();
                    return true;
                case 16:
                    KeyboardLayout[] _result12 = getKeyboardLayouts();
                    reply.writeNoException();
                    reply.writeTypedArray(_result12, 1);
                    return true;
                case 17:
                    String _arg013 = data.readString();
                    data.enforceNoDataAvail();
                    KeyboardLayout _result13 = getKeyboardLayout(_arg013);
                    reply.writeNoException();
                    reply.writeTypedObject(_result13, 1);
                    return true;
                case 18:
                    InputDeviceIdentifier _arg014 = (InputDeviceIdentifier) data.readTypedObject(InputDeviceIdentifier.CREATOR);
                    int _arg17 = data.readInt();
                    InputMethodInfo _arg24 = (InputMethodInfo) data.readTypedObject(InputMethodInfo.CREATOR);
                    InputMethodSubtype _arg32 = (InputMethodSubtype) data.readTypedObject(InputMethodSubtype.CREATOR);
                    data.enforceNoDataAvail();
                    KeyboardLayoutSelectionResult _result14 = getKeyboardLayoutForInputDevice(_arg014, _arg17, _arg24, _arg32);
                    reply.writeNoException();
                    reply.writeTypedObject(_result14, 1);
                    return true;
                case 19:
                    InputDeviceIdentifier _arg015 = (InputDeviceIdentifier) data.readTypedObject(InputDeviceIdentifier.CREATOR);
                    int _arg18 = data.readInt();
                    InputMethodInfo _arg25 = (InputMethodInfo) data.readTypedObject(InputMethodInfo.CREATOR);
                    InputMethodSubtype _arg33 = (InputMethodSubtype) data.readTypedObject(InputMethodSubtype.CREATOR);
                    String _arg4 = data.readString();
                    data.enforceNoDataAvail();
                    setKeyboardLayoutForInputDevice(_arg015, _arg18, _arg25, _arg33, _arg4);
                    reply.writeNoException();
                    return true;
                case 20:
                    InputDeviceIdentifier _arg016 = (InputDeviceIdentifier) data.readTypedObject(InputDeviceIdentifier.CREATOR);
                    int _arg19 = data.readInt();
                    InputMethodInfo _arg26 = (InputMethodInfo) data.readTypedObject(InputMethodInfo.CREATOR);
                    InputMethodSubtype _arg34 = (InputMethodSubtype) data.readTypedObject(InputMethodSubtype.CREATOR);
                    data.enforceNoDataAvail();
                    KeyboardLayout[] _result15 = getKeyboardLayoutListForInputDevice(_arg016, _arg19, _arg26, _arg34);
                    reply.writeNoException();
                    reply.writeTypedArray(_result15, 1);
                    return true;
                case 21:
                    int _arg017 = data.readInt();
                    int _arg110 = data.readInt();
                    data.enforceNoDataAvail();
                    remapModifierKey(_arg017, _arg110);
                    reply.writeNoException();
                    return true;
                case 22:
                    clearAllModifierKeyRemappings();
                    reply.writeNoException();
                    return true;
                case 23:
                    Map _result16 = getModifierKeyRemapping();
                    reply.writeNoException();
                    reply.writeMap(_result16);
                    return true;
                case 24:
                    IInputDevicesChangedListener _arg018 = IInputDevicesChangedListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerInputDevicesChangedListener(_arg018);
                    reply.writeNoException();
                    return true;
                case 25:
                    int _result17 = isInTabletMode();
                    reply.writeNoException();
                    reply.writeInt(_result17);
                    return true;
                case 26:
                    ITabletModeChangedListener _arg019 = ITabletModeChangedListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerTabletModeChangedListener(_arg019);
                    reply.writeNoException();
                    return true;
                case 27:
                    int _result18 = isMicMuted();
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 28:
                    int _arg020 = data.readInt();
                    VibrationEffect _arg111 = (VibrationEffect) data.readTypedObject(VibrationEffect.CREATOR);
                    IBinder _arg27 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    vibrate(_arg020, _arg111, _arg27);
                    reply.writeNoException();
                    return true;
                case 29:
                    int _arg021 = data.readInt();
                    CombinedVibration _arg112 = (CombinedVibration) data.readTypedObject(CombinedVibration.CREATOR);
                    IBinder _arg28 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    vibrateCombined(_arg021, _arg112, _arg28);
                    reply.writeNoException();
                    return true;
                case 30:
                    int _arg022 = data.readInt();
                    IBinder _arg113 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    cancelVibrate(_arg022, _arg113);
                    reply.writeNoException();
                    return true;
                case 31:
                    int _arg023 = data.readInt();
                    data.enforceNoDataAvail();
                    int[] _result19 = getVibratorIds(_arg023);
                    reply.writeNoException();
                    reply.writeIntArray(_result19);
                    return true;
                case 32:
                    int _arg024 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result20 = isVibrating(_arg024);
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 33:
                    int _arg025 = data.readInt();
                    IVibratorStateListener _arg114 = IVibratorStateListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result21 = registerVibratorStateListener(_arg025, _arg114);
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case 34:
                    int _arg026 = data.readInt();
                    IVibratorStateListener _arg115 = IVibratorStateListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result22 = unregisterVibratorStateListener(_arg026, _arg115);
                    reply.writeNoException();
                    reply.writeBoolean(_result22);
                    return true;
                case 35:
                    int _arg027 = data.readInt();
                    data.enforceNoDataAvail();
                    IInputDeviceBatteryState _result23 = getBatteryState(_arg027);
                    reply.writeNoException();
                    reply.writeTypedObject(_result23, 1);
                    return true;
                case 36:
                    PointerIcon _arg028 = (PointerIcon) data.readTypedObject(PointerIcon.CREATOR);
                    int _arg116 = data.readInt();
                    int _arg29 = data.readInt();
                    int _arg35 = data.readInt();
                    IBinder _arg42 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result24 = setPointerIcon(_arg028, _arg116, _arg29, _arg35, _arg42);
                    reply.writeNoException();
                    reply.writeBoolean(_result24);
                    return true;
                case 37:
                    IBinder _arg029 = data.readStrongBinder();
                    boolean _arg117 = data.readBoolean();
                    data.enforceNoDataAvail();
                    requestPointerCapture(_arg029, _arg117);
                    return true;
                case 38:
                    IBinder _arg030 = data.readStrongBinder();
                    String _arg118 = data.readString();
                    int _arg210 = data.readInt();
                    data.enforceNoDataAvail();
                    InputMonitor _result25 = monitorGestureInput(_arg030, _arg118, _arg210);
                    reply.writeNoException();
                    reply.writeTypedObject(_result25, 1);
                    return true;
                case 39:
                    String _arg031 = data.readString();
                    int _arg119 = data.readInt();
                    data.enforceNoDataAvail();
                    addPortAssociation(_arg031, _arg119);
                    reply.writeNoException();
                    return true;
                case 40:
                    String _arg032 = data.readString();
                    data.enforceNoDataAvail();
                    removePortAssociation(_arg032);
                    reply.writeNoException();
                    return true;
                case 41:
                    String _arg033 = data.readString();
                    String _arg120 = data.readString();
                    data.enforceNoDataAvail();
                    addUniqueIdAssociationByDescriptor(_arg033, _arg120);
                    reply.writeNoException();
                    return true;
                case 42:
                    String _arg034 = data.readString();
                    data.enforceNoDataAvail();
                    removeUniqueIdAssociationByDescriptor(_arg034);
                    reply.writeNoException();
                    return true;
                case 43:
                    String _arg035 = data.readString();
                    String _arg121 = data.readString();
                    data.enforceNoDataAvail();
                    addUniqueIdAssociationByPort(_arg035, _arg121);
                    reply.writeNoException();
                    return true;
                case 44:
                    String _arg036 = data.readString();
                    data.enforceNoDataAvail();
                    removeUniqueIdAssociationByPort(_arg036);
                    reply.writeNoException();
                    return true;
                case 45:
                    int _arg037 = data.readInt();
                    data.enforceNoDataAvail();
                    InputSensorInfo[] _result26 = getSensorList(_arg037);
                    reply.writeNoException();
                    reply.writeTypedArray(_result26, 1);
                    return true;
                case 46:
                    IInputSensorEventListener _arg038 = IInputSensorEventListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result27 = registerSensorListener(_arg038);
                    reply.writeNoException();
                    reply.writeBoolean(_result27);
                    return true;
                case 47:
                    IInputSensorEventListener _arg039 = IInputSensorEventListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterSensorListener(_arg039);
                    reply.writeNoException();
                    return true;
                case 48:
                    int _arg040 = data.readInt();
                    int _arg122 = data.readInt();
                    int _arg211 = data.readInt();
                    int _arg36 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result28 = enableSensor(_arg040, _arg122, _arg211, _arg36);
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 49:
                    int _arg041 = data.readInt();
                    int _arg123 = data.readInt();
                    data.enforceNoDataAvail();
                    disableSensor(_arg041, _arg123);
                    reply.writeNoException();
                    return true;
                case 50:
                    int _arg042 = data.readInt();
                    int _arg124 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result29 = flushSensor(_arg042, _arg124);
                    reply.writeNoException();
                    reply.writeBoolean(_result29);
                    return true;
                case 51:
                    int _arg043 = data.readInt();
                    data.enforceNoDataAvail();
                    List<Light> _result30 = getLights(_arg043);
                    reply.writeNoException();
                    reply.writeTypedList(_result30, 1);
                    return true;
                case 52:
                    int _arg044 = data.readInt();
                    int _arg125 = data.readInt();
                    data.enforceNoDataAvail();
                    LightState _result31 = getLightState(_arg044, _arg125);
                    reply.writeNoException();
                    reply.writeTypedObject(_result31, 1);
                    return true;
                case 53:
                    int _arg045 = data.readInt();
                    int[] _arg126 = data.createIntArray();
                    LightState[] _arg212 = (LightState[]) data.createTypedArray(LightState.CREATOR);
                    IBinder _arg37 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    setLightStates(_arg045, _arg126, _arg212, _arg37);
                    reply.writeNoException();
                    return true;
                case 54:
                    int _arg046 = data.readInt();
                    String _arg127 = data.readString();
                    IBinder _arg213 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    openLightSession(_arg046, _arg127, _arg213);
                    reply.writeNoException();
                    return true;
                case 55:
                    int _arg047 = data.readInt();
                    IBinder _arg128 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    closeLightSession(_arg047, _arg128);
                    reply.writeNoException();
                    return true;
                case 56:
                    cancelCurrentTouch();
                    reply.writeNoException();
                    return true;
                case 57:
                    int _arg048 = data.readInt();
                    IInputDeviceBatteryListener _arg129 = IInputDeviceBatteryListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerBatteryListener(_arg048, _arg129);
                    reply.writeNoException();
                    return true;
                case 58:
                    int _arg049 = data.readInt();
                    IInputDeviceBatteryListener _arg130 = IInputDeviceBatteryListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterBatteryListener(_arg049, _arg130);
                    reply.writeNoException();
                    return true;
                case 59:
                    int _arg050 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result32 = getInputDeviceBluetoothAddress(_arg050);
                    reply.writeNoException();
                    reply.writeString(_result32);
                    return true;
                case 60:
                    IBinder _arg051 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    pilferPointers(_arg051);
                    reply.writeNoException();
                    return true;
                case 61:
                    IKeyboardBacklightListener _arg052 = IKeyboardBacklightListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerKeyboardBacklightListener(_arg052);
                    reply.writeNoException();
                    return true;
                case 62:
                    IKeyboardBacklightListener _arg053 = IKeyboardBacklightListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterKeyboardBacklightListener(_arg053);
                    reply.writeNoException();
                    return true;
                case 63:
                    int _arg054 = data.readInt();
                    data.enforceNoDataAvail();
                    HostUsiVersion _result33 = getHostUsiVersionFromDisplayConfig(_arg054);
                    reply.writeNoException();
                    reply.writeTypedObject(_result33, 1);
                    return true;
                case 64:
                    IStickyModifierStateListener _arg055 = IStickyModifierStateListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerStickyModifierStateListener(_arg055);
                    reply.writeNoException();
                    return true;
                case 65:
                    IStickyModifierStateListener _arg056 = IStickyModifierStateListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterStickyModifierStateListener(_arg056);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
        private static class Proxy implements IInputManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.hardware.input.IInputManager
            public String getVelocityTrackerStrategy() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public InputDevice getInputDevice(int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    InputDevice _result = (InputDevice) _reply.readTypedObject(InputDevice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public int[] getInputDeviceIds() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void enableInputDevice(int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void disableInputDevice(int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public boolean hasKeys(int deviceId, int sourceMask, int[] keyCodes, boolean[] keyExists) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeInt(sourceMask);
                    _data.writeIntArray(keyCodes);
                    _data.writeInt(keyExists.length);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    _reply.readBooleanArray(keyExists);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public int getKeyCodeForKeyLocation(int deviceId, int locationKeyCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeInt(locationKeyCode);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public KeyCharacterMap getKeyCharacterMap(String layoutDescriptor) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(layoutDescriptor);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    KeyCharacterMap _result = (KeyCharacterMap) _reply.readTypedObject(KeyCharacterMap.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public int getMousePointerSpeed() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void tryPointerSpeed(int speed) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(speed);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public boolean injectInputEvent(InputEvent ev, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(ev, 0);
                    _data.writeInt(mode);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public boolean injectInputEventToTarget(InputEvent ev, int mode, int targetUid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(ev, 0);
                    _data.writeInt(mode);
                    _data.writeInt(targetUid);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public VerifiedInputEvent verifyInputEvent(InputEvent ev) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(ev, 0);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    VerifiedInputEvent _result = (VerifiedInputEvent) _reply.readTypedObject(VerifiedInputEvent.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public TouchCalibration getTouchCalibrationForInputDevice(String inputDeviceDescriptor, int rotation) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(inputDeviceDescriptor);
                    _data.writeInt(rotation);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    TouchCalibration _result = (TouchCalibration) _reply.readTypedObject(TouchCalibration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void setTouchCalibrationForInputDevice(String inputDeviceDescriptor, int rotation, TouchCalibration calibration) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(inputDeviceDescriptor);
                    _data.writeInt(rotation);
                    _data.writeTypedObject(calibration, 0);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public KeyboardLayout[] getKeyboardLayouts() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    KeyboardLayout[] _result = (KeyboardLayout[]) _reply.createTypedArray(KeyboardLayout.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public KeyboardLayout getKeyboardLayout(String keyboardLayoutDescriptor) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keyboardLayoutDescriptor);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    KeyboardLayout _result = (KeyboardLayout) _reply.readTypedObject(KeyboardLayout.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public KeyboardLayoutSelectionResult getKeyboardLayoutForInputDevice(InputDeviceIdentifier identifier, int userId, InputMethodInfo imeInfo, InputMethodSubtype imeSubtype) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(identifier, 0);
                    _data.writeInt(userId);
                    _data.writeTypedObject(imeInfo, 0);
                    _data.writeTypedObject(imeSubtype, 0);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    KeyboardLayoutSelectionResult _result = (KeyboardLayoutSelectionResult) _reply.readTypedObject(KeyboardLayoutSelectionResult.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void setKeyboardLayoutForInputDevice(InputDeviceIdentifier identifier, int userId, InputMethodInfo imeInfo, InputMethodSubtype imeSubtype, String keyboardLayoutDescriptor) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(identifier, 0);
                    _data.writeInt(userId);
                    _data.writeTypedObject(imeInfo, 0);
                    _data.writeTypedObject(imeSubtype, 0);
                    _data.writeString(keyboardLayoutDescriptor);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public KeyboardLayout[] getKeyboardLayoutListForInputDevice(InputDeviceIdentifier identifier, int userId, InputMethodInfo imeInfo, InputMethodSubtype imeSubtype) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(identifier, 0);
                    _data.writeInt(userId);
                    _data.writeTypedObject(imeInfo, 0);
                    _data.writeTypedObject(imeSubtype, 0);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    KeyboardLayout[] _result = (KeyboardLayout[]) _reply.createTypedArray(KeyboardLayout.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void remapModifierKey(int fromKey, int toKey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(fromKey);
                    _data.writeInt(toKey);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void clearAllModifierKeyRemappings() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public Map getModifierKeyRemapping() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void registerInputDevicesChangedListener(IInputDevicesChangedListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public int isInTabletMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void registerTabletModeChangedListener(ITabletModeChangedListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public int isMicMuted() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void vibrate(int deviceId, VibrationEffect effect, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeTypedObject(effect, 0);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void vibrateCombined(int deviceId, CombinedVibration vibration, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeTypedObject(vibration, 0);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void cancelVibrate(int deviceId, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public int[] getVibratorIds(int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public boolean isVibrating(int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public boolean registerVibratorStateListener(int deviceId, IVibratorStateListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public boolean unregisterVibratorStateListener(int deviceId, IVibratorStateListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public IInputDeviceBatteryState getBatteryState(int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    IInputDeviceBatteryState _result = (IInputDeviceBatteryState) _reply.readTypedObject(IInputDeviceBatteryState.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public boolean setPointerIcon(PointerIcon icon, int displayId, int deviceId, int pointerId, IBinder inputToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(icon, 0);
                    _data.writeInt(displayId);
                    _data.writeInt(deviceId);
                    _data.writeInt(pointerId);
                    _data.writeStrongBinder(inputToken);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void requestPointerCapture(IBinder inputChannelToken, boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(inputChannelToken);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(37, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public InputMonitor monitorGestureInput(IBinder token, String name, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeString(name);
                    _data.writeInt(displayId);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    InputMonitor _result = (InputMonitor) _reply.readTypedObject(InputMonitor.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void addPortAssociation(String inputPort, int displayPort) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(inputPort);
                    _data.writeInt(displayPort);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void removePortAssociation(String inputPort) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(inputPort);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void addUniqueIdAssociationByDescriptor(String inputDeviceDescriptor, String displayUniqueId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(inputDeviceDescriptor);
                    _data.writeString(displayUniqueId);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void removeUniqueIdAssociationByDescriptor(String inputDeviceDescriptor) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(inputDeviceDescriptor);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void addUniqueIdAssociationByPort(String inputPort, String displayUniqueId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(inputPort);
                    _data.writeString(displayUniqueId);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void removeUniqueIdAssociationByPort(String inputPort) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(inputPort);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public InputSensorInfo[] getSensorList(int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    InputSensorInfo[] _result = (InputSensorInfo[]) _reply.createTypedArray(InputSensorInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public boolean registerSensorListener(IInputSensorEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void unregisterSensorListener(IInputSensorEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public boolean enableSensor(int deviceId, int sensorType, int samplingPeriodUs, int maxBatchReportLatencyUs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeInt(sensorType);
                    _data.writeInt(samplingPeriodUs);
                    _data.writeInt(maxBatchReportLatencyUs);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void disableSensor(int deviceId, int sensorType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeInt(sensorType);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public boolean flushSensor(int deviceId, int sensorType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeInt(sensorType);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public List<Light> getLights(int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    List<Light> _result = _reply.createTypedArrayList(Light.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public LightState getLightState(int deviceId, int lightId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeInt(lightId);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    LightState _result = (LightState) _reply.readTypedObject(LightState.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void setLightStates(int deviceId, int[] lightIds, LightState[] states, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeIntArray(lightIds);
                    _data.writeTypedArray(states, 0);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void openLightSession(int deviceId, String opPkg, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeString(opPkg);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void closeLightSession(int deviceId, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void cancelCurrentTouch() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void registerBatteryListener(int deviceId, IInputDeviceBatteryListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void unregisterBatteryListener(int deviceId, IInputDeviceBatteryListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public String getInputDeviceBluetoothAddress(int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void pilferPointers(IBinder inputChannelToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(inputChannelToken);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void registerKeyboardBacklightListener(IKeyboardBacklightListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void unregisterKeyboardBacklightListener(IKeyboardBacklightListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public HostUsiVersion getHostUsiVersionFromDisplayConfig(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                    HostUsiVersion _result = (HostUsiVersion) _reply.readTypedObject(HostUsiVersion.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void registerStickyModifierStateListener(IStickyModifierStateListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.input.IInputManager
            public void unregisterStickyModifierStateListener(IStickyModifierStateListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        protected void setKeyboardLayoutForInputDevice_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.SET_KEYBOARD_LAYOUT", getCallingPid(), getCallingUid());
        }

        protected void remapModifierKey_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.REMAP_MODIFIER_KEYS", getCallingPid(), getCallingUid());
        }

        protected void clearAllModifierKeyRemappings_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.REMAP_MODIFIER_KEYS", getCallingPid(), getCallingUid());
        }

        protected void getModifierKeyRemapping_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.REMAP_MODIFIER_KEYS", getCallingPid(), getCallingUid());
        }

        protected void getInputDeviceBluetoothAddress_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.BLUETOOTH", getCallingPid(), getCallingUid());
        }

        protected void pilferPointers_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MONITOR_INPUT", getCallingPid(), getCallingUid());
        }

        protected void registerKeyboardBacklightListener_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MONITOR_KEYBOARD_BACKLIGHT", getCallingPid(), getCallingUid());
        }

        protected void unregisterKeyboardBacklightListener_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MONITOR_KEYBOARD_BACKLIGHT", getCallingPid(), getCallingUid());
        }

        protected void registerStickyModifierStateListener_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MONITOR_STICKY_MODIFIER_STATE", getCallingPid(), getCallingUid());
        }

        protected void unregisterStickyModifierStateListener_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission("android.permission.MONITOR_STICKY_MODIFIER_STATE", getCallingPid(), getCallingUid());
        }

        public int getMaxTransactionId() {
            return 64;
        }
    }
}
