package com.yunke.lib_common.log;
public final class CrashResumeFlagPolicyKt {

    public static final boolean crashResumeFlagFresh(long p2, long p4, long p6)
    {
        if (p2 > 0) {
            if ((p4 - p2) > p6) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }
}
