package com.yunke.rpa.capture;
public final class ScreenCaptureIntent {
    private final android.content.Intent a;
    private final int b;

    public ScreenCaptureIntent(android.content.Intent p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public static synthetic com.yunke.rpa.capture.ScreenCaptureIntent d(com.yunke.rpa.capture.ScreenCaptureIntent p0, android.content.Intent p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final android.content.Intent a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public final com.yunke.rpa.capture.ScreenCaptureIntent c(android.content.Intent p2, int p3)
    {
        return new com.yunke.rpa.capture.ScreenCaptureIntent(p2, p3);
    }

    public final android.content.Intent e()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.capture.ScreenCaptureIntent)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.rpa.capture.ScreenCaptureIntent) p5).a)) {
                    if (this.b == ((com.yunke.rpa.capture.ScreenCaptureIntent) p5).b) {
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
            return 1;
        }
    }

    public final int f()
    {
        return this.b;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return ((v0_1 * 31) + Integer.hashCode(this.b));
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ScreenCaptureIntent(intent=");
        v2_1.append(v0_0);
        v2_1.append(", resultCode=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
