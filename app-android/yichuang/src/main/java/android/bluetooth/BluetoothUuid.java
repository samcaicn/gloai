package android.bluetooth;

import android.accessibilityservice.AccessibilityTrace;
import android.annotation.SystemApi;
import android.os.ParcelUuid;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.HashSet;
import java.util.UUID;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothUuid {

    @SystemApi
    public static final int UUID_BYTES_128_BIT = 16;

    @SystemApi
    public static final int UUID_BYTES_16_BIT = 2;

    @SystemApi
    public static final int UUID_BYTES_32_BIT = 4;

    @SystemApi
    public static final ParcelUuid A2DP_SINK = ParcelUuid.fromString("0000110B-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid A2DP_SOURCE = ParcelUuid.fromString("0000110A-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid ADV_AUDIO_DIST = ParcelUuid.fromString("0000110D-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid HSP = ParcelUuid.fromString("00001108-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid HSP_AG = ParcelUuid.fromString("00001112-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid HSP_HS = ParcelUuid.fromString("00001131-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid HFP = ParcelUuid.fromString("0000111E-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid HFP_AG = ParcelUuid.fromString("0000111F-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid AVRCP = ParcelUuid.fromString("0000110E-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid AVRCP_CONTROLLER = ParcelUuid.fromString("0000110F-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid AVRCP_TARGET = ParcelUuid.fromString("0000110C-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid OBEX_OBJECT_PUSH = ParcelUuid.fromString("00001105-0000-1000-8000-00805f9b34fb");

    @SystemApi
    public static final ParcelUuid HID = ParcelUuid.fromString("00001124-0000-1000-8000-00805f9b34fb");

    @SystemApi
    public static final ParcelUuid HOGP = ParcelUuid.fromString("00001812-0000-1000-8000-00805f9b34fb");

    @SystemApi
    public static final ParcelUuid PANU = ParcelUuid.fromString("00001115-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid NAP = ParcelUuid.fromString("00001116-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid BNEP = ParcelUuid.fromString("0000000f-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid PBAP_PCE = ParcelUuid.fromString("0000112e-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid PBAP_PSE = ParcelUuid.fromString("0000112f-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid MAP = ParcelUuid.fromString("00001134-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid MNS = ParcelUuid.fromString("00001133-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid MAS = ParcelUuid.fromString("00001132-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid SAP = ParcelUuid.fromString("0000112D-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid HEARING_AID = ParcelUuid.fromString("0000FDF0-0000-1000-8000-00805f9b34fb");

    @SystemApi
    public static final ParcelUuid HAS = ParcelUuid.fromString("00001854-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid MFI_HAS = ParcelUuid.fromString("7D74F4BD-C74A-4431-862C-CCE884371592");

    @SystemApi
    public static final ParcelUuid LE_AUDIO = ParcelUuid.fromString("0000184E-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid DIP = ParcelUuid.fromString("00001200-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid VOLUME_CONTROL = ParcelUuid.fromString("00001844-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid GENERIC_MEDIA_CONTROL = ParcelUuid.fromString("00001849-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid MEDIA_CONTROL = ParcelUuid.fromString("00001848-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid COORDINATED_SET = ParcelUuid.fromString("00001846-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid CAP = ParcelUuid.fromString("00001853-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid BATTERY = ParcelUuid.fromString("0000180F-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid BASS = ParcelUuid.fromString("0000184F-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid TMAP = ParcelUuid.fromString("00001855-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static final ParcelUuid BASE_UUID = ParcelUuid.fromString("00000000-0000-1000-8000-00805F9B34FB");
    public static ParcelUuid ADVANCE_HEARINGAID_UUID = ParcelUuid.fromString("00006AD2-0000-1000-8000-00805F9B34FB");
    public static ParcelUuid ADVANCE_MEDIA_T_UUID = ParcelUuid.fromString("00006AD0-0000-1000-8000-00805F9B34FB");
    public static ParcelUuid ADVANCE_MEDIA_P_UUID = ParcelUuid.fromString("00006AD1-0000-1000-8000-00805F9B34FB");
    public static ParcelUuid ADVANCE_MEDIA_G_UUID = ParcelUuid.fromString("00006AD3-0000-1000-8000-00805F9B34FB");
    public static ParcelUuid ADVANCE_MEDIA_W_UUID = ParcelUuid.fromString("2587db3c-ce70-4fc9-935f-777ab4188fd7");
    public static ParcelUuid ADVANCE_VOICE_P_UUID = ParcelUuid.fromString("00006AD4-0000-1000-8000-00805F9B34FB");
    public static ParcelUuid ADVANCE_VOICE_T_UUID = ParcelUuid.fromString("00006AD5-0000-1000-8000-00805F9B34FB");

    @SystemApi
    public static boolean containsAnyUuid(ParcelUuid[] uuidA, ParcelUuid[] uuidB) {
        if (uuidA == null && uuidB == null) {
            return true;
        }
        if (uuidA == null) {
            if (uuidB.length == 0) {
                return true;
            }
            return false;
        }
        if (uuidB == null) {
            if (uuidA.length == 0) {
                return true;
            }
            return false;
        }
        HashSet<ParcelUuid> uuidSet = new HashSet<>(Arrays.asList(uuidA));
        for (ParcelUuid uuid : uuidB) {
            if (uuidSet.contains(uuid)) {
                return true;
            }
        }
        return false;
    }

    private static int getServiceIdentifierFromParcelUuid(ParcelUuid parcelUuid) {
        UUID uuid = parcelUuid.getUuid();
        long value = (uuid.getMostSignificantBits() & (-4294967296L)) >>> 32;
        return (int) value;
    }

    @SystemApi
    public static ParcelUuid parseUuidFrom(byte[] uuidBytes) {
        long shortUuid;
        if (uuidBytes == null) {
            throw new IllegalArgumentException("uuidBytes cannot be null");
        }
        int length = uuidBytes.length;
        if (length == 2 || length == 4 || length == 16) {
            if (length == 16) {
                ByteBuffer buf = ByteBuffer.wrap(uuidBytes).order(ByteOrder.LITTLE_ENDIAN);
                long msb = buf.getLong(8);
                long lsb = buf.getLong(0);
                return new ParcelUuid(new UUID(msb, lsb));
            }
            if (length == 2) {
                long shortUuid2 = uuidBytes[0] & 255;
                shortUuid = shortUuid2 + ((uuidBytes[1] & 255) << 8);
            } else {
                long shortUuid3 = uuidBytes[0] & 255;
                shortUuid = ((uuidBytes[3] & 255) << 24) + shortUuid3 + ((uuidBytes[1] & 255) << 8) + ((uuidBytes[2] & 255) << 16);
            }
            long msb2 = BASE_UUID.getUuid().getMostSignificantBits() + (shortUuid << 32);
            long lsb2 = BASE_UUID.getUuid().getLeastSignificantBits();
            return new ParcelUuid(new UUID(msb2, lsb2));
        }
        throw new IllegalArgumentException("uuidBytes length invalid - " + length);
    }

    public static byte[] uuidToBytes(ParcelUuid uuid) {
        if (uuid == null) {
            throw new IllegalArgumentException("uuid cannot be null");
        }
        if (is16BitUuid(uuid)) {
            int uuidVal = getServiceIdentifierFromParcelUuid(uuid);
            return new byte[]{(byte) (uuidVal & 255), (byte) ((65280 & uuidVal) >> 8)};
        }
        if (is32BitUuid(uuid)) {
            int uuidVal2 = getServiceIdentifierFromParcelUuid(uuid);
            return new byte[]{(byte) (uuidVal2 & 255), (byte) ((65280 & uuidVal2) >> 8), (byte) ((16711680 & uuidVal2) >> 16), (byte) (((-16777216) & uuidVal2) >> 24)};
        }
        long msb = uuid.getUuid().getMostSignificantBits();
        long lsb = uuid.getUuid().getLeastSignificantBits();
        byte[] uuidBytes = new byte[16];
        ByteBuffer buf = ByteBuffer.wrap(uuidBytes).order(ByteOrder.LITTLE_ENDIAN);
        buf.putLong(8, msb);
        buf.putLong(0, lsb);
        return uuidBytes;
    }

    public static boolean is16BitUuid(ParcelUuid parcelUuid) {
        UUID uuid = parcelUuid.getUuid();
        return uuid.getLeastSignificantBits() == BASE_UUID.getUuid().getLeastSignificantBits() && (uuid.getMostSignificantBits() & (-281470681743361L)) == AccessibilityTrace.FLAGS_INPUT_FILTER;
    }

    public static boolean is32BitUuid(ParcelUuid parcelUuid) {
        UUID uuid = parcelUuid.getUuid();
        return uuid.getLeastSignificantBits() == BASE_UUID.getUuid().getLeastSignificantBits() && !is16BitUuid(parcelUuid) && (uuid.getMostSignificantBits() & 4294967295L) == AccessibilityTrace.FLAGS_INPUT_FILTER;
    }

    private BluetoothUuid() {
    }
}
