package com.bytedance.android.livesdk.chatroom.viewmodule.shortterm;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.live.base.model.f_;
import com.bytedance.android.live.base.model.g;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.utils.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent;
import com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.sti.framework.IShortTouchLifeCycle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import org.json.JSONObject;

/* compiled from: BigCardComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010\u001f\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020\u001dH\u0016J\u000e\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u001e\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(\u0018\u00010'2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/BigCardComponent;", "Lcom/bytedance/android/livesdkapi/sti/framework/IShortTouchLifeCycle;", "context", "Landroid/content/Context;", "info", "Lcom/bytedance/android/live/base/model/ShortTouchArea;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Lcom/bytedance/android/live/base/model/ShortTouchArea;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "commonHybridComponent", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonHybridComponent;", "getContext", "()Landroid/content/Context;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "disposable", "Lio/reactivex/disposables/Disposable;", "hybridComponent", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/IActivityHybridComponent;", "getInfo", "()Lcom/bytedance/android/live/base/model/ShortTouchArea;", "isOverTime", "", "getHybridComponent", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconEntryView;", "getLoadUrl", "", IHostAction.BUNDLE_URL, "onDestroy", "", "onInit", "onPause", "onResume", "setContainerSize", "container", "Landroid/view/View;", "toJSONObject", "Lorg/json/JSONObject;", "toRenderMap", "", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BigCardComponent implements IShortTouchLifeCycle {
    private final CommonHybridComponent a;
    private IActivityHybridComponent b;
    private Disposable c;
    private boolean d;
    private final Context e;
    private final f f;
    private final com.bytedance.ies.sdk.widgets.a g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BigCardComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<String> {
        final /* synthetic */ w.d b;

        b(w.d dVar) {
            this.b = dVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            BigCardComponent.this.d = true;
            CommonIconEntryView commonIconEntryView = (CommonIconEntryView) ZeusTransformUtils.preCheckCast(this.b.a, CommonIconEntryView.class, "com.byted.broadcast.lite");
            if (commonIconEntryView != null) {
                String str2 = BigCardComponent.this.getF().f.f_;
                l.b(str2, "info.shortTouchInfo.imageUrl");
                commonIconEntryView.a(str2, BigCardComponent.this.getF().f.g);
            }
        }
    }

    public BigCardComponent(Context context, f fVar, com.bytedance.ies.sdk.widgets.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(fVar, "info");
        l.d(aVar, "dataCenter");
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.e = wrapperContext;
        this.f = fVar;
        this.g = aVar;
        this.a = new CommonHybridComponent(wrapperContext, fVar.a);
    }

    public static final /* synthetic */ void a(BigCardComponent bigCardComponent, IActivityHybridComponent iActivityHybridComponent) {
        bigCardComponent.b = (IActivityHybridComponent) ZeusTransformUtils.wrapperContextForParams(iActivityHybridComponent, IActivityHybridComponent.class, "com.byted.broadcast.lite");
    }

    /* renamed from: c, reason: from getter */
    public final f getF() {
        return this.f;
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getE() {
        return this.e;
    }

    public final CommonIconEntryView a() {
        w.d dVar = new w.d();
        dVar.a = (CommonIconEntryView) ZeusTransformUtils.preCheckCast((Object) null, CommonIconEntryView.class, "com.byted.broadcast.lite");
        g gVar = this.f.g_;
        if (gVar != null) {
            String a2 = a(gVar.a);
            dVar.a = this.a.a(gVar.b, a2, (CommonIconModel.b) ZeusTransformUtils.preCheckCast(new a(a2, this, dVar), CommonIconModel.b.class, "com.byted.broadcast.lite"));
            CommonIconEntryView commonIconEntryView = (CommonIconEntryView) ZeusTransformUtils.preCheckCast(dVar.a, CommonIconEntryView.class, "com.byted.broadcast.lite");
            if (commonIconEntryView != null) {
                a((View) ZeusTransformUtils.preCheckCast(commonIconEntryView, View.class, "com.byted.broadcast.lite"));
            }
        }
        Observable just = Observable.just("");
        SettingKey<Long> settingKey = LiveSettingKeys.LIVE_SHORT_TOUCH_BIGCARD_TIME_OUT;
        l.b(settingKey, "LiveSettingKeys.LIVE_SHORT_TOUCH_BIGCARD_TIME_OUT");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.LIVE_SHO…CH_BIGCARD_TIME_OUT.value");
        this.c = just.delay(((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(dVar), Consumer.class, "com.byted.broadcast.lite"));
        return (CommonIconEntryView) ZeusTransformUtils.preCheckCast(dVar.a, CommonIconEntryView.class, "com.byted.broadcast.lite");
    }

    /* compiled from: BigCardComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/shortterm/BigCardComponent$getHybridComponent$1$1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$HybridComponentCallback;", "onCreateSuccess", "", "component", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/IActivityHybridComponent;", "onLoadError", "onLoadSuccess", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements CommonIconModel.b {
        final /* synthetic */ String a;
        final /* synthetic */ BigCardComponent b;
        final /* synthetic */ w.d c;

        a(String str, BigCardComponent bigCardComponent, w.d dVar) {
            this.a = str;
            this.b = bigCardComponent;
            this.c = dVar;
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel.b
        public void a(IActivityHybridComponent iActivityHybridComponent) {
            IActivityHybridComponent iActivityHybridComponent2 = (IActivityHybridComponent) ZeusTransformUtils.wrapperContextForParams(iActivityHybridComponent, IActivityHybridComponent.class, "com.byted.broadcast.lite");
            l.d(iActivityHybridComponent2, "component");
            BigCardComponent.a(this.b, iActivityHybridComponent2);
            IActivityHybridComponent iActivityHybridComponent3 = this.b.b;
            if (iActivityHybridComponent3 != null) {
                String str = this.a;
                BigCardComponent bigCardComponent = this.b;
                iActivityHybridComponent3.a(str, bigCardComponent.c(bigCardComponent.getF()));
            }
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel.b
        public void a() {
            View c;
            if (this.b.d) {
                return;
            }
            IActivityHybridComponent iActivityHybridComponent = this.b.b;
            if (iActivityHybridComponent != null && (c = iActivityHybridComponent.c()) != null) {
                CommonIconEntryView commonIconEntryView = (CommonIconEntryView) ZeusTransformUtils.preCheckCast(this.c.a, CommonIconEntryView.class, "com.byted.broadcast.lite");
                if (commonIconEntryView != null) {
                    commonIconEntryView.removeView(c);
                }
                c.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            CommonIconEntryView commonIconEntryView2 = (CommonIconEntryView) ZeusTransformUtils.preCheckCast(this.c.a, CommonIconEntryView.class, "com.byted.broadcast.lite");
            if (commonIconEntryView2 != null) {
                IActivityHybridComponent iActivityHybridComponent2 = this.b.b;
                commonIconEntryView2.addView(iActivityHybridComponent2 != null ? iActivityHybridComponent2.c() : null, 0);
            }
            BigCardComponent bigCardComponent = this.b;
            bigCardComponent.a(bigCardComponent.getF());
            Disposable disposable = this.b.c;
            if (disposable != null) {
                disposable.dispose();
            }
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel.b
        public void b() {
            CommonIconModel.b.a.a(this);
            if (this.b.d) {
                return;
            }
            Disposable disposable = this.b.c;
            if (disposable != null) {
                disposable.dispose();
            }
            CommonIconEntryView commonIconEntryView = (CommonIconEntryView) ZeusTransformUtils.preCheckCast(this.c.a, CommonIconEntryView.class, "com.byted.broadcast.lite");
            if (commonIconEntryView != null) {
                commonIconEntryView.removeAllViews();
            }
            CommonIconEntryView commonIconEntryView2 = (CommonIconEntryView) ZeusTransformUtils.preCheckCast(this.c.a, CommonIconEntryView.class, "com.byted.broadcast.lite");
            if (commonIconEntryView2 != null) {
                String str = this.b.getF().f.f_;
                l.b(str, "info.shortTouchInfo.imageUrl");
                commonIconEntryView2.a(str, this.b.getF().f.g);
            }
        }
    }

    public final void a(View view) {
        l.d(view, "container");
        g gVar = this.f.g_;
        if (gVar == null || gVar.c <= 0 || gVar.d <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = ay.b(gVar.c);
        layoutParams.height = ay.b(gVar.d);
    }

    public final void a(f fVar) {
        l.d(fVar, "info");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "init");
        jSONObject.put("data", b(fVar));
        IActivityHybridComponent iActivityHybridComponent = this.b;
        if (iActivityHybridComponent != null) {
            iActivityHybridComponent.a("H5_shortTouchMessage", (String) jSONObject);
        }
    }

    private final JSONObject b(f fVar) {
        try {
            JSONObject jSONObject = new JSONObject(ShortTouchUtils.a.a(fVar));
            jSONObject.put("current_time", String.valueOf(br.a()));
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.android.live.core.b_.a.b("BigCardComponent", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> c(f fVar) {
        try {
            ShortTouchUtils shortTouchUtils = ShortTouchUtils.a;
            JSONObject jSONObject = new JSONObject(ShortTouchUtils.a.a(fVar));
            jSONObject.put("current_time", String.valueOf(br.a()));
            return shortTouchUtils.a(jSONObject);
        } catch (Throwable th) {
            com.bytedance.android.live.core.b_.a.b("BigCardComponent", th);
            return null;
        }
    }

    private final String a(String str) {
        if (str == null) {
            return "";
        }
        Uri.Builder appendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("request_page", "top").appendQueryParameter("enter_from_merge", n.a()).appendQueryParameter("enter_method", n.d()).appendQueryParameter("action_type", n.e());
        Object b2 = this.g.b("data_room", new Room());
        l.b(b2, "dataCenter.get(WidgetConstant.DATA_ROOM, Room())");
        Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("request_id", ((Room) ZeusTransformUtils.preCheckCast(b2, Room.class, "com.byted.broadcast.lite")).getRequestId());
        Object b3 = this.g.b("data_room", new Room());
        l.b(b3, "dataCenter.get(WidgetConstant.DATA_ROOM, Room())");
        Uri.Builder appendQueryParameter3 = appendQueryParameter2.appendQueryParameter(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(((Room) ZeusTransformUtils.preCheckCast(b3, Room.class, "com.byted.broadcast.lite")).getId()));
        Object b4 = this.g.b("data_room", new Room());
        l.b(b4, "dataCenter.get(WidgetConstant.DATA_ROOM, Room())");
        User owner = ((Room) ZeusTransformUtils.preCheckCast(b4, Room.class, "com.byted.broadcast.lite")).getOwner();
        Uri.Builder appendQueryParameter4 = appendQueryParameter3.appendQueryParameter("anchor_id", String.valueOf(owner != null ? owner.getId() : null)).appendQueryParameter("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
        l.b(appendQueryParameter4, "Uri.parse(url).buildUpon…currentUserId.toString())");
        String builder = appendQueryParameter4.toString();
        l.b(builder, "builder.toString()");
        return builder;
    }

    public final void b() {
        View c;
        View c2;
        IActivityHybridComponent iActivityHybridComponent = this.b;
        ViewParent parent = (iActivityHybridComponent == null || (c2 = iActivityHybridComponent.c()) == null) ? null : c2.getParent();
        if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
        if (viewGroup != null) {
            IActivityHybridComponent iActivityHybridComponent2 = this.b;
            viewGroup.removeView(iActivityHybridComponent2 != null ? iActivityHybridComponent2.c() : null);
        }
        IActivityHybridComponent iActivityHybridComponent3 = this.b;
        if (iActivityHybridComponent3 != null && (c = iActivityHybridComponent3.c()) != null) {
            c.setOnTouchListener(null);
        }
        IActivityHybridComponent iActivityHybridComponent4 = this.b;
        if (iActivityHybridComponent4 != null) {
            iActivityHybridComponent4.d();
        }
        this.b = (IActivityHybridComponent) ZeusTransformUtils.preCheckCast((Object) null, IActivityHybridComponent.class, "com.byted.broadcast.lite");
    }

    public void onResume() {
        IShortTouchLifeCycle.DefaultImpls.onResume(this);
        this.a.onResume();
    }

    public void onPause() {
        IShortTouchLifeCycle.DefaultImpls.onPause(this);
        this.a.onPause();
    }
}
