package com.bytedance.android.annie.service.params;

import android.content.Context;
import com.bytedance.android.annie.param.GlobalPropsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultLiveParamsService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J6\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/annie/service/params/DefaultLiveParamsService;", "Lcom/bytedance/android/annie/service/params/ILiveParamsService;", "()V", "getLiveCommonParams", "", "params", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "context", "Landroid/content/Context;", "originSchema", "", "checkPermission", "", "url", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.j.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultLiveParamsService implements ILiveParamsService {
    @Override // com.bytedance.android.annie.service.params.ILiveParamsService
    public void a(GlobalPropsParams globalPropsParams, Context context, String str, boolean z, String str2) {
        l.d(globalPropsParams, "params");
    }
}
