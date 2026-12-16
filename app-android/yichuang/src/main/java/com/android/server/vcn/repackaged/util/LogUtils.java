package com.android.server.vcn.repackaged.util;

import android.os.ParcelUuid;
import com.android.internal.util.HexDump;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class LogUtils {
    public static String getHashedSubscriptionGroup(ParcelUuid uuid) {
        if (uuid == null) {
            return null;
        }
        return HexDump.toHexString(uuid.hashCode());
    }
}
