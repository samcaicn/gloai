package com.bytedance.android.livesdk.jsbridge.methods.profile;

import android.content.Context;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.wgamex.gameinvite.j;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: WGameXInviteActionMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0019\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0094\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0014J\b\u0010\u0012\u001a\u00020\u0003H\u0014J\f\u0010\u0013\u001a\u00020\u0014*\u00020\u0015H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/profile/WGameXInviteActionMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lorg/json/JSONObject;", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "anchorInviteViewModel", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteViewModel;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteViewModel;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "methodTasks", "Lio/reactivex/disposables/CompositeDisposable;", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onDestroy", "onTerminate", "bindMethod", "", "Lio/reactivex/disposables/Disposable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.b.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class WGameXInviteActionMethod extends e<JSONObject, ab> {
    private final CompositeDisposable a;
    private final com.bytedance.ies.sdk.widgets.a b;
    private final com.bytedance.android.livesdk.wgamex.gameinvite.b c;

    public void onTerminate() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WGameXInviteActionMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/ProfileInviteState;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.b.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<j> {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((j) ZeusTransformUtils.preCheckCast(obj, j.class, "com.byted.broadcast.lite"));
        }

        public final void a(j jVar) {
            if (jVar.a() == 2) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_invite_sent, "string", "ttlive_wgame_invite_sent"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WGameXInviteActionMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "e", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.b.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            if (!ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.core.d.a.class) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a.class, "com.byted.broadcast.lite")).c(), CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            au.a(((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a.class, "com.byted.broadcast.lite")).c());
        }
    }

    public WGameXInviteActionMethod(com.bytedance.ies.sdk.widgets.a aVar, com.bytedance.android.livesdk.wgamex.gameinvite.b bVar) {
        l.d(aVar, "dataCenter");
        l.d(bVar, "anchorInviteViewModel");
        this.b = aVar;
        this.c = bVar;
        this.a = new CompositeDisposable();
    }

    public /* synthetic */ void invoke(Object obj, g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void onDestroy() {
        super.onDestroy();
        this.a.clear();
    }

    public void a(JSONObject jSONObject, g gVar) {
        l.d(jSONObject, "params");
        l.d(gVar, "context");
        int optInt = jSONObject.optInt("status", 0);
        String optString = jSONObject.optString("user_id");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        if (optInt != 1) {
            if (optInt != 3) {
                return;
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_invite_not_finish, "string", "ttlive_wgame_invite_not_finish"));
        } else {
            if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
                return;
            }
            com.bytedance.android.livesdk.wgamex.gameinvite.b bVar = this.c;
            l.b(optString, "userId");
            Disposable subscribe = bVar.a(optString).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(a.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"));
            l.b(subscribe, "anchorInviteViewModel.pr…                       })");
            a(subscribe);
        }
    }

    private final boolean a(Disposable disposable) {
        return this.a.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }
}
