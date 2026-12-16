package android.widget;

import android.app.ActivityThread;
import android.common.OplusFeatureCache;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ITypefaceExt;
import android.graphics.Paint;
import android.graphics.RenderNode;
import android.graphics.Typeface;
import android.view.ViewAnimationHostBridge;
import android.view.inputmethod.CursorAnchorInfo;
import com.oplus.font.IOplusFontManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TextViewExtImpl implements ITextViewExt {
    private final TextView mTextView;
    private boolean mMultiNode = false;
    private float mTextAlpha = 1.0f;
    private boolean mMultiNodeText = false;
    private boolean mMultiNodeIcon = false;
    private RenderNode mTextNode = null;
    private RenderNode mIconNode = null;
    private Canvas mViewCanvas = null;
    private IOplusFontManager mFontManager = (IOplusFontManager) OplusFeatureCache.getOrCreate(IOplusFontManager.DEFAULT, new Object[0]);
    private IOplusCustomizeTextViewFeature mOplusCustomizeTextViewFeature = (IOplusCustomizeTextViewFeature) OplusFeatureCache.getOrCreate(IOplusCustomizeTextViewFeature.DEFAULT, new Object[0]);

    public TextViewExtImpl(Object base) {
        this.mTextView = (TextView) base;
    }

    public void init(Context context) {
        this.mOplusCustomizeTextViewFeature.init(context);
    }

    public boolean getClipboardStatus() {
        return this.mOplusCustomizeTextViewFeature.getClipboardStatus();
    }

    public int getTypefaceIndex(int originIndex, int oplusIndex) {
        return this.mFontManager.getTypefaceIndex(originIndex, oplusIndex);
    }

    public void replaceFakeBoldToMedium(TextView textView, Typeface typeface, int style) {
        this.mFontManager.replaceFakeBoldToMedium(textView, typeface == null ? ITypefaceExt.DEFAULT : typeface.mTypefaceExt, style);
    }

    public Typeface flipTypeface(Typeface typeface, Paint paint) {
        return this.mFontManager.flipTypeface(typeface == null ? ITypefaceExt.DEFAULT : typeface.mTypefaceExt, paint);
    }

    private boolean isHardwareAccelerated() {
        return this.mTextView.isHardwareAccelerated();
    }

    private void removeTextNode() {
        RenderNode renderNode = this.mTextNode;
        this.mTextNode = null;
        if (renderNode != null) {
            renderNode.discardDisplayList();
            renderNode.forceEndAnimators();
            this.mTextView.getViewWrapper().getViewExt().removeRenderNode(renderNode);
        }
    }

    public void setMultiNode(boolean multiNode) {
        if (this.mViewCanvas != null) {
            throw new IllegalStateException("Recording currently in progress - can not setMultiNode");
        }
        if (this.mMultiNode == multiNode) {
            return;
        }
        this.mMultiNode = multiNode;
        if (!multiNode) {
            removeTextNode();
        }
        this.mTextView.invalidate();
    }

    public void setTextAlpha(float alpha) {
        if (this.mTextAlpha == alpha) {
            return;
        }
        this.mTextAlpha = alpha;
        if (this.mMultiNode && isHardwareAccelerated() && this.mTextNode != null && this.mTextNode.hasDisplayList()) {
            this.mTextNode.setAlpha(alpha);
            this.mTextView.getViewWrapper().getViewExt().invalidateViewProperty(true, false);
        } else {
            this.mTextView.invalidate();
        }
    }

    private boolean canMultiNode(Canvas canvas) {
        return this.mMultiNode && canvas.isHardwareAccelerated();
    }

    private void removeNode(RenderNode renderNode) {
        if (renderNode != null) {
            renderNode.discardDisplayList();
            renderNode.forceEndAnimators();
            this.mTextView.getViewWrapper().getViewExt().removeRenderNode(renderNode);
        }
    }

    public RenderNode setMultiNodeText(boolean multiNodeText) {
        if (this.mViewCanvas != null) {
            throw new IllegalStateException("Recording currently in progress - can not setMultiNode");
        }
        this.mMultiNodeText = multiNodeText;
        if (!multiNodeText) {
            removeNode(this.mTextNode);
            this.mTextNode = null;
        } else if (multiNodeText && this.mTextNode == null) {
            this.mTextNode = RenderNode.create(getClass().getName(), new ViewAnimationHostBridge(this.mTextView));
            this.mTextView.getViewWrapper().getViewExt().addRenderNode(this.mTextNode);
            this.mTextNode.setUseCompositingLayer(true, null);
        }
        this.mTextView.invalidate();
        return this.mTextNode;
    }

    public RenderNode setMultiNodeIcon(boolean multiNodeIcon) {
        if (this.mViewCanvas != null) {
            throw new IllegalStateException("Recording currently in progress - can not setMultiNode");
        }
        this.mMultiNodeIcon = multiNodeIcon;
        if (!multiNodeIcon) {
            removeNode(this.mIconNode);
            this.mIconNode = null;
        } else if (multiNodeIcon && this.mIconNode == null) {
            this.mIconNode = RenderNode.create(getClass().getName(), new ViewAnimationHostBridge(this.mTextView));
            this.mTextView.getViewWrapper().getViewExt().addRenderNode(this.mIconNode);
        }
        this.mTextView.invalidate();
        return this.mIconNode;
    }

    private boolean canMultiNodeText(Canvas canvas) {
        return (this.mMultiNodeText || this.mMultiNode) && canvas.isHardwareAccelerated();
    }

    private boolean canMultiNodeIcon(Canvas canvas) {
        return this.mMultiNodeIcon && canvas.isHardwareAccelerated();
    }

    public Canvas beginRecordText(Canvas canvas) {
        if (this.mViewCanvas != null) {
            throw new IllegalStateException("Recording currently in progress - missing #endRecording() call?");
        }
        if (canMultiNodeText(canvas)) {
            this.mViewCanvas = canvas;
            if (this.mTextNode == null) {
                this.mTextNode = RenderNode.create(getClass().getName(), new ViewAnimationHostBridge(this.mTextView));
                this.mTextView.getViewWrapper().getViewExt().addRenderNode(this.mTextNode);
            }
            this.mTextNode.clearStretch();
            return this.mTextNode.beginRecording(this.mTextView.getWidth(), this.mTextView.getHeight());
        }
        return canvas;
    }

    public Canvas endRecordText(Canvas canvas) {
        if (canMultiNodeText(canvas)) {
            if (this.mViewCanvas == null) {
                throw new IllegalStateException("No recording in progress, forgot to call #beginRecording()?");
            }
            Canvas viewCanvas = this.mViewCanvas;
            this.mViewCanvas = null;
            this.mTextNode.endRecording();
            this.mTextNode.setPosition(0, 0, this.mTextView.getWidth(), this.mTextView.getHeight());
            if (this.mMultiNode) {
                this.mTextNode.setAlpha(this.mTextAlpha);
            }
            if (this.mTextNode.hasDisplayList()) {
                viewCanvas.drawRenderNode(this.mTextNode);
            }
            return viewCanvas;
        }
        return canvas;
    }

    public int updateColorByAlpha(Canvas canvas, int color) {
        if (canMultiNode(canvas)) {
            return color;
        }
        if (this.mTextAlpha == 1.0f || this.mMultiNodeText) {
            return color;
        }
        return Color.argb(Math.round(Color.alpha(color) * this.mTextAlpha), Color.red(color), Color.green(color), Color.blue(color));
    }

    public Canvas beginRecordIcon(Canvas canvas) {
        if (this.mViewCanvas != null) {
            throw new IllegalStateException("Recording currently in progress - missing #endRecording() call?");
        }
        if (canMultiNodeIcon(canvas)) {
            this.mViewCanvas = canvas;
            if (this.mIconNode == null) {
                this.mIconNode = RenderNode.create(getClass().getName(), new ViewAnimationHostBridge(this.mTextView));
                this.mTextView.getViewWrapper().getViewExt().addRenderNode(this.mIconNode);
            }
            this.mIconNode.clearStretch();
            return this.mIconNode.beginRecording(this.mTextView.getWidth(), this.mTextView.getHeight());
        }
        return canvas;
    }

    public Canvas endRecordIcon(Canvas canvas) {
        if (canMultiNodeIcon(canvas)) {
            if (this.mViewCanvas == null) {
                throw new IllegalStateException("No recording in progress, forgot to call #beginRecording()?");
            }
            Canvas viewCanvas = this.mViewCanvas;
            this.mViewCanvas = null;
            this.mIconNode.endRecording();
            this.mIconNode.setPosition(0, 0, this.mTextView.getWidth(), this.mTextView.getHeight());
            if (this.mIconNode.hasDisplayList()) {
                viewCanvas.drawRenderNode(this.mIconNode);
            }
            return viewCanvas;
        }
        return canvas;
    }

    public void setInsertionMarkerLocation(CursorAnchorInfo.Builder builder, float insertionMarkerX, float insertionMarkerTop, float insertionMarkerBaseline, float insertionMarkerBottom, int insertionMarkerFlags) {
        float scaleX = 1.0f;
        if ("com.coloros.note".equals(ActivityThread.currentPackageName()) || "com.oneplus.note".equals(ActivityThread.currentPackageName())) {
            Object scaleTag = this.mTextView.getTag();
            if ((scaleTag instanceof Float) && ((Float) scaleTag).floatValue() > 0.0f && ((Float) scaleTag).floatValue() < 2.0f) {
                scaleX = ((Float) scaleTag).floatValue();
            }
        }
        float SCALE_MAX_VALUE = insertionMarkerX * scaleX;
        builder.setInsertionMarkerLocation(SCALE_MAX_VALUE, insertionMarkerTop * scaleX, insertionMarkerBaseline * scaleX, insertionMarkerBottom * scaleX, insertionMarkerFlags);
    }
}
