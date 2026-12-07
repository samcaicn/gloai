package com.yunke.util;
public class SingleMediaScanner implements android.media.MediaScannerConnection$MediaScannerConnectionClient {
    private android.media.MediaScannerConnection a;
    private String b;

    public SingleMediaScanner()
    {
        return;
    }

    public final void a(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "path");
        this.b = p3;
        int v3_3 = new android.media.MediaScannerConnection(p2, this);
        this.a = v3_3;
        v3_3.connect();
        int v2_2 = this.a;
        if (v2_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mediaSannerConnection");
            v2_2 = 0;
        }
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("filePath");
            v0_1 = 0;
        }
        v2_2.scanFile(v0_1, 0);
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
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mediaSannerConnection");
            v1_0 = 0;
        }
        v1_0.disconnect();
        return;
    }
}
