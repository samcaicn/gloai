package com.bytedance.android.live.container;

import android.app.Activity;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import kotlin.Metadata;

/* compiled from: ILiveHybridContainer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/container/ILiveHybridContainer;", "", ILivePushWrapper.ClickTypeWrapper.CLOSE, "", "getContainerId", "", "getCurrentActivity", "Landroid/app/Activity;", "setHybridTitle", "title", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILiveHybridContainer {
    void c(String str);

    Activity h();

    String i();

    void j();
}
