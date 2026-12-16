package com.bytedance.android.livesdk.ap.core;

import android.graphics.drawable.Drawable;
import android.text.style.CharacterStyle;
import com.bytedance.android.livesdk.ap.data.RenderPiece;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ITextRenderEngine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/ExtraSpansFactory;", "", "createSpan", "", "Landroid/text/style/CharacterStyle;", "renderPiece", "Lcom/bytedance/android/livesdk/textrender/data/RenderPiece;", "drawable", "Landroid/graphics/drawable/Drawable;", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ExtraSpansFactory {
    List<CharacterStyle> a(RenderPiece renderPiece, Drawable drawable);
}
