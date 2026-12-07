package com.yunke.earphonehub;
public final class AudioChannel {
    public static final int AMBIENT = 4;
    public static final int CALL_ALL = 3;
    public static final int CUSTOMER = 2;
    public static final com.yunke.earphonehub.AudioChannel INSTANCE = None;
    public static final int WEARER = 1;

    static AudioChannel()
    {
        com.yunke.earphonehub.AudioChannel.INSTANCE = new com.yunke.earphonehub.AudioChannel();
        return;
    }

    private AudioChannel()
    {
        return;
    }

    public final int allowedFor(int p1)
    {
        if (p1 == 1) {
            return 3;
        } else {
            if (p1 == 2) {
                return 4;
            } else {
                return 0;
            }
        }
    }
}
