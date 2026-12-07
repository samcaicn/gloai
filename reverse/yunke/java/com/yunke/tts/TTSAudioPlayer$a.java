package com.yunke.tts;
public final class TTSAudioPlayer$a extends android.media.MediaDataSource {
    public final byte[] a;

    public TTSAudioPlayer$a(byte[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        this.a = p2;
        return;
    }

    public void close()
    {
        return;
    }

    public long getSize()
    {
        return ((long) this.a.length);
    }

    public int readAt(long p4, byte[] p6, int p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "buffer");
        int v0_1 = this.a;
        if (p4 < ((long) v0_1.length)) {
            int v5 = Math.min(p8, (v0_1.length - ((int) p4)));
            System.arraycopy(this.a, ((int) p4), p6, p7, v5);
            return v5;
        } else {
            return -1;
        }
    }
}
