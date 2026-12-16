package com.bytedance.android.live.browser.jsbridge.a.observable;

import com.bytedance.android.annie.api.d.subscribe.BaseDataObsProvider;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CurrentUserState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/annie_state/observable/CurrentUserState;", "Lcom/bytedance/android/annie/api/data/subscribe/BaseDataObsProvider;", "Lcom/bytedance/android/live/base/model/user/User;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "disposable", "Lio/reactivex/disposables/Disposable;", "currentValue", "key", "", "onRelease", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.a.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CurrentUserState extends BaseDataObsProvider<User> {

    /* renamed from: b, reason: collision with root package name */
    private final Disposable f2515b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f2516c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CurrentUserState() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.a.observable.CurrentUserState.<init>():void");
    }

    /* compiled from: CurrentUserState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.a.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements Consumer<h> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((h) ZeusTransformUtils.preCheckCast(obj, h.class, "com.byted.broadcast.lite"));
        }

        public final void a(h hVar) {
            h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
            CurrentUserState currentUserState = CurrentUserState.this;
            if (!ZeusTransformUtils.instanceOf(hVar2, User.class)) {
                hVar2 = null;
            }
            currentUserState.b((CurrentUserState) ZeusTransformUtils.preCheckCast(hVar2, User.class, "com.byted.broadcast.lite"));
        }
    }

    public CurrentUserState(com.bytedance.ies.sdk.widgets.a aVar) {
        this.f2516c = aVar;
        Disposable subscribe = ((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")).user().l().observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "ServiceManager.getServic…tifyUpdate(it as? User) }");
        this.f2515b = subscribe;
    }

    public /* synthetic */ CurrentUserState(com.bytedance.ies.sdk.widgets.a aVar, int i, g gVar) {
        this((i & 1) != 0 ? (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite") : aVar);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public User d() {
        User user;
        com.bytedance.ies.sdk.widgets.a aVar = this.f2516c;
        if (aVar != null && (user = (User) ZeusTransformUtils.preCheckCast(aVar.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite")) != null) {
            return user;
        }
        h a2 = ((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")).user().a();
        return (User) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a2, User.class) ? a2 : null, User.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public String c_() {
        return IStateObservingService.d.CURRENT_USER.getI();
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataObservableProvider
    public void e() {
        this.f2515b.dispose();
    }
}
