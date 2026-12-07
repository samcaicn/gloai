package com.yunke.lib_common.log;
public final class CrashResumeFlag {
    public static final com.yunke.lib_common.log.CrashResumeFlag INSTANCE = None;
    private static final String KEY_AT = "crash_resume_requested_at";

    static CrashResumeFlag()
    {
        com.yunke.lib_common.log.CrashResumeFlag.INSTANCE = new com.yunke.lib_common.log.CrashResumeFlag();
        return;
    }

    private CrashResumeFlag()
    {
        return;
    }

    public final boolean consumeIfFresh(long p10)
    {
        boolean v9_0 = com.yunke.lib_common.util.SharedManage.INSTANCE;
        long v3 = v9_0.getLong("crash_resume_requested_at", 0);
        if (v3 != 0) {
            v9_0.putLong("crash_resume_requested_at", 0);
        }
        return com.yunke.lib_common.log.CrashResumeFlagPolicyKt.crashResumeFlagFresh(v3, System.currentTimeMillis(), p10);
    }

    public final void mark()
    {
        com.yunke.lib_common.util.SharedManage.INSTANCE.putLong("crash_resume_requested_at", System.currentTimeMillis());
        return;
    }
}
