package com.lynx.tasm.behavior.ui.text;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.shadow.text.y;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FlattenUIText extends LynxFlattenUI {
    private Layout a;
    private boolean b;
    private Drawable.Callback c;

    public FlattenUIText(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.c = new a();
        this.mAccessibilityElementStatus = 1;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateExtraData(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, y.class)) {
            a((y) ZeusTransformUtils.preCheckCast(obj, y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public void a(y yVar) {
        d();
        this.a = yVar.a();
        boolean b = yVar.b();
        this.b = b;
        if (b && ZeusTransformUtils.instanceOf(c(), Spanned.class)) {
            com.lynx.tasm.behavior.ui.text.a.a((Spanned) ZeusTransformUtils.preCheckCast(c(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.c);
        }
        invalidate();
    }

    private void d() {
        if (this.b && ZeusTransformUtils.instanceOf(c(), Spanned.class)) {
            Spanned spanned = (Spanned) ZeusTransformUtils.preCheckCast(c(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            for (com.lynx.tasm.behavior.ui.text.a aVar : (com.lynx.tasm.behavior.ui.text.a[]) spanned.getSpans(0, spanned.length(), com.lynx.tasm.behavior.ui.text.a.class)) {
                aVar.b();
                aVar.a((Drawable.Callback) null);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        invalidate();
    }

    public CharSequence c() {
        Layout layout = this.a;
        if (layout != null) {
            return layout.getText();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxFlattenUI
    public void c(Canvas canvas) {
        TraceEvent.a("text.FlattenUIText.onDraw");
        super.c(canvas);
        if (this.a == null) {
            TraceEvent.b("text.FlattenUIText.onDraw");
            return;
        }
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        int i3 = this.mPaddingTop + this.mBorderTopWidth;
        int i4 = this.mPaddingBottom + this.mBorderBottomWidth;
        canvas.save();
        if (getOverflow() != 0) {
            Rect boundRectForOverflow = getBoundRectForOverflow();
            if (boundRectForOverflow != null) {
                canvas.clipRect(boundRectForOverflow);
            }
        } else {
            canvas.clipRect(i, i3, getWidth() - i2, getHeight() - i4);
        }
        canvas.translate(i, i3);
        this.a.draw(canvas);
        canvas.restore();
        TraceEvent.b("text.FlattenUIText.onDraw");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public CharSequence getAccessibilityLabel() {
        CharSequence accessibilityLabel = super.getAccessibilityLabel();
        return !TextUtils.isEmpty(accessibilityLabel) ? accessibilityLabel : c();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public com.lynx.tasm.behavior.a_.a hitTest(float f, float f2) {
        float f3 = f - this.mPaddingLeft;
        float f4 = f2 - this.mPaddingTop;
        Layout layout = this.a;
        return b.a(this, f3, f4, this, layout, b.a(layout));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a implements Drawable.Callback {
        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        }

        private a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            if (k.a()) {
                FlattenUIText.this.invalidate();
            }
        }
    }

    private void e() {
        if (this.b && ZeusTransformUtils.instanceOf(c(), Spanned.class)) {
            com.lynx.tasm.behavior.ui.text.a.a((Spanned) ZeusTransformUtils.preCheckCast(c(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Drawable.Callback) null);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        e();
    }
}
