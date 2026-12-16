package com.bytedance.android.annie.service.debug;

import android.content.Context;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.service.IAnnieService;
import kotlin.Metadata;

/* compiled from: IDebugToolService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH&¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/annie/service/debug/IDebugToolService;", "Lcom/bytedance/android/annie/service/IAnnieService;", "createDebugTag", "", "context", "Landroid/content/Context;", "annieCard", "Lcom/bytedance/android/annie/card/AnnieCard;", "enableOffline", "", "registerDebugService", "position", "Lcom/bytedance/android/annie/service/debug/DebugTatPosition;", "providerService", "Lcom/bytedance/android/annie/service/debug/IDebugProviderService;", "setOfflineEnable", "enable", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.e.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IDebugToolService extends IAnnieService {
    void a(Context context, AnnieCard annieCard);

    void a(DebugTatPosition debugTatPosition, IDebugProviderService iDebugProviderService);

    boolean a();
}
