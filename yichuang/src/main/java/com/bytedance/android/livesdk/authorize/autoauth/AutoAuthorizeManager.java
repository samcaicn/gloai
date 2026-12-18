package com.bytedance.android.livesdk.authorize.autoauth;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AutoAuthorizeManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0002J\u0006\u0010\u000b\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/autoauth/AutoAuthorizeManager;", "", "context", "Landroid/content/Context;", "enterConfig", "Lcom/bytedance/android/live/room/IEnterConfigManager$IEnterConfig;", "(Landroid/content/Context;Lcom/bytedance/android/live/room/IEnterConfigManager$IEnterConfig;)V", "getContext", "()Landroid/content/Context;", "afterLoginSuccess", "", "doLogin", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AutoAuthorizeManager {
    public static final a a = new a(null);
    private static MutableLiveData<Boolean> d = new MutableLiveData<>();
    private final Context b;
    private final IEnterConfigManager.a c;

    /* compiled from: AutoAuthorizeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<h> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((h) ZeusTransformUtils.preCheckCast(obj, h.class, "com.byted.broadcast.lite"));
        }

        public final void a(h hVar) {
            AutoAuthorizeManager.a.a().setValue(true);
            AutoAuthorizeManager.this.c();
        }
    }

    /* compiled from: AutoAuthorizeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            AutoAuthorizeManager.a.a().setValue(false);
        }
    }

    public AutoAuthorizeManager(Context context, IEnterConfigManager.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IEnterConfigManager.a aVar2 = (IEnterConfigManager.a) ZeusTransformUtils.wrapperContextForParams(aVar, IEnterConfigManager.a.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(aVar2, "enterConfig");
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.c = aVar2;
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getB() {
        return this.b;
    }

    /* compiled from: AutoAuthorizeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/autoauth/AutoAuthorizeManager$Companion;", "", "()V", "userLoginResult", "Landroidx/lifecycle/MutableLiveData;", "", "getUserLoginResult", "()Landroid/arch/lifecycle/MutableLiveData;", "setUserLoginResult", "(Landroid/arch/lifecycle/MutableLiveData;)V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final MutableLiveData<Boolean> a() {
            return AutoAuthorizeManager.d;
        }
    }

    public final void a() {
        String p = this.c.p();
        if (n.a((CharSequence) ZeusTransformUtils.preCheckCast(p, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        f user = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        if (!user.d()) {
            user.a(this.b, LoginParams.a().setFromType(-1).setSource(p).build()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"));
        } else {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        if (this.c.getM()) {
            IHostCommerceServiceLive i = TTLiveSDKContext.getHostService().i();
            if (i != null) {
                try {
                    i.sendMessage(new JSONObject().put("applyNormalCoupon", true), (Function1) null);
                    return;
                } catch (JSONException unused) {
                    com.bytedance.android.live.core.b_.a.e("AutoAuthorizeManager", "applyNormalCoupon failed");
                    return;
                }
            }
            return;
        }
        if (!n.a((CharSequence) ZeusTransformUtils.preCheckCast(this.c.getN(), CharSequence.class, "com.byted.broadcast.lite"))) {
            ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle(this.b, "sslocal://ec_goods_detail/?promotion_id=" + this.c.getN() + "&fullscreen=0");
        }
    }
}
