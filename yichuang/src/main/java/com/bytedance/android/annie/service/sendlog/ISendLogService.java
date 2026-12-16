package com.bytedance.android.annie.service.sendlog;

import com.bytedance.android.annie.service.IAnnieService;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: ISendLogService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/annie/service/sendlog/ISendLogService;", "Lcom/bytedance/android/annie/service/IAnnieService;", "logV3", "", "eventName", "", "map", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.q.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ISendLogService extends IAnnieService {
    void a(String str, Map<String, String> map);
}
