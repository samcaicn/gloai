package com.bytedance.e.b.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FastScreenShot.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements b {
    protected static final Bitmap.Config a = Bitmap.Config.ARGB_8888;
    protected static Bitmap b = null;
    protected float c = 0.1f;

    @Override // com.bytedance.e.b.a.b
    public void b(View view) {
    }

    @Override // com.bytedance.e.b.a.b
    public c a(View view) {
        Bitmap bitmap;
        c cVar = new c();
        int width = (int) ((view.getWidth() * this.c) + 0.5f);
        int height = (int) ((view.getHeight() * this.c) + 0.5f);
        if (width <= 0 || height <= 0) {
            width = view.getWidth();
            height = view.getHeight();
        }
        Bitmap bitmap2 = null;
        Bitmap bitmap3 = b;
        boolean z = true;
        if (bitmap3 != null && !bitmap3.isRecycled() && b.getWidth() == width && b.getHeight() == height) {
            Log.i("FastScreenShot", "hit cache");
            bitmap2 = b;
            cVar.b = 1;
            z = false;
        } else {
            cVar.b = 2;
        }
        if (bitmap2 == null) {
            bitmap2 = a(view, width, height);
        }
        if (bitmap2 != null) {
            a(view, bitmap2);
            if (z && (bitmap = b) != null && !bitmap.isRecycled()) {
                b.recycle();
            }
            b = bitmap2;
        }
        cVar.a = bitmap2;
        return cVar;
    }

    private Bitmap a(View view, int i, int i2) {
        Bitmap createBitmap;
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                createBitmap = Bitmap.createBitmap(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics(), i, i2, a);
            } else {
                createBitmap = Bitmap.createBitmap(i, i2, a);
            }
            return createBitmap;
        } catch (OutOfMemoryError e) {
            Log.e("FastScreenShot", "OOM", e);
            return null;
        }
    }

    public void a(View view, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        float f = this.c;
        canvas.scale(f, f);
        view.computeScroll();
        canvas.translate(-view.getScrollX(), -view.getScrollY());
        view.draw(canvas);
    }
}
