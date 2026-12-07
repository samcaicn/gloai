package com.yunke.api.live.model;
public final class LiveTypeKt {

    public static final com.yunke.api.live.model.LiveType intToLiveType(int p3)
    {
        java.util.Iterator v0_1 = com.yunke.api.live.model.LiveType.getEntries().iterator();
        while (v0_1.hasNext()) {
            com.yunke.api.live.model.LiveType v1_2 = v0_1.next();
            if (((com.yunke.api.live.model.LiveType) v1_2).getValue() == p3) {
            }
            com.yunke.api.live.model.LiveType v1_0 = ((com.yunke.api.live.model.LiveType) v1_2);
            if (v1_0 != null) {
                return v1_0;
            } else {
                return com.yunke.api.live.model.LiveType.LIVE_VIDEO;
            }
        }
        v1_2 = 0;
    }
}
