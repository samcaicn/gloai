package com.bytedance.android.annie.service.params;

import android.content.Context;
import com.bytedance.android.annie.param.GlobalPropsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultHostParamsService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/service/params/DefaultHostParamsService;", "Lcom/bytedance/android/annie/service/params/IHostParamsService;", "()V", "getHostCommonParams", "", "params", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "context", "Landroid/content/Context;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.j.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultHostParamsService implements IHostParamsService {
    @Override // com.bytedance.android.annie.service.params.IHostParamsService
    public void a(GlobalPropsParams globalPropsParams, Context context) {
        l.d(globalPropsParams, "params");
    }
}
