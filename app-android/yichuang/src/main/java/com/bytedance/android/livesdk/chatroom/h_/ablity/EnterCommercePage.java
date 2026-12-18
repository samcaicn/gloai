package com.bytedance.android.livesdk.chatroom.h_.ablity;

import android.net.Uri;
import com.bytedance.android.live.base.api.callback_.CommonCallbackWrapper;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.commerce.api.CommerceSchemaApi;
import com.bytedance.android.livesdk.commerce.bean.CommercePageSchemaBean;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: EnterCommercePage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/methodchannel/ablity/EnterCommercePage;", "", "()V", "invoke", "", "args", "", "([Ljava/lang/Object;)Z", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EnterCommercePage {
    public static final a a = new a(null);
    private static String b;

    /* compiled from: EnterCommercePage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "schema", "Lcom/bytedance/android/livesdk/commerce/bean/CommercePageSchemaBean;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<CommercePageSchemaBean> {
        final /* synthetic */ Disposable a;
        final /* synthetic */ CommonCallbackWrapper b;

        b(Disposable disposable, CommonCallbackWrapper commonCallbackWrapper) {
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            CommonCallbackWrapper commonCallbackWrapper2 = (CommonCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(commonCallbackWrapper, CommonCallbackWrapper.class, "com.byted.broadcast.lite");
            this.a = disposable2;
            this.b = commonCallbackWrapper2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((CommercePageSchemaBean) ZeusTransformUtils.preCheckCast(obj, CommercePageSchemaBean.class, "com.byted.broadcast.lite"));
        }

        public final void a(CommercePageSchemaBean commercePageSchemaBean) {
            this.a.dispose();
            EnterCommercePage.b = commercePageSchemaBean.getC();
            this.b.onSuccess(EnterCommercePage.b);
        }
    }

    /* compiled from: EnterCommercePage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        final /* synthetic */ Disposable a;
        final /* synthetic */ CommonCallbackWrapper b;

        c(Disposable disposable, CommonCallbackWrapper commonCallbackWrapper) {
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            CommonCallbackWrapper commonCallbackWrapper2 = (CommonCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(commonCallbackWrapper, CommonCallbackWrapper.class, "com.byted.broadcast.lite");
            this.a = disposable2;
            this.b = commonCallbackWrapper2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.b_.a.e("EnterCommercePage", th.getMessage());
            this.a.dispose();
            this.b.onFail(th.getMessage());
        }
    }

    /* compiled from: EnterCommercePage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Long> {
        final /* synthetic */ w.d a;
        final /* synthetic */ CommonCallbackWrapper b;

        d(w.d dVar, CommonCallbackWrapper commonCallbackWrapper) {
            CommonCallbackWrapper commonCallbackWrapper2 = (CommonCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(commonCallbackWrapper, CommonCallbackWrapper.class, "com.byted.broadcast.lite");
            this.a = dVar;
            this.b = commonCallbackWrapper2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            com.bytedance.android.live.core.b_.a.b("EnterCommercePage", "timeout");
            Disposable disposable = (Disposable) ZeusTransformUtils.preCheckCast(this.a.a, Disposable.class, "com.byted.broadcast.lite");
            if (disposable != null) {
                disposable.dispose();
            }
            this.b.onFail("timeout");
        }
    }

    /* compiled from: EnterCommercePage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/methodchannel/ablity/EnterCommercePage$Companion;", "", "()V", "TAG", "", "orderListSchema", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final boolean a(Object... objArr) {
        l.d(objArr, "args");
        if (!ZeusTransformUtils.instanceOf(objArr[1], CommonCallbackWrapper.class)) {
            return false;
        }
        try {
            Object obj = objArr[1];
            if (obj == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.live.base.api.callback_.CommonCallbackWrapper<kotlin.String, kotlin.String>");
            }
            CommonCallbackWrapper commonCallbackWrapper = (CommonCallbackWrapper) ZeusTransformUtils.preCheckCast(obj, CommonCallbackWrapper.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(objArr[0], JSONObject.class)) {
                return false;
            }
            long j = 2000;
            if (objArr.length >= 3 && ZeusTransformUtils.instanceOf(objArr[2], Long.class)) {
                Object obj2 = objArr[2];
                if (obj2 == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Long");
                }
                if (((Long) ZeusTransformUtils.preCheckCast(obj2, Long.class, "com.byted.broadcast.lite")).longValue() > 0) {
                    Object obj3 = objArr[2];
                    if (obj3 == null) {
                        throw new u("null cannot be cast to non-null type kotlin.Long");
                    }
                    j = ((Long) ZeusTransformUtils.preCheckCast(obj3, Long.class, "com.byted.broadcast.lite")).longValue();
                }
            }
            Observable timer = Observable.timer(j, TimeUnit.MILLISECONDS);
            w.d dVar = new w.d();
            dVar.a = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
            Disposable subscribe = timer.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(dVar, commonCallbackWrapper), Consumer.class, "com.byted.broadcast.lite"));
            Object obj4 = objArr[0];
            if (obj4 == null) {
                throw new u("null cannot be cast to non-null type org.json.JSONObject");
            }
            String obj5 = ((JSONObject) ZeusTransformUtils.preCheckCast(obj4, JSONObject.class, "com.byted.broadcast.lite")).get("request_page").toString();
            if (l.a(obj5, "order_list")) {
                String str = b;
                if (str == null) {
                    String jSONObject = new JSONObject().put("enter_from", "pangle_home_page").put("mess_params", Uri.encode(Uri.encode(new JSONObject().put("show_service_popup", "由抖音电商提供服务").toString()))).toString();
                    l.b(jSONObject, "JSONObject().put(\"enter_…ssParamsValue).toString()");
                    dVar.a = ((CommerceSchemaApi) ZeusTransformUtils.preCheckCast(h.k().b().a(CommerceSchemaApi.class), CommerceSchemaApi.class, "com.byted.broadcast.lite")).getCommerceSchema("https://aweme.snssdk.com/aweme/v1/commerce/order/getSchemaUrl/", obj5, jSONObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(subscribe, commonCallbackWrapper), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(subscribe, commonCallbackWrapper), Consumer.class, "com.byted.broadcast.lite"));
                } else {
                    commonCallbackWrapper.onSuccess(str);
                }
            } else {
                commonCallbackWrapper.onFail("不支持的request_page");
            }
            return true;
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.e("EnterCommercePage", "解析Callback参数异常 exception=" + e);
            return false;
        }
    }
}
