package com.bytedance.android.annie.service.prefetch.lynx;

import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ILynxOperationService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/lynx/DefaultLynxOperationService;", "Lcom/bytedance/android/annie/service/prefetch/lynx/ILynxOperationService;", "()V", "map2TemplateData", "", "data", "", "", "markStateName", "updateData", "", "lynxView", "Landroid/view/View;", "markReadonly", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.l.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultLynxOperationService implements ILynxOperationService {
    @Override // com.bytedance.android.annie.service.prefetch.lynx.ILynxOperationService
    public Object a(Map<String, ? extends Object> map, String str) {
        l.d((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), "data");
        return null;
    }

    @Override // com.bytedance.android.annie.service.prefetch.lynx.ILynxOperationService
    public void a(View view, Object obj, boolean z) {
        l.d(view, "lynxView");
        l.d(obj, "data");
    }
}
