package com.bytedance.android.livesdk.ap.data;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.TextPiece;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RenderPiece.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0019\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0011\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0007J\b\u0010\u0015\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\tJ\b\u0010\u0018\u001a\u00020\u0005H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/data/RenderPiece;", "Lcom/bytedance/android/livesdkapi/message/TextPiece;", "()V", "tp", "text", "", "(Lcom/bytedance/android/livesdkapi/message/TextPiece;Ljava/lang/String;)V", "(Lcom/bytedance/android/livesdkapi/message/TextPiece;)V", "clickAction", "Lcom/bytedance/android/livesdk/textrender/data/RenderAction;", "value", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "textIndex", "", "getTextIndex", "()I", "setTextIndex", "(I)V", "getClickAction", "setClickAction", "action", "toString", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.b.b, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RenderPiece extends TextPiece {
    private RenderAction a;

    /* renamed from: b, reason: from toString */
    private int textIndex;

    /* renamed from: c, reason: from toString */
    private String text;

    /* renamed from: a, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final void a(String str) {
        l.d(str, "value");
        if (getType() == PieceType.IMAGE.getPieceType()) {
            str = str + "$ ";
        }
        this.text = str;
    }

    public RenderPiece() {
        this.textIndex = -1;
        this.text = "  ";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RenderPiece(TextPiece textPiece, String str) {
        this(textPiece);
        l.d(str, "text");
        a(str);
    }

    public RenderPiece(TextPiece textPiece) {
        this.textIndex = -1;
        this.text = "  ";
        if (textPiece != null) {
            setType(textPiece.getType());
            setFormat(textPiece.getFormat());
            setStringValue(textPiece.getStringValue());
            setUserValue(textPiece.getUserValue());
            setGiftValue(textPiece.getGiftValue());
            setHeartValue(textPiece.getHeartValue());
            setPatternRefValue(textPiece.getPatternRefValue());
            setImageValue(textPiece.getImageValue());
        }
    }

    /* renamed from: b, reason: from getter */
    public final RenderAction getA() {
        return this.a;
    }

    public String toString() {
        return "RenderPiece(textIndex=" + this.textIndex + ", text='" + this.text + "', super = " + super.toString() + ')';
    }
}
