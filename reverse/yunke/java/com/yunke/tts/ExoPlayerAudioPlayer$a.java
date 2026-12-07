package com.yunke.tts;
public final class ExoPlayerAudioPlayer$a extends androidx.media3.datasource.BaseDataSource {
    public final byte[] a;
    public int b;
    public int c;

    public ExoPlayerAudioPlayer$a(byte[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        super(0);
        super.a = p2;
        return;
    }

    public void close()
    {
        this.transferEnded();
        return;
    }

    public android.net.Uri getUri()
    {
        android.net.Uri v1_1 = android.net.Uri.parse("memory://audio");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "parse(...)");
        return v1_1;
    }

    public long open(androidx.media3.datasource.DataSpec p6)
    {
        int v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "dataSpec");
        int v0_2 = ((int) p6.position);
        this.b = v0_2;
        int v1_3 = p6.length;
        if (v1_3 != -1) {
            v1_0 = kotlin.ranges.a.h(((int) v1_3), (this.a.length - v0_2));
        } else {
            v1_0 = (this.a.length - v0_2);
        }
        this.c = v1_0;
        this.transferInitializing(p6);
        this.transferStarted(p6);
        return ((long) this.c);
    }

    public int read(byte[] p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "buffer");
        byte[] v0_1 = this.c;
        if (v0_1 != null) {
            int v5_1 = kotlin.ranges.a.h(p5, v0_1);
            System.arraycopy(this.a, this.b, p3, p4, v5_1);
            this.b = (this.b + v5_1);
            this.c = (this.c - v5_1);
            this.bytesTransferred(v5_1);
            return v5_1;
        } else {
            return -1;
        }
    }
}
