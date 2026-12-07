package com.yunke.aivoicerecorder.feature.detail;
public final class AiAnalysisActivity extends b.l {
    public static final synthetic int x;
    public B3.t w;

    public AiAnalysisActivity()
    {
        return;
    }

    public final void onCreate(android.os.Bundle p4)
    {
        super.onCreate(p4);
        b.B v4_5 = this.getIntent().getStringExtra("extra_url");
        if (v4_5 != null) {
            c.c.a(this, new Z.a(-1938860732, 1, new B3.a(this, v4_5, 0)));
            L.c.p(this.a(), 0, new B3.b(0, this), 3);
            return;
        } else {
            this.finish();
            return;
        }
    }

    public final void onDestroy()
    {
        int v0_0 = this.w;
        if (v0_0 != 0) {
            v0_0.e();
        }
        this.w = 0;
        super.onDestroy();
        return;
    }
}
