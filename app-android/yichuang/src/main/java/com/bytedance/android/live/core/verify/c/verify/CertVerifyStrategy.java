package com.bytedance.android.live.core.verify.c.verify;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.core.utils.f;
import com.bytedance.android.live.core.verify.api.IOcrVerifyApi;
import com.bytedance.android.live.core.verify.api.VerifyResponBean;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CertVerifyStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002JN\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J:\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\tH\u0002J\u0012\u0010\u001b\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/core/verify/strategy/verify/CertVerifyStrategy;", "Lcom/bytedance/android/live/core/verify/strategy/IVerifyStrategy;", "()V", "callBack", "", "isVerify", "", "map", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "listener", "Lcom/bytedance/android/live/core/verify/callback/OnVerifyCallBack;", "createPenetrateParam", "isThrowable", NotificationCompat.CATEGORY_MESSAGE, "jsonData", "Lorg/json/JSONObject;", "errorCode", "", "verifyBean", "Lcom/bytedance/android/live/core/verify/api/VerifyResponBean;", "querySelfDetectServerStatus", "orderNo", "isChild", "enterFrom", "startVerify", "verifyParam", "Lcom/bytedance/android/live/core/verify/model/VerifyParam;", "livecore_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.verify.c.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CertVerifyStrategy implements com.bytedance.android.live.core.verify.c.a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertVerifyStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/core/verify/api/VerifyResponBean;", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.verify.c.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<VerifyResponBean>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CertVerifyStrategy f3720a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f3721b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3722c;
        final /* synthetic */ com.bytedance.android.live.core.verify.a.a d;

        a(CertVerifyStrategy certVerifyStrategy, JSONObject jSONObject, int i, com.bytedance.android.live.core.verify.a.a aVar) {
            com.bytedance.android.live.core.verify.a.a aVar2 = (com.bytedance.android.live.core.verify.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.verify.a.a.class, "com.byted.broadcast.lite");
            this.f3720a = certVerifyStrategy;
            this.f3721b = jSONObject;
            this.f3722c = i;
            this.d = aVar2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<VerifyResponBean> dVar) {
            l.d(dVar, "response");
            CertVerifyStrategy certVerifyStrategy = this.f3720a;
            boolean z = ((VerifyResponBean) ZeusTransformUtils.preCheckCast(dVar.data, VerifyResponBean.class, "com.byted.broadcast.lite")).isVerified;
            CertVerifyStrategy certVerifyStrategy2 = this.f3720a;
            JSONObject jSONObject = this.f3721b;
            int i = this.f3722c;
            Object obj = dVar.data;
            l.b(obj, "response.data");
            CertVerifyStrategy.a(certVerifyStrategy, z, certVerifyStrategy2.a(true, "", jSONObject, i, (VerifyResponBean) ZeusTransformUtils.preCheckCast(obj, VerifyResponBean.class, "com.byted.broadcast.lite")), this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertVerifyStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.verify.c.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CertVerifyStrategy f3723a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f3724b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3725c;
        final /* synthetic */ com.bytedance.android.live.core.verify.a.a d;

        b(CertVerifyStrategy certVerifyStrategy, JSONObject jSONObject, int i, com.bytedance.android.live.core.verify.a.a aVar) {
            com.bytedance.android.live.core.verify.a.a aVar2 = (com.bytedance.android.live.core.verify.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.verify.a.a.class, "com.byted.broadcast.lite");
            this.f3723a = certVerifyStrategy;
            this.f3724b = jSONObject;
            this.f3725c = i;
            this.d = aVar2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            CertVerifyStrategy certVerifyStrategy = this.f3723a;
            CertVerifyStrategy.a(certVerifyStrategy, false, certVerifyStrategy.a(true, "", this.f3724b, this.f3725c, new VerifyResponBean()), this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertVerifyStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/core/verify/api/VerifyResponBean;", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.verify.c.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<VerifyResponBean>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CertVerifyStrategy f3726a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f3727b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3728c;
        final /* synthetic */ com.bytedance.android.live.core.verify.a.a d;

        c(CertVerifyStrategy certVerifyStrategy, JSONObject jSONObject, int i, com.bytedance.android.live.core.verify.a.a aVar) {
            com.bytedance.android.live.core.verify.a.a aVar2 = (com.bytedance.android.live.core.verify.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.verify.a.a.class, "com.byted.broadcast.lite");
            this.f3726a = certVerifyStrategy;
            this.f3727b = jSONObject;
            this.f3728c = i;
            this.d = aVar2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<VerifyResponBean> dVar) {
            l.d(dVar, "response");
            CertVerifyStrategy certVerifyStrategy = this.f3726a;
            boolean z = ((VerifyResponBean) ZeusTransformUtils.preCheckCast(dVar.data, VerifyResponBean.class, "com.byted.broadcast.lite")).isVerified;
            CertVerifyStrategy certVerifyStrategy2 = this.f3726a;
            JSONObject jSONObject = this.f3727b;
            int i = this.f3728c;
            Object obj = dVar.data;
            l.b(obj, "response.data");
            CertVerifyStrategy.a(certVerifyStrategy, z, certVerifyStrategy2.a(false, "", jSONObject, i, (VerifyResponBean) ZeusTransformUtils.preCheckCast(obj, VerifyResponBean.class, "com.byted.broadcast.lite")), this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CertVerifyStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.verify.c.a.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CertVerifyStrategy f3729a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f3730b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3731c;
        final /* synthetic */ com.bytedance.android.live.core.verify.a.a d;

        d(CertVerifyStrategy certVerifyStrategy, JSONObject jSONObject, int i, com.bytedance.android.live.core.verify.a.a aVar) {
            com.bytedance.android.live.core.verify.a.a aVar2 = (com.bytedance.android.live.core.verify.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.verify.a.a.class, "com.byted.broadcast.lite");
            this.f3729a = certVerifyStrategy;
            this.f3730b = jSONObject;
            this.f3731c = i;
            this.d = aVar2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            CertVerifyStrategy certVerifyStrategy = this.f3729a;
            CertVerifyStrategy.a(certVerifyStrategy, false, certVerifyStrategy.a(true, String.valueOf(th.getMessage()), this.f3730b, this.f3731c, new VerifyResponBean()), this.d);
        }
    }

    public static final /* synthetic */ void a(CertVerifyStrategy certVerifyStrategy, String str, com.bytedance.android.live.core.verify.a.a aVar, boolean z, JSONObject jSONObject, int i, String str2) {
        certVerifyStrategy.a(str, (com.bytedance.android.live.core.verify.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.verify.a.a.class, "com.byted.broadcast.lite"), z, jSONObject, i, str2);
    }

    public static final /* synthetic */ void a(CertVerifyStrategy certVerifyStrategy, boolean z, HashMap hashMap, com.bytedance.android.live.core.verify.a.a aVar) {
        certVerifyStrategy.a(z, hashMap, (com.bytedance.android.live.core.verify.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.verify.a.a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.core.verify.c.a
    public void a(com.bytedance.android.live.core.verify.b.d dVar) {
        if (ZeusTransformUtils.instanceOf(dVar, com.bytedance.android.live.core.verify.b.b.class)) {
            com.bytedance.android.live.core.verify.a.a d2 = ((com.bytedance.android.live.core.verify.b.b) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.android.live.core.verify.b.b.class, "com.byted.broadcast.lite")).d();
            IHostOCRApiProxy iHostOCRApiProxy = (IHostOCRApiProxy) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostOCRApiProxy.class), IHostOCRApiProxy.class, "com.byted.broadcast.lite");
            IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
            if (iHostContext == null) {
                d2.onVerify(false, (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"));
                return;
            }
            if (iHostOCRApiProxy == null) {
                d2.onVerify(false, (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"));
                return;
            }
            iHostOCRApiProxy.setTheme(f.a());
            HashMap hashMap = new HashMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String a2 = ((com.bytedance.android.live.core.verify.b.b) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.android.live.core.verify.b.b.class, "com.byted.broadcast.lite")).a();
            l.b(a2, "verifyParam.scene");
            map.put("scene", a2);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String c2 = ((com.bytedance.android.live.core.verify.b.b) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.android.live.core.verify.b.b.class, "com.byted.broadcast.lite")).c();
            l.b(c2, "verifyParam.mode");
            map2.put("mode", c2);
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String b2 = ((com.bytedance.android.live.core.verify.b.b) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.android.live.core.verify.b.b.class, "com.byted.broadcast.lite")).b();
            l.b(b2, "verifyParam.ticket");
            map3.put("ticket", b2);
            iHostOCRApiProxy.setUsrInfo(hashMap);
            iHostOCRApiProxy.startFaceLiveness((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((com.bytedance.android.live.core.verify.b.b) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.android.live.core.verify.b.b.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ((com.bytedance.android.live.core.verify.b.b) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.android.live.core.verify.b.b.class, "com.byted.broadcast.lite")).e(), ((com.bytedance.android.live.core.verify.b.b) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.android.live.core.verify.b.b.class, "com.byted.broadcast.lite")).f(), (IHostOCRApiProxy.FaceLiveProxyCallback) ZeusTransformUtils.preCheckCast(new e(this, iHostContext, d2, dVar, iHostOCRApiProxy), IHostOCRApiProxy.FaceLiveProxyCallback.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: CertVerifyStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u000e\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b2\u000e\u0010\u000b\u001a\n \t*\u0004\u0018\u00010\f0\fH\n¢\u0006\u0002\b\r¨\u0006\u000e"}, d2 = {"<anonymous>", "", "isSuccess", "", "errorCode", "", "serverCode", "errorMsg", "", "kotlin.jvm.PlatformType", "ticket", "data", "Lorg/json/JSONObject;", "onDetectFaceLiveFinish", "com/bytedance/android/live/core/verify/strategy/verify/CertVerifyStrategy$startVerify$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.verify.c.a.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements IHostOCRApiProxy.FaceLiveProxyCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CertVerifyStrategy f3732a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ IHostContext f3733b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.live.core.verify.a.a f3734c;
        final /* synthetic */ com.bytedance.android.live.core.verify.b.d d;
        final /* synthetic */ IHostOCRApiProxy e;

        e(CertVerifyStrategy certVerifyStrategy, IHostContext iHostContext, com.bytedance.android.live.core.verify.a.a aVar, com.bytedance.android.live.core.verify.b.d dVar, IHostOCRApiProxy iHostOCRApiProxy) {
            IHostContext iHostContext2 = (IHostContext) ZeusTransformUtils.wrapperContextForParams(iHostContext, IHostContext.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.core.verify.a.a aVar2 = (com.bytedance.android.live.core.verify.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.verify.a.a.class, "com.byted.broadcast.lite");
            IHostOCRApiProxy iHostOCRApiProxy2 = (IHostOCRApiProxy) ZeusTransformUtils.wrapperContextForParams(iHostOCRApiProxy, IHostOCRApiProxy.class, "com.byted.broadcast.lite");
            this.f3732a = certVerifyStrategy;
            this.f3733b = iHostContext2;
            this.f3734c = aVar2;
            this.d = dVar;
            this.e = iHostOCRApiProxy2;
        }

        public final void onDetectFaceLiveFinish(boolean z, int i, int i2, String str, String str2, JSONObject jSONObject) {
            CertVerifyStrategy certVerifyStrategy = this.f3732a;
            l.b(str2, "ticket");
            com.bytedance.android.live.core.verify.a.a aVar = this.f3734c;
            l.b(aVar, "onVerifyCallBack");
            boolean g = ((com.bytedance.android.live.core.verify.b.b) ZeusTransformUtils.preCheckCast(this.d, com.bytedance.android.live.core.verify.b.b.class, "com.byted.broadcast.lite")).g();
            String h = ((com.bytedance.android.live.core.verify.b.b) ZeusTransformUtils.preCheckCast(this.d, com.bytedance.android.live.core.verify.b.b.class, "com.byted.broadcast.lite")).h();
            l.b(h, "verifyParam.enterFrom");
            CertVerifyStrategy.a(certVerifyStrategy, str2, aVar, g, jSONObject, i, h);
        }
    }

    private final void a(String str, com.bytedance.android.live.core.verify.a.a aVar, boolean z, JSONObject jSONObject, int i, String str2) {
        com.bytedance.android.live.core.verify.a.a aVar2 = (com.bytedance.android.live.core.verify.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.verify.a.a.class, "com.byted.broadcast.lite");
        if (z) {
            ((IOcrVerifyApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(IOcrVerifyApi.class), IOcrVerifyApi.class, "com.byted.broadcast.lite")).queryPollingStatus("byte", str, 1, str2, str2, false, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(this, jSONObject, i, aVar2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(this, jSONObject, i, aVar2), Consumer.class, "com.byted.broadcast.lite"));
        } else {
            ((IOcrVerifyApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(IOcrVerifyApi.class), IOcrVerifyApi.class, "com.byted.broadcast.lite")).queryPollingStatus("byte", str, 2, str2, str2, false, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(this, jSONObject, i, aVar2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(this, jSONObject, i, aVar2), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<String, Object> a(boolean z, String str, JSONObject jSONObject, int i, VerifyResponBean verifyResponBean) {
        HashMap<String, Object> hashMap = new HashMap<>();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("isThrowable", Boolean.valueOf(z));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(NotificationCompat.CATEGORY_MESSAGE, str);
        if (jSONObject != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("data", jSONObject);
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_response", verifyResponBean);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("errCode", Integer.valueOf(i));
        return hashMap;
    }

    private final void a(boolean z, HashMap<String, Object> hashMap, com.bytedance.android.live.core.verify.a.a aVar) {
        com.bytedance.android.live.core.verify.a.a aVar2 = (com.bytedance.android.live.core.verify.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.verify.a.a.class, "com.byted.broadcast.lite");
        if (aVar2 == null) {
            return;
        }
        aVar2.onVerify(z, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }
}
