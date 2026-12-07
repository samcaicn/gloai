package com.yunke.capture;
public abstract class b$a implements com.yunke.capture.b {
    protected com.yunke.capture.b$c a;
    protected android.content.Intent b;

    public b$a()
    {
        return;
    }

    public void a(com.yunke.capture.b$c p1)
    {
        this.a = p1;
        return;
    }

    public void c(int p2, android.content.Intent p3)
    {
        this.b = p3;
        com.yunke.capture.b$c v0 = this.a;
        if (v0 != null) {
            v0.a(p2, p3);
        }
        return;
    }

    public void cancel()
    {
        if (this.b == null) {
            com.yunke.capture.b$c v0_1 = this.a;
            if (v0_1 != null) {
                v0_1.a(0, 0);
            }
        }
        return;
    }
}
