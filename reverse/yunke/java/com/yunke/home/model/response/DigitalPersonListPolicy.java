package com.yunke.home.model.response;
public final class DigitalPersonListPolicy {
    public static final com.yunke.home.model.response.DigitalPersonListPolicy INSTANCE = None;
    public static final long LIST_POLL_INTERVAL_MS = 10000;
    public static final long SILENT_REFRESH_THROTTLE_MS = 2000;

    static DigitalPersonListPolicy()
    {
        com.yunke.home.model.response.DigitalPersonListPolicy.INSTANCE = new com.yunke.home.model.response.DigitalPersonListPolicy();
        return;
    }

    private DigitalPersonListPolicy()
    {
        return;
    }

    public static synthetic boolean shouldThrottle$default(com.yunke.home.model.response.DigitalPersonListPolicy p7, long p8, long p10, long p12, int p14, Object p15)
    {
        if ((p14 & 4) != 0) {
            p12 = 2000;
        }
        return p7.shouldThrottle(p8, p10, p12);
    }

    public final boolean isCarouselBusy(com.yunke.home.model.response.HBCarouselInfo p5)
    {
        if (p5 != 0) {
            boolean v0_1 = p5.getConfig_enable();
            if ((v0_1) && (v0_1.intValue() == 1)) {
                int v5_1 = p5.getState();
                if (v5_1 != 0) {
                    boolean v0_0 = v5_1.getTask_status();
                    if (((!v0_0) || (v0_0.intValue() != 1)) && (((!v0_0) || (v0_0.intValue() != 2)) && (((!v0_0) || (v0_0.intValue() != 3)) && ((!v0_0) || (v0_0.intValue() != 4))))) {
                        if (((!v0_0) || (v0_0.intValue() != 6)) && (((!v0_0) || (v0_0.intValue() != -2)) && ((!v0_0) || (v0_0.intValue() != -3)))) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_1.is_in_progress(), Boolean.TRUE)) {
                                int v5_2 = v5_1.getGen_status();
                                if ((v5_2 == 0) || (v5_2.intValue() != 1)) {
                                    return 0;
                                }
                            }
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        return 1;
                    }
                } else {
                    return 0;
                }
            }
        }
        return 0;
    }

    public final boolean isTransitional(int p2, int p3)
    {
        if (p2 == 0) {
            if (p3 == 0) {
                return 0;
            } else {
                return 1;
            }
        } else {
            if ((p2 == 1) || (p2 == 2)) {
                return 1;
            } else {
                return 0;
            }
        }
    }

    public final boolean shouldPoll(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "scripts");
        int v4_1 = 0;
        if ((p5 == null) || (!p5.isEmpty())) {
            java.util.Iterator v5_1 = p5.iterator();
            while (v5_1.hasNext()) {
                boolean v0_2 = ((com.yunke.home.model.response.HBScriptInfo) v5_1.next());
                boolean v1_0 = v0_2.getExternal_room_info();
                com.yunke.home.model.response.DigitalPersonListPolicy v2 = com.yunke.home.model.response.DigitalPersonListPolicy.INSTANCE;
                if ((v2.isTransitional(v1_0.getPush_status(), v1_0.getRoom_id())) || (v2.isCarouselBusy(v0_2.getCarousel()))) {
                    v4_1 = 1;
                    break;
                }
            }
            return v4_1;
        } else {
            return 0;
        }
    }

    public final boolean shouldPollWhileVisible(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "scripts");
        if ((!p3) || (!this.shouldPoll(p2))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean shouldThrottle(long p3, long p5, long p7)
    {
        if ((p5 == 0) || ((p3 - p5) >= p7)) {
            return 0;
        } else {
            return 1;
        }
    }
}
