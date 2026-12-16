package com.android.ttcjpaysdk.base.serverevent;

import android.text.TextUtils;
import com.android.ttcjpaysdk.base.network.CJPayNetworkManager;
import com.android.ttcjpaysdk.base.network.ICJPayCallback;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.k;
import org.json.JSONObject;

/* compiled from: ServerEventManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/android/ttcjpaysdk/base/serverevent/ServerEventManager;", "", "()V", "eventUpload", "", "params", "Lorg/json/JSONObject;", "Companion", "base-server-event_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ServerEventManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final g instance$delegate = h.a(k.a, (Function0) ZeusTransformUtils.preCheckCast(ServerEventManager$Companion$instance$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));

    private ServerEventManager() {
    }

    public /* synthetic */ ServerEventManager(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: ServerEventManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/android/ttcjpaysdk/base/serverevent/ServerEventManager$Companion;", "", "()V", "instance", "Lcom/android/ttcjpaysdk/base/serverevent/ServerEventManager;", "getInstance", "()Lcom/android/ttcjpaysdk/base/serverevent/ServerEventManager;", "instance$delegate", "Lkotlin/Lazy;", "base-server-event_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        static final /* synthetic */ kotlin.c.h[] $$delegatedProperties = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(Companion.class), "instance", "getInstance()Lcom/android/ttcjpaysdk/base/serverevent/ServerEventManager;")), kotlin.c.h.class, "com.byted.broadcast.lite")};

        public final ServerEventManager getInstance() {
            g gVar = ServerEventManager.instance$delegate;
            Companion companion = ServerEventManager.INSTANCE;
            kotlin.c.h hVar = $$delegatedProperties[0];
            return (ServerEventManager) ZeusTransformUtils.preCheckCast(gVar.a(), ServerEventManager.class, "com.byted.broadcast.lite");
        }

        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void eventUpload(JSONObject params) {
        l.d(params, "params");
        String str = CJPayParamsUtils.getIntegratedServerDomain() + "/gateway-cashier2/tp/cashier/event_upload";
        CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
        l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cJPaySettingsManager.getHostDomain(), CharSequence.class, "com.byted.broadcast.lite"))) {
            StringBuilder sb = new StringBuilder();
            sb.append("https://");
            CJPaySettingsManager cJPaySettingsManager2 = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager2, "CJPaySettingsManager.getInstance()");
            sb.append(cJPaySettingsManager2.getHostDomain());
            sb.append("/gateway-cashier2/tp/cashier/event_upload");
            str = sb.toString();
        }
        CJPayNetworkManager.postForm(str, CJPayParamsUtils.getHttpData("", params.toString(), "", ""), CJPayParamsUtils.getNetHeaderData(str, "", ak.a()), (ICJPayCallback) ZeusTransformUtils.preCheckCast(new ICJPayCallback() { // from class: com.android.ttcjpaysdk.base.serverevent.ServerEventManager$eventUpload$callback$1
            @Override // com.android.ttcjpaysdk.base.network.ICJPayCallback
            public void onFailure(JSONObject json) {
            }

            @Override // com.android.ttcjpaysdk.base.network.ICJPayCallback
            public void onResponse(JSONObject json) {
            }
        }, ICJPayCallback.class, "com.byted.broadcast.lite"));
    }
}
