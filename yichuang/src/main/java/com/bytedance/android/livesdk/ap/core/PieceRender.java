package com.bytedance.android.livesdk.ap.core;

import android.text.SpannableString;
import android.util.Log;
import com.bytedance.android.livesdk.ap.data.RenderPiece;
import com.bytedance.android.livesdk.ap.e.a;
import com.bytedance.android.livesdk.ap.utils.RenderMonitor;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SpannableCreator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004JH\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H$JR\u0010\u0017\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0006\u0010\u001b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/PieceRender;", "", "pieceType", "Lcom/bytedance/android/livesdkapi/message/PieceType;", "(Lcom/bytedance/android/livesdkapi/message/PieceType;)V", "getPieceType", "()Lcom/bytedance/android/livesdkapi/message/PieceType;", "rendPiece", "Lcom/bytedance/android/livesdk/textrender/core/AsyncPieceInfo;", "currentPieceStr", "", "spannable", "Landroid/text/SpannableString;", "defaultFormat", "Lcom/bytedance/android/livesdkapi/message/TextFormat;", "parseConfig", "Lcom/bytedance/android/livesdk/textrender/style/ParseConfig;", "renderPiece", "Lcom/bytedance/android/livesdk/textrender/data/RenderPiece;", "currentStartIndex", "", "context", "Lcom/bytedance/android/livesdk/textrender/core/RendConfig;", "startRend", "", "asyncInfos", "", "type", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.a.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class PieceRender {
    private final PieceType a;

    public abstract AsyncPieceInfo a(String str, SpannableString spannableString, TextFormat textFormat, a aVar, RenderPiece renderPiece, int i, RendConfig rendConfig);

    public PieceRender(PieceType pieceType) {
        l.d(pieceType, "pieceType");
        this.a = pieceType;
    }

    /* renamed from: a, reason: from getter */
    public final PieceType getA() {
        return this.a;
    }

    public final void a(String str, SpannableString spannableString, TextFormat textFormat, a aVar, RenderPiece renderPiece, int i, List<AsyncPieceInfo> list, RendConfig rendConfig) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        RendConfig rendConfig2 = (RendConfig) ZeusTransformUtils.wrapperContextForParams(rendConfig, RendConfig.class, "com.byted.broadcast.lite");
        l.d(str, "currentPieceStr");
        l.d(spannableString, "spannable");
        l.d(aVar, "parseConfig");
        l.d(renderPiece, "renderPiece");
        l.d(list2, "asyncInfos");
        if (RenderMonitor.a.a()) {
            Log.d("ttlive_render_engine", "start rend " + this.a.getTag());
        }
        AsyncPieceInfo a = a(str, spannableString, textFormat, aVar, renderPiece, i, rendConfig2);
        if (RenderMonitor.a.a()) {
            Log.d("ttlive_render_engine", "async : " + a);
        }
        if (a != null) {
            list2.add(a);
        }
    }
}
