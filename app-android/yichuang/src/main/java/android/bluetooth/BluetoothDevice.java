package android.bluetooth;

import android.annotation.SystemApi;
import android.app.ActivityThread;
import android.app.compat.CompatChanges;
import android.content.AttributionSource;
import android.content.Context;
import android.content.integrity.InstallerAllowedByManifestFormula;
import android.os.Handler;
import android.os.IpcDataCache;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothDevice implements Parcelable, Attributable {

    @SystemApi
    public static final int ACCESS_ALLOWED = 1;

    @SystemApi
    public static final int ACCESS_REJECTED = 2;

    @SystemApi
    public static final int ACCESS_UNKNOWN = 0;
    public static final String ACTION_ACL_CONNECTED = "android.bluetooth.device.action.ACL_CONNECTED";
    public static final String ACTION_ACL_DISCONNECTED = "android.bluetooth.device.action.ACL_DISCONNECTED";
    public static final String ACTION_ACL_DISCONNECT_REQUESTED = "android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED";
    public static final String ACTION_ALIAS_CHANGED = "android.bluetooth.device.action.ALIAS_CHANGED";

    @SystemApi
    public static final String ACTION_BATTERY_LEVEL_CHANGED = "android.bluetooth.device.action.BATTERY_LEVEL_CHANGED";
    public static final String ACTION_BOND_STATE_CHANGED = "android.bluetooth.device.action.BOND_STATE_CHANGED";
    public static final String ACTION_CLASS_CHANGED = "android.bluetooth.device.action.CLASS_CHANGED";

    @SystemApi
    public static final String ACTION_CONNECTION_ACCESS_CANCEL = "android.bluetooth.device.action.CONNECTION_ACCESS_CANCEL";

    @SystemApi
    public static final String ACTION_CONNECTION_ACCESS_REPLY = "android.bluetooth.device.action.CONNECTION_ACCESS_REPLY";

    @SystemApi
    public static final String ACTION_CONNECTION_ACCESS_REQUEST = "android.bluetooth.device.action.CONNECTION_ACCESS_REQUEST";
    public static final String ACTION_FOUND = "android.bluetooth.device.action.FOUND";

    @SystemApi
    public static final String ACTION_KEY_MISSING = "android.bluetooth.device.action.KEY_MISSING";
    public static final String ACTION_MAS_INSTANCE = "android.bluetooth.device.action.MAS_INSTANCE";
    public static final String ACTION_NAME_CHANGED = "android.bluetooth.device.action.NAME_CHANGED";
    public static final String ACTION_NAME_FAILED = "android.bluetooth.device.action.NAME_FAILED";

    @SystemApi
    public static final String ACTION_PAIRING_CANCEL = "android.bluetooth.device.action.PAIRING_CANCEL";
    public static final String ACTION_PAIRING_REQUEST = "android.bluetooth.device.action.PAIRING_REQUEST";
    public static final String ACTION_REMOTE_ISSUE_OCCURRED = "org.codeaurora.intent.bluetooth.action.REMOTE_ISSUE_OCCURRED";
    public static final String ACTION_SDP_RECORD = "android.bluetooth.device.action.SDP_RECORD";

    @SystemApi
    public static final String ACTION_SILENCE_MODE_CHANGED = "android.bluetooth.device.action.SILENCE_MODE_CHANGED";

    @SystemApi
    public static final String ACTION_SWITCH_BUFFER_SIZE = "android.bluetooth.device.action.SWITCH_BUFFER_SIZE";
    public static final String ACTION_UUID = "android.bluetooth.device.action.UUID";

    @SystemApi
    public static final int ACTIVE_AUDIO_DEVICE_POLICY_ALL_PROFILES_ACTIVE_UPON_CONNECTION = 1;

    @SystemApi
    public static final int ACTIVE_AUDIO_DEVICE_POLICY_ALL_PROFILES_INACTIVE_UPON_CONNECTION = 2;

    @SystemApi
    public static final int ACTIVE_AUDIO_DEVICE_POLICY_DEFAULT = 0;
    public static final int ADDRESS_TYPE_ANONYMOUS = 255;
    public static final int ADDRESS_TYPE_PUBLIC = 0;
    public static final int ADDRESS_TYPE_RANDOM = 1;
    public static final int ADDRESS_TYPE_UNKNOWN = 65535;

    @SystemApi
    public static final int BATTERY_LEVEL_BLUETOOTH_OFF = -100;

    @SystemApi
    public static final int BATTERY_LEVEL_UNKNOWN = -1;
    public static final int BOND_BONDED = 12;
    public static final int BOND_BONDING = 11;
    public static final int BOND_NONE = 10;
    public static final int BOND_SUCCESS = 0;
    private static final long CHANGE_TO_STRING_REDACTED = 265103382;
    public static final String COMPANION_TYPE_NONE = "COMPANION_NONE";
    public static final String COMPANION_TYPE_PRIMARY = "COMPANION_PRIMARY";
    public static final String COMPANION_TYPE_SECONDARY = "COMPANION_SECONDARY";

    @SystemApi
    public static final int CONNECTION_ACCESS_NO = 2;

    @SystemApi
    public static final int CONNECTION_ACCESS_YES = 1;
    public static final int CONNECTION_STATE_CONNECTED = 1;
    public static final int CONNECTION_STATE_DISCONNECTED = 0;
    public static final int CONNECTION_STATE_ENCRYPTED_BREDR = 2;
    public static final int CONNECTION_STATE_ENCRYPTED_LE = 4;
    private static final boolean DBG = false;

    @SystemApi
    public static final String DEVICE_TYPE_CARKIT = "Carkit";
    public static final int DEVICE_TYPE_CLASSIC = 1;

    @SystemApi
    public static final String DEVICE_TYPE_DEFAULT = "Default";
    public static final int DEVICE_TYPE_DUAL = 3;

    @SystemApi
    public static final String DEVICE_TYPE_HEADSET = "Headset";

    @SystemApi
    public static final String DEVICE_TYPE_HEARING_AID = "HearingAid";
    public static final int DEVICE_TYPE_LE = 2;

    @SystemApi
    public static final String DEVICE_TYPE_SPEAKER = "Speaker";

    @SystemApi
    public static final String DEVICE_TYPE_STYLUS = "Stylus";
    public static final int DEVICE_TYPE_UNKNOWN = 0;

    @SystemApi
    public static final String DEVICE_TYPE_UNTETHERED_HEADSET = "Untethered Headset";

    @SystemApi
    public static final String DEVICE_TYPE_WATCH = "Watch";
    public static final int ERROR = Integer.MIN_VALUE;

    @SystemApi
    public static final String EXTRA_ACCESS_REQUEST_TYPE = "android.bluetooth.device.extra.ACCESS_REQUEST_TYPE";

    @SystemApi
    public static final String EXTRA_ALWAYS_ALLOWED = "android.bluetooth.device.extra.ALWAYS_ALLOWED";

    @SystemApi
    public static final String EXTRA_BATTERY_LEVEL = "android.bluetooth.device.extra.BATTERY_LEVEL";
    public static final String EXTRA_BOND_STATE = "android.bluetooth.device.extra.BOND_STATE";
    public static final String EXTRA_BQR = "android.bluetooth.qti.extra.EXTRA_BQR";
    public static final String EXTRA_CLASS = "android.bluetooth.device.extra.CLASS";
    public static final String EXTRA_CLASS_NAME = "android.bluetooth.device.extra.CLASS_NAME";

    @SystemApi
    public static final String EXTRA_CONNECTION_ACCESS_RESULT = "android.bluetooth.device.extra.CONNECTION_ACCESS_RESULT";
    public static final String EXTRA_DEVICE = "android.bluetooth.device.extra.DEVICE";
    public static final String EXTRA_EIR_MANUFACTURER_SPECIFIC = "android.bluetooth.device.extra.EIR_MANUFACTURER";
    public static final String EXTRA_ERROR_CODE = "android.bluetooth.qti.extra.ERROR_CODE";
    public static final String EXTRA_ERROR_EVENT_MASK = "android.bluetooth.qti.extra.ERROR_EVENT_MASK";
    public static final String EXTRA_GLITCH_COUNT = "android.bluetooth.qti.extra.EXTRA_GLITCH_COUNT";
    public static final String EXTRA_GROUP_ID = "android.bluetooth.qti.extra.GROUP_ID";
    public static final String EXTRA_HCI_REASON = "android.bluetooth.device.extra.HCI_REASON";
    public static final String EXTRA_ISSUE_TYPE = "android.bluetooth.qti.extra.ERROR_TYPE";
    public static final String EXTRA_IS_COORDINATED_SET_MEMBER = "android.bluetooth.extra.IS_COORDINATED_SET_MEMBER";
    public static final String EXTRA_IS_PRIVATE_ADDRESS = "android.bluetooth.qti.extra.IS_PRIVATE_ADDRESS";
    public static final String EXTRA_LINK_QUALITY = "android.bluetooth.qti.extra.EXTRA_LINK_QUALITY";
    public static final String EXTRA_LMP_SUBVER = "android.bluetooth.qti.extra.EXTRA_LMP_SUBVER";
    public static final String EXTRA_LMP_VERSION = "android.bluetooth.qti.extra.EXTRA_LMP_VERSION";

    @SystemApi
    public static final String EXTRA_LOW_LATENCY_BUFFER_SIZE = "android.bluetooth.device.extra.LOW_LATENCY_BUFFER_SIZE";
    public static final String EXTRA_MANUFACTURER = "android.bluetooth.qti.extra.EXTRA_MANUFACTURER";
    public static final String EXTRA_MAS_INSTANCE = "android.bluetooth.device.extra.MAS_INSTANCE";
    public static final String EXTRA_NAME = "android.bluetooth.device.extra.NAME";
    public static final String EXTRA_PACKAGE_NAME = "android.bluetooth.device.extra.PACKAGE_NAME";

    @SystemApi
    public static final String EXTRA_PAIRING_INITIATOR = "android.bluetooth.device.extra.PAIRING_INITIATOR";

    @SystemApi
    public static final int EXTRA_PAIRING_INITIATOR_BACKGROUND = 2;

    @SystemApi
    public static final int EXTRA_PAIRING_INITIATOR_FOREGROUND = 1;
    public static final String EXTRA_PAIRING_KEY = "android.bluetooth.device.extra.PAIRING_KEY";
    public static final String EXTRA_PAIRING_VARIANT = "android.bluetooth.device.extra.PAIRING_VARIANT";
    public static final String EXTRA_POWER_LEVEL = "android.bluetooth.qti.extra.EXTRA_POWER_LEVEL";
    public static final String EXTRA_PREVIOUS_BOND_STATE = "android.bluetooth.device.extra.PREVIOUS_BOND_STATE";
    public static final String EXTRA_REASON = "android.bluetooth.device.extra.REASON";
    public static final String EXTRA_RSSI = "android.bluetooth.device.extra.RSSI";
    public static final String EXTRA_SDP_RECORD = "android.bluetooth.device.extra.SDP_RECORD";
    public static final String EXTRA_SDP_SEARCH_STATUS = "android.bluetooth.device.extra.SDP_SEARCH_STATUS";
    public static final String EXTRA_TRANSPORT = "android.bluetooth.device.extra.TRANSPORT";

    @SystemApi
    public static final String EXTRA_UNBOND_REASON = "android.bluetooth.device.extra.REASON";
    public static final String EXTRA_UUID = "android.bluetooth.device.extra.UUID";
    public static final int LE_AUDIO_STATE_OFF = 0;
    public static final int LE_AUDIO_STATE_ON = 1;
    public static final int LE_AUDIO_STATE_ON_COMMAND = 2;

    @SystemApi
    public static final int METADATA_COMPANION_APP = 4;

    @SystemApi
    public static final int METADATA_DEVICE_TYPE = 17;

    @SystemApi
    public static final int METADATA_ENHANCED_SETTINGS_UI_URI = 16;

    @SystemApi
    public static final int METADATA_EXCLUSIVE_MANAGER = 29;
    public static final int METADATA_FAST_PAIR_CUSTOMIZED_FIELDS = 25;
    public static final int METADATA_GMCS_CCCD = 27;
    public static final int METADATA_GTBS_CCCD = 28;

    @SystemApi
    public static final int METADATA_HARDWARE_VERSION = 3;

    @SystemApi
    public static final int METADATA_IS_UNTETHERED_HEADSET = 6;

    @SystemApi
    public static final int METADATA_LE_AUDIO = 26;

    @SystemApi
    public static final int METADATA_MAIN_BATTERY = 18;

    @SystemApi
    public static final int METADATA_MAIN_CHARGING = 19;

    @SystemApi
    public static final int METADATA_MAIN_ICON = 5;

    @SystemApi
    public static final int METADATA_MAIN_LOW_BATTERY_THRESHOLD = 20;

    @SystemApi
    public static final int METADATA_MANUFACTURER_NAME = 0;
    private static final int METADATA_MAX_KEY = 29;

    @SystemApi
    public static final int METADATA_MAX_LENGTH = 2048;

    @SystemApi
    public static final int METADATA_MODEL_NAME = 1;

    @SystemApi
    public static final int METADATA_SOFTWARE_VERSION = 2;
    public static final int METADATA_SPATIAL_AUDIO = 24;

    @SystemApi
    public static final int METADATA_UNTETHERED_CASE_BATTERY = 12;

    @SystemApi
    public static final int METADATA_UNTETHERED_CASE_CHARGING = 15;

    @SystemApi
    public static final int METADATA_UNTETHERED_CASE_ICON = 9;

    @SystemApi
    public static final int METADATA_UNTETHERED_CASE_LOW_BATTERY_THRESHOLD = 23;

    @SystemApi
    public static final int METADATA_UNTETHERED_LEFT_BATTERY = 10;

    @SystemApi
    public static final int METADATA_UNTETHERED_LEFT_CHARGING = 13;

    @SystemApi
    public static final int METADATA_UNTETHERED_LEFT_ICON = 7;

    @SystemApi
    public static final int METADATA_UNTETHERED_LEFT_LOW_BATTERY_THRESHOLD = 21;

    @SystemApi
    public static final int METADATA_UNTETHERED_RIGHT_BATTERY = 11;

    @SystemApi
    public static final int METADATA_UNTETHERED_RIGHT_CHARGING = 14;

    @SystemApi
    public static final int METADATA_UNTETHERED_RIGHT_ICON = 8;

    @SystemApi
    public static final int METADATA_UNTETHERED_RIGHT_LOW_BATTERY_THRESHOLD = 22;
    private static final String NULL_MAC_ADDRESS = "00:00:00:00:00:00";

    @SystemApi
    public static final int PAIRING_VARIANT_CONSENT = 3;

    @SystemApi
    public static final int PAIRING_VARIANT_DISPLAY_PASSKEY = 4;

    @SystemApi
    public static final int PAIRING_VARIANT_DISPLAY_PIN = 5;

    @SystemApi
    public static final int PAIRING_VARIANT_OOB_CONSENT = 6;

    @SystemApi
    public static final int PAIRING_VARIANT_PASSKEY = 1;
    public static final int PAIRING_VARIANT_PASSKEY_CONFIRMATION = 2;
    public static final int PAIRING_VARIANT_PIN = 0;

    @SystemApi
    public static final int PAIRING_VARIANT_PIN_16_DIGITS = 7;
    public static final int PHY_LE_1M = 1;
    public static final int PHY_LE_1M_MASK = 1;
    public static final int PHY_LE_2M = 2;
    public static final int PHY_LE_2M_MASK = 2;
    public static final int PHY_LE_CODED = 3;
    public static final int PHY_LE_CODED_MASK = 4;
    public static final int PHY_OPTION_NO_PREFERRED = 0;
    public static final int PHY_OPTION_S2 = 1;
    public static final int PHY_OPTION_S8 = 2;

    @SystemApi
    public static final int REQUEST_TYPE_MESSAGE_ACCESS = 3;

    @SystemApi
    public static final int REQUEST_TYPE_PHONEBOOK_ACCESS = 2;

    @SystemApi
    public static final int REQUEST_TYPE_PROFILE_CONNECTION = 1;

    @SystemApi
    public static final int REQUEST_TYPE_SIM_ACCESS = 4;
    private static final String TAG = "BluetoothDevice";
    public static final int TRANSPORT_AUTO = 0;
    public static final int TRANSPORT_BREDR = 1;
    public static final int TRANSPORT_LE = 2;

    @SystemApi
    public static final int UNBOND_REASON_AUTH_CANCELED = 3;

    @SystemApi
    public static final int UNBOND_REASON_AUTH_FAILED = 1;

    @SystemApi
    public static final int UNBOND_REASON_AUTH_REJECTED = 2;

    @SystemApi
    public static final int UNBOND_REASON_AUTH_TIMEOUT = 6;

    @SystemApi
    public static final int UNBOND_REASON_DISCOVERY_IN_PROGRESS = 5;

    @SystemApi
    public static final int UNBOND_REASON_REMOTE_AUTH_CANCELED = 8;

    @SystemApi
    public static final int UNBOND_REASON_REMOTE_DEVICE_DOWN = 4;

    @SystemApi
    public static final int UNBOND_REASON_REMOVED = 9;

    @SystemApi
    public static final int UNBOND_REASON_REPEATED_ATTEMPTS = 7;
    private final String mAddress;
    private final int mAddressType;
    private AttributionSource mAttributionSource;
    private static boolean sIsLogRedactionFlagSynced = false;
    private static boolean sIsLogRedactionEnabled = true;
    public static final Parcelable.Creator<BluetoothDevice> CREATOR = new Parcelable.Creator<BluetoothDevice>() { // from class: android.bluetooth.BluetoothDevice.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothDevice createFromParcel(Parcel in) {
            return new BluetoothDevice(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothDevice[] newArray(int size) {
            return new BluetoothDevice[size];
        }
    };
    private static final IpcDataCache.QueryHandler<Pair<IBluetooth, Pair<AttributionSource, BluetoothDevice>>, Integer> sBluetoothBondQuery = new IpcDataCache.QueryHandler<Pair<IBluetooth, Pair<AttributionSource, BluetoothDevice>>, Integer>() { // from class: android.bluetooth.BluetoothDevice.2
        public Integer apply(Pair<IBluetooth, Pair<AttributionSource, BluetoothDevice>> pairQuery) {
            IBluetooth service = (IBluetooth) pairQuery.first;
            AttributionSource source = (AttributionSource) ((Pair) pairQuery.second).first;
            BluetoothDevice device = (BluetoothDevice) ((Pair) pairQuery.second).second;
            try {
                return Integer.valueOf(service.getBondState(device, source));
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    };
    private static final String GET_BOND_STATE_API = "BluetoothDevice_getBondState";
    private static final BluetoothCache<Pair<IBluetooth, Pair<AttributionSource, BluetoothDevice>>, Integer> sBluetoothBondCache = new BluetoothCache<>(GET_BOND_STATE_API, sBluetoothBondQuery);

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface AccessPermission {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface ActiveAudioDevicePolicy {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface AddressType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface AudioPolicyRemoteSupport {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface AudioPolicyReturnValues {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface ConnectionReturnValues {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface MetadataKey {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface SetActiveAudioDevicePolicyReturnValues {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface SetAliasReturnValues {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface Transport {
    }

    static IBluetooth getService() {
        return BluetoothAdapter.getDefaultAdapter().getBluetoothService();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BluetoothDevice(String address, int addressType) {
        if (!BluetoothAdapter.checkBluetoothAddress(address)) {
            throw new IllegalArgumentException(address + " is not a valid Bluetooth address");
        }
        if (addressType != 0 && addressType != 1 && addressType != 255) {
            throw new IllegalArgumentException(addressType + " is not a Bluetooth address type");
        }
        if (addressType == 255 && !NULL_MAC_ADDRESS.equals(address)) {
            throw new IllegalArgumentException("Invalid address for anonymous address type: " + getAnonymizedAddress());
        }
        this.mAddress = address;
        this.mAddressType = addressType;
        this.mAttributionSource = AttributionSource.myAttributionSource();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BluetoothDevice(String address) {
        this(address, 0);
    }

    BluetoothDevice(Parcel in) {
        this(in.readString(), in.readInt());
    }

    @Override // android.bluetooth.Attributable
    public void setAttributionSource(AttributionSource attributionSource) {
        this.mAttributionSource = attributionSource;
    }

    @SystemApi
    public void prepareToEnterProcess(AttributionSource attributionSource) {
        setAttributionSource(attributionSource);
    }

    public boolean equals(Object o) {
        if (o instanceof BluetoothDevice) {
            return this.mAddress.equals(((BluetoothDevice) o).getAddress());
        }
        return false;
    }

    public int hashCode() {
        return this.mAddress.hashCode();
    }

    public String toString() {
        if (!CompatChanges.isChangeEnabled(CHANGE_TO_STRING_REDACTED)) {
            return this.mAddress;
        }
        return toStringForLogging();
    }

    private static boolean shouldLogBeRedacted() {
        if (!sIsLogRedactionFlagSynced) {
            BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
            if (adapter == null || !adapter.isEnabled()) {
                return true;
            }
            IBluetooth service = adapter.getBluetoothService();
            if (service == null) {
                Log.e(TAG, "Bluetooth service is not enabled");
                return true;
            }
            try {
                sIsLogRedactionEnabled = service.isLogRedactionEnabled();
                sIsLogRedactionFlagSynced = true;
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return true;
            }
        }
        return sIsLogRedactionEnabled;
    }

    public String toStringForLogging() {
        return getAddressForLogging();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeString(this.mAddress);
        out.writeInt(this.mAddressType);
    }

    public String getAddress() {
        return this.mAddress;
    }

    public int getAddressType() {
        return this.mAddressType;
    }

    @SystemApi
    public String getAnonymizedAddress() {
        return BluetoothUtils.toAnonymizedAddress(this.mAddress);
    }

    public String getAddressForLogging() {
        if (shouldLogBeRedacted()) {
            return getAnonymizedAddress();
        }
        return this.mAddress;
    }

    @SystemApi
    public String getIdentityAddress() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot get identity address");
            return null;
        }
        try {
            return service.getIdentityAddress(this.mAddress);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return null;
        }
    }

    public String getName() {
        IBluetooth service = getService();
        if (service == null) {
            Log.e(TAG, "BT not enabled. Cannot get Remote Device name");
            return null;
        }
        try {
            String name = service.getRemoteName(this, this.mAttributionSource);
            if (name != null) {
                return name.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return null;
        }
    }

    public int getType() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot get Remote Device type");
            return 0;
        }
        try {
            return service.getRemoteType(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return 0;
        }
    }

    public String getAlias() {
        IBluetooth service = getService();
        if (service == null) {
            Log.e(TAG, "BT not enabled. Cannot get Remote Device Alias");
            return null;
        }
        try {
            String alias = service.getRemoteAlias(this, this.mAttributionSource);
            if (alias == null) {
                return getName();
            }
            return alias.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return null;
        }
    }

    public int setAlias(String alias) {
        if (alias != null && alias.isEmpty()) {
            throw new IllegalArgumentException("alias cannot be the empty string");
        }
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot set Remote Device name");
            return 1;
        }
        try {
            Log.i(TAG, "setAlias(): alias: " + alias + ", called by: " + ActivityThread.currentPackageName());
            return service.setRemoteAlias(this, alias, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return 1;
        }
    }

    @SystemApi
    public int getBatteryLevel() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth disabled. Cannot get remote device battery level");
            return -100;
        }
        try {
            return service.getBatteryLevel(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return -100;
        }
    }

    public boolean createBond() {
        Log.i(TAG, "createBond(): called by: " + ActivityThread.currentPackageName());
        return createBond(0);
    }

    @SystemApi
    public boolean createBond(int transport) {
        return createBondInternal(transport, null, null);
    }

    @SystemApi
    public boolean createBondOutOfBand(int transport, OobData remoteP192Data, OobData remoteP256Data) {
        if (remoteP192Data == null && remoteP256Data == null) {
            throw new IllegalArgumentException("One or both arguments for the OOB data types are required to not be null.  Please use createBond() instead if you do not have OOB data to pass.");
        }
        return createBondInternal(transport, remoteP192Data, remoteP256Data);
    }

    private boolean createBondInternal(int transport, OobData remoteP192Data, OobData remoteP256Data) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "BT not enabled, createBondInternal failed");
            return false;
        }
        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
        if (adapter != null && (((transport == 2 || transport == 0) && !adapter.isLeEnabled()) || ((transport == 1 || transport == 0) && !isBluetoothEnabled()))) {
            Log.w(TAG, "creatBond() initiated in improper adapter state : " + adapter.getState() + " transport = " + transport);
        } else if (NULL_MAC_ADDRESS.equals(this.mAddress)) {
            Log.e(TAG, "Unable to create bond, invalid address " + this.mAddress);
        } else {
            try {
                return service.createBond(this, transport, remoteP192Data, remoteP256Data, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return false;
    }

    @SystemApi
    public boolean isBondingInitiatedLocally() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "BT not enabled, isBondingInitiatedLocally failed");
            return false;
        }
        try {
            return service.isBondingInitiatedLocally(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    public void setBondingInitiatedLocally(boolean localInitiated) {
        IBluetooth service = getService();
        if (service == null) {
            Log.w(TAG, "BT not enabled, setBondingInitiatedLocally failed");
        } else {
            IBluetoothDeviceSocExt bluetoothDeviceExt = (IBluetoothDeviceSocExt) ExtLoader.type(IBluetoothDeviceSocExt.class).base(this).create();
            bluetoothDeviceExt.setBondingInitiatedLocally(service, this.mAttributionSource, this, localInitiated);
        }
    }

    @SystemApi
    public boolean cancelBondProcess() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot cancel Remote Device bond");
            return false;
        }
        Log.i(TAG, "cancelBondProcess() for device " + toStringForLogging() + " called by pid: " + Process.myPid() + " tid: " + Process.myTid());
        try {
            return service.cancelBondProcess(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    @SystemApi
    public boolean removeBond() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot remove Remote Device bond");
            return false;
        }
        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
        if (adapter != null && !adapter.isLeEnabled()) {
            Log.w(TAG, "removeBond() initiated in improper adapter state : " + adapter.getState());
        } else {
            Log.i(TAG, "removeBond() for device " + toStringForLogging() + " called by pid: " + Process.myPid() + " tid: " + Process.myTid());
            try {
                Log.i(TAG, "removeBond(): called by: " + ActivityThread.currentPackageName());
                return service.removeBond(this, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    private static class BluetoothCache<Q, R> extends IpcDataCache<Q, R> {
        BluetoothCache(String api, IpcDataCache.QueryHandler query) {
            super(8, "bluetooth", api, api, query);
        }
    }

    private static void invalidateCache(String api) {
        IpcDataCache.invalidateCache("bluetooth", api);
    }

    public void disableBluetoothGetBondStateCache() {
        sBluetoothBondCache.disableForCurrentProcess();
    }

    public static void invalidateBluetoothGetBondStateCache() {
        invalidateCache(GET_BOND_STATE_API);
    }

    public int getBondState() {
        IBluetooth service = getService();
        if (service == null) {
            Log.e(TAG, "BT not enabled. Cannot get bond state");
            return 10;
        }
        try {
            return ((Integer) sBluetoothBondCache.query(new Pair(service, new Pair(this.mAttributionSource, this)))).intValue();
        } catch (RuntimeException e) {
            if (e.getCause() instanceof RemoteException) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return 10;
            }
            throw e;
        }
    }

    @SystemApi
    public boolean canBondWithoutDialog() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot check if we can skip pairing dialog");
            return false;
        }
        try {
            return service.canBondWithoutDialog(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    @SystemApi
    public String getPackageNameOfBondingApplication() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "BT not enabled, getPackageNameOfBondingApplication failed");
            return null;
        }
        try {
            return service.getPackageNameOfBondingApplication(this);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return null;
        }
    }

    @SystemApi
    public int connect() {
        if (!BluetoothAdapter.checkBluetoothAddress(getAddress())) {
            throw new IllegalArgumentException("device cannot have an invalid address");
        }
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot connect to remote device.");
            return 1;
        }
        try {
            return service.connectAllEnabledProfiles(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return 1;
        }
    }

    @SystemApi
    public int disconnect() {
        if (!BluetoothAdapter.checkBluetoothAddress(getAddress())) {
            throw new IllegalArgumentException("device cannot have an invalid address");
        }
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot disconnect to remote device.");
            return 1;
        }
        try {
            return service.disconnectAllEnabledProfiles(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return 1;
        }
    }

    @SystemApi
    public boolean isConnected() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Proxy not attached to service");
        } else {
            try {
                return service.getConnectionState(this, this.mAttributionSource) != 0;
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return false;
    }

    @SystemApi
    public int getConnectionHandle(int transport) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Proxy not attached to service");
            return Integer.MIN_VALUE;
        }
        try {
            return service.getConnectionHandle(this, transport, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return Integer.MIN_VALUE;
        }
    }

    @SystemApi
    public boolean isEncrypted() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Proxy not attached to service");
        } else {
            try {
                return service.getConnectionState(this, this.mAttributionSource) > 1;
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return false;
    }

    public BluetoothClass getBluetoothClass() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot get Bluetooth Class");
        } else {
            try {
                int classInt = service.getRemoteClass(this, this.mAttributionSource);
                if (classInt == -16777216) {
                    return null;
                }
                return new BluetoothClass(classInt);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return null;
    }

    public ParcelUuid[] getUuids() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot get remote device Uuids");
        } else {
            try {
                List<ParcelUuid> parcels = service.getRemoteUuids(this, this.mAttributionSource);
                if (parcels != null) {
                    return (ParcelUuid[]) parcels.toArray(new ParcelUuid[parcels.size()]);
                }
                return null;
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return null;
    }

    public boolean fetchUuidsWithSdp() {
        return fetchUuidsWithSdp(0);
    }

    @SystemApi
    public boolean fetchUuidsWithSdp(int transport) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot fetchUuidsWithSdp");
            return false;
        }
        try {
            return service.fetchRemoteUuids(this, transport, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    public boolean sdpSearch(ParcelUuid uuid) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot query remote device sdp records");
            return false;
        }
        try {
            return service.sdpSearch(this, uuid, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    public boolean isTwsPlusDevice() {
        Log.e(TAG, "not support twsplus devices");
        return false;
    }

    public String getTwsPlusPeerAddress() {
        Log.e(TAG, "not support twsplus devices");
        return null;
    }

    public boolean setPin(byte[] pin) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot set Remote Device pin");
            return false;
        }
        try {
            return service.setPin(this, true, pin.length, pin, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    @SystemApi
    public boolean setPin(String pin) {
        byte[] pinBytes = convertPinToBytes(pin);
        if (pinBytes == null) {
            return false;
        }
        Log.i(TAG, "setPin(): pin:" + pin + ", called by: " + ActivityThread.currentPackageName());
        return setPin(pinBytes);
    }

    public boolean setPairingConfirmation(boolean confirm) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot set pairing confirmation");
            return false;
        }
        try {
            Log.i(TAG, "setPairingConfirmation(): confirm: " + confirm + ", called by: " + ActivityThread.currentPackageName());
            return service.setPairingConfirmation(this, confirm, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    boolean isBluetoothEnabled() {
        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
        if (adapter == null || !adapter.isEnabled()) {
            return false;
        }
        return true;
    }

    @SystemApi
    public int getPhonebookAccessPermission() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Proxy not attached to service");
            return 0;
        }
        try {
            return service.getPhonebookAccessPermission(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return 0;
        }
    }

    @SystemApi
    public boolean setSilenceMode(boolean silence) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            throw new IllegalStateException("Bluetooth is not turned ON");
        }
        try {
            return service.setSilenceMode(this, silence, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    @SystemApi
    public boolean isInSilenceMode() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            throw new IllegalStateException("Bluetooth is not turned ON");
        }
        try {
            return service.getSilenceMode(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    @SystemApi
    public boolean setPhonebookAccessPermission(int value) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Proxy not attached to service");
            return false;
        }
        try {
            Log.i(TAG, "setPhonebookAccessPermission(): value: " + value + ", called by: " + ActivityThread.currentPackageName());
            return service.setPhonebookAccessPermission(this, value, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    @SystemApi
    public int getMessageAccessPermission() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Proxy not attached to service");
            return 0;
        }
        try {
            return service.getMessageAccessPermission(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return 0;
        }
    }

    @SystemApi
    public boolean setMessageAccessPermission(int value) {
        if (value != 1 && value != 2 && value != 0) {
            throw new IllegalArgumentException(value + "is not a valid AccessPermission value");
        }
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Proxy not attached to service");
            return false;
        }
        try {
            Log.i(TAG, "setMessageAccessPermission(): value: " + value + ", called by: " + ActivityThread.currentPackageName());
            return service.setMessageAccessPermission(this, value, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    @SystemApi
    public int getSimAccessPermission() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Proxy not attached to service");
            return 0;
        }
        try {
            return service.getSimAccessPermission(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return 0;
        }
    }

    @SystemApi
    public boolean setSimAccessPermission(int value) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Proxy not attached to service");
            return false;
        }
        try {
            Log.i(TAG, "setSimAccessPermission(): value: " + value + ", called by: " + ActivityThread.currentPackageName());
            return service.setSimAccessPermission(this, value, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    public BluetoothSocket createRfcommSocket(int channel) throws IOException {
        if (!isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth is not enabled");
            throw new IOException();
        }
        return new BluetoothSocket(1, true, true, this, channel, null);
    }

    public BluetoothSocket createL2capSocket(int channel) throws IOException {
        return new BluetoothSocket(3, true, true, this, channel, null);
    }

    public BluetoothSocket createInsecureL2capSocket(int channel) throws IOException {
        return new BluetoothSocket(3, false, false, this, channel, null);
    }

    public BluetoothSocket createRfcommSocketToServiceRecord(UUID uuid) throws IOException {
        if (!isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth is not enabled");
            throw new IOException();
        }
        return new BluetoothSocket(1, true, true, this, -1, new ParcelUuid(uuid));
    }

    public BluetoothSocket createInsecureRfcommSocketToServiceRecord(UUID uuid) throws IOException {
        if (!isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth is not enabled");
            throw new IOException();
        }
        return new BluetoothSocket(1, false, false, this, -1, new ParcelUuid(uuid));
    }

    public BluetoothSocket createInsecureRfcommSocket(int port) throws IOException {
        if (!isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth is not enabled");
            throw new IOException();
        }
        return new BluetoothSocket(1, false, false, this, port, null);
    }

    public BluetoothSocket createScoSocket() throws IOException {
        if (!isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth is not enabled");
            throw new IOException();
        }
        return new BluetoothSocket(2, true, true, this, -1, null);
    }

    public static byte[] convertPinToBytes(String pin) {
        if (pin == null) {
            return null;
        }
        byte[] pinBytes = pin.getBytes(StandardCharsets.UTF_8);
        if (pinBytes.length <= 0 || pinBytes.length > 16) {
            return null;
        }
        return pinBytes;
    }

    public BluetoothGatt connectGatt(Context context, boolean autoConnect, BluetoothGattCallback callback) {
        return connectGatt(context, autoConnect, callback, 0);
    }

    public BluetoothGatt connectGatt(Context context, boolean autoConnect, BluetoothGattCallback callback, int transport) {
        return connectGatt(context, autoConnect, callback, transport, 1);
    }

    public BluetoothGatt connectGatt(Context context, boolean autoConnect, BluetoothGattCallback callback, int transport, int phy) {
        return connectGatt(context, autoConnect, callback, transport, phy, null);
    }

    public BluetoothGatt connectGatt(Context context, boolean autoConnect, BluetoothGattCallback callback, int transport, int phy, Handler handler) {
        return connectGatt(context, autoConnect, callback, transport, false, phy, handler);
    }

    public BluetoothGatt connectGatt(Context context, boolean autoConnect, BluetoothGattCallback callback, int transport, boolean opportunistic, int phy, Handler handler) {
        return connectGatt(context, autoConnect, callback, transport, opportunistic, phy, handler, false);
    }

    public BluetoothGatt connectGatt(Context context, boolean autoConnect, BluetoothGattCallback callback, int transport, boolean opportunistic, int phy, Handler handler, boolean eattSupport) {
        if (callback == null) {
            throw new NullPointerException("callback is null");
        }
        IBluetoothGatt iGatt = BluetoothAdapter.getDefaultAdapter().getBluetoothGatt();
        if (iGatt == null) {
            return null;
        }
        if (NULL_MAC_ADDRESS.equals(this.mAddress)) {
            Log.e(TAG, "Unable to connect gatt, invalid address " + this.mAddress);
            return null;
        }
        BluetoothGatt gatt = new BluetoothGatt(iGatt, this, transport, opportunistic, phy, this.mAttributionSource);
        gatt.connect(Boolean.valueOf(autoConnect), callback, handler);
        return gatt;
    }

    public BluetoothSocket createL2capChannel(int psm) throws IOException {
        if (!isBluetoothEnabled()) {
            Log.e(TAG, "createL2capChannel: Bluetooth is not enabled");
            throw new IOException();
        }
        return new BluetoothSocket(4, true, true, this, psm, null);
    }

    public BluetoothSocket createInsecureL2capChannel(int psm) throws IOException {
        if (!isBluetoothEnabled()) {
            Log.e(TAG, "createInsecureL2capChannel: Bluetooth is not enabled");
            throw new IOException();
        }
        return new BluetoothSocket(4, false, false, this, psm, null);
    }

    @SystemApi
    public boolean setMetadata(int key, byte[] value) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth is not enabled. Cannot set metadata");
            return false;
        }
        if (value.length > 2048) {
            throw new IllegalArgumentException("value length is " + value.length + ", should not over 2048");
        }
        try {
            return service.setMetadata(this, key, value, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    @SystemApi
    public byte[] getMetadata(int key) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth is not enabled. Cannot get metadata");
            return null;
        }
        try {
            return service.getMetadata(this, key, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return null;
        }
    }

    public static int getMaxMetadataKey() {
        return 29;
    }

    @SystemApi
    public int isRequestAudioPolicyAsSinkSupported() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "BT not enabled. Cannot retrieve audio policy support status.");
            return 30;
        }
        try {
            return service.isRequestAudioPolicyAsSinkSupported(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            throw e.rethrowAsRuntimeException();
        }
    }

    @SystemApi
    public int requestAudioPolicyAsSink(BluetoothSinkAudioPolicy policies) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth is not enabled. Cannot set Audio Policy.");
            return 1;
        }
        try {
            return service.requestAudioPolicyAsSink(this, policies, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return 1;
        }
    }

    @SystemApi
    public BluetoothSinkAudioPolicy getRequestedAudioPolicyAsSink() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth is not enabled. Cannot get Audio Policy.");
            return null;
        }
        try {
            return service.getRequestedAudioPolicyAsSink(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return null;
        }
    }

    public int getDeviceType() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "getDeviceType query remote device info failed");
            return -1;
        }
        IBluetoothDeviceSocExt bluetoothDeviceExt = (IBluetoothDeviceSocExt) ExtLoader.type(IBluetoothDeviceSocExt.class).base(this).create();
        return bluetoothDeviceExt.getDeviceType(service, this.mAttributionSource, this);
    }

    @SystemApi
    public boolean setLowLatencyAudioAllowed(boolean allowed) {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth is not enabled. Cannot allow low latency");
            return false;
        }
        try {
            return service.allowLowLatencyAudio(allowed, this);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    @SystemApi
    public int setActiveAudioDevicePolicy(int activeAudioDevicePolicy) {
        if (!BluetoothAdapter.checkBluetoothAddress(getAddress())) {
            throw new IllegalArgumentException("device cannot have an invalid address");
        }
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth is not enabled. Cannot set active audio device policy.");
            return 1;
        }
        try {
            return service.setActiveAudioDevicePolicy(this, activeAudioDevicePolicy, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            throw e.rethrowAsRuntimeException();
        }
    }

    @SystemApi
    public int getActiveAudioDevicePolicy() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.e(TAG, "Bluetooth is not enabled. Cannot get active audio device policy.");
            return 0;
        }
        try {
            return service.getActiveAudioDevicePolicy(this, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            throw e.rethrowAsRuntimeException();
        }
    }

    private static void log(String msg) {
        Log.d(TAG, msg);
    }

    public boolean setLeAudioStatus(int value) {
        if (value != 0 && value != 1 && value != 2) {
            throw new IllegalArgumentException(value + "is not a valid ble audio status value");
        }
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Bluetooth disabled,setLeAudioStatus failed");
            return false;
        }
        IBluetoothDeviceSocExt bluetoothDeviceExt = (IBluetoothDeviceSocExt) ExtLoader.type(IBluetoothDeviceSocExt.class).base(this).create();
        return bluetoothDeviceExt.setLeAudioStatus(service, this.mAttributionSource, this, value);
    }

    public int getLeAudioStatus() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Bluetooth disabled,getLeAudioStatus failed");
            return 0;
        }
        IBluetoothDeviceSocExt bluetoothDeviceExt = (IBluetoothDeviceSocExt) ExtLoader.type(IBluetoothDeviceSocExt.class).base(this).create();
        return bluetoothDeviceExt.getLeAudioStatus(service, this.mAttributionSource, this);
    }

    public boolean isLeAudioDevice() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "BT not enabled,isLeAudioDevice failed");
            return false;
        }
        IBluetoothDeviceSocExt bluetoothDeviceExt = (IBluetoothDeviceSocExt) ExtLoader.type(IBluetoothDeviceSocExt.class).base(this).create();
        return bluetoothDeviceExt.isLeAudioDevice(service, this.mAttributionSource, this.mAddress);
    }

    public boolean isConnectableDevice() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "BT not enabled,isConnectableDevice failed");
            return false;
        }
        IBluetoothDeviceSocExt bluetoothDeviceExt = (IBluetoothDeviceSocExt) ExtLoader.type(IBluetoothDeviceSocExt.class).base(this).create();
        return bluetoothDeviceExt.isConnectableDevice(service, this.mAttributionSource, this.mAddress);
    }

    public BluetoothDevice findBrDevice() {
        IBluetooth service = getService();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Bluetooth disabled,findBrDevice failed");
            return null;
        }
        IBluetoothDeviceSocExt bluetoothDeviceExt = (IBluetoothDeviceSocExt) ExtLoader.type(IBluetoothDeviceSocExt.class).base(this).create();
        return bluetoothDeviceExt.findBrDevice(service, this.mAttributionSource, this.mAddress);
    }

    public List<BluetoothDevice> findLeAudioDevices() {
        IBluetooth service = getService();
        List<BluetoothDevice> defaultValue = new ArrayList<>();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Bluetooth disabled,findLeAudioDevices failed");
            return defaultValue;
        }
        IBluetoothDeviceSocExt bluetoothDeviceExt = (IBluetoothDeviceSocExt) ExtLoader.type(IBluetoothDeviceSocExt.class).base(this).create();
        return bluetoothDeviceExt.findLeAudioDevices(service, this.mAttributionSource, this.mAddress);
    }

    public boolean isLeOnlyDevice() {
        BluetoothClass btClass = getBluetoothClass();
        if (btClass == null) {
            return false;
        }
        int deviceClass = btClass.getClassOfDevice() & 16384;
        int deviceType = getType();
        if (deviceClass == 16384 && deviceType == 2) {
            return true;
        }
        return false;
    }
}
