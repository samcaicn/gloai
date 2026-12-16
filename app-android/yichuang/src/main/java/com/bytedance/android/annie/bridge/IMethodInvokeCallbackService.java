package com.bytedance.android.annie.bridge;

import com.bytedance.android.annie.service.IAnnieService;
import com.bytedance.ies.web.jsbridge2.y;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function2;

/* compiled from: IMethodInvokeCallback.kt */
@Deprecated(message = "仅用于收集页面jsb调用情况, 很快删除")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052:\u0010\u0006\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00030\u0007H&¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/bridge/IMethodInvokeCallbackService;", "Lcom/bytedance/android/annie/service/IAnnieService;", "setupListener", "", "jsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "block", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "namespace", "methodName", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IMethodInvokeCallbackService extends IAnnieService {
    void a(y yVar, Function2<? super String, ? super String, ab> function2);
}
