package com.bytedance.android.live.textmessage.viewholder.config;

import android.graphics.Typeface;
import android.widget.TextView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: TextConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)BK\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003JQ\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lcom/bytedance/android/live/textmessage/viewholder/config/TextConfig;", "", "textSizeInPx", "", "minHeight", "", "typeface", "Landroid/graphics/Typeface;", "paddingLeft", "paddingTop", "paddingRight", "paddingBottom", "(FILandroid/graphics/Typeface;IIII)V", "getMinHeight", "()I", "getPaddingBottom", "getPaddingLeft", "getPaddingRight", "getPaddingTop", "getTextSizeInPx", "()F", "getTypeface", "()Landroid/graphics/Typeface;", "apply", "", "textView", "Landroid/widget/TextView;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.l.a.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class TextConfig {
    public static final a a = new a(null);

    /* renamed from: b, reason: from toString */
    private final float textSizeInPx;

    /* renamed from: c, reason: from toString */
    private final int minHeight;

    /* renamed from: d, reason: from toString */
    private final Typeface typeface;

    /* renamed from: e, reason: from toString */
    private final int paddingLeft;

    /* renamed from: f, reason: from toString */
    private final int paddingTop;

    /* renamed from: g, reason: from toString */
    private final int paddingRight;

    /* renamed from: h, reason: from toString */
    private final int paddingBottom;

    public TextConfig(float f, int i) {
        this(f, i, null, 0, 0, 0, 0, 124, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, TextConfig.class)) {
            return false;
        }
        TextConfig textConfig = (TextConfig) ZeusTransformUtils.preCheckCast(other, TextConfig.class, "com.byted.broadcast.lite");
        return Float.compare(this.textSizeInPx, textConfig.textSizeInPx) == 0 && this.minHeight == textConfig.minHeight && l.a(this.typeface, textConfig.typeface) && this.paddingLeft == textConfig.paddingLeft && this.paddingTop == textConfig.paddingTop && this.paddingRight == textConfig.paddingRight && this.paddingBottom == textConfig.paddingBottom;
    }

    public int hashCode() {
        int floatToIntBits = ((Float.floatToIntBits(this.textSizeInPx) * 31) + this.minHeight) * 31;
        Typeface typeface = this.typeface;
        return ((((((((floatToIntBits + (typeface != null ? typeface.hashCode() : 0)) * 31) + this.paddingLeft) * 31) + this.paddingTop) * 31) + this.paddingRight) * 31) + this.paddingBottom;
    }

    public String toString() {
        return "TextConfig(textSizeInPx=" + this.textSizeInPx + ", minHeight=" + this.minHeight + ", typeface=" + this.typeface + ", paddingLeft=" + this.paddingLeft + ", paddingTop=" + this.paddingTop + ", paddingRight=" + this.paddingRight + ", paddingBottom=" + this.paddingBottom + ")";
    }

    public TextConfig(float f, int i, Typeface typeface, int i2, int i3, int i4, int i5) {
        this.textSizeInPx = f;
        this.minHeight = i;
        this.typeface = typeface;
        this.paddingLeft = i2;
        this.paddingTop = i3;
        this.paddingRight = i4;
        this.paddingBottom = i5;
    }

    public /* synthetic */ TextConfig(float f, int i, Typeface typeface, int i2, int i3, int i4, int i5, int i6, g gVar) {
        this(f, i, (i6 & 4) != 0 ? (Typeface) ZeusTransformUtils.preCheckCast((Object) null, Typeface.class, "com.byted.broadcast.lite") : typeface, (i6 & 8) != 0 ? -1 : i2, (i6 & 16) != 0 ? -1 : i3, (i6 & 32) != 0 ? -1 : i4, (i6 & 64) != 0 ? -1 : i5);
    }

    /* compiled from: TextConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/textmessage/viewholder/config/TextConfig$Companion;", "", "()V", "PADDING_KEEP_OLD", "", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.l.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(TextView textView) {
        l.d(textView, "textView");
        textView.setTextSize(0, this.textSizeInPx);
        textView.setMinHeight(this.minHeight);
        Typeface typeface = this.typeface;
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
        int i = this.paddingLeft;
        if (i == -1) {
            i = textView.getPaddingLeft();
        }
        int i2 = this.paddingTop;
        if (i2 == -1) {
            i2 = textView.getPaddingTop();
        }
        int i3 = this.paddingRight;
        if (i3 == -1) {
            i3 = textView.getPaddingRight();
        }
        int i4 = this.paddingBottom;
        if (i4 == -1) {
            i4 = textView.getPaddingBottom();
        }
        textView.setPadding(i, i2, i3, i4);
    }
}
