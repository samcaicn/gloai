package com.bytedance.android.livesdk.jsbridge.methods;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: VcdAuthorizeMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0094\u0002J\b\u0010\u0010\u001a\u00020\fH\u0014R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/VcdAuthorizeMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lorg/json/JSONObject;", "()V", "callback", "com/bytedance/android/livesdk/jsbridge/methods/VcdAuthorizeMethod$callback$1", "Lcom/bytedance/android/livesdk/jsbridge/methods/VcdAuthorizeMethod$callback$1;", "disposable", "Lio/reactivex/disposables/Disposable;", "terminated", "", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.am, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VcdAuthorizeMethod extends com.bytedance.ies.web.jsbridge2.e<JSONObject, JSONObject> {
    private Disposable a;
    private boolean b;
    private final a c = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VcdAuthorizeMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "user", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.am$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.base.model.user.h> {
        final /* synthetic */ String b;
        final /* synthetic */ com.bytedance.ies.web.jsbridge2.g c;
        final /* synthetic */ String d;

        b(String str, com.bytedance.ies.web.jsbridge2.g gVar, String str2) {
            this.b = str;
            this.c = gVar;
            this.d = str2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.base.model.user.h hVar) {
            com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
            String str = this.b;
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != -554436100) {
                    if (hashCode == 951530617 && str.equals("content")) {
                        kotlin.jvm.internal.l.b(hVar2, "user");
                        if (hVar2.isVcdAdversaryContentAuthorized()) {
                            VcdAuthorizeMethod vcdAuthorizeMethod = VcdAuthorizeMethod.this;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("status_code", -1);
                            vcdAuthorizeMethod.finishWithResult(jSONObject);
                            return;
                        }
                        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
                        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                        if (fragmentActivity == null) {
                            kotlin.jvm.internal.l.a();
                        }
                        kotlin.jvm.internal.l.b(fragmentActivity, "ContextUtil.contextToFra…tivity(context.context)!!");
                        String str2 = this.d;
                        kotlin.jvm.internal.l.b(str2, "content");
                        iUserService.showVcdContentGrant(fragmentActivity, str2, "h5", (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.preCheckCast(VcdAuthorizeMethod.this.c, IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite"));
                        return;
                    }
                } else if (str.equals("relation")) {
                    kotlin.jvm.internal.l.b(hVar2, "user");
                    if (hVar2.isVcdAdversaryRelationAuthorized()) {
                        VcdAuthorizeMethod vcdAuthorizeMethod2 = VcdAuthorizeMethod.this;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("status_code", -1);
                        vcdAuthorizeMethod2.finishWithResult(jSONObject2);
                        return;
                    }
                    IUserService iUserService2 = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
                    FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                    if (fragmentActivity2 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    kotlin.jvm.internal.l.b(fragmentActivity2, "ContextUtil.contextToFra…tivity(context.context)!!");
                    String str3 = this.d;
                    kotlin.jvm.internal.l.b(str3, "content");
                    iUserService2.showVcdRelationshipGrant(fragmentActivity2, str3, "h5", (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.preCheckCast(VcdAuthorizeMethod.this.c, IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite"));
                    return;
                }
            }
            VcdAuthorizeMethod.this.finishWithFailure();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VcdAuthorizeMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.am$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            VcdAuthorizeMethod.this.finishWithFailure();
        }
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    /* compiled from: VcdAuthorizeMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/jsbridge/methods/VcdAuthorizeMethod$callback$1", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$AuthorizeCallback;", "onAuthorized", "", "onDisauthorized", "onInterrupted", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.am$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IHostBusiness.AuthorizeCallback {
        a() {
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onAuthorized() {
            if (VcdAuthorizeMethod.this.b) {
                return;
            }
            VcdAuthorizeMethod vcdAuthorizeMethod = VcdAuthorizeMethod.this;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status_code", 1);
            vcdAuthorizeMethod.finishWithResult(jSONObject);
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onDisauthorized() {
            if (VcdAuthorizeMethod.this.b) {
                return;
            }
            VcdAuthorizeMethod.this.finishWithFailure();
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onInterrupted() {
            if (VcdAuthorizeMethod.this.b) {
                return;
            }
            VcdAuthorizeMethod.this.finishWithFailure();
        }
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(jSONObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String optString = jSONObject.optString("type", "content");
        String optString2 = jSONObject.optString("content", "");
        kotlin.jvm.internal.l.b(optString2, "it");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(optString2, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            finishWithFailure();
        } else {
            this.a = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().j().observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(optString, gVar, optString2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    public void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = true;
    }
}
