package com.yunke.lib_common.log;
public final class BinderWatchPolicyKt {
    public static final int BINDER_COUNT_HARD = 1800;
    public static final int BINDER_COUNT_RELEASE = 1200;
    public static final int BINDER_COUNT_WARN = 1500;
    public static final int BINDER_RECORD_STEP = 100;
    public static final long BINDER_RESTART_COOLDOWN_MS = 1800000;
    public static final long BINDER_RESTART_MIN_GAP_REMAIN_MS = 1500;
    public static final long BINDER_RESTART_POLL_MS = 1000;
    public static final long BINDER_RESTART_QUIET_MS = 2000;

    public static final boolean binderCountsWorthRecording(com.yunke.lib_common.log.BinderCounts p4, com.yunke.lib_common.log.BinderCounts p5, int p6)
    {
        p5.getClass();
        if (p5.getReadable()) {
            if (p4 != 0) {
                if ((Math.abs((p5.getProxy() - p4.getProxy())) < p6) && (Math.abs((p5.getLocal() - p4.getLocal())) < p6)) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static synthetic boolean binderCountsWorthRecording$default(com.yunke.lib_common.log.BinderCounts p0, com.yunke.lib_common.log.BinderCounts p1, int p2, int p3, Object p4)
    {
        if ((p3 & 4) != 0) {
            p2 = 100;
        }
        return com.yunke.lib_common.log.BinderWatchPolicyKt.binderCountsWorthRecording(p0, p1, p2);
    }

    public static final com.yunke.lib_common.log.BinderRestartBlock binderRestartBlock(com.yunke.lib_common.log.BinderRestartSnapshot p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4, long p5, long p7)
    {
        p2.getClass();
        p3.getClass();
        p4.getClass();
        if (!p2.getCallBusy()) {
            if (!p2.getRemoteTakeover()) {
                if (p2.getQuietMs() >= p5) {
                    if (!p2.getHangupPopupOpen()) {
                        if (!p2.getReportInFlight()) {
                            if (!p2.getAssistantBusy()) {
                                if ((!p2.getHasActiveTask()) || (p2.getGapRemainMs() >= p7)) {
                                    if (!((Boolean) p3.invoke()).booleanValue()) {
                                        if (((Boolean) p4.invoke()).booleanValue()) {
                                            return com.yunke.lib_common.log.BinderRestartBlock.NONE;
                                        } else {
                                            return com.yunke.lib_common.log.BinderRestartBlock.CANNOT_RELAUNCH;
                                        }
                                    } else {
                                        return com.yunke.lib_common.log.BinderRestartBlock.LINE_BUSY;
                                    }
                                } else {
                                    return com.yunke.lib_common.log.BinderRestartBlock.DIAL_PENDING;
                                }
                            } else {
                                return com.yunke.lib_common.log.BinderRestartBlock.ASSISTANT_BUSY;
                            }
                        } else {
                            return com.yunke.lib_common.log.BinderRestartBlock.REPORTING;
                        }
                    } else {
                        return com.yunke.lib_common.log.BinderRestartBlock.HANGUP_POPUP;
                    }
                } else {
                    return com.yunke.lib_common.log.BinderRestartBlock.JUST_CHANGED;
                }
            } else {
                return com.yunke.lib_common.log.BinderRestartBlock.REMOTE_TAKEOVER;
            }
        } else {
            return com.yunke.lib_common.log.BinderRestartBlock.IN_CALL;
        }
    }

    public static synthetic com.yunke.lib_common.log.BinderRestartBlock binderRestartBlock$default(com.yunke.lib_common.log.BinderRestartSnapshot p7, kotlin.jvm.functions.Function0 p8, kotlin.jvm.functions.Function0 p9, long p10, long p12, int p14, Object p15)
    {
        if ((p14 & 8) != 0) {
            p10 = 2000;
        }
        if ((p14 & 16) != 0) {
            p12 = 1500;
        }
        return com.yunke.lib_common.log.BinderWatchPolicyKt.binderRestartBlock(p7, p8, p9, p10, p12);
    }

    public static final boolean binderRestartLatched(com.yunke.lib_common.log.BinderCounts p4, com.yunke.lib_common.log.BinderCounts p5, boolean p6, long p7, long p9, long p11, int p13, int p14, int p15)
    {
        p4.getClass();
        p5.getClass();
        if (p5.getReadable()) {
            if (!p6) {
                if ((p9 <= 0) || ((p7 - p9) >= p11)) {
                    if ((!com.yunke.lib_common.log.BinderWatchPolicyKt.crossed(p4.getProxy(), p5.getProxy(), p13, p14)) && (!com.yunke.lib_common.log.BinderWatchPolicyKt.crossed(p4.getLocal(), p5.getLocal(), p13, p14))) {
                        return 0;
                    } else {
                        return 1;
                    }
                } else {
                    return 0;
                }
            } else {
                if (p5.getPeak() < p15) {
                    return 0;
                } else {
                    return 1;
                }
            }
        } else {
            return p6;
        }
    }

    public static synthetic boolean binderRestartLatched$default(com.yunke.lib_common.log.BinderCounts p15, com.yunke.lib_common.log.BinderCounts p16, boolean p17, long p18, long p20, long p22, int p24, int p25, int p26, int p27, Object p28)
    {
        long v10;
        if ((p27 & 32) == 0) {
            v10 = p22;
        } else {
            v10 = 1800000;
        }
        int v12;
        if ((p27 & 64) == 0) {
            v12 = p24;
        } else {
            v12 = 1500;
        }
        int v13;
        if ((p27 & 128) == 0) {
            v13 = p25;
        } else {
            v13 = 1800;
        }
        int v14;
        if ((p27 & 256) == 0) {
            v14 = p26;
        } else {
            v14 = 1200;
        }
        return com.yunke.lib_common.log.BinderWatchPolicyKt.binderRestartLatched(p15, p16, p17, p18, p20, v10, v12, v13, v14);
    }

    private static final boolean crossed(int p1, int p2, int p3, int p4)
    {
        if (p2 < p4) {
            if ((p1 < p3) || (p2 <= p1)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }
}
