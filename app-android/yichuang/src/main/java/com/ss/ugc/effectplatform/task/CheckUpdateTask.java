package com.ss.ugc.effectplatform.task;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.model.CheckUpdateVersionModel;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.NetResponseChecker;
import com.ss.ugc.effectplatform.model.net.EffectCheckUpdateResponse;
import com.ss.ugc.effectplatform.settings.SettingsFactory;
import com.ss.ugc.effectplatform.settings.Setttings;
import com.ss.ugc.effectplatform.util.EffectCacheKeyGenerator;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import com.ss.ugc.effectplatform.util.NetworkUtils;
import com.ss.ugc.effectplatform.util.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: CheckUpdateTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aBG\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0002H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0007H\u0014R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/ss/ugc/effectplatform/task/CheckUpdateTask;", "Lcom/ss/ugc/effectplatform/task/BaseNetworkTask;", "", "Lcom/ss/ugc/effectplatform/model/net/EffectCheckUpdateResponse;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "taskFlag", "", "panel", "category", "checkType", "", "extraParams", "", "(Lcom/ss/ugc/effectplatform/EffectConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V", "version", "Lbytekn/foundation/concurrent/SharedReference;", "buildRequest", "Lcom/ss/ugc/effectplatform/bridge/network/NetRequest;", "checkedChannelCache", "execute", "", "parseResponse", "jsonConverter", "Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IJsonConverter;", "responseString", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class CheckUpdateTask extends BaseNetworkTask<Boolean, EffectCheckUpdateResponse> {
    public static final a a = new a(null);
    private c.a.b.b<String> b;
    private final EffectConfig c;

    /* renamed from: d, reason: collision with root package name */
    private final String f1164d;

    /* renamed from: e, reason: collision with root package name */
    private final String f1165e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1166f;

    /* renamed from: g, reason: collision with root package name */
    private final Map<String, String> f1167g;

    /* JADX WARN: Type inference failed for: r2v3, types: [com.ss.ugc.effectplatform.model.net.EffectCheckUpdateResponse, com.ss.ugc.effectplatform.model.h] */
    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public /* synthetic */ EffectCheckUpdateResponse a(IJsonConverter iJsonConverter, String str) {
        return (NetResponseChecker) ZeusTransformUtils.preCheckCast(b(iJsonConverter, str), NetResponseChecker.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckUpdateTask(EffectConfig effectConfig, String taskFlag, String str, String str2, int i, Map<String, String> map) {
        super((INetworkClient) ZeusTransformUtils.preCheckCast(effectConfig.r().a(), INetworkClient.class, "com.byted.broadcast.lite"), effectConfig.getR(), effectConfig.getL(), taskFlag);
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(effectConfig, "effectConfig");
        kotlin.jvm.internal.l.d(taskFlag, "taskFlag");
        this.c = effectConfig;
        this.f1164d = str;
        this.f1165e = str2;
        this.f1166f = i;
        this.f1167g = map2;
        this.b = new c.a.b.b<>((Object) null);
    }

    /* compiled from: CheckUpdateTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/ss/ugc/effectplatform/task/CheckUpdateTask$Companion;", "", "()V", "APP_VERSION", "", "CHECK_CATEGORY_UPDATE", "", "CHECK_INFO_STICKER_PANEL_UPDATE", "CHECK_PANEL_UPDATE", "CHECK_PANEL_UPDATE_PAGE", "TAG", "VERSION", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask, com.ss.ugc.effectplatform.task.BaseTask
    public void f() {
        if (i()) {
            if (getA()) {
                return;
            }
            try {
                NetRequest c = c();
                INetworkClient iNetworkClient = (INetworkClient) ZeusTransformUtils.preCheckCast(this.c.r().a(), INetworkClient.class, "com.byted.broadcast.lite");
                NetResponse a2 = iNetworkClient != null ? iNetworkClient.a(c) : null;
                if (a2 != null) {
                    String a3 = com.ss.ugc.effectplatform.f.c.a(a2.getB());
                    if (!TextUtils.a.a(a3) && this.c.getR() != null) {
                        IJsonConverter r = this.c.getR();
                        if (r == null) {
                            return;
                        }
                        EffectCheckUpdateResponse b = b(r, a3);
                        if (b != null) {
                            a(0L, 0L, 0L, (NetResponseChecker) ZeusTransformUtils.preCheckCast(b, NetResponseChecker.class, "com.byted.broadcast.lite"));
                            return;
                        }
                    }
                }
                a(null, null, new ExceptionResult(10002));
                return;
            } catch (Exception e2) {
                a(null, null, new ExceptionResult(e2));
                c.a.e.b.a(c.a.e.b.a, "CheckUpdateTask", "checkUpdate Failed: " + e2, (Throwable) null, 4, (Object) null);
                return;
            }
        }
        a(0L, 0L, 0L, (NetResponseChecker) ZeusTransformUtils.preCheckCast(new EffectCheckUpdateResponse(true, null, 0, 6, null), NetResponseChecker.class, "com.byted.broadcast.lite"));
    }

    private final boolean i() {
        String str;
        int i = this.f1166f;
        if (i == 0) {
            str = "effect_version" + this.f1164d;
        } else if (i == 1) {
            str = EffectCacheKeyGenerator.a.c(this.f1164d, this.f1165e);
        } else if (i == 2) {
            str = EffectCacheKeyGenerator.a.a(this.f1164d);
        } else if (i == 3) {
            str = EffectCacheKeyGenerator.a.b(this.c.getF1073g(), this.f1164d);
        } else {
            str = "effect_version" + this.f1164d;
        }
        ICache iCache = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.c.w()), ICache.class, "com.byted.broadcast.lite");
        String b = iCache != null ? iCache.b(str) : null;
        if (b == null) {
            return false;
        }
        if (this.f1166f == 3) {
            return true;
        }
        CheckUpdateVersionModel checkUpdateVersionModel = (CheckUpdateVersionModel) ZeusTransformUtils.preCheckCast(null, CheckUpdateVersionModel.class, "com.byted.broadcast.lite");
        try {
            IJsonConverter r = this.c.getR();
            checkUpdateVersionModel = r != null ? (CheckUpdateVersionModel) ZeusTransformUtils.preCheckCast(r.getA().a(b, CheckUpdateVersionModel.class), CheckUpdateVersionModel.class, "com.byted.broadcast.lite") : null;
        } catch (Exception e2) {
            c.a.e.b.a(c.a.e.b.a, "CheckUpdateTask", "Json Parse Exception: " + e2, (Throwable) null, 4, (Object) null);
        }
        if (checkUpdateVersionModel == null) {
            return false;
        }
        c.a.b.c.a(this.b, checkUpdateVersionModel.getVersion());
        return true;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public NetRequest c() {
        String str;
        if (TextUtils.a.a(com.ss.ugc.effectplatform.util.m.a(this.c))) {
            str = "version";
        } else {
            str = com.ss.ugc.effectplatform.util.m.a(this.c) + c.a.d.a.d.a.a() + "version";
        }
        Setttings a2 = SettingsFactory.a.a(str, this.c.getD());
        boolean z = !kotlin.jvm.internal.l.a((Object) a2.b("app_version", ""), (Object) this.c.getF1071e());
        if (z) {
            String f1071e = this.c.getF1071e();
            if (f1071e == null) {
                f1071e = "";
            }
            a2.a("app_version", f1071e);
        }
        HashMap<String, String> a3 = EffectRequestUtil.a.a(this.c);
        Map map = (Map) ZeusTransformUtils.preCheckCast(a3, Map.class, "com.byted.broadcast.lite");
        String str2 = this.f1164d;
        if (str2 == null) {
            str2 = "";
        }
        map.put("panel", str2);
        int i = this.f1166f;
        String str3 = "/panel/check";
        if (i != 0) {
            if (i == 1) {
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(a3, Map.class, "com.byted.broadcast.lite");
                String str4 = this.f1165e;
                if (str4 == null) {
                    str4 = "";
                }
                map2.put("category", str4);
                str3 = "/category/check";
            } else if (i != 2 && i == 3) {
                str3 = "/sticker/checkUpdate";
            }
        }
        if (z) {
            ((Map) ZeusTransformUtils.preCheckCast(a3, Map.class, "com.byted.broadcast.lite")).put("version", "");
        } else {
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(a3, Map.class, "com.byted.broadcast.lite");
            String str5 = (String) ZeusTransformUtils.preCheckCast(this.b.a(), String.class, "com.byted.broadcast.lite");
            map3.put("version", str5 != null ? str5 : "");
        }
        Map<String, String> map4 = this.f1167g;
        if (map4 != null) {
            a3.putAll(map4);
        }
        String z2 = this.c.getZ();
        if (z2 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(a3, Map.class, "com.byted.broadcast.lite")).put("test_status", z2);
        }
        return new NetRequest(NetworkUtils.a.a((Map) ZeusTransformUtils.preCheckCast(a3, Map.class, "com.byted.broadcast.lite"), this.c.getB() + this.c.getB() + str3), HTTPMethod.GET, null, null, null, false, 60, null);
    }

    public EffectCheckUpdateResponse b(IJsonConverter jsonConverter, String responseString) {
        kotlin.jvm.internal.l.d(jsonConverter, "jsonConverter");
        kotlin.jvm.internal.l.d(responseString, "responseString");
        return (EffectCheckUpdateResponse) ZeusTransformUtils.preCheckCast(jsonConverter.getA().a(responseString, EffectCheckUpdateResponse.class), EffectCheckUpdateResponse.class, "com.byted.broadcast.lite");
    }
}
