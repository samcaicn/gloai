package com.bytedance.android.livesdk.ap.core.renders;

import android.text.Spannable;
import android.text.SpannableString;
import com.bytedance.android.livesdk.ap.core.AsyncPieceInfo;
import com.bytedance.android.livesdk.ap.core.PieceRender;
import com.bytedance.android.livesdk.ap.core.RendConfig;
import com.bytedance.android.livesdk.ap.core.SpannableCreator;
import com.bytedance.android.livesdk.ap.core.n;
import com.bytedance.android.livesdk.ap.data.RenderPiece;
import com.bytedance.android.livesdk.ap.e.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: StringPieceRender.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JF\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/renders/StringPieceRender;", "Lcom/bytedance/android/livesdk/textrender/core/PieceRender;", "()V", "rendPiece", "Lcom/bytedance/android/livesdk/textrender/core/AsyncPieceInfo;", "currentPieceStr", "", "spannable", "Landroid/text/SpannableString;", "defaultFormat", "Lcom/bytedance/android/livesdkapi/message/TextFormat;", "parseConfig", "Lcom/bytedance/android/livesdk/textrender/style/ParseConfig;", "renderPiece", "Lcom/bytedance/android/livesdk/textrender/data/RenderPiece;", "currentStartIndex", "", "context", "Lcom/bytedance/android/livesdk/textrender/core/RendConfig;", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.a.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class StringPieceRender extends PieceRender {
    public static final StringPieceRender a = new StringPieceRender();

    private StringPieceRender() {
        super(PieceType.STRING);
    }

    @Override // com.bytedance.android.livesdk.ap.core.PieceRender
    public AsyncPieceInfo a(String str, SpannableString spannableString, TextFormat textFormat, a aVar, RenderPiece renderPiece, int i, RendConfig rendConfig) {
        l.d(str, "currentPieceStr");
        l.d(spannableString, "spannable");
        l.d(aVar, "parseConfig");
        l.d(renderPiece, "renderPiece");
        n.a((Spannable) ZeusTransformUtils.preCheckCast(spannableString, Spannable.class, "com.byted.broadcast.lite"), com.bytedance.android.livesdk.ap.core.l.a(renderPiece.getType(), renderPiece.getFormat(), textFormat, aVar), i, str.length() + i);
        SpannableCreator.a.a(spannableString, renderPiece, null, i, i + str.length());
        return null;
    }
}
