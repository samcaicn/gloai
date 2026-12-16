package io.netty.handler.ssl;

import android.hardware.fingerprint.FingerprintManagerExtImpl;
import androidx.exifinterface.media.ExifInterface;
import com.android.internal.midi.MidiConstants;
import com.motion.core.olive.decoder.utils.AppConst;
import com.oplus.hardware.cryptoeng.CryptoEngManager;
import com.oplus.telephony.NvItems;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import io.netty.internal.tcnative.Buffer;
import io.netty.internal.tcnative.Library;
import io.netty.internal.tcnative.SSL;
import io.netty.internal.tcnative.SSLContext;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.NativeLibraryLoader;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import java.io.ByteArrayInputStream;
import java.io.ObjectStreamConstants;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import vendor.mediatek.hardware.mbrain.MBrain_Event;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class OpenSsl {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final Set<String> AVAILABLE_CIPHER_SUITES;
    private static final Set<String> AVAILABLE_JAVA_CIPHER_SUITES;
    private static final Set<String> AVAILABLE_OPENSSL_CIPHER_SUITES;
    public static final List<String> DEFAULT_CIPHERS;
    private static final boolean IS_BORINGSSL;
    public static final Set<String> SUPPORTED_PROTOCOLS_SET;
    private static final boolean SUPPORTS_HOSTNAME_VALIDATION;
    private static final boolean SUPPORTS_KEYMANAGER_FACTORY;
    private static final boolean SUPPORTS_OCSP;
    private static final boolean TLSV13_SUPPORTED;
    private static final Throwable UNAVAILABILITY_CAUSE;
    private static final boolean USE_KEYMANAGER_FACTORY;
    private static final InternalLogger logger;

    /* JADX WARN: Removed duplicated region for block: B:100:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e1 A[Catch: all -> 0x01ec, TRY_LEAVE, TryCatch #10 {all -> 0x01ec, blocks: (B:65:0x01da, B:67:0x01e1), top: B:64:0x01da }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02df  */
    static {
        /*
            Method dump skipped, instructions count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.OpenSsl.<clinit>():void");
    }

    private OpenSsl() {
    }

    @Deprecated
    public static Set<String> availableCipherSuites() {
        return availableOpenSslCipherSuites();
    }

    public static Set<String> availableJavaCipherSuites() {
        return AVAILABLE_JAVA_CIPHER_SUITES;
    }

    public static Set<String> availableOpenSslCipherSuites() {
        return AVAILABLE_OPENSSL_CIPHER_SUITES;
    }

    private static boolean doesSupportOcsp() {
        long j2;
        if (version() >= 268443648) {
            try {
                j2 = SSLContext.make(16, 1);
                try {
                    SSLContext.enableOcsp(j2, false);
                    if (j2 == -1) {
                        return true;
                    }
                    SSLContext.free(j2);
                    return true;
                } catch (Exception unused) {
                    if (j2 != -1) {
                        SSLContext.free(j2);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    if (j2 != -1) {
                        SSLContext.free(j2);
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                j2 = -1;
            } catch (Throwable th2) {
                th = th2;
                j2 = -1;
            }
        }
        return false;
    }

    private static boolean doesSupportProtocol(int i2, int i3) {
        if (i3 == 0) {
            return false;
        }
        try {
            long make = SSLContext.make(i2, 2);
            if (make != -1) {
                SSLContext.free(make);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void ensureAvailability() {
        Throwable th = UNAVAILABILITY_CAUSE;
        if (th != null) {
            throw ((Error) new UnsatisfiedLinkError("failed to load the required native library").initCause(th));
        }
    }

    private static boolean initializeTcNative(String str) {
        return Library.initialize("provided", str);
    }

    public static boolean isAlpnSupported() {
        return ((long) version()) >= 268443648;
    }

    public static boolean isAvailable() {
        return UNAVAILABILITY_CAUSE == null;
    }

    public static boolean isBoringSSL() {
        return IS_BORINGSSL;
    }

    public static boolean isCipherSuiteAvailable(String str) {
        String openSsl = CipherSuiteConverter.toOpenSsl(str, IS_BORINGSSL);
        if (openSsl != null) {
            str = openSsl;
        }
        return AVAILABLE_OPENSSL_CIPHER_SUITES.contains(str);
    }

    public static boolean isOcspSupported() {
        return SUPPORTS_OCSP;
    }

    public static boolean isTlsv13Supported() {
        return TLSV13_SUPPORTED;
    }

    private static void loadTcNative() {
        String normalizedOs = PlatformDependent.normalizedOs();
        String normalizedArch = PlatformDependent.normalizedArch();
        LinkedHashSet linkedHashSet = new LinkedHashSet(4);
        linkedHashSet.add("netty_tcnative_" + normalizedOs + '_' + normalizedArch);
        if ("linux".equalsIgnoreCase(normalizedOs)) {
            linkedHashSet.add("netty_tcnative_" + normalizedOs + '_' + normalizedArch + "_fedora");
        }
        linkedHashSet.add("netty_tcnative_" + normalizedArch);
        linkedHashSet.add("netty_tcnative");
        NativeLibraryLoader.loadFirstAvailable(SSL.class.getClassLoader(), (String[]) linkedHashSet.toArray(new String[0]));
    }

    public static long memoryAddress(ByteBuf byteBuf) {
        return byteBuf.hasMemoryAddress() ? byteBuf.memoryAddress() : Buffer.address(byteBuf.nioBuffer());
    }

    public static void releaseIfNeeded(ReferenceCounted referenceCounted) {
        if (referenceCounted.refCnt() > 0) {
            ReferenceCountUtil.safeRelease(referenceCounted);
        }
    }

    public static X509Certificate selfSignedCertificate() {
        return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(new byte[]{48, -126, 1, -92, 48, -126, 1, 13, MidiConstants.STATUS_POLYPHONIC_AFTERTOUCH, 3, 2, 1, 2, 2, 9, 0, -9, HttpConstants.EQUALS, 44, ObjectStreamConstants.TC_RESET, -118, -4, -45, -120, 48, 13, 6, 9, 42, -122, 72, -122, -9, 13, 1, 1, 5, 5, 0, 48, 19, 49, 17, 48, 15, 6, 3, 85, 4, 3, 19, 8, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_FASTUP_LIFT_AIDL, 101, 116, 116, ObjectStreamConstants.TC_RESET, MBrain_Event.MB_GPU_SET_INFO, 105, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_FAST_AIDL, 48, 32, 23, 13, 49, 55, 49, 48, 50, 48, 49, 56, 49, CryptoEngManager.CommandId.CE_CMD_GET_SECURETYPE, 51, CryptoEngManager.CommandId.CE_CMD_GET_SECURETYPE, CryptoEngManager.CommandId.CE_CMD_ENGINEER, 24, 15, NvItems.UIM_CONFIG_PARAMS_FRONT_BYTE_LENGTH, NvItems.UIM_CONFIG_PARAMS_FRONT_BYTE_LENGTH, NvItems.UIM_CONFIG_PARAMS_FRONT_BYTE_LENGTH, NvItems.UIM_CONFIG_PARAMS_FRONT_BYTE_LENGTH, 49, 50, 51, 49, 50, 51, 53, NvItems.UIM_CONFIG_PARAMS_FRONT_BYTE_LENGTH, 53, NvItems.UIM_CONFIG_PARAMS_FRONT_BYTE_LENGTH, CryptoEngManager.CommandId.CE_CMD_ENGINEER, 48, 19, 49, 17, 48, 15, 6, 3, 85, 4, 3, 19, 8, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_FASTUP_LIFT_AIDL, 101, 116, 116, ObjectStreamConstants.TC_RESET, MBrain_Event.MB_GPU_SET_INFO, 105, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_FAST_AIDL, 48, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -97, 48, 13, 6, 9, 42, -122, 72, -122, -9, 13, 1, 1, 1, 5, 0, 3, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -115, 0, 48, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -119, 2, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 0, -116, MBrain_Event.MB_GNSS_CUSTOMIZE, ObjectStreamConstants.TC_BLOCKDATALONG, -53, 28, MBrain_Event.MB_GPU_SET_INFO, 13, -90, MidiConstants.STATUS_SONG_POSITION, -33, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_FAST_AIDL, -108, -41, 59, CryptoEngManager.CommandId.CE_CMD_ENGINEER, ObjectStreamConstants.TC_LONGSTRING, 113, MidiConstants.STATUS_NOTE_ON, -66, -17, -102, 44, 13, 7, -33, -28, 24, -79, -126, -76, MBrain_Event.MB_MD_NOTIFY, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_FAST_AIDL, -126, -103, -102, 34, 11, MBrain_Event.MB_LICENSE_VERIFY, 16, -38, 63, 24, AppConst.MP_HEX_50, 24, 76, 88, -93, 96, 11, MBrain_Event.MB_GNSS_EVENT_NOTIFY, -19, -64, -11, 87, -49, -52, -65, 24, 36, -22, 53, 8, -42, 14, -121, 114, 6, 17, -82, 10, 92, -91, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 81, -12, -75, 105, -10, -106, 91, -38, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_FAST_AIDL, 50, NvItems.UIM_CONFIG_PARAMS_FRONT_BYTE_LENGTH, -97, -125, 109, 42, -87, -1, -19, AppConst.MP_HEX_50, 78, 49, -97, -4, 23, -2, -103, ObjectStreamConstants.TC_BLOCKDATALONG, -107, -43, 4, ExifInterface.MARKER_APP1, -21, CryptoEngManager.CommandId.CE_CMD_ENGINEER, MBrain_Event.MB_MD_CUSTOMIZE, -9, -106, 34, -101, -116, MBrain_Event.MB_CAMERA_CUSTOMIZE, -94, -84, AppConst.MP_HEX_50, -6, -78, -33, 87, -90, MBrain_Event.MB_CAMERA_CUSTOMIZE, 103, 100, 56, -103, -5, 11, 2, 3, 1, 0, 1, 48, 13, 6, 9, 42, -122, 72, -122, -9, 13, 1, 1, 5, 5, 0, 3, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 0, 112, MBrain_Event.MB_LICENSE_VERIFY, -73, 5, 64, 49, 59, 101, 51, AppConst.MP_HEX_49, MidiConstants.STATUS_POLYPHONIC_AFTERTOUCH, 62, 23, -84, CryptoEngManager.CommandId.CE_CMD_ENGINEER, -41, -58, 83, -20, -72, MBrain_Event.MB_GNSS_EVENT_NOTIFY, ObjectStreamConstants.TC_EXCEPTION, -108, -45, 28, 96, -122, -18, 30, 42, 86, 87, -87, -28, 107, FingerprintManagerExtImpl.FINGERPRINT_ACQUIRED_ENROLL_SLIDE_FASTUP_LIFT_AIDL, 11, -59, 91, 100, 101, -18, 26, -103, -78, MidiConstants.STATUS_CONTROL_CHANGE, -3, MBrain_Event.MB_GNSS_EVENT_NOTIFY, 113, 83, MidiConstants.STATUS_CHANNEL_PRESSURE, -108, 109, MBrain_Event.MB_JAVA_CUSTOMIZE, MidiConstants.STATUS_MIDI_TIME_CODE, 6, 112, 105, 7, -46, -11, -3, -51, MBrain_Event.MB_MD_NOTIFY, -66, -73, -83, -46, -94, -121, -88, 51, -106, -77, 109, 53, -7, ObjectStreamConstants.TC_EXCEPTION, 91, 75, -105, -22, 64, ObjectStreamConstants.TC_RESET, -72, -59, -21, -44, 84, 12, 9, ObjectStreamConstants.TC_ENDBLOCKDATA, 21, -26, 13, 49, -81, -58, -47, ObjectStreamConstants.TC_ARRAY, -44, -18, -17, ObjectStreamConstants.TC_LONGSTRING, 49, MidiConstants.STATUS_CHANNEL_PRESSURE, 19, 16, -41, 71, -52, -107, 99, -19, -29, 105, -93, -71, -38, -97, Byte.MIN_VALUE, -2, ObjectStreamConstants.TC_CLASS, ObjectStreamConstants.TC_BLOCKDATA, 49, -126, 109, ObjectStreamConstants.TC_BLOCKDATA}));
    }

    public static boolean supportsHostnameValidation() {
        return SUPPORTS_HOSTNAME_VALIDATION;
    }

    public static boolean supportsKeyManagerFactory() {
        return SUPPORTS_KEYMANAGER_FACTORY;
    }

    public static Throwable unavailabilityCause() {
        return UNAVAILABILITY_CAUSE;
    }

    public static boolean useKeyManagerFactory() {
        return USE_KEYMANAGER_FACTORY;
    }

    public static int version() {
        if (isAvailable()) {
            return SSL.version();
        }
        return -1;
    }

    public static String versionString() {
        if (isAvailable()) {
            return SSL.versionString();
        }
        return null;
    }
}
