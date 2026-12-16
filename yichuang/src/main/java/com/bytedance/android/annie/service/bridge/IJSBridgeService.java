package com.bytedance.android.annie.service.bridge;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.service.IAnnieService;
import kotlin.Metadata;

/* compiled from: IJSBridgeService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J#\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u0002H\u0007H&¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/service/bridge/IJSBridgeService;", "Lcom/bytedance/android/annie/service/IAnnieService;", "registerExternalMethodFactory", "", "factory", "Lcom/bytedance/android/annie/api/bridge/BaseJSBridgeMethodFactory;", "sendEventToAllJsBridges", "T", NotificationCompat.CATEGORY_EVENT, "", "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "unregisterExternalMethodFactory", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IJSBridgeService extends IAnnieService {
    void a(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory);

    <T> void a(String str, T t);

    void b(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory);
}
