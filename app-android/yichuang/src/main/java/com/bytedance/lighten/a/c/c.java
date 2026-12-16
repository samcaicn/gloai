package com.bytedance.lighten.a.c;

import android.net.Uri;
import android.util.Log;
import android.view.View;

/* compiled from: DummyImageDisplayListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class c implements i {
    @Override // com.bytedance.lighten.a.c.i
    public void a(Uri uri, View view) {
        Log.d("Lighten:", "onStart: uri=" + uri);
    }

    @Override // com.bytedance.lighten.a.c.i
    public void a(Uri uri, com.bytedance.lighten.a.m mVar) {
        Log.d("Lighten:", "onIntermediateImageSet: uri=" + uri + ", imageInfo=" + mVar);
    }

    @Override // com.bytedance.lighten.a.c.i
    public void a(Uri uri, Throwable th) {
        Log.d("Lighten:", "onIntermediateImageFailed: uri=" + uri + ", throwable=" + th);
    }

    @Override // com.bytedance.lighten.a.c.i
    public void a(Uri uri) {
        Log.d("Lighten:", "onRelease: uri=" + uri);
    }
}
