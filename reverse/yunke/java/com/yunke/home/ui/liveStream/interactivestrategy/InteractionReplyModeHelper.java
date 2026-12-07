package com.yunke.home.ui.liveStream.interactivestrategy;
public final class InteractionReplyModeHelper {
    public static final com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper a;

    static InteractionReplyModeHelper()
    {
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper.a = new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper();
        return;
    }

    private InteractionReplyModeHelper()
    {
        return;
    }

    public final int a(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mode");
        kotlin.NoWhenBranchMatchedException v1_7 = com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$a.a[p2.ordinal()];
        if (v1_7 == 1) {
            return 0;
        } else {
            if (v1_7 == 2) {
                return 100;
            } else {
                if (v1_7 == 3) {
                    return -1;
                } else {
                    if (v1_7 != 4) {
                        kotlin.NoWhenBranchMatchedException v1_4 = new kotlin.NoWhenBranchMatchedException;
                        v1_4();
                        throw v1_4;
                    } else {
                        return kotlin.ranges.a.l(p3, 1, 99);
                    }
                }
            }
        }
    }

    public final com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode b(int p1)
    {
        if (p1 == -1) {
            return com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BOTH;
        } else {
            if (p1 == 0) {
                return com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.SCREEN_ONLY;
            } else {
                if (p1 == 100) {
                    return com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.VOICE_ONLY;
                } else {
                    return com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BY_RATIO;
                }
            }
        }
    }
}
