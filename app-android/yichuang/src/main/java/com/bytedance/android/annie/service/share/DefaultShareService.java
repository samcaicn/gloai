package com.bytedance.android.annie.service.share;

import android.app.Activity;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IShareService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/service/share/DefaultShareService;", "Lcom/bytedance/android/annie/service/share/IShareService;", "()V", "share", "", "shareInfo", "Lcom/bytedance/android/annie/api/bridge/ShareInfo;", "activity", "Landroid/app/Activity;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.s.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultShareService implements IShareService {
    @Override // com.bytedance.android.annie.service.share.IShareService
    public void a(ShareInfo shareInfo, Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(shareInfo, "shareInfo");
        l.d(activity2, "activity");
    }
}
