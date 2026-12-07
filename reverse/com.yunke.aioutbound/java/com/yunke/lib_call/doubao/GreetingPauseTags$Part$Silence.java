package com.yunke.lib_call.doubao;
public final class GreetingPauseTags$Part$Silence extends up1 {
    public final long a;

    public GreetingPauseTags$Part$Silence(long p1)
    {
        this.a = p1;
        return;
    }

    public final boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.lib_call.doubao.GreetingPauseTags$Part$Silence)) {
                if (this.a == ((com.yunke.lib_call.doubao.GreetingPauseTags$Part$Silence) p6).a) {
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

    public final int hashCode()
    {
        return Long.hashCode(this.a);
    }

    public final String toString()
    {
        return s12.e(this.a, "Silence(durationMs=", ")");
    }
}
