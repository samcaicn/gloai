package com.yunke.earphonehub;
public final class CallState {
    public static final int CONNECTED = 3;
    public static final int DIALING = 1;
    public static final int IDLE = 0;
    public static final com.yunke.earphonehub.CallState INSTANCE = None;
    public static final int RINGING = 2;
    public static final int UNKNOWN = 255;

    static CallState()
    {
        com.yunke.earphonehub.CallState.INSTANCE = new com.yunke.earphonehub.CallState();
        return;
    }

    private CallState()
    {
        return;
    }

    public final String name(int p2)
    {
        if (p2 == -1) {
            return "UNKNOWN";
        } else {
            if (p2 == 0) {
                return "IDLE";
            } else {
                if (p2 == 1) {
                    return "DIALING";
                } else {
                    if (p2 == 2) {
                        return "RINGING";
                    } else {
                        if (p2 == 3) {
                            return "CONNECTED";
                        } else {
                            return qq0.f(p2, "UNKNOWN(", ")");
                        }
                    }
                }
            }
        }
    }
}
