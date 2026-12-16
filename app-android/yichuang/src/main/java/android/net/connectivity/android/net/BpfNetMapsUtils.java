package android.net.connectivity.android.net;

import android.net.ConnectivityManager;
import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.net.connectivity.com.android.net.module.util.IBpfMap;
import android.net.connectivity.com.android.net.module.util.Struct;
import android.os.ServiceSpecificException;
import android.os.UserHandle;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Pair;
import java.util.Iterator;
import java.util.StringJoiner;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class BpfNetMapsUtils {
    private static final long sMaskDropIfSet;
    private static final long sMaskDropIfUnset;

    static {
        long maskDropIfSet = 0;
        long maskDropIfUnset = 0;
        Iterator<Integer> it = BpfNetMapsConstants.ALLOW_CHAINS.iterator();
        while (it.hasNext()) {
            int chain = it.next().intValue();
            long match = getMatchByFirewallChain(chain);
            maskDropIfUnset |= match;
        }
        Iterator<Integer> it2 = BpfNetMapsConstants.DENY_CHAINS.iterator();
        while (it2.hasNext()) {
            int chain2 = it2.next().intValue();
            long match2 = getMatchByFirewallChain(chain2);
            maskDropIfSet |= match2;
        }
        sMaskDropIfSet = maskDropIfSet;
        sMaskDropIfUnset = maskDropIfUnset;
    }

    private BpfNetMapsUtils() {
    }

    public static long getMatchByFirewallChain(int chain) {
        switch (chain) {
            case 1:
                return 4L;
            case 2:
                return 8L;
            case 3:
                return 16L;
            case 4:
                return 32L;
            case 5:
                return 64L;
            case 6:
                return BpfNetMapsConstants.BACKGROUND_MATCH;
            case 7:
                return 512L;
            case 8:
                return BpfNetMapsConstants.OEM_DENY_2_MATCH;
            case 9:
                return BpfNetMapsConstants.OEM_DENY_3_MATCH;
            case 10:
                return 1L;
            case 11:
                return 2L;
            case 12:
                return BpfNetMapsConstants.PENALTY_BOX_ADMIN_MATCH;
            default:
                throw new ServiceSpecificException(OsConstants.EINVAL, "Invalid firewall chain: " + chain);
        }
    }

    public static boolean isFirewallAllowList(int chain) {
        if (BpfNetMapsConstants.ALLOW_CHAINS.contains(Integer.valueOf(chain)) || BpfNetMapsConstants.METERED_ALLOW_CHAINS.contains(Integer.valueOf(chain))) {
            return true;
        }
        if (BpfNetMapsConstants.DENY_CHAINS.contains(Integer.valueOf(chain)) || BpfNetMapsConstants.METERED_DENY_CHAINS.contains(Integer.valueOf(chain))) {
            return false;
        }
        throw new ServiceSpecificException(OsConstants.EINVAL, "Invalid firewall chain: " + chain);
    }

    public static String matchToString(long matchMask) {
        if (matchMask == 0) {
            return "NO_MATCH";
        }
        StringJoiner sj = new StringJoiner(" ");
        for (Pair<Long, String> match : BpfNetMapsConstants.MATCH_LIST) {
            long matchFlag = ((Long) match.first).longValue();
            String matchName = (String) match.second;
            if ((matchMask & matchFlag) != 0) {
                sj.add(matchName);
                matchMask &= ~matchFlag;
            }
        }
        if (matchMask != 0) {
            sj.add("UNKNOWN_MATCH(" + matchMask + ")");
        }
        return sj.toString();
    }

    public static void throwIfPreT(String msg) {
        if (!SdkLevel.isAtLeastT()) {
            throw new UnsupportedOperationException(msg);
        }
    }

    public static boolean isChainEnabled(IBpfMap<Struct.S32, Struct.U32> configurationMap, int chain) {
        throwIfPreT("isChainEnabled is not available on pre-T devices");
        long match = getMatchByFirewallChain(chain);
        try {
            Struct.U32 config = configurationMap.getValue(BpfNetMapsConstants.UID_RULES_CONFIGURATION_KEY);
            return (config.val & match) != 0;
        } catch (ErrnoException e) {
            throw new ServiceSpecificException(e.errno, "Unable to get firewall chain status: " + Os.strerror(e.errno));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getUidRule(android.net.connectivity.com.android.net.module.util.IBpfMap<android.net.connectivity.com.android.net.module.util.Struct.S32, android.net.connectivity.android.net.UidOwnerValue> r9, int r10, int r11) {
        /*
            java.lang.String r0 = "getUidRule is not available on pre-T devices"
            throwIfPreT(r0)
            long r0 = getMatchByFirewallChain(r10)
            boolean r2 = isFirewallAllowList(r10)
            android.net.connectivity.com.android.net.module.util.Struct$S32 r3 = new android.net.connectivity.com.android.net.module.util.Struct$S32     // Catch: android.system.ErrnoException -> L2c
            r3.<init>(r11)     // Catch: android.system.ErrnoException -> L2c
            android.net.connectivity.com.android.net.module.util.Struct r3 = r9.getValue(r3)     // Catch: android.system.ErrnoException -> L2c
            android.net.connectivity.android.net.UidOwnerValue r3 = (android.net.connectivity.android.net.UidOwnerValue) r3     // Catch: android.system.ErrnoException -> L2c
            r4 = 1
            if (r3 == 0) goto L26
            long r5 = r3.rule     // Catch: android.system.ErrnoException -> L2c
            long r5 = r5 & r0
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L26
            r5 = r4
            goto L27
        L26:
            r5 = 0
        L27:
            if (r5 != r2) goto L2a
            goto L2b
        L2a:
            r4 = 2
        L2b:
            return r4
        L2c:
            r3 = move-exception
            android.os.ServiceSpecificException r4 = new android.os.ServiceSpecificException
            int r5 = r3.errno
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Unable to get uid rule status: "
            java.lang.StringBuilder r6 = r6.append(r7)
            int r7 = r3.errno
            java.lang.String r7 = android.system.Os.strerror(r7)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r4.<init>(r5, r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.connectivity.android.net.BpfNetMapsUtils.getUidRule(android.net.connectivity.com.android.net.module.util.IBpfMap, int, int):int");
    }

    public static int getUidNetworkingBlockedReasons(int uid, IBpfMap<Struct.S32, Struct.U32> configurationMap, IBpfMap<Struct.S32, UidOwnerValue> uidOwnerMap, IBpfMap<Struct.S32, Struct.U8> dataSaverEnabledMap) {
        try {
            try {
                long uidRuleConfig = configurationMap.getValue(BpfNetMapsConstants.UID_RULES_CONFIGURATION_KEY).val;
                try {
                } catch (ErrnoException e) {
                    e = e;
                    throw new ServiceSpecificException(e.errno, "Unable to get firewall chain status: " + Os.strerror(e.errno));
                }
                try {
                    UidOwnerValue value = uidOwnerMap.getValue(new Struct.S32(uid));
                    long uidMatch = value != null ? value.rule : 0L;
                    long blockingMatches = ((~uidMatch) & uidRuleConfig & sMaskDropIfUnset) | (uidRuleConfig & uidMatch & sMaskDropIfSet);
                    int blockedReasons = 0;
                    if ((16 & blockingMatches) != 0) {
                        blockedReasons = 0 | 1;
                    }
                    if ((4 & blockingMatches) != 0) {
                        blockedReasons |= 2;
                    }
                    if ((8 & blockingMatches) != 0) {
                        blockedReasons |= 4;
                    }
                    if ((32 & blockingMatches) != 0) {
                        blockedReasons |= 8;
                    }
                    if ((64 & blockingMatches) != 0) {
                        blockedReasons |= 32;
                    }
                    if ((BpfNetMapsConstants.BACKGROUND_MATCH & blockingMatches) != 0) {
                        blockedReasons |= 64;
                    }
                    if ((3584 & blockingMatches) != 0) {
                        blockedReasons |= 128;
                    }
                    if ((2 & uidMatch) != 0) {
                        blockedReasons |= ConnectivityManager.BLOCKED_METERED_REASON_USER_RESTRICTED;
                    }
                    if ((BpfNetMapsConstants.PENALTY_BOX_ADMIN_MATCH & uidMatch) != 0) {
                        blockedReasons |= ConnectivityManager.BLOCKED_METERED_REASON_ADMIN_DISABLED;
                    }
                    if ((1 & uidMatch) == 0 && getDataSaverEnabled(dataSaverEnabledMap)) {
                        return blockedReasons | ConnectivityManager.BLOCKED_METERED_REASON_DATA_SAVER;
                    }
                    return blockedReasons;
                } catch (ErrnoException e2) {
                    e = e2;
                    throw new ServiceSpecificException(e.errno, "Unable to get firewall chain status: " + Os.strerror(e.errno));
                }
            } catch (ErrnoException e3) {
                e = e3;
            }
        } catch (ErrnoException e4) {
            e = e4;
        }
    }

    public static boolean isUidNetworkingBlocked(int uid, boolean isNetworkMetered, IBpfMap<Struct.S32, Struct.U32> configurationMap, IBpfMap<Struct.S32, UidOwnerValue> uidOwnerMap, IBpfMap<Struct.S32, Struct.U8> dataSaverEnabledMap) {
        throwIfPreT("isUidBlockedByFirewallChains is not available on pre-T devices");
        if (UserHandle.getAppId(uid) < 10000) {
            return false;
        }
        int blockedReasons = getUidNetworkingBlockedReasons(uid, configurationMap, uidOwnerMap, dataSaverEnabledMap);
        return isNetworkMetered ? blockedReasons != 0 : (65535 & blockedReasons) != 0;
    }

    public static boolean getDataSaverEnabled(IBpfMap<Struct.S32, Struct.U8> dataSaverEnabledMap) {
        throwIfPreT("getDataSaverEnabled is not available on pre-T devices");
        try {
            return dataSaverEnabledMap.getValue(BpfNetMapsConstants.DATA_SAVER_ENABLED_KEY).val == 1;
        } catch (ErrnoException e) {
            throw new ServiceSpecificException(e.errno, "Unable to get data saver: " + Os.strerror(e.errno));
        }
    }
}
