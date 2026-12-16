package com.bytedance.android.annie.bridge.method;

import com.bytedance.android.annie.api.container.HybridDialog;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: HalfFullSwitchMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000b\fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0096\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/HalfFullSwitchMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lcom/bytedance/android/annie/bridge/method/HalfFullSwitchMethod$Params;", "", "mDialogFragment", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "(Lcom/bytedance/android/annie/api/container/HybridDialog;)V", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "Companion", "Params", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HalfFullSwitchMethod extends com.bytedance.ies.web.jsbridge2.f<b, Object> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1175a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static int f1176c = 1;
    private static int d = 1;
    private static int e = 1;

    /* renamed from: b, reason: collision with root package name */
    private final HybridDialog f1177b;

    public HalfFullSwitchMethod(HybridDialog hybridDialog) {
        kotlin.jvm.internal.l.d(hybridDialog, "mDialogFragment");
        this.f1177b = hybridDialog;
    }

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        return a((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(b bVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(bVar, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        this.f1177b.a(bVar.getF1179b() == f1176c);
        this.f1177b.b(bVar.getF1178a() == d);
        this.f1177b.c(bVar.getF1180c() == e);
        return null;
    }

    /* compiled from: HalfFullSwitchMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/HalfFullSwitchMethod$Companion;", "", "()V", "ENABLE_TO_FULL", "", "ENABLE_TO_HALF", "SHOW_CLOSE_ICON", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.n$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: HalfFullSwitchMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/HalfFullSwitchMethod$Params;", "", "(Lcom/bytedance/android/annie/bridge/method/HalfFullSwitchMethod;)V", "enableToFull", "", "getEnableToFull", "()I", "setEnableToFull", "(I)V", "enableToHalf", "getEnableToHalf", "setEnableToHalf", "showCloseIcon", "getShowCloseIcon", "setShowCloseIcon", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.n$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class b {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("enable_to_full")
        private int f1178a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("enable_to_half")
        private int f1179b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("show_close_icon")
        private int f1180c;

        /* renamed from: a, reason: from getter */
        public final int getF1178a() {
            return this.f1178a;
        }

        /* renamed from: b, reason: from getter */
        public final int getF1179b() {
            return this.f1179b;
        }

        /* renamed from: c, reason: from getter */
        public final int getF1180c() {
            return this.f1180c;
        }
    }
}
