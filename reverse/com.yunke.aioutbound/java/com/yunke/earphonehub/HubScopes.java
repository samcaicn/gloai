package com.yunke.earphonehub;
public final class HubScopes {
    private static final java.util.Set ALL = None;
    public static final String AUDIO_AMBIENT = "audio.ambient";
    public static final String AUDIO_CALL_CUSTOMER = "audio.call.customer";
    public static final String AUDIO_CALL_WEARER = "audio.call.wearer";
    public static final String BUTTON = "button";
    public static final com.yunke.earphonehub.HubScopes INSTANCE = None;
    public static final String RECORD_AMBIENT = "record.ambient";
    public static final String RECORD_CALL = "record.call";
    public static final String STATE = "state";

    static HubScopes()
    {
        com.yunke.earphonehub.HubScopes.INSTANCE = new com.yunke.earphonehub.HubScopes();
        String v3 = "record.ambient";
        String v5 = "audio.call.customer";
        com.yunke.earphonehub.HubScopes.ALL = kotlin.collections.SetsKt.setOf(new String[] {"state", "button"}));
        return;
    }

    private HubScopes()
    {
        return;
    }

    public final java.util.Set forAudio(int p1, int p2)
    {
        if ((p2 != 0) && (((~ com.yunke.earphonehub.AudioChannel.INSTANCE.allowedFor(p1)) & p2) == 0)) {
            java.util.Set v0_6 = kotlin.collections.SetsKt.createSetBuilder();
            if ((p2 & 1) != 0) {
                v0_6.add("audio.call.wearer");
            }
            if ((p2 & 2) != 0) {
                v0_6.add("audio.call.customer");
            }
            if ((p2 & 4) != 0) {
                v0_6.add("audio.ambient");
            }
            return kotlin.collections.SetsKt.build(v0_6);
        } else {
            return 0;
        }
    }

    public final String forRecording(int p1)
    {
        if (p1 == 1) {
            return "record.call";
        } else {
            if (p1 == 2) {
                return "record.ambient";
            } else {
                return 0;
            }
        }
    }

    public final java.util.Set getALL()
    {
        return com.yunke.earphonehub.HubScopes.ALL;
    }
}
