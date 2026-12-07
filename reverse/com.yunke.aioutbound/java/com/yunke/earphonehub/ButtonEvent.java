package com.yunke.earphonehub;
public final class ButtonEvent implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.earphonehub.ButtonEvent$Companion Companion = None;
    private static final int VERSION = 1;
    private final int ear;
    private final long elapsedRealtimeMs;
    private final int gesture;
    private final long seq;

    static ButtonEvent()
    {
        com.yunke.earphonehub.ButtonEvent.Companion = new com.yunke.earphonehub.ButtonEvent$Companion(0);
        com.yunke.earphonehub.ButtonEvent.CREATOR = new com.yunke.earphonehub.ButtonEvent$Companion$CREATOR$1();
        return;
    }

    public ButtonEvent(int p1, int p2, long p3, long p5)
    {
        this.gesture = p1;
        this.ear = p2;
        this.elapsedRealtimeMs = p3;
        this.seq = p5;
        return;
    }

    public static synthetic com.yunke.earphonehub.ButtonEvent copy$default(com.yunke.earphonehub.ButtonEvent p0, int p1, int p2, long p3, long p5, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.gesture;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.ear;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.elapsedRealtimeMs;
        }
        if ((p7 & 8) != 0) {
            p5 = p0.seq;
        }
        return p0.copy(p1, p2, p3, p5);
    }

    public final int component1()
    {
        return this.gesture;
    }

    public final int component2()
    {
        return this.ear;
    }

    public final long component3()
    {
        return this.elapsedRealtimeMs;
    }

    public final long component4()
    {
        return this.seq;
    }

    public final com.yunke.earphonehub.ButtonEvent copy(int p1, int p2, long p3, long p5)
    {
        return new com.yunke.earphonehub.ButtonEvent(p1, p2, p3, p5);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.earphonehub.ButtonEvent)) {
                if (this.gesture == ((com.yunke.earphonehub.ButtonEvent) p8).gesture) {
                    if (this.ear == ((com.yunke.earphonehub.ButtonEvent) p8).ear) {
                        if (this.elapsedRealtimeMs == ((com.yunke.earphonehub.ButtonEvent) p8).elapsedRealtimeMs) {
                            if (this.seq == ((com.yunke.earphonehub.ButtonEvent) p8).seq) {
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
            return 1;
        }
    }

    public final int getEar()
    {
        return this.ear;
    }

    public final long getElapsedRealtimeMs()
    {
        return this.elapsedRealtimeMs;
    }

    public final int getGesture()
    {
        return this.gesture;
    }

    public final long getSeq()
    {
        return this.seq;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.seq) + ee.b(s12.c(this.ear, (Integer.hashCode(this.gesture) * 31), 31), 31, this.elapsedRealtimeMs));
    }

    public String toString()
    {
        long v2 = this.elapsedRealtimeMs;
        long v4 = this.seq;
        String v8_3 = ee.o("ButtonEvent(gesture=", this.gesture, this.ear, ", ear=", ", elapsedRealtimeMs=");
        v8_3.append(v2);
        v8_3.append(", seq=");
        v8_3.append(v4);
        v8_3.append(")");
        return v8_3.toString();
    }

    public void writeToParcel(android.os.Parcel p4, int p5)
    {
        p4.getClass();
        p4.writeInt(1);
        int v5_2 = p4.dataPosition();
        p4.writeInt(0);
        int v0_1 = p4.dataPosition();
        p4.writeInt(this.gesture);
        p4.writeInt(this.ear);
        p4.writeLong(this.elapsedRealtimeMs);
        p4.writeLong(this.seq);
        int v3_1 = p4.dataPosition();
        p4.setDataPosition(v5_2);
        p4.writeInt((v3_1 - v0_1));
        p4.setDataPosition(v3_1);
        return;
    }
}
