package com.bytedance.android.livesdk.ap.spanfactory;

import android.graphics.drawable.Drawable;
import android.text.style.CharacterStyle;
import com.bytedance.android.livesdk.ap.core.ExtraSpansFactory;
import com.bytedance.android.livesdk.ap.data.RenderAction;
import com.bytedance.android.livesdk.ap.data.RenderPiece;
import com.bytedance.android.livesdk.ap.span.RenderTextClickSpan;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultRenderTextClickSpansFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/spanfactory/DefaultRenderTextClickSpansFactory;", "Lcom/bytedance/android/livesdk/textrender/core/ExtraSpansFactory;", "()V", "createSpan", "", "Landroid/text/style/CharacterStyle;", "renderPiece", "Lcom/bytedance/android/livesdk/textrender/data/RenderPiece;", "drawable", "Landroid/graphics/drawable/Drawable;", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DefaultRenderTextClickSpansFactory implements ExtraSpansFactory {
    @Override // com.bytedance.android.livesdk.ap.core.ExtraSpansFactory
    public List<CharacterStyle> a(RenderPiece renderPiece, Drawable drawable) {
        l.d(renderPiece, "renderPiece");
        RenderAction a = renderPiece.getA();
        if (a == null) {
            return null;
        }
        List<CharacterStyle> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        list.add(new RenderTextClickSpan(a));
        return list;
    }
}
