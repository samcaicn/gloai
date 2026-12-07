package com.yunke.home.model.response;
public final class DigitalPersonPrepPolicy {
    public static final com.yunke.home.model.response.DigitalPersonPrepPolicy INSTANCE;

    static DigitalPersonPrepPolicy()
    {
        com.yunke.home.model.response.DigitalPersonPrepPolicy.INSTANCE = new com.yunke.home.model.response.DigitalPersonPrepPolicy();
        return;
    }

    private DigitalPersonPrepPolicy()
    {
        return;
    }

    public final com.yunke.home.model.response.ExistingRoomDisposition resolveExistingRoom(int p1, int p2)
    {
        if (p1 != 0) {
            if (p2 != 1) {
                if ((p2 != 2) && (p2 != 3)) {
                    return com.yunke.home.model.response.ExistingRoomDisposition.COLD_START;
                } else {
                    return com.yunke.home.model.response.ExistingRoomDisposition.ALREADY_PUSHING;
                }
            } else {
                return com.yunke.home.model.response.ExistingRoomDisposition.PUSH_READY;
            }
        } else {
            return com.yunke.home.model.response.ExistingRoomDisposition.COLD_START;
        }
    }

    public final com.yunke.home.model.response.MergeWaitPhase resolveMergeWait(int p1)
    {
        if (p1 == 0) {
            return com.yunke.home.model.response.MergeWaitPhase.COMPOSING;
        } else {
            if (p1 == 1) {
                return com.yunke.home.model.response.MergeWaitPhase.READY_TO_PUSH;
            } else {
                if ((p1 == 2) || (p1 == 3)) {
                    return com.yunke.home.model.response.MergeWaitPhase.ALREADY_PUSHING;
                } else {
                    return com.yunke.home.model.response.MergeWaitPhase.FAILED;
                }
            }
        }
    }
}
