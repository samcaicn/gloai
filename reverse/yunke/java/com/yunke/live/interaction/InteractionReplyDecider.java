package com.yunke.live.interaction;
public final class InteractionReplyDecider {
    public static final com.yunke.live.interaction.InteractionReplyDecider a;

    static InteractionReplyDecider()
    {
        com.yunke.live.interaction.InteractionReplyDecider.a = new com.yunke.live.interaction.InteractionReplyDecider();
        return;
    }

    private InteractionReplyDecider()
    {
        return;
    }

    public final com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel a(int p2)
    {
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_10 = com.yunke.live.interaction.InteractionReplyDecider$a.a[this.b(p2).ordinal()];
        if (v1_10 == 1) {
            return com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.SCREEN;
        } else {
            if (v1_10 == 2) {
                return com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE;
            } else {
                if (v1_10 == 3) {
                    return com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH;
                } else {
                    if (v1_10 != 4) {
                        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_4 = new kotlin.NoWhenBranchMatchedException;
                        v1_4();
                        throw v1_4;
                    } else {
                        if (kotlin.random.Random.Default.nextInt(100) >= p2) {
                            return com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.SCREEN;
                        } else {
                            return com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE;
                        }
                    }
                }
            }
        }
    }

    public final com.yunke.live.interaction.InteractionReplyDecider$ReplyMode b(int p1)
    {
        if (p1 == -1) {
            return com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.BOTH;
        } else {
            if (p1 == 0) {
                return com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.SCREEN_ONLY;
            } else {
                if (p1 == 100) {
                    return com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.VOICE_ONLY;
                } else {
                    return com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.BY_RATIO;
                }
            }
        }
    }
}
