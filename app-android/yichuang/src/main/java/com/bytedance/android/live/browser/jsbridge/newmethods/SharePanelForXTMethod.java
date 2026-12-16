package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.api.bridge.IShareInfoProvider;
import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.depend.share.IShareCallback;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareCallback;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: SharePanelForXTMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\rB\u0011\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0094\u0002J\b\u0010\f\u001a\u00020\bH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/SharePanelForXTMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/livehostapi/business/depend/share/LiveWebShareParams;", "", "provider", "Lcom/bytedance/android/annie/api/bridge/IShareInfoProvider;", "(Lcom/bytedance/android/annie/api/bridge/IShareInfoProvider;)V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "SharePanelResModel", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bj, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SharePanelForXTMethod extends com.bytedance.ies.web.jsbridge2.e<LiveWebShareParams, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final IShareInfoProvider f2938a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SharePanelForXTMethod() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.newmethods.SharePanelForXTMethod.<init>():void");
    }

    public void onTerminate() {
    }

    public /* synthetic */ SharePanelForXTMethod(IShareInfoProvider iShareInfoProvider, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (IShareInfoProvider) ZeusTransformUtils.preCheckCast((Object) null, IShareInfoProvider.class, "com.byted.broadcast.lite") : (IShareInfoProvider) ZeusTransformUtils.wrapperContextForParams(iShareInfoProvider, IShareInfoProvider.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((LiveWebShareParams) ZeusTransformUtils.preCheckCast(obj, LiveWebShareParams.class, "com.byted.broadcast.lite"), gVar);
    }

    public SharePanelForXTMethod(IShareInfoProvider iShareInfoProvider) {
        this.f2938a = (IShareInfoProvider) ZeusTransformUtils.wrapperContextForParams(iShareInfoProvider, IShareInfoProvider.class, "com.byted.broadcast.lite");
    }

    public void a(LiveWebShareParams liveWebShareParams, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(liveWebShareParams, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(liveWebShareParams.getUrl(), CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            a aVar = new a();
            aVar.a(a.EnumC0091a.Failed);
            aVar.a("url is null or blank");
            finishWithResult(aVar);
            return;
        }
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(liveWebShareParams.getTitle(), CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence2 == null || kotlin.e.n.a(charSequence2)) {
            a aVar2 = new a();
            aVar2.a(a.EnumC0091a.Failed);
            aVar2.a("title is null or blank");
            finishWithResult(aVar2);
            return;
        }
        try {
            if (TTLiveSDK.hostService().share() == null) {
                a aVar3 = new a();
                aVar3.a(a.EnumC0091a.Failed);
                aVar3.a("TTLiveSDK.hostService().share() impl is null");
                finishWithResult(aVar3);
                return;
            }
            ShareParams build = ShareParams.builder().setLiveWebShareParams(liveWebShareParams).setPlatform(liveWebShareParams.getPlatform()).setUrl(liveWebShareParams.getUrl()).setTitle(liveWebShareParams.getTitle()).setDescription(liveWebShareParams.getContent()).setImageUrl(liveWebShareParams.getImage_url()).build();
            IHostShare share = TTLiveSDK.hostService().share();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                throw new kotlin.u("null cannot be cast to non-null type android.app.Activity");
            }
            share.showShareDialog((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), build, (IShareCallback) ZeusTransformUtils.preCheckCast(new b(), IShareCallback.class, "com.byted.broadcast.lite"));
        } catch (Throwable th) {
            a aVar4 = new a();
            aVar4.a(a.EnumC0091a.Failed);
            aVar4.a(th.getMessage());
            finishWithResult(aVar4);
        }
    }

    /* compiled from: SharePanelForXTMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/live/browser/jsbridge/newmethods/SharePanelForXTMethod$invoke$5", "Lcom/bytedance/android/livehostapi/business/depend/share/LiveWebShareCallback;", "onFail", "", "throwable", "", "onRefresh", "onSuccess", "platform", "", "shareType", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bj$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends LiveWebShareCallback {
        b() {
        }

        public void onSuccess(String platform, String shareType) {
            kotlin.jvm.internal.l.d(platform, "platform");
            kotlin.jvm.internal.l.d(shareType, "shareType");
            SharePanelForXTMethod sharePanelForXTMethod = SharePanelForXTMethod.this;
            a aVar = new a();
            aVar.a(a.EnumC0091a.Success);
            aVar.a("Success");
            sharePanelForXTMethod.finishWithResult(aVar);
        }

        public void onFail(Throwable throwable) {
            kotlin.jvm.internal.l.d(throwable, "throwable");
            SharePanelForXTMethod sharePanelForXTMethod = SharePanelForXTMethod.this;
            a aVar = new a();
            aVar.a(a.EnumC0091a.Failed);
            aVar.a(throwable.getMessage());
            sharePanelForXTMethod.finishWithResult(aVar);
        }

        public void onRefresh() {
            IShareInfoProvider iShareInfoProvider = SharePanelForXTMethod.this.f2938a;
            if (iShareInfoProvider != null) {
                iShareInfoProvider.a();
            }
            SharePanelForXTMethod sharePanelForXTMethod = SharePanelForXTMethod.this;
            a aVar = new a();
            aVar.a(a.EnumC0091a.Success);
            aVar.a("onRefresh");
            sharePanelForXTMethod.finishWithResult(aVar);
        }
    }

    /* compiled from: SharePanelForXTMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/SharePanelForXTMethod$SharePanelResModel;", "Lcom/bytedance/android/annie/bridge/method/abs/IResultModel;", "()V", "code", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/SharePanelForXTMethod$SharePanelResModel$Code;", "getCode", "()Lcom/bytedance/android/live/browser/jsbridge/newmethods/SharePanelForXTMethod$SharePanelResModel$Code;", "setCode", "(Lcom/bytedance/android/live/browser/jsbridge/newmethods/SharePanelForXTMethod$SharePanelResModel$Code;)V", NotificationCompat.CATEGORY_MESSAGE, "", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "Code", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bj$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements IResultModel {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("code")
        private EnumC0091a f2939a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName(NotificationCompat.CATEGORY_MESSAGE)
        private String f2940b;

        public final void a(EnumC0091a enumC0091a) {
            this.f2939a = enumC0091a;
        }

        public final void a(String str) {
            this.f2940b = str;
        }

        /* compiled from: SharePanelForXTMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/SharePanelForXTMethod$SharePanelResModel$Code;", "", "Lcom/bytedance/android/annie/bridge/method/abs/IResultCode;", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "getCode", "Success", "Failed", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bj$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public enum EnumC0091a implements IResultCode {
            Success(1),
            Failed(0);

            private final int d;

            public static EnumC0091a valueOf(String str) {
                return (EnumC0091a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0091a.class, str), EnumC0091a.class, "com.byted.broadcast.lite");
            }

            EnumC0091a(int i) {
                this.d = i;
            }

            @Override // com.bytedance.android.annie.bridge.method.abs.IResultCode
            /* renamed from: a, reason: from getter */
            public int getD() {
                return this.d;
            }
        }
    }
}
