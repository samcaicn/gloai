package com.lynx.tasm.behavior.ui;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.lynx.tasm.behavior.ui.utils.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxFlattenUI extends LynxBaseUI {
    private float a;
    private com.lynx.tasm.e_.a.a b;
    private boolean c;

    public boolean a() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationX() {
        return 0.0f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationY() {
        return 0.0f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationZ() {
        return 0.0f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isFlatten() {
        return true;
    }

    public LynxFlattenUI(j jVar) {
        this((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    public LynxFlattenUI(j jVar, Object obj) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), obj);
        this.a = 1.0f;
        this.c = false;
        if (com.lynx.tasm.e_.a.a.a() && a()) {
            this.b = com.lynx.tasm.e_.a.a.b();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setSign(int i, String str) {
        super.setSign(i, str);
        if (this.mContext.b()) {
            if (str.equals("view") || str.equals("component")) {
                this.mOverflow = 3;
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getInitialOverflowType() {
        return (this.mContext.b() && (getTagName().equals("view") || getTagName().equals("component"))) ? 0 : 1;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).measure();
        }
    }

    public void a(int i, int i2, Rect rect) {
        updateDrawingLayoutInfo(i, i2, rect);
        Rect rect2 = new Rect(getLeft(), getTop(), getLeft() + getWidth(), getTop() + getHeight());
        int overflow = getOverflow();
        boolean z = (overflow & 1) != 0;
        boolean z2 = (overflow & 2) != 0;
        DisplayMetrics c = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        if (z && z2 && rect == null) {
            rect2 = null;
        } else {
            if (z) {
                if (rect == null) {
                    rect2.left = -c.widthPixels;
                    rect2.right = c.widthPixels * 2;
                } else {
                    rect2.left = rect.left;
                    rect2.right = rect.right;
                }
            } else if (rect != null) {
                rect2.left = rect2.left > rect.left ? rect2.left : rect.left;
                rect2.right = rect2.right < rect.right ? rect2.right : rect.right;
            }
            if (z2) {
                if (rect == null) {
                    rect2.top = -c.heightPixels;
                    rect2.bottom = c.heightPixels * 2;
                } else {
                    rect2.top = rect.top;
                    rect2.bottom = rect.bottom;
                }
            } else if (rect != null) {
                rect2.top = rect2.top > rect.top ? rect2.top : rect.top;
                rect2.bottom = rect2.bottom < rect.bottom ? rect2.bottom : rect.bottom;
            }
        }
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUI = (LynxBaseUI) ZeusTransformUtils.preCheckCast(it.next(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int originLeft = lynxBaseUI.getOriginLeft() + i;
            int originTop = lynxBaseUI.getOriginTop() + i2;
            if (!lynxBaseUI.isFlatten()) {
                lynxBaseUI.updateDrawingLayoutInfo(originLeft, originTop, rect2);
                ((LynxUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).layout();
            } else if (lynxBaseUI.isFlatten()) {
                ((LynxFlattenUI) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxFlattenUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(originLeft, originTop, rect2);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDrawingPositionChanged() {
        invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.g
    public void requestLayout() {
        this.c = false;
        if (this.mDrawParent != null) {
            this.mDrawParent.requestLayout();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.g
    public void invalidate() {
        this.c = false;
        if (this.mDrawParent != null) {
            this.mDrawParent.invalidate();
        }
    }

    @LynxProp(defaultFloat = 1.0f, name = "opacity")
    public void setAlpha(float f) {
        this.a = f;
        invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "transform")
    public void setTransform(ReadableArray readableArray) {
        super.setTransform((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setTransformData(float f, float f2, int[] iArr, float[] fArr) {
        super.setTransformData(f, f2, iArr, fArr);
        invalidate();
    }

    private void a(Canvas canvas, boolean z) {
        i a = i.a(this.mTransformOrigin, getLatestWidth(), getLatestWidth());
        i a2 = i.a(this.mTransformRaw, this.mContext.p().getFontSize(), getFontSize(), this.mContext.p().getLatestWidth(), this.mContext.p().getLatestHeight(), getLatestWidth(), getLatestHeight());
        if (ZeusTransformUtils.instanceOf(getParent(), UIShadowProxy.class)) {
            ((UIShadowProxy) ZeusTransformUtils.preCheckCast(getParent(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
        if (z) {
            canvas.translate(getLeft(), getTop());
        }
        if (this.mTransformRaw == null || a2 == null) {
            return;
        }
        canvas.concat(a2.a(a.j(), a.k()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(Canvas canvas) {
        boolean z = this.c;
        this.c = true;
        if (this.b == null || !d(canvas)) {
            b(canvas);
            return;
        }
        if (!z || !this.b.d()) {
            a(this.b);
        }
        if (this.b.d()) {
            this.b.a(canvas);
        }
    }

    public void a(com.lynx.tasm.e_.a.a aVar) {
        int width = getWidth();
        int height = getHeight();
        int left = getLeft();
        int top = getTop();
        int i = left + width;
        int i2 = top + height;
        if (getOverflow() != 0) {
            Rect clipBounds = getClipBounds();
            i = clipBounds.right + left;
            i2 = clipBounds.bottom + top;
            left += clipBounds.left;
            top += clipBounds.top;
            width = i - left;
            height = i2 - top;
        }
        aVar.a(left, top, i, i2);
        Canvas a = aVar.a(width, height);
        try {
            a.translate(-left, -top);
            b(a);
        } finally {
            aVar.b(a);
        }
    }

    private boolean d(Canvas canvas) {
        return canvas.isHardwareAccelerated();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAttach() {
        super.onAttach();
        invalidate();
    }

    public void b(Canvas canvas) {
        String str = getTagName() + ".flatten.draw";
        TraceEvent.a(str);
        if (this.a <= 0.0f) {
            TraceEvent.b(str);
            return;
        }
        int left = getLeft();
        int top = getTop();
        int i = 0;
        if (this.a >= 1.0f) {
            if ((left | top) == 0) {
                if (this.mTransformRaw != null) {
                    int save = canvas.save();
                    a(canvas, false);
                    i = save;
                }
                c(canvas);
                if (this.mTransformRaw != null) {
                    canvas.restoreToCount(i);
                }
            } else {
                int save2 = canvas.save();
                a(canvas, true);
                if (getOverflow() != 0) {
                    Rect boundRectForOverflow = getBoundRectForOverflow();
                    if (boundRectForOverflow != null) {
                        canvas.clipRect(boundRectForOverflow);
                    }
                } else {
                    canvas.clipRect(new Rect(0, 0, getWidth(), getHeight()));
                }
                c(canvas);
                canvas.restoreToCount(save2);
            }
        } else if ((left | top) == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (this.a * 255.0f), 31);
            a(canvas, false);
            c(canvas);
            canvas.restore();
        } else {
            a(canvas, true);
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (this.a * 255.0f), 31);
            c(canvas);
            canvas.restore();
            canvas.translate(-left, -top);
        }
        TraceEvent.b(str);
    }

    public void c(Canvas canvas) {
        BackgroundDrawable c = this.mLynxBackground.c();
        if (c == null) {
            return;
        }
        c.setBounds(0, 0, getWidth(), getHeight());
        c.draw(canvas);
    }

    public float b() {
        return this.a;
    }
}
