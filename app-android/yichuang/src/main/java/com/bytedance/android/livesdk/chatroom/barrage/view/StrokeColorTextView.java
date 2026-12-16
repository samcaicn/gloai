package com.bytedance.android.livesdk.chatroom.barrage.view;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.livesdk.chatroom.ui.StrokeTextView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: StrokeColorTextView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\u0016\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\u0016\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/view/StrokeColorTextView;", "Lcom/bytedance/android/livesdk/chatroom/ui/StrokeTextView;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "linearGradient", "Landroid/graphics/LinearGradient;", "linearGradientStroke", "setStrokeColor", "", "color", "setStrokeGradientColor", "intArray", "", "position", "", "setTextColor", "setTextGradientColor", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class StrokeColorTextView extends StrokeTextView {
    private LinearGradient a;
    private LinearGradient b;

    public StrokeColorTextView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public /* synthetic */ StrokeColorTextView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public StrokeColorTextView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.barrage.view.StrokeColorTextView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void a(int[] iArr, float[] fArr) {
        l.d(iArr, "intArray");
        l.d(fArr, "position");
        this.a = new LinearGradient(0.0f, 0.0f, getPaint().measureText(getText(), 0, getText().length()), 0.0f, iArr, fArr, Shader.TileMode.CLAMP);
        TextPaint paint = getPaint();
        l.b(paint, "paint");
        paint.setShader((Shader) ZeusTransformUtils.preCheckCast(this.a, Shader.class, "com.byted.broadcast.lite"));
        invalidate();
    }

    public void setTextColor(int color) {
        this.a = (LinearGradient) ZeusTransformUtils.preCheckCast((Object) null, LinearGradient.class, "com.byted.broadcast.lite");
        TextPaint paint = getPaint();
        l.b(paint, "paint");
        paint.setShader((Shader) ZeusTransformUtils.preCheckCast((Object) null, Shader.class, "com.byted.broadcast.lite"));
        super.setTextColor(color);
    }

    public final void b(int[] iArr, float[] fArr) {
        TextPaint paint;
        l.d(iArr, "intArray");
        l.d(fArr, "position");
        this.b = new LinearGradient(0.0f, 0.0f, getPaint().measureText(getText(), 0, getText().length()), 0.0f, iArr, fArr, Shader.TileMode.CLAMP);
        AppCompatTextView outlineTextView = getA();
        if (outlineTextView == null || (paint = outlineTextView.getPaint()) == null) {
            return;
        }
        paint.setShader((Shader) ZeusTransformUtils.preCheckCast(this.b, Shader.class, "com.byted.broadcast.lite"));
    }

    public final void setStrokeColor(int color) {
        AppCompatTextView outlineTextView = getA();
        if (outlineTextView != null) {
            outlineTextView.setTextColor(color);
        }
    }
}
