package com.bytedance.android.dy.saas.process.service;

import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.dy.saas.process.provider.ProcessDataProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MainProcessService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/dy/saas/process/service/MainProcessService;", "Lcom/bytedance/android/dy/saas/process/service/BaseAidlService;", "()V", "onReceiveMessage", "", NotificationCompat.CATEGORY_MESSAGE, "Landroid/os/Message;", "onReceiveMessageWithReturn", "ds_process_aidl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class MainProcessService extends BaseAidlService {
    @Override // com.bytedance.android.dy.saas.process.connect.Connector.b
    public void a(Message message) {
        l.d(message, NotificationCompat.CATEGORY_MESSAGE);
        ProcessDataProvider.f2036b.a(message);
    }

    @Override // com.bytedance.android.dy.saas.process.connect.Connector.b
    public Message b(Message message) {
        l.d(message, NotificationCompat.CATEGORY_MESSAGE);
        return ProcessDataProvider.f2036b.a(message);
    }
}
