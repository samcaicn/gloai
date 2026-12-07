package com.yunke.api.live.model;
public final class TaskAgent {
    private final int voiceVolume;

    public TaskAgent(int p1)
    {
        this.voiceVolume = p1;
        return;
    }

    public static synthetic com.yunke.api.live.model.TaskAgent copy$default(com.yunke.api.live.model.TaskAgent p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.voiceVolume;
        }
        return p0.copy(p1);
    }

    public final int component1()
    {
        return this.voiceVolume;
    }

    public final com.yunke.api.live.model.TaskAgent copy(int p1)
    {
        this = new com.yunke.api.live.model.TaskAgent;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.api.live.model.TaskAgent)) {
                if (this.voiceVolume == ((com.yunke.api.live.model.TaskAgent) p4).voiceVolume) {
                    return 1;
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

    public final int getVoiceVolume()
    {
        return this.voiceVolume;
    }

    public int hashCode()
    {
        return Integer.hashCode(this.voiceVolume);
    }

    public String toString()
    {
        String v2_1 = this.voiceVolume;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("TaskAgent(voiceVolume=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
