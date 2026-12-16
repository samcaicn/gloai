package com.bytedance.android.livesdk.jsbridge.methods.draft;

import android.content.Context;
import com.bytedance.android.livesdk.jsbridge.methods.LiveCommerceSaveDraftMethod;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: SaveDraftService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/draft/SaveDraftService;", "", "saveDraft", "Lio/reactivex/Observable;", "", "context", "Landroid/content/Context;", "params", "Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod$Params;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface SaveDraftService {
    Observable<Integer> a(Context context, LiveCommerceSaveDraftMethod.Params params);
}
