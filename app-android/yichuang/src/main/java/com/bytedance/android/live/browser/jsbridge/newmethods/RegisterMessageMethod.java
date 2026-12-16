package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: RegisterMessageMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0014J\"\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/RegisterMessageMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/RegisterMessageMethod$Param;", "", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "messageListener", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "getMessageListener", "()Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "setMessageListener", "(Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;)V", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "registerMessage", "im", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "messageType", "Lcom/bytedance/android/livesdkapi/depend/message/MessageType;", "Param", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.ba, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class RegisterMessageMethod extends com.bytedance.ies.web.jsbridge2.e<a, kotlin.ab> {

    /* renamed from: a, reason: collision with root package name */
    private com.ss.ugc.live.b.a.c.g f2914a;

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.ies.sdk.widgets.a f2915b;

    public RegisterMessageMethod(com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(aVar, "mDataCenter");
        this.f2915b = aVar;
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(aVar, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.f2915b.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        List<String> a2 = aVar.a();
        if (a2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                String str2 = "Webcast" + str;
                MessageType[] values = MessageType.values();
                int length = values.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        MessageType messageType = values[i];
                        if (kotlin.jvm.internal.l.a(messageType.getWsMethod(), str2)) {
                            a(dVar, messageType, gVar);
                            break;
                        } else {
                            if (kotlin.jvm.internal.l.a(messageType.getWsMethod(), str)) {
                                a(dVar, messageType, gVar);
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
        }
    }

    private final void a(com.ss.ugc.live.b.a.c.d dVar, MessageType messageType, com.bytedance.ies.web.jsbridge2.g gVar) {
        com.ss.ugc.live.b.a.c.d dVar2 = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (this.f2914a == null) {
            this.f2914a = (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(new b(messageType, gVar), com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite");
        }
        if (dVar2 != null) {
            dVar2.a(messageType.getIntType(), this.f2914a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RegisterMessageMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "kotlin.jvm.PlatformType", "onMessage"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.ba$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements com.ss.ugc.live.b.a.c.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MessageType f2917a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.web.jsbridge2.g f2918b;

        b(MessageType messageType, com.bytedance.ies.web.jsbridge2.g gVar) {
            this.f2917a = messageType;
            this.f2918b = gVar;
        }

        public final void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
            com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
            Observable.just(bVar2).observeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.ss.ugc.live.b.a.a.b>(this, bVar2) { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.ba.b.1

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ b f2919a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ com.ss.ugc.live.b.a.a.b f2920b;

                {
                    com.ss.ugc.live.b.a.a.b bVar3 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
                    this.f2919a = this;
                    this.f2920b = bVar3;
                }

                public /* synthetic */ void accept(Object obj) {
                    a((com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.preCheckCast(obj, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite"));
                }

                public final void a(com.ss.ugc.live.b.a.a.b bVar3) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("data_v2", GsonHelper.get().toJson(this.f2920b));
                    jSONObject.put("messageType", this.f2919a.f2917a.getWsMethod());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("data", jSONObject);
                    this.f2919a.f2918b.a("H5_commonMessage", jSONObject2);
                }
            }, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    public void onTerminate() {
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.f2915b.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a(this.f2914a);
        }
    }

    /* compiled from: RegisterMessageMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/RegisterMessageMethod$Param;", "", "()V", "typeList", "", "", "getTypeList", "()Ljava/util/List;", "setTypeList", "(Ljava/util/List;)V", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.ba$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("type_list")
        private List<String> f2916a;

        public final List<String> a() {
            return this.f2916a;
        }
    }
}
