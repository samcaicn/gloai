package com.bytedance.android.livesdk.ap.core;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.Log;
import com.bytedance.android.livesdk.ap.core.renders.GiftPieceRender;
import com.bytedance.android.livesdk.ap.core.renders.HeartPieceRender;
import com.bytedance.android.livesdk.ap.core.renders.ImagePieceRender;
import com.bytedance.android.livesdk.ap.core.renders.RefPieceRender;
import com.bytedance.android.livesdk.ap.core.renders.StringPieceRender;
import com.bytedance.android.livesdk.ap.core.renders.UnknownPieceRender;
import com.bytedance.android.livesdk.ap.core.renders.UserPieceRender;
import com.bytedance.android.livesdk.ap.data.RenderPiece;
import com.bytedance.android.livesdk.ap.data.RenderText;
import com.bytedance.android.livesdk.ap.e.a;
import com.bytedance.android.livesdk.ap.utils.RenderMonitor;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SpannableCreator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JT\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u001c\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018J0\u0010\u001d\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0006H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/SpannableCreator;", "", "()V", "subRenders", "", "", "Lcom/bytedance/android/livesdk/textrender/core/PieceRender;", "appendPieces", "", "currentPieceStr", "", "spannable", "Landroid/text/SpannableString;", "defaultFormat", "Lcom/bytedance/android/livesdkapi/message/TextFormat;", "parseConfig", "Lcom/bytedance/android/livesdk/textrender/style/ParseConfig;", "renderPiece", "Lcom/bytedance/android/livesdk/textrender/data/RenderPiece;", "currentStartIndex", "asyncInfos", "", "Lcom/bytedance/android/livesdk/textrender/core/AsyncPieceInfo;", "context", "Lcom/bytedance/android/livesdk/textrender/core/RendConfig;", "createPieceSpannableWithConfig", "Lcom/bytedance/android/livesdk/textrender/core/ToLoadSpan;", "renderText", "Lcom/bytedance/android/livesdk/textrender/data/RenderText;", "dealExtraSpansModify", "drawable", "Landroid/graphics/drawable/Drawable;", "startIndex", "endIndex", "register", "pieceRender", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.a.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SpannableCreator {
    public static final SpannableCreator a;
    private static final Map<Integer, PieceRender> b;

    static {
        SpannableCreator spannableCreator = new SpannableCreator();
        a = spannableCreator;
        b = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        spannableCreator.a((PieceRender) ZeusTransformUtils.preCheckCast(GiftPieceRender.a, PieceRender.class, "com.byted.broadcast.lite"));
        spannableCreator.a((PieceRender) ZeusTransformUtils.preCheckCast(HeartPieceRender.a, PieceRender.class, "com.byted.broadcast.lite"));
        spannableCreator.a((PieceRender) ZeusTransformUtils.preCheckCast(ImagePieceRender.a, PieceRender.class, "com.byted.broadcast.lite"));
        spannableCreator.a((PieceRender) ZeusTransformUtils.preCheckCast(RefPieceRender.a, PieceRender.class, "com.byted.broadcast.lite"));
        spannableCreator.a((PieceRender) ZeusTransformUtils.preCheckCast(StringPieceRender.a, PieceRender.class, "com.byted.broadcast.lite"));
        spannableCreator.a((PieceRender) ZeusTransformUtils.preCheckCast(UnknownPieceRender.a, PieceRender.class, "com.byted.broadcast.lite"));
        spannableCreator.a((PieceRender) ZeusTransformUtils.preCheckCast(UserPieceRender.a, PieceRender.class, "com.byted.broadcast.lite"));
    }

    private SpannableCreator() {
    }

    private final void a(PieceRender pieceRender) {
        b.put(Integer.valueOf(pieceRender.getA().getPieceType()), pieceRender);
    }

    public final void a(SpannableString spannableString, RenderPiece renderPiece, Drawable drawable, int i, int i2) {
        l.d(spannableString, "spannable");
        l.d(renderPiece, "renderPiece");
        Iterator<ExtraSpansFactory> it = RenderEngine.b.a().iterator();
        while (it.hasNext()) {
            List<CharacterStyle> a2 = ((ExtraSpansFactory) ZeusTransformUtils.preCheckCast(it.next(), ExtraSpansFactory.class, "com.byted.broadcast.lite")).a(renderPiece, drawable);
            if (a2 != null) {
                Iterator<CharacterStyle> it2 = a2.iterator();
                while (it2.hasNext()) {
                    spannableString.setSpan((CharacterStyle) ZeusTransformUtils.preCheckCast(it2.next(), CharacterStyle.class, "com.byted.broadcast.lite"), i, i2, 33);
                }
            }
        }
    }

    private final void a(String str, SpannableString spannableString, TextFormat textFormat, a aVar, RenderPiece renderPiece, int i, List<AsyncPieceInfo> list, RendConfig rendConfig) {
        List<AsyncPieceInfo> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        RendConfig rendConfig2 = (RendConfig) ZeusTransformUtils.wrapperContextForParams(rendConfig, RendConfig.class, "com.byted.broadcast.lite");
        PieceRender pieceRender = (PieceRender) ZeusTransformUtils.preCheckCast(b.get(Integer.valueOf(renderPiece.getType())), PieceRender.class, "com.byted.broadcast.lite");
        if (pieceRender != null) {
            pieceRender.a(str, spannableString, textFormat, aVar, renderPiece, i, list2, rendConfig2);
        }
        if (renderPiece.getFormat() != null) {
            TextFormat format = renderPiece.getFormat();
            l.b(format, "renderPiece.format");
            int weight = format.getWeight();
            if (weight >= 700) {
                spannableString.setSpan(new StyleSpan(1), i, str.length() + i, 33);
            } else if (weight > 0) {
                spannableString.setSpan(new StyleSpan(0), i, str.length() + i, 33);
            }
            TextFormat format2 = renderPiece.getFormat();
            l.b(format2, "renderPiece.format");
            int fontSize = format2.getFontSize();
            if (fontSize > 0) {
                spannableString.setSpan(new AbsoluteSizeSpan(fontSize, true), i, str.length() + i, 33);
            }
        }
    }

    public final ToLoadSpan a(RenderText renderText, RendConfig rendConfig) {
        a a2;
        RendConfig rendConfig2 = (RendConfig) ZeusTransformUtils.wrapperContextForParams(rendConfig, RendConfig.class, "com.byted.broadcast.lite");
        if (renderText == null || renderText.a().size() == 0) {
            return new ToLoadSpan(new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite")), (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite"));
        }
        TextFormat c = renderText.getC();
        if (renderText.getB() != null) {
            a2 = renderText.getB();
            if (a2 == null) {
                l.a();
            }
        } else {
            a2 = l.a();
            l.b(a2, "RenderStyle.getDefaultParseConfig()");
        }
        a aVar = a2;
        StringBuilder sb = new StringBuilder();
        Iterator<RenderPiece> it = renderText.a().iterator();
        while (it.hasNext()) {
            sb.append(((RenderPiece) ZeusTransformUtils.preCheckCast(it.next(), RenderPiece.class, "com.byted.broadcast.lite")).getText());
        }
        SpannableString spannableString = new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, "com.byted.broadcast.lite"));
        spannableString.setSpan(new ForegroundColorSpan(l.a(PieceType.STRING.getPieceType(), null, c, aVar)), 0, spannableString.length(), 18);
        ArrayList arrayList = new ArrayList();
        Iterator<RenderPiece> it2 = renderText.a().iterator();
        int i = 0;
        while (it2.hasNext()) {
            RenderPiece renderPiece = (RenderPiece) ZeusTransformUtils.preCheckCast(it2.next(), RenderPiece.class, "com.byted.broadcast.lite");
            String text = renderPiece.getText();
            a(text, spannableString, c, aVar, renderPiece, i, (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite"), rendConfig2);
            i += text.length();
        }
        if (RenderMonitor.a.a()) {
            Log.d("ttlive_render_engine", "rend async info size : " + arrayList.size());
        }
        return new ToLoadSpan(spannableString, (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite"));
    }
}
