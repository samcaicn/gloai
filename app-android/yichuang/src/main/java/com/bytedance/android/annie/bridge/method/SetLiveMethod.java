package com.bytedance.android.annie.bridge.method;

import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.c.dialog.BaseDialogFragment;
import com.bytedance.android.annie.scheme.vo.BaseHybridParamVo;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: SetLiveMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0096\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/SetLiveMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lcom/bytedance/android/annie/bridge/method/SetLiveMethod$Params;", "", "mDialogFragment", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "(Lcom/bytedance/android/annie/api/container/HybridDialog;)V", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "Params", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.ab, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SetLiveMethod extends com.bytedance.ies.web.jsbridge2.f<a, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final HybridDialog f1015a;

    public SetLiveMethod(HybridDialog hybridDialog) {
        kotlin.jvm.internal.l.d(hybridDialog, "mDialogFragment");
        this.f1015a = hybridDialog;
    }

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(aVar, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String f1016a = aVar.getF1016a();
        if (f1016a != null) {
            int hashCode = f1016a.hashCode();
            if (hashCode == -1932693274) {
                if (f1016a.equals("webview_popup")) {
                    a.C0053a f1017b = aVar.getF1017b();
                    HybridDialog hybridDialog = this.f1015a;
                    if (!ZeusTransformUtils.instanceOf(hybridDialog, BaseDialogFragment.class)) {
                        hybridDialog = null;
                    }
                    BaseDialogFragment baseDialogFragment = (BaseDialogFragment) ZeusTransformUtils.preCheckCast(hybridDialog, BaseDialogFragment.class, "com.byted.broadcast.lite");
                    if (baseDialogFragment != null) {
                        if (f1017b == null) {
                            kotlin.jvm.internal.l.a();
                        }
                        baseDialogFragment.a(f1017b.getF1018a(), f1017b.getF1019b(), f1017b.getF1020c(), f1017b.getD(), f1017b.getE(), BaseHybridParamVo.b.H5);
                    }
                }
            } else if (hashCode == -1001735703 && f1016a.equals("lynxview_popup")) {
                a.C0053a f1017b2 = aVar.getF1017b();
                HybridDialog hybridDialog2 = this.f1015a;
                if (!ZeusTransformUtils.instanceOf(hybridDialog2, BaseDialogFragment.class)) {
                    hybridDialog2 = null;
                }
                BaseDialogFragment baseDialogFragment2 = (BaseDialogFragment) ZeusTransformUtils.preCheckCast(hybridDialog2, BaseDialogFragment.class, "com.byted.broadcast.lite");
                if (baseDialogFragment2 != null) {
                    if (f1017b2 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    baseDialogFragment2.a(f1017b2.getF1018a(), f1017b2.getF1019b(), f1017b2.getF1020c(), f1017b2.getD(), f1017b2.getE(), BaseHybridParamVo.b.LYNX);
                }
            }
            return null;
        }
        com.bytedance.ies.web.jsbridge2.f.terminate();
        return null;
    }

    /* compiled from: SetLiveMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/SetLiveMethod$Params;", "", "()V", "args", "Lcom/bytedance/android/annie/bridge/method/SetLiveMethod$Params$Args;", "getArgs", "()Lcom/bytedance/android/annie/bridge/method/SetLiveMethod$Params$Args;", "setArgs", "(Lcom/bytedance/android/annie/bridge/method/SetLiveMethod$Params$Args;)V", "type", "", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "Args", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.ab$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("type")
        private String f1016a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("args")
        private C0053a f1017b;

        /* renamed from: getType, reason: from getter */
        public final String getF1016a() {
            return this.f1016a;
        }

        /* renamed from: a, reason: from getter */
        public final C0053a getF1017b() {
            return this.f1017b;
        }

        /* compiled from: SetLiveMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/SetLiveMethod$Params$Args;", "", "()V", "closeByMask", "", "getCloseByMask", "()I", "setCloseByMask", "(I)V", "height", "getHeight", "setHeight", "radius", "getRadius", "setRadius", "url", "", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "width", "getWidth", "setWidth", "annie_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.bridge.method.ab$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0053a {

            /* renamed from: a, reason: collision with root package name */
            @SerializedName("url")
            private String f1018a;

            /* renamed from: b, reason: collision with root package name */
            @SerializedName("width")
            private int f1019b;

            /* renamed from: c, reason: collision with root package name */
            @SerializedName("height")
            private int f1020c;

            @SerializedName("radius")
            private int d;

            @SerializedName("close_by_mask")
            private int e;

            /* renamed from: a, reason: from getter */
            public final String getF1018a() {
                return this.f1018a;
            }

            /* renamed from: b, reason: from getter */
            public final int getF1019b() {
                return this.f1019b;
            }

            /* renamed from: c, reason: from getter */
            public final int getF1020c() {
                return this.f1020c;
            }

            /* renamed from: d, reason: from getter */
            public final int getD() {
                return this.d;
            }

            /* renamed from: e, reason: from getter */
            public final int getE() {
                return this.e;
            }
        }
    }
}
