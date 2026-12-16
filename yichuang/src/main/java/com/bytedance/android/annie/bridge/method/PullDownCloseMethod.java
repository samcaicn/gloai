package com.bytedance.android.annie.bridge.method;

import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.c.dialog.BaseDialogFragment;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: PullDownCloseMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0096\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/PullDownCloseMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lcom/bytedance/android/annie/bridge/method/PullDownCloseMethod$Params;", "", "mDialogFragment", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "(Lcom/bytedance/android/annie/api/container/HybridDialog;)V", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "Params", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.u, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PullDownCloseMethod extends com.bytedance.ies.web.jsbridge2.f<a, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final HybridDialog f1213a;

    public PullDownCloseMethod(HybridDialog hybridDialog) {
        kotlin.jvm.internal.l.d(hybridDialog, "mDialogFragment");
        this.f1213a = hybridDialog;
    }

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(aVar, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        HybridDialog hybridDialog = this.f1213a;
        if (!ZeusTransformUtils.instanceOf(hybridDialog, BaseDialogFragment.class)) {
            hybridDialog = null;
        }
        BaseDialogFragment baseDialogFragment = (BaseDialogFragment) ZeusTransformUtils.preCheckCast(hybridDialog, BaseDialogFragment.class, "com.byted.broadcast.lite");
        if (baseDialogFragment != null) {
            baseDialogFragment.e(aVar.getF1214a() == 1);
        }
        return null;
    }

    /* compiled from: PullDownCloseMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/PullDownCloseMethod$Params;", "", "()V", "pullDownClose", "", "getPullDownClose", "()I", "setPullDownClose", "(I)V", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.u$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("pull_down_close")
        private int f1214a;

        /* renamed from: a, reason: from getter */
        public final int getF1214a() {
            return this.f1214a;
        }
    }
}
