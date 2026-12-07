package com.yunke.helper.utils;
public final class SingleMediaScanner implements android.media.MediaScannerConnection$MediaScannerConnectionClient {
    public static final int c = 8;
    private android.media.MediaScannerConnection a;
    private String b;

    static SingleMediaScanner()
    {
        return;
    }

    public SingleMediaScanner()
    {
        return;
    }

    public final void a(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "path");
        this.b = p3;
        android.media.MediaScannerConnection v3_2 = new android.media.MediaScannerConnection(p2, this);
        this.a = v3_2;
        v3_2.connect();
        return;
    }

    public void onMediaScannerConnected()
    {
        int v0_0 = this.a;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mediaSannerConnection");
            v0_0 = 0;
        }
        int v2_0 = this.b;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("filePath");
            v2_0 = 0;
        }
        v0_0.scanFile(v2_0, 0);
        return;
    }

    public void onScanCompleted(String p1, android.net.Uri p2)
    {
        java.util.Objects.toString(p2);
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mediaSannerConnection");
            v1_0 = 0;
        }
        v1_0.disconnect();
        return;
    }
}
