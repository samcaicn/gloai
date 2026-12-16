package com.bytedance.android.annie.service.sendlog;

import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ISendLogService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH\u0096\u0001¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/service/sendlog/SendLogDelegate;", "Lcom/bytedance/android/annie/service/sendlog/ISendLogService;", "()V", "logV3", "", "eventName", "", "map", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.q.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SendLogDelegate implements ISendLogService {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ ISendLogService f1877a = (ISendLogService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(ISendLogService.class), ISendLogService.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.annie.service.sendlog.ISendLogService
    public void a(String str, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "eventName");
        l.d(map2, "map");
        this.f1877a.a(str, map2);
    }
}
