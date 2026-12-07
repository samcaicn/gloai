package com.yunke.lib_common.util;
public final class ReportRetryCutoff {
    public static final int FIX_VERSION_CODE = 2003;
    public static final com.yunke.lib_common.util.ReportRetryCutoff INSTANCE = None;
    private static final String TAG = "ReportRetryCutoff";

    static ReportRetryCutoff()
    {
        com.yunke.lib_common.util.ReportRetryCutoff.INSTANCE = new com.yunke.lib_common.util.ReportRetryCutoff();
        return;
    }

    private ReportRetryCutoff()
    {
        return;
    }

    public final long minCreateTime()
    {
        long v3 = com.yunke.lib_common.util.SharedManage.INSTANCE.getLong("key_report_retry_since_version_2003", 0);
        if (v3 <= 0) {
            return 9223372036854775807;
        } else {
            return v3;
        }
    }

    public final void recordFirstUpgradeIfNeeded(android.content.Context p7)
    {
        p7.getClass();
        if (com.yunke.lib_common.util.SharedManage.INSTANCE.getLong("key_report_retry_since_version_2003", 0) <= 0) {
            String v6_16 = com.yunke.lib_common.util.AppUtil.INSTANCE;
            int v1_0 = v6_16.getVersionCode(p7);
            if (v1_0 >= 2003) {
                try {
                    int vtmp4 = v6_16.getVersionCode(p7);
                    String v6_5 = kotlin.Result.constructor-impl(Long.valueOf(p7.getPackageManager().getPackageInfo(p7.getPackageName(), 0).lastUpdateTime));
                } catch (String v6_6) {
                    v6_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_6));
                }
                if (kotlin.Result.exceptionOrNull-impl(v6_5) != null) {
                    v6_5 = Long.valueOf(System.currentTimeMillis());
                }
                String v6_11 = kotlin.ranges.RangesKt.coerceAtLeast(((Number) v6_5).longValue(), 1);
                com.yunke.lib_common.util.SharedManage.INSTANCE.putLong("key_report_retry_since_version_2003", v6_11);
                StringBuilder v0_2 = new StringBuilder("记录首次 versionCode>=2003 补传下界 cutoff=");
                v0_2.append(v6_11);
                v0_2.append(" versionCode=");
                v0_2.append(v1_0);
                com.yunke.lib_common.util.LogUtil.w("ReportRetryCutoff", v0_2.toString());
                return;
            } else {
                ee.y(v1_0, "跳过记录补传下界：versionCode=", " < 2003", "ReportRetryCutoff");
                return;
            }
        } else {
            return;
        }
    }
}
