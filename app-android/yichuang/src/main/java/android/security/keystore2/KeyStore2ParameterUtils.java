package android.security.keystore2;

import android.app.AppGlobals;
import android.hardware.biometrics.BiometricManager;
import android.hardware.security.keymint.KeyParameter;
import android.hardware.security.keymint.KeyParameterValue;
import android.security.GateKeeper;
import android.security.keymaster.KeymasterArguments;
import android.security.keymaster.KeymasterDefs;
import android.security.keystore.UserAuthArgs;
import android.system.keystore2.Authorization;
import java.math.BigInteger;
import java.security.ProviderException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public abstract class KeyStore2ParameterUtils {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static KeyParameter makeBool(int tag) {
        int type = KeymasterDefs.getTagType(tag);
        if (type != 1879048192) {
            throw new IllegalArgumentException("Not a boolean tag: " + tag);
        }
        KeyParameter p = new KeyParameter();
        p.tag = tag;
        p.value = KeyParameterValue.boolValue(true);
        return p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static KeyParameter makeEnum(int tag, int v) {
        KeyParameter kp = new KeyParameter();
        kp.tag = tag;
        switch (tag) {
            case KeymasterDefs.KM_TAG_ALGORITHM /* 268435458 */:
                kp.value = KeyParameterValue.algorithm(v);
                return kp;
            case KeymasterDefs.KM_TAG_EC_CURVE /* 268435466 */:
                kp.value = KeyParameterValue.ecCurve(v);
                return kp;
            case 268435760:
                kp.value = KeyParameterValue.securityLevel(v);
                return kp;
            case KeymasterDefs.KM_TAG_USER_AUTH_TYPE /* 268435960 */:
                kp.value = KeyParameterValue.hardwareAuthenticatorType(v);
                return kp;
            case KeymasterDefs.KM_TAG_ORIGIN /* 268436158 */:
                kp.value = KeyParameterValue.origin(v);
                return kp;
            case KeymasterDefs.KM_TAG_PURPOSE /* 536870913 */:
                kp.value = KeyParameterValue.keyPurpose(v);
                return kp;
            case KeymasterDefs.KM_TAG_BLOCK_MODE /* 536870916 */:
                kp.value = KeyParameterValue.blockMode(v);
                return kp;
            case KeymasterDefs.KM_TAG_DIGEST /* 536870917 */:
            case KeymasterDefs.KM_TAG_RSA_OAEP_MGF_DIGEST /* 536871115 */:
                kp.value = KeyParameterValue.digest(v);
                return kp;
            case KeymasterDefs.KM_TAG_PADDING /* 536870918 */:
                kp.value = KeyParameterValue.paddingMode(v);
                return kp;
            default:
                throw new IllegalArgumentException("Not an enum or repeatable enum tag: " + tag);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static KeyParameter makeInt(int tag, int v) {
        int type = KeymasterDefs.getTagType(tag);
        if (type != 805306368 && type != 1073741824) {
            throw new IllegalArgumentException("Not an int or repeatable int tag: " + tag);
        }
        KeyParameter p = new KeyParameter();
        p.tag = tag;
        p.value = KeyParameterValue.integer(v);
        return p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static KeyParameter makeLong(int tag, long v) {
        int type = KeymasterDefs.getTagType(tag);
        if (type != 1342177280 && type != -1610612736) {
            throw new IllegalArgumentException("Not a long or repeatable long tag: " + tag);
        }
        KeyParameter p = new KeyParameter();
        p.tag = tag;
        p.value = KeyParameterValue.longInteger(v);
        return p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static KeyParameter makeBytes(int tag, byte[] b) {
        if (KeymasterDefs.getTagType(tag) != -1879048192) {
            throw new IllegalArgumentException("Not a bytes tag: " + tag);
        }
        KeyParameter p = new KeyParameter();
        p.tag = tag;
        p.value = KeyParameterValue.blob(b);
        return p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static KeyParameter makeBignum(int tag, BigInteger b) {
        if (KeymasterDefs.getTagType(tag) != Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Not a bignum tag: " + tag);
        }
        KeyParameter p = new KeyParameter();
        p.tag = tag;
        p.value = KeyParameterValue.blob(b.toByteArray());
        return p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static KeyParameter makeDate(int tag, Date date) {
        if (KeymasterDefs.getTagType(tag) != 1610612736) {
            throw new IllegalArgumentException("Not a date tag: " + tag);
        }
        KeyParameter p = new KeyParameter();
        p.tag = tag;
        p.value = KeyParameterValue.dateTime(date.getTime());
        return p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isSecureHardware(int securityLevel) {
        return securityLevel == 1 || securityLevel == 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long getUnsignedInt(Authorization param) {
        if (KeymasterDefs.getTagType(param.keyParameter.tag) != 805306368) {
            throw new IllegalArgumentException("Not an int tag: " + param.keyParameter.tag);
        }
        return param.keyParameter.value.getInteger() & KeymasterArguments.UINT32_MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Date getDate(Authorization param) {
        if (KeymasterDefs.getTagType(param.keyParameter.tag) != 1610612736) {
            throw new IllegalArgumentException("Not a date tag: " + param.keyParameter.tag);
        }
        if (param.keyParameter.value.getDateTime() < 0) {
            throw new IllegalArgumentException("Date Value too large: " + param.keyParameter.value.getDateTime());
        }
        return new Date(param.keyParameter.value.getDateTime());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void forEachSetFlag(int flags, Consumer<Integer> consumer) {
        int offset = 0;
        while (flags != 0) {
            if ((flags & 1) == 1) {
                consumer.accept(Integer.valueOf(1 << offset));
            }
            offset++;
            flags >>>= 1;
        }
    }

    private static long getRootSid() {
        long rootSid = GateKeeper.getSecureUserId();
        if (rootSid == 0) {
            throw new IllegalStateException("Secure lock screen must be enabled to create keys requiring user authentication");
        }
        return rootSid;
    }

    private static void addSids(List<KeyParameter> params, UserAuthArgs spec) {
        if (spec.getUserAuthenticationType() == 3) {
            if (spec.getBoundToSpecificSecureUserId() != 0) {
                params.add(makeLong(KeymasterDefs.KM_TAG_USER_SECURE_ID, spec.getBoundToSpecificSecureUserId()));
                return;
            } else {
                params.add(makeLong(KeymasterDefs.KM_TAG_USER_SECURE_ID, getRootSid()));
                return;
            }
        }
        List<Long> sids = new ArrayList<>();
        if ((spec.getUserAuthenticationType() & 2) != 0) {
            BiometricManager bm = (BiometricManager) AppGlobals.getInitialApplication().getSystemService(BiometricManager.class);
            long[] biometricSids = bm.getAuthenticatorIds();
            if (biometricSids.length == 0) {
                throw new IllegalStateException("At least one biometric must be enrolled to create keys requiring user authentication for every use");
            }
            if (spec.getBoundToSpecificSecureUserId() != 0) {
                sids.add(Long.valueOf(spec.getBoundToSpecificSecureUserId()));
            } else if (spec.isInvalidatedByBiometricEnrollment()) {
                for (long sid : biometricSids) {
                    sids.add(Long.valueOf(sid));
                }
            } else {
                sids.add(Long.valueOf(getRootSid()));
            }
        } else if ((spec.getUserAuthenticationType() & 1) != 0) {
            sids.add(Long.valueOf(getRootSid()));
        } else {
            throw new IllegalStateException("Invalid or no authentication type specified.");
        }
        for (int i = 0; i < sids.size(); i++) {
            params.add(makeLong(KeymasterDefs.KM_TAG_USER_SECURE_ID, sids.get(i).longValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addUserAuthArgs(List<KeyParameter> args, UserAuthArgs spec) {
        if (spec.isUserConfirmationRequired()) {
            args.add(makeBool(KeymasterDefs.KM_TAG_TRUSTED_CONFIRMATION_REQUIRED));
        }
        if (spec.isUserPresenceRequired()) {
            args.add(makeBool(KeymasterDefs.KM_TAG_TRUSTED_USER_PRESENCE_REQUIRED));
        }
        if (spec.isUnlockedDeviceRequired()) {
            args.add(makeBool(KeymasterDefs.KM_TAG_UNLOCKED_DEVICE_REQUIRED));
        }
        if (!spec.isUserAuthenticationRequired()) {
            args.add(makeBool(KeymasterDefs.KM_TAG_NO_AUTH_REQUIRED));
            return;
        }
        addSids(args, spec);
        args.add(makeEnum(KeymasterDefs.KM_TAG_USER_AUTH_TYPE, spec.getUserAuthenticationType()));
        if (spec.getUserAuthenticationValidityDurationSeconds() != 0) {
            args.add(makeInt(KeymasterDefs.KM_TAG_AUTH_TIMEOUT, spec.getUserAuthenticationValidityDurationSeconds()));
        }
        if (spec.isUserAuthenticationValidWhileOnBody()) {
            if (spec.getUserAuthenticationValidityDurationSeconds() == 0) {
                throw new ProviderException("Key validity extension while device is on-body is not supported for keys requiring fingerprint authentication");
            }
            args.add(makeBool(KeymasterDefs.KM_TAG_ALLOW_WHILE_ON_BODY));
        }
    }
}
