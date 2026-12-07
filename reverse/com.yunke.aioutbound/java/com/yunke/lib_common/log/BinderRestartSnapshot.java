package com.yunke.lib_common.log;
public final class BinderRestartSnapshot {
    private final boolean assistantBusy;
    private final boolean callBusy;
    private final long gapRemainMs;
    private final boolean hangupPopupOpen;
    private final boolean hasActiveTask;
    private final long quietMs;
    private final boolean remoteTakeover;
    private final boolean reportInFlight;

    public BinderRestartSnapshot(boolean p1, long p2, boolean p4, boolean p5, boolean p6, boolean p7, boolean p8, long p9)
    {
        this.callBusy = p1;
        this.quietMs = p2;
        this.remoteTakeover = p4;
        this.hangupPopupOpen = p5;
        this.reportInFlight = p6;
        this.assistantBusy = p7;
        this.hasActiveTask = p8;
        this.gapRemainMs = p9;
        return;
    }

    public static synthetic com.yunke.lib_common.log.BinderRestartSnapshot copy$default(com.yunke.lib_common.log.BinderRestartSnapshot p0, boolean p1, long p2, boolean p4, boolean p5, boolean p6, boolean p7, boolean p8, long p9, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.callBusy;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.quietMs;
        }
        if ((p11 & 4) != 0) {
            p4 = p0.remoteTakeover;
        }
        if ((p11 & 8) != 0) {
            p5 = p0.hangupPopupOpen;
        }
        if ((p11 & 16) != 0) {
            p6 = p0.reportInFlight;
        }
        if ((p11 & 32) != 0) {
            p7 = p0.assistantBusy;
        }
        if ((p11 & 64) != 0) {
            p8 = p0.hasActiveTask;
        }
        if ((p11 & 128) != 0) {
            p9 = p0.gapRemainMs;
        }
        return p0.copy(p1, p2, p4, p5, p6, p7, p8, p9);
    }

    public final boolean component1()
    {
        return this.callBusy;
    }

    public final long component2()
    {
        return this.quietMs;
    }

    public final boolean component3()
    {
        return this.remoteTakeover;
    }

    public final boolean component4()
    {
        return this.hangupPopupOpen;
    }

    public final boolean component5()
    {
        return this.reportInFlight;
    }

    public final boolean component6()
    {
        return this.assistantBusy;
    }

    public final boolean component7()
    {
        return this.hasActiveTask;
    }

    public final long component8()
    {
        return this.gapRemainMs;
    }

    public final com.yunke.lib_common.log.BinderRestartSnapshot copy(boolean p1, long p2, boolean p4, boolean p5, boolean p6, boolean p7, boolean p8, long p9)
    {
        return new com.yunke.lib_common.log.BinderRestartSnapshot(p1, p2, p4, p5, p6, p7, p8, p9);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_common.log.BinderRestartSnapshot)) {
                if (this.callBusy == ((com.yunke.lib_common.log.BinderRestartSnapshot) p8).callBusy) {
                    if (this.quietMs == ((com.yunke.lib_common.log.BinderRestartSnapshot) p8).quietMs) {
                        if (this.remoteTakeover == ((com.yunke.lib_common.log.BinderRestartSnapshot) p8).remoteTakeover) {
                            if (this.hangupPopupOpen == ((com.yunke.lib_common.log.BinderRestartSnapshot) p8).hangupPopupOpen) {
                                if (this.reportInFlight == ((com.yunke.lib_common.log.BinderRestartSnapshot) p8).reportInFlight) {
                                    if (this.assistantBusy == ((com.yunke.lib_common.log.BinderRestartSnapshot) p8).assistantBusy) {
                                        if (this.hasActiveTask == ((com.yunke.lib_common.log.BinderRestartSnapshot) p8).hasActiveTask) {
                                            if (this.gapRemainMs == ((com.yunke.lib_common.log.BinderRestartSnapshot) p8).gapRemainMs) {
                                                return 1;
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final boolean getAssistantBusy()
    {
        return this.assistantBusy;
    }

    public final boolean getCallBusy()
    {
        return this.callBusy;
    }

    public final long getGapRemainMs()
    {
        return this.gapRemainMs;
    }

    public final boolean getHangupPopupOpen()
    {
        return this.hangupPopupOpen;
    }

    public final boolean getHasActiveTask()
    {
        return this.hasActiveTask;
    }

    public final long getQuietMs()
    {
        return this.quietMs;
    }

    public final boolean getRemoteTakeover()
    {
        return this.remoteTakeover;
    }

    public final boolean getReportInFlight()
    {
        return this.reportInFlight;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.gapRemainMs) + qq0.c(qq0.c(qq0.c(qq0.c(qq0.c(ee.b((Boolean.hashCode(this.callBusy) * 31), 31, this.quietMs), 31, this.remoteTakeover), 31, this.hangupPopupOpen), 31, this.reportInFlight), 31, this.assistantBusy), 31, this.hasActiveTask));
    }

    public String toString()
    {
        String v0_0 = this.callBusy;
        long v1 = this.quietMs;
        boolean v3 = this.remoteTakeover;
        boolean v4 = this.hangupPopupOpen;
        boolean v5 = this.reportInFlight;
        boolean v6 = this.assistantBusy;
        boolean v7 = this.hasActiveTask;
        long v8 = this.gapRemainMs;
        String v11_2 = new StringBuilder;
        v11_2("BinderRestartSnapshot(callBusy=");
        v11_2.append(v0_0);
        v11_2.append(", quietMs=");
        v11_2.append(v1);
        v11_2.append(", remoteTakeover=");
        v11_2.append(v3);
        v11_2.append(", hangupPopupOpen=");
        v11_2.append(v4);
        v11_2.append(", reportInFlight=");
        v11_2.append(v5);
        v11_2.append(", assistantBusy=");
        v11_2.append(v6);
        v11_2.append(", hasActiveTask=");
        v11_2.append(v7);
        v11_2.append(", gapRemainMs=");
        return ax3.q(v11_2, v8, ")");
    }
}
