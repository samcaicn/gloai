package com.bytedance.android.annie.service.debug;

import android.content.Context;
import com.bytedance.android.annie.card.AnnieCard;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultDebugToolService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\nH\u0016¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/service/debug/DefaultDebugToolService;", "Lcom/bytedance/android/annie/service/debug/IDebugToolService;", "()V", "createDebugTag", "", "context", "Landroid/content/Context;", "annieCard", "Lcom/bytedance/android/annie/card/AnnieCard;", "enableOffline", "", "registerDebugService", "position", "Lcom/bytedance/android/annie/service/debug/DebugTatPosition;", "providerService", "Lcom/bytedance/android/annie/service/debug/IDebugProviderService;", "setOfflineEnable", "enable", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.e.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultDebugToolService implements IDebugToolService {
    @Override // com.bytedance.android.annie.service.debug.IDebugToolService
    public void a(Context context, AnnieCard annieCard) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        l.d(annieCard, "annieCard");
    }

    @Override // com.bytedance.android.annie.service.debug.IDebugToolService
    public void a(DebugTatPosition debugTatPosition, IDebugProviderService iDebugProviderService) {
        IDebugProviderService iDebugProviderService2 = (IDebugProviderService) ZeusTransformUtils.wrapperContextForParams(iDebugProviderService, IDebugProviderService.class, "com.byted.broadcast.lite");
        l.d(debugTatPosition, "position");
        l.d(iDebugProviderService2, "providerService");
    }

    @Override // com.bytedance.android.annie.service.debug.IDebugToolService
    public boolean a() {
        return true;
    }
}
