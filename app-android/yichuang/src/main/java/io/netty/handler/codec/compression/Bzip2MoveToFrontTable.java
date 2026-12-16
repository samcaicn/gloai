package io.netty.handler.codec.compression;

import android.hardware.fingerprint.FingerprintManagerExtImpl;
import androidx.exifinterface.media.ExifInterface;
import com.android.internal.midi.MidiConstants;
import com.motion.core.olive.decoder.utils.AppConst;
import com.oplus.hardware.cryptoeng.CryptoEngManager;
import com.oplus.telephony.NvItems;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import java.io.ObjectStreamConstants;
import vendor.mediatek.hardware.mbrain.MBrain_Event;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class Bzip2MoveToFrontTable {
    private final byte[] mtf = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, MBrain_Event.MB_CAMERA_CUSTOMIZE, 32, 33, 34, 35, 36, MBrain_Event.MB_GNSS_CUSTOMIZE, MBrain_Event.MB_GNSS_EVENT_NOTIFY, MBrain_Event.MB_MD_CUSTOMIZE, MBrain_Event.MB_MD_NOTIFY, MBrain_Event.MB_JAVA_CUSTOMIZE, 42, MBrain_Event.MB_JAVA_SET_INFO, 44, MBrain_Event.MB_LICENSE_VERIFY, MBrain_Event.MB_GPU_SET_INFO, MBrain_Event.MB_GPU_GET_INFO, 48, 49, 50, 51, 52, 53, CryptoEngManager.CommandId.CE_CMD_GET_SECURETYPE, 55, 56, NvItems.UIM_CONFIG_PARAMS_FRONT_BYTE_LENGTH, 58, 59, CryptoEngManager.CommandId.CE_CMD_CRYPTO_SUPPORT, HttpConstants.EQUALS, 62, 63, 64, 65, 66, 67, 68, 69, AppConst.MP_HEX_46, 71, 72, AppConst.MP_HEX_49, 74, 75, 76, AppConst.MP_HEX_4D, 78, 79, AppConst.MP_HEX_50, 81, 82, 83, 84, 85, 86, 87, 88, 89, CryptoEngManager.CommandId.CE_CMD_ENGINEER, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_FASTUP_LIFT_AIDL, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_FAST_AIDL, 112, 113, 114, 115, 116, ObjectStreamConstants.TC_ARRAY, ObjectStreamConstants.TC_CLASS, ObjectStreamConstants.TC_BLOCKDATA, ObjectStreamConstants.TC_ENDBLOCKDATA, ObjectStreamConstants.TC_RESET, ObjectStreamConstants.TC_BLOCKDATALONG, ObjectStreamConstants.TC_EXCEPTION, ObjectStreamConstants.TC_LONGSTRING, 125, 126, Byte.MAX_VALUE, Byte.MIN_VALUE, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -126, -125, -124, -123, -122, -121, -120, -119, -118, -117, -116, -115, -114, -113, MidiConstants.STATUS_NOTE_ON, -111, -110, -109, -108, -107, -106, -105, -104, -103, -102, -101, -100, -99, -98, -97, MidiConstants.STATUS_POLYPHONIC_AFTERTOUCH, -95, -94, -93, -92, -91, -90, -89, -88, -87, -86, -85, -84, -83, -82, -81, MidiConstants.STATUS_CONTROL_CHANGE, -79, -78, -77, -76, -75, -74, -73, -72, -71, -70, -69, -68, -67, -66, -65, -64, -63, -62, -61, -60, -59, -58, -57, -56, -55, -54, -53, -52, -51, -50, -49, MidiConstants.STATUS_CHANNEL_PRESSURE, -47, -46, -45, -44, -43, -42, -41, -40, ExifInterface.MARKER_EOI, -38, -37, -36, -35, -34, -33, MidiConstants.STATUS_PITCH_BEND, ExifInterface.MARKER_APP1, -30, -29, -28, -27, -26, -25, -24, -23, -22, -21, -20, -19, -18, -17, -16, MidiConstants.STATUS_MIDI_TIME_CODE, MidiConstants.STATUS_SONG_POSITION, MidiConstants.STATUS_SONG_SELECT, -12, -11, -10, -9, -8, -7, -6, -5, -4, -3, -2, -1};

    public byte indexToFront(int i2) {
        byte[] bArr = this.mtf;
        byte b2 = bArr[i2];
        System.arraycopy((Object) bArr, 0, (Object) bArr, 1, i2);
        this.mtf[0] = b2;
        return b2;
    }

    public int valueToFront(byte b2) {
        byte[] bArr = this.mtf;
        int i2 = 0;
        byte b3 = bArr[0];
        if (b2 != b3) {
            bArr[0] = b2;
            while (b2 != b3) {
                i2++;
                byte[] bArr2 = this.mtf;
                byte b4 = bArr2[i2];
                bArr2[i2] = b3;
                b3 = b4;
            }
        }
        return i2;
    }
}
