package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.browser.jsbridge.newmethods.ClipScreenParamModel;
import com.bytedance.android.live.browser.jsbridge.newmethods.ClipScreenResultModel;
import kotlin.Metadata;

/* compiled from: AbsClipScreenMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/AbsClipScreenMethod;", "P", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenParamModel;", "R", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenResultModel;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "()V", "methodName", "", "getMethodName", "()Ljava/lang/String;", "getPermissionGroup", "Lcom/bytedance/ies/web/jsbridge2/PermissionGroup;", "onTerminate", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class AbsClipScreenMethod<P extends ClipScreenParamModel, R extends ClipScreenResultModel> extends com.bytedance.ies.web.jsbridge2.e<P, R> {

    /* renamed from: a, reason: collision with root package name */
    private final String f2872a = "clipScreen";

    public void onTerminate() {
    }

    public com.bytedance.ies.web.jsbridge2.ah getPermissionGroup() {
        return com.bytedance.ies.web.jsbridge2.ah.b;
    }
}
