package com.android.internal.telephony.satellite;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.Context;
import android.os.AsyncResult;
import android.os.Binder;
import android.os.PersistableBundle;
import android.telephony.Rlog;
import android.telephony.SubscriptionManager;
import android.telephony.satellite.AntennaPosition;
import android.telephony.satellite.NtnSignalStrength;
import android.telephony.satellite.PointingInfo;
import android.telephony.satellite.SatelliteCapabilities;
import android.telephony.satellite.SatelliteDatagram;
import android.telephony.satellite.SatelliteManager;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.SimultaneousCallingTracker$$ExternalSyntheticLambda0;
import com.android.internal.telephony.data.KeepaliveStatus;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.internal.telephony.util.TelephonyUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.IntUnaryOperator;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class SatelliteServiceUtils {
    public static boolean isLastSosMessage(int i) {
        return i == 4 || i == 5;
    }

    public static boolean isSosMessage(int i) {
        return i == 1 || i == 4 || i == 5;
    }

    public static int fromSatelliteRadioTechnology(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        loge("Received invalid radio technology: " + i);
        return 0;
    }

    public static int fromSatelliteError(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            case 14:
                return 15;
            case 15:
                return 16;
            case 16:
                return 17;
            case 17:
                return 18;
            case 18:
                return 19;
            default:
                loge("Received invalid satellite service error: " + i);
                return 3;
        }
    }

    public static int fromSatelliteModemState(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            default:
                loge("Received invalid modem state: " + i);
                return -1;
        }
    }

    @Nullable
    public static SatelliteCapabilities fromSatelliteCapabilities(@Nullable android.telephony.satellite.stub.SatelliteCapabilities satelliteCapabilities) {
        if (satelliteCapabilities == null) {
            return null;
        }
        int[] iArr = satelliteCapabilities.supportedRadioTechnologies;
        if (iArr == null) {
            iArr = new int[0];
        }
        HashMap hashMap = new HashMap();
        int[] iArr2 = satelliteCapabilities.antennaPositionKeys;
        AntennaPosition[] antennaPositionArr = satelliteCapabilities.antennaPositionValues;
        if (iArr2 != null && antennaPositionArr != null && iArr2.length == antennaPositionArr.length) {
            for (int i = 0; i < iArr2.length; i++) {
                hashMap.put(Integer.valueOf(iArr2[i]), antennaPositionArr[i]);
            }
        }
        return new SatelliteCapabilities((Set) Arrays.stream(iArr).map(new IntUnaryOperator() { // from class: com.android.internal.telephony.satellite.SatelliteServiceUtils$$ExternalSyntheticLambda0
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i2) {
                return SatelliteServiceUtils.fromSatelliteRadioTechnology(i2);
            }
        }).boxed().collect(Collectors.toSet()), satelliteCapabilities.isPointingRequired, satelliteCapabilities.maxBytesPerOutgoingDatagram, hashMap);
    }

    @Nullable
    public static PointingInfo fromPointingInfo(android.telephony.satellite.stub.PointingInfo pointingInfo) {
        if (pointingInfo == null) {
            return null;
        }
        return new PointingInfo(pointingInfo.satelliteAzimuth, pointingInfo.satelliteElevation);
    }

    @Nullable
    public static SatelliteDatagram fromSatelliteDatagram(android.telephony.satellite.stub.SatelliteDatagram satelliteDatagram) {
        if (satelliteDatagram == null) {
            return null;
        }
        byte[] bArr = satelliteDatagram.data;
        if (bArr == null) {
            bArr = new byte[0];
        }
        return new SatelliteDatagram(bArr);
    }

    @Nullable
    public static NtnSignalStrength fromNtnSignalStrength(android.telephony.satellite.stub.NtnSignalStrength ntnSignalStrength) {
        return new NtnSignalStrength(ntnSignalStrength.signalStrengthLevel);
    }

    @Nullable
    public static android.telephony.satellite.stub.SatelliteDatagram toSatelliteDatagram(@Nullable SatelliteDatagram satelliteDatagram) {
        android.telephony.satellite.stub.SatelliteDatagram satelliteDatagram2 = new android.telephony.satellite.stub.SatelliteDatagram();
        satelliteDatagram2.data = satelliteDatagram.getSatelliteDatagram();
        return satelliteDatagram2;
    }

    public static int getSatelliteError(@NonNull AsyncResult asyncResult, @NonNull String str) {
        int i;
        SatelliteManager.SatelliteException satelliteException = asyncResult.exception;
        if (satelliteException == null) {
            i = 0;
        } else if (satelliteException instanceof SatelliteManager.SatelliteException) {
            int errorCode = satelliteException.getErrorCode();
            loge(str + " SatelliteException: " + asyncResult.exception);
            i = errorCode;
        } else {
            loge(str + " unknown exception: " + asyncResult.exception);
            i = 1;
        }
        logd(str + " error: " + i);
        return i;
    }

    public static int getValidSatelliteSubId(int i, @NonNull Context context) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (SubscriptionManagerService.getInstance().isActiveSubId(i, context.getOpPackageName(), context.getAttributionTag())) {
                return i;
            }
            Binder.restoreCallingIdentity(clearCallingIdentity);
            logd("getValidSatelliteSubId: use DEFAULT_SUBSCRIPTION_ID for subId=" + i);
            return KeepaliveStatus.INVALID_HANDLE;
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @NonNull
    public static Map<String, Set<Integer>> parseSupportedSatelliteServices(PersistableBundle persistableBundle) {
        HashMap hashMap = new HashMap();
        if (persistableBundle != null && !persistableBundle.isEmpty()) {
            for (String str : persistableBundle.keySet()) {
                if (TelephonyUtils.isValidPlmn(str)) {
                    HashSet hashSet = new HashSet();
                    for (int i : persistableBundle.getIntArray(str)) {
                        if (TelephonyUtils.isValidService(i)) {
                            hashSet.add(Integer.valueOf(i));
                        } else {
                            loge("parseSupportedSatelliteServices: invalid service type=" + i + " for plmn=" + str);
                        }
                    }
                    logd("parseSupportedSatelliteServices: plmn=" + str + ", supportedServicesSet=" + ((String) hashSet.stream().map(new SimultaneousCallingTracker$$ExternalSyntheticLambda0()).collect(Collectors.joining(","))));
                    hashMap.put(str, hashSet);
                } else {
                    loge("parseSupportedSatelliteServices: invalid plmn=" + str);
                }
            }
        }
        return hashMap;
    }

    @NonNull
    public static List<String> mergeStrLists(List<String> list, List<String> list2) {
        HashSet hashSet = new HashSet();
        hashSet.addAll(list);
        hashSet.addAll(list2);
        return hashSet.stream().toList();
    }

    @NonNull
    public static List<String> mergeStrLists(List<String> list, List<String> list2, List<String> list3) {
        HashSet hashSet = new HashSet();
        hashSet.addAll(list);
        hashSet.addAll(list2);
        hashSet.addAll(list3);
        return hashSet.stream().toList();
    }

    @Nullable
    public static Phone getPhone() {
        return PhoneFactory.getPhone(0);
    }

    @Nullable
    public static Phone getPhone(int i) {
        return PhoneFactory.getPhone(SubscriptionManager.getPhoneId(i));
    }

    private static void logd(@NonNull String str) {
        Rlog.d("SatelliteServiceUtils", str);
    }

    private static void loge(@NonNull String str) {
        Rlog.e("SatelliteServiceUtils", str);
    }
}
