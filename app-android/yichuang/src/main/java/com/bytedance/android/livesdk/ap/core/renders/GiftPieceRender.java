package com.bytedance.android.livesdk.ap.core.renders;

import android.graphics.BitmapFactory;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.ap.core.AsyncPieceInfo;
import com.bytedance.android.livesdk.ap.core.CompatibleTextPieceHelper;
import com.bytedance.android.livesdk.ap.core.PieceRender;
import com.bytedance.android.livesdk.ap.core.RendConfig;
import com.bytedance.android.livesdk.ap.data.RenderPiece;
import com.bytedance.android.livesdk.ap.e.a;
import com.bytedance.android.livesdk.ap.utils.RenderMonitor;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.bytedance.android.livesdkapi.message.TextPieceGift;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: GiftPieceRender.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JF\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/renders/GiftPieceRender;", "Lcom/bytedance/android/livesdk/textrender/core/PieceRender;", "()V", "rendPiece", "Lcom/bytedance/android/livesdk/textrender/core/AsyncPieceInfo;", "currentPieceStr", "", "spannable", "Landroid/text/SpannableString;", "defaultFormat", "Lcom/bytedance/android/livesdkapi/message/TextFormat;", "parseConfig", "Lcom/bytedance/android/livesdk/textrender/style/ParseConfig;", "renderPiece", "Lcom/bytedance/android/livesdk/textrender/data/RenderPiece;", "currentStartIndex", "", "context", "Lcom/bytedance/android/livesdk/textrender/core/RendConfig;", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftPieceRender extends PieceRender {
    public static final GiftPieceRender a = new GiftPieceRender();

    private GiftPieceRender() {
        super(PieceType.GIFT);
    }

    @Override // com.bytedance.android.livesdk.ap.core.PieceRender
    public AsyncPieceInfo a(String str, SpannableString spannableString, TextFormat textFormat, a aVar, RenderPiece renderPiece, int i, RendConfig rendConfig) {
        l.d(str, "currentPieceStr");
        l.d(spannableString, "spannable");
        l.d(aVar, "parseConfig");
        l.d(renderPiece, "renderPiece");
        if (RenderMonitor.a.a()) {
            Log.d("ttlive_render_engine", "gift img piece");
        }
        TextPieceGift giftValue = renderPiece.getGiftValue();
        if (giftValue != null) {
            long giftId = giftValue.getGiftId();
            if (e.a(IGiftCoreService.class) != null) {
                c findGiftById = ((IGiftCoreService) ZeusTransformUtils.preCheckCast(e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).findGiftById(giftId);
                if (findGiftById != null) {
                    int d = (int) an.d(CompatibleTextPieceHelper.a.a());
                    String imageFilePath = ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).getImageFilePath(findGiftById.b());
                    int a2 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), " . ", 0, false, 6, (Object) null) + i;
                    int i2 = a2 + 3;
                    if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(imageFilePath, CharSequence.class, "com.byted.broadcast.lite"))) {
                        com.bytedance.android.livesdk.ap.span.a aVar2 = new com.bytedance.android.livesdk.ap.span.a();
                        spannableString.setSpan(aVar2, a2, i2, 33);
                        return new AsyncPieceInfo(a2, i2, renderPiece, findGiftById.b(), d, d, 0.0f, aVar2, 64, null);
                    }
                    com.bytedance.android.livesdk.ap.core.n.a((Spannable) ZeusTransformUtils.preCheckCast(spannableString, Spannable.class, "com.byted.broadcast.lite"), BitmapFactory.decodeFile(imageFilePath), a2, i2, d, d);
                } else if (RenderMonitor.a.b()) {
                    com.bytedance.android.live.core.b_.a.c("ttlive_render_engine", "rend gift failed, gift is null, id : " + giftId);
                }
            } else {
                if (RenderMonitor.a.b()) {
                    com.bytedance.android.live.core.b_.a.c("ttlive_render_engine", "rend gift faild, gif service null");
                }
                return null;
            }
        }
        return null;
    }
}
