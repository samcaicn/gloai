package com.bytedance.android.livesdk.di;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.wminigame.IWMiniGameService;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: WMiniGameModuleFallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u001a\u0010\n\u001a\n\u0012\u0004\u0012\u0002H\f\u0018\u00010\u000b\"\b\b\u0000\u0010\f*\u00020\rH\u0016J2\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0012H\u0016¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/di/WMiniGameServiceDummy;", "Lcom/bytedance/android/livesdk/wminigame/IWMiniGameService;", "()V", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "getLogEventName", "", "key", "getWMiniGameControlWidgetClass", "Ljava/lang/Class;", "T", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "logEvent", "appId", "eventName", "params", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.di.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class WMiniGameServiceDummy implements IWMiniGameService {
    @Override // com.bytedance.android.livesdk.wminigame.IWMiniGameService
    public String a(String str) {
        l.d(str, "key");
        return "";
    }

    @Override // com.bytedance.android.livesdk.wminigame.IWMiniGameService
    public void a(String str, String str2, Map<String, String> map) {
    }
}
