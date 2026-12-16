package com.facebook.drawee.d;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AutoRotateDrawable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends g implements Runnable {
    float a;
    private int c;
    private boolean d;
    private boolean e;

    public b(Drawable drawable, int i) {
        this(drawable, i, true);
    }

    public b(Drawable drawable, int i, boolean z) {
        super((Drawable) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(drawable), Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = 0.0f;
        this.e = false;
        this.c = i;
        this.d = z;
    }

    @Override // com.facebook.drawee.d.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int save = canvas.save();
        Rect bounds = getBounds();
        int i = bounds.right - bounds.left;
        int i2 = bounds.bottom - bounds.top;
        float f = this.a;
        if (!this.d) {
            f = 360.0f - f;
        }
        canvas.rotate(f, bounds.left + (i / 2), bounds.top + (i2 / 2));
        super.draw(canvas);
        canvas.restoreToCount(save);
        b();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.e = false;
        this.a += c();
        invalidateSelf();
    }

    private void b() {
        if (this.e) {
            return;
        }
        this.e = true;
        scheduleSelf(this, SystemClock.uptimeMillis() + 20);
    }

    private int c() {
        return (int) ((20.0f / this.c) * 360.0f);
    }
}
