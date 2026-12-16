package com.lynx.tasm.behavior.ui.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.shadow.text.y;
import com.lynx.tasm.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AndroidText extends com.lynx.tasm.behavior.ui.view.a {
    protected boolean mHasImage;
    private int mOverflow;
    private Picture mOverflowPicture;
    private boolean mOverflowPictureDirty;
    protected Layout mTextLayout;

    @Override // com.lynx.tasm.behavior.ui.view.a, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public void setTextGradient(ReadableArray readableArray) {
    }

    public AndroidText(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mOverflowPicture = new Picture();
        this.mOverflow = 0;
        this.mOverflowPictureDirty = true;
        setFocusable(true);
        setWillNotDraw(false);
    }

    public void setTextBundle(y yVar) {
        dispatchDetachImageSpan();
        this.mTextLayout = generateTextLayout(yVar);
        boolean b = yVar.b();
        this.mHasImage = b;
        if (b && ZeusTransformUtils.instanceOf(getText(), Spanned.class)) {
            a.a((Spanned) ZeusTransformUtils.preCheckCast(getText(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this);
        }
        setContentDescription(this.mTextLayout.getText());
        invalidate();
        this.mOverflowPictureDirty = true;
    }

    public Layout generateTextLayout(y yVar) {
        return yVar.a();
    }

    @Deprecated
    public void setTextGradient(String str) {
        LLog.e("text-gradient", "setTextGradient(String) is deprecated, call this function has no effect");
    }

    @Override // com.lynx.tasm.behavior.ui.view.a, android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mTextLayout != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (this.mOverflow != 0) {
                drawOverflowPicture();
                canvas.drawPicture(this.mOverflowPicture);
            } else {
                this.mTextLayout.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (this.mHasImage && ZeusTransformUtils.instanceOf(getText(), Spanned.class)) {
            Spanned spanned = (Spanned) ZeusTransformUtils.preCheckCast(getText(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            for (a aVar : (a[]) spanned.getSpans(0, spanned.length(), a.class)) {
                if (aVar.a() == drawable) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (k.a()) {
            if (this.mHasImage && ZeusTransformUtils.instanceOf(getText(), Spanned.class)) {
                Spanned spanned = (Spanned) ZeusTransformUtils.preCheckCast(getText(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                for (a aVar : (a[]) spanned.getSpans(0, spanned.length(), a.class)) {
                    if (aVar.a() == drawable) {
                        invalidate();
                        this.mOverflowPictureDirty = true;
                    }
                }
            }
            super.invalidateDrawable(drawable);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.view.a, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dispatchDetachImageSpan();
    }

    private void dispatchDetachImageSpan() {
        if (this.mHasImage && ZeusTransformUtils.instanceOf(getText(), Spanned.class)) {
            Spanned spanned = (Spanned) ZeusTransformUtils.preCheckCast(getText(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            for (a aVar : (a[]) spanned.getSpans(0, spanned.length(), a.class)) {
                aVar.b();
                aVar.a((Drawable.Callback) null);
            }
        }
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        if (this.mHasImage && ZeusTransformUtils.instanceOf(getText(), Spanned.class)) {
            Spanned spanned = (Spanned) ZeusTransformUtils.preCheckCast(getText(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            for (a aVar : (a[]) spanned.getSpans(0, spanned.length(), a.class)) {
                aVar.c();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.view.a, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mHasImage && ZeusTransformUtils.instanceOf(getText(), Spanned.class)) {
            a.a((Spanned) ZeusTransformUtils.preCheckCast(getText(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this);
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.mHasImage && ZeusTransformUtils.instanceOf(getText(), Spanned.class)) {
            Spanned spanned = (Spanned) ZeusTransformUtils.preCheckCast(getText(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            for (a aVar : (a[]) spanned.getSpans(0, spanned.length(), a.class)) {
                aVar.e();
            }
        }
    }

    public CharSequence getText() {
        Layout layout = this.mTextLayout;
        if (layout != null) {
            return layout.getText();
        }
        return null;
    }

    public Layout getTextLayout() {
        return this.mTextLayout;
    }

    public void setOverflow(int i) {
        this.mOverflow = i;
    }

    private void drawOverflowPicture() {
        if (!this.mOverflowPictureDirty || this.mTextLayout == null) {
            return;
        }
        if (this.mOverflowPicture == null) {
            this.mOverflowPicture = new Picture();
        }
        Canvas beginRecording = this.mOverflowPicture.beginRecording(this.mTextLayout.getWidth(), this.mTextLayout.getHeight());
        beginRecording.save();
        if (Build.VERSION.SDK_INT >= 18 && getClipBounds() != null) {
            beginRecording.clipRect(getClipBounds());
        }
        this.mTextLayout.draw(beginRecording);
        beginRecording.restore();
        this.mOverflowPicture.endRecording();
        this.mOverflowPictureDirty = false;
    }

    public void release() {
        if (this.mHasImage && ZeusTransformUtils.instanceOf(getText(), Spanned.class)) {
            a.a((Spanned) ZeusTransformUtils.preCheckCast(getText(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Drawable.Callback) null);
        }
    }
}
