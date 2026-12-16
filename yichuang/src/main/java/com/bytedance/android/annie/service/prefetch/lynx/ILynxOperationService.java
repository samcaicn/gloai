package com.bytedance.android.annie.service.prefetch.lynx;

import android.view.View;
import com.bytedance.android.annie.service.IAnnieService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: ILynxOperationService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/lynx/ILynxOperationService;", "Lcom/bytedance/android/annie/service/IAnnieService;", "map2TemplateData", "", "data", "", "", "markStateName", "updateData", "", "lynxView", "Landroid/view/View;", "markReadonly", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.l.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILynxOperationService extends IAnnieService {
    Object a(Map<String, ? extends Object> map, String str);

    void a(View view, Object obj, boolean z);

    /* compiled from: ILynxOperationService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public static /* synthetic */ void a(ILynxOperationService iLynxOperationService, View view, Object obj, boolean z, int i, Object obj2) {
            ILynxOperationService iLynxOperationService2 = (ILynxOperationService) ZeusTransformUtils.wrapperContextForParams(iLynxOperationService, ILynxOperationService.class, "com.byted.broadcast.lite");
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateData");
            }
            if ((i & 4) != 0) {
                z = false;
            }
            iLynxOperationService2.a(view, obj, z);
        }
    }
}
