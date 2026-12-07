package com.yunke.tts;
public final class ExoPlayerAudioPlayer$b implements androidx.media3.datasource.DataSource$Factory {
    public final byte[] a;

    public ExoPlayerAudioPlayer$b(byte[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        this.a = p2;
        return;
    }

    public androidx.media3.datasource.DataSource createDataSource()
    {
        return new com.yunke.tts.ExoPlayerAudioPlayer$a(this.a);
    }
}
