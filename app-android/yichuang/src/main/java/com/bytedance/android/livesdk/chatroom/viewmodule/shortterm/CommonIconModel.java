package com.bytedance.android.livesdk.chatroom.viewmodule.shortterm;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.LynxCallback;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ax;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ab;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconModel;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.utils.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.hybird.ActivityHybridLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent;
import com.bytedance.android.livesdk.chatroom.viewmodule.jsb.ChangeIconSizeMethod;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.android.livesdkapi.sti.framework.IconTemplate;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CommonIconModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u0000 \\2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\\]^B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0002\u0010\bJ)\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u00022\u0006\u0010(\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020\u0002J\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0002J!\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u00105J\b\u00106\u001a\u0004\u0018\u00010\fJ\u0012\u00107\u001a\u0002012\b\u00100\u001a\u0004\u0018\u000101H\u0002J\u0006\u00108\u001a\u000201J\u0012\u00109\u001a\u0004\u0018\u00010*2\u0006\u00104\u001a\u00020\u0002H\u0016J\u0018\u0010:\u001a\u00020&2\u0006\u00100\u001a\u0002012\u0006\u0010;\u001a\u00020<H\u0002J(\u0010=\u001a\u00020&2\u0006\u0010>\u001a\u00020\u00022\u0006\u00100\u001a\u0002012\u0006\u0010?\u001a\u0002012\u0006\u0010;\u001a\u00020<H\u0002J\u0018\u0010@\u001a\u00020&2\u0006\u0010A\u001a\u0002012\u0006\u0010\u0003\u001a\u000201H\u0002J\u0010\u0010B\u001a\u00020&2\u0006\u0010C\u001a\u00020DH\u0004J\b\u0010E\u001a\u00020&H\u0016J\b\u0010F\u001a\u00020&H\u0016J\b\u0010G\u001a\u00020&H\u0016J\b\u0010H\u001a\u00020&H\u0016J\u0006\u0010I\u001a\u00020&J\b\u0010J\u001a\u00020&H\u0016J\u000e\u0010K\u001a\u00020&2\u0006\u0010A\u001a\u00020LJ\u000e\u0010M\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010N\u001a\u00020&J\b\u0010O\u001a\u00020&H\u0016J\b\u0010P\u001a\u00020&H\u0016J\u0006\u0010Q\u001a\u00020&J\u000e\u0010R\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020\u0004J\u0010\u0010S\u001a\u00020&2\u0006\u0010T\u001a\u00020/H\u0002J\u0010\u0010U\u001a\u00020&2\b\u0010V\u001a\u0004\u0018\u00010\"J\u0010\u0010W\u001a\u00020X2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u001e\u0010Y\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020[\u0018\u00010Z2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0002X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0002X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/IconModel;", "", "info", "Lcom/bytedance/android/live/base/model/ShortTouchArea;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "initState", "(Lcom/bytedance/android/live/base/model/ShortTouchArea;Lcom/bytedance/ies/sdk/widgets/DataCenter;I)V", "bigCardComponent", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/BigCardComponent;", "containerView", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconTemplate;", "getContainerView", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconTemplate;", "setContainerView", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconTemplate;)V", "hybridComponent", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/IActivityHybridComponent;", "getHybridComponent", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/IActivityHybridComponent;", "setHybridComponent", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/IActivityHybridComponent;)V", "iconHeight", "getIconHeight", "()I", "setIconHeight", "(I)V", "iconWidth", "getIconWidth", "setIconWidth", "getInfo", "()Lcom/bytedance/android/live/base/model/ShortTouchArea;", "listener", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$Listener;", "tagView", "Landroid/widget/TextView;", "applyState", "", "prevState", "curState", "icon", "Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "(Ljava/lang/Integer;ILcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;)V", "changeSize", "newWidth", "checkDisableLoadTaro", "", IHostAction.BUNDLE_URL, "", "getEntryViewForState", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "state", "(ILjava/lang/Integer;)Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "getIconView", "getLoadUrl", "getSpm", "getViewForState", "loadBackHybridComponent", "callback", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$HybridComponentCallback;", "loadHybridComponent", "containerType", "fallbackUrl", "log", "event", "measure", "view", "Landroid/view/View;", "onAppear", "onClick", "onCreate", "onCreatedHybridSuccess", "onDelete", "onDestroy", "onEvent", "Lcom/bytedance/android/livesdk/chatroom/event/LiveLoginEvent;", "onInit", "onMoveToLeft", "onPause", "onResume", "onShake", "onUpdate", "sendVisibleJsEvent", "isVisible", "setListener", "l", "toJSONObject", "Lorg/json/JSONObject;", "toRenderMap", "", "", "Companion", "HybridComponentCallback", "Listener", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class CommonIconModel extends IconModel<Integer> {
    public static final a a = new a(null);
    private IActivityHybridComponent b;
    private BigCardComponent c;
    private CommonIconTemplate d;
    private TextView e;
    private c f;
    private int g;
    private int h;
    private final com.bytedance.android.live.base.model.f i;
    private final com.bytedance.ies.sdk.widgets.a j;

    /* compiled from: CommonIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$HybridComponentCallback;", "", "onCreateSuccess", "", "component", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/IActivityHybridComponent;", "onLoadError", "onLoadSuccess", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {

        /* compiled from: CommonIconModel.kt */
        @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a {
            public static void a(b bVar) {
            }
        }

        void a();

        void a(IActivityHybridComponent iActivityHybridComponent);

        void b();
    }

    /* compiled from: CommonIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$Listener;", "", "onCreate", "", "iconModel", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface c {
        void a(CommonIconModel commonIconModel);
    }

    public final String i() {
        return "a100.a100.a113.a100";
    }

    public void onClick() {
    }

    /* compiled from: CommonIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "liveLoginEvent", "Lcom/bytedance/android/livesdk/chatroom/event/LiveLoginEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j<T> implements Consumer<ab> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ab) ZeusTransformUtils.preCheckCast(obj, ab.class, "com.byted.broadcast.lite"));
        }

        public final void a(ab abVar) {
            CommonIconModel commonIconModel = CommonIconModel.this;
            l.b(abVar, "liveLoginEvent");
            commonIconModel.a(abVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/jsb/ChangeIconSizeMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k implements e.b {
        k() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final ChangeIconSizeMethod a() {
            return new ChangeIconSizeMethod(CommonIconModel.this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonIconModel(com.bytedance.android.live.base.model.f fVar, com.bytedance.ies.sdk.widgets.a aVar, int i2) {
        super(Integer.valueOf(i2), fVar.a);
        l.d(fVar, "info");
        l.d(aVar, "dataCenter");
        this.i = fVar;
        this.j = aVar;
        com.bytedance.android.live.base.model.h hVar = fVar.f;
        this.g = hVar != null ? ay.b(hVar.d) : 0;
        com.bytedance.android.live.base.model.h hVar2 = fVar.f;
        this.h = hVar2 != null ? ay.b(hVar2.e) : 0;
    }

    public /* synthetic */ CommonIconModel(com.bytedance.android.live.base.model.f fVar, com.bytedance.ies.sdk.widgets.a aVar, int i2, int i3, kotlin.jvm.internal.g gVar) {
        this(fVar, aVar, (i3 & 4) != 0 ? 0 : i2);
    }

    public static final /* synthetic */ void a(CommonIconModel commonIconModel, String str, b bVar) {
        commonIconModel.a(str, (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void applyState(Object obj, Object obj2, IconTemplate iconTemplate) {
        a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, "com.byted.broadcast.lite")).intValue(), (IconTemplate) ZeusTransformUtils.wrapperContextForParams(iconTemplate, IconTemplate.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ IIconModel.EntryView getEntryViewForState(Object obj, Object obj2) {
        return a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (Integer) ZeusTransformUtils.preCheckCast(obj2, Integer.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ IconTemplate getViewForState(Object obj) {
        return b(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
    }

    /* renamed from: j, reason: from getter */
    public final com.bytedance.android.live.base.model.f getI() {
        return this.i;
    }

    /* compiled from: CommonIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$Companion;", "", "()V", "CREATE", "", "DESTROY", "WAIT", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void a(IActivityHybridComponent iActivityHybridComponent) {
        this.b = (IActivityHybridComponent) ZeusTransformUtils.wrapperContextForParams(iActivityHybridComponent, IActivityHybridComponent.class, "com.byted.broadcast.lite");
    }

    /* renamed from: b, reason: from getter */
    public final IActivityHybridComponent getB() {
        return this.b;
    }

    public final void a(CommonIconTemplate commonIconTemplate) {
        this.d = commonIconTemplate;
    }

    /* renamed from: c, reason: from getter */
    public final CommonIconTemplate getD() {
        return this.d;
    }

    public void a(int i2) {
        this.g = i2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconModel
    /* renamed from: getIconWidth, reason: from getter */
    public int getG() {
        return this.g;
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconModel
    /* renamed from: getIconHeight, reason: from getter */
    public int getH() {
        return this.h;
    }

    public void onCreate() {
        c cVar = this.f;
        if (cVar != null) {
            cVar.a(this);
        }
        Disposable subscribe = com.bytedance.android.livesdk.ak.a.a().a(ab.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "RxBus.getInstance().regi…onEvent(liveLoginEvent) }");
        bindState(subscribe);
    }

    public final void a(ab abVar) {
        l.d(abVar, "event");
        if (abVar.a) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isLogin", true);
            IActivityHybridComponent iActivityHybridComponent = this.b;
            if (iActivityHybridComponent != null) {
                iActivityHybridComponent.a("saasLogin", (String) jSONObject);
            }
        }
    }

    public IconTemplate b(int i2) {
        if (i2 == 0) {
            return (IconTemplate) ZeusTransformUtils.preCheckCast(d(), IconTemplate.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public final CommonIconTemplate d() {
        CommonIconTemplate commonIconTemplate = new CommonIconTemplate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), null, 0, 6, null);
        commonIconTemplate.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        this.d = commonIconTemplate;
        a(this.i.f.c, a(this.i.f.a), a(this.i.f.b), (b) ZeusTransformUtils.preCheckCast(new d(), b.class, "com.byted.broadcast.lite"));
        return this.d;
    }

    /* compiled from: CommonIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$getIconView$2", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$HybridComponentCallback;", "onCreateSuccess", "", "component", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/IActivityHybridComponent;", "onLoadSuccess", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements b {
        d() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel.b
        public void b() {
            b.a.a(this);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel.b
        public void a(IActivityHybridComponent iActivityHybridComponent) {
            Class<CharSequence> cls;
            String str;
            View c;
            View c2;
            View c3;
            IActivityHybridComponent iActivityHybridComponent2 = (IActivityHybridComponent) ZeusTransformUtils.wrapperContextForParams(iActivityHybridComponent, IActivityHybridComponent.class, "com.byted.broadcast.lite");
            l.d(iActivityHybridComponent2, "component");
            CommonIconTemplate d = CommonIconModel.this.getD();
            if (d != null) {
                IActivityHybridComponent b = CommonIconModel.this.getB();
                d.removeView(b != null ? b.c() : null);
            }
            IActivityHybridComponent b2 = CommonIconModel.this.getB();
            if (b2 != null && (c3 = b2.c()) != null) {
                c3.setOnTouchListener(null);
            }
            IActivityHybridComponent b3 = CommonIconModel.this.getB();
            if (b3 != null) {
                b3.d();
            }
            CommonIconModel.this.a(iActivityHybridComponent2);
            IActivityHybridComponent b4 = CommonIconModel.this.getB();
            if (b4 != null && (c2 = b4.c()) != null) {
                c2.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new a(), View.OnTouchListener.class, "com.byted.broadcast.lite"));
            }
            IActivityHybridComponent b5 = CommonIconModel.this.getB();
            if (b5 != null && (c = b5.c()) != null) {
                c.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            CommonIconTemplate d2 = CommonIconModel.this.getD();
            if (d2 != null) {
                IActivityHybridComponent b6 = CommonIconModel.this.getB();
                d2.addView(b6 != null ? b6.c() : null, 0);
            }
            TextView textView = CommonIconModel.this.e;
            if (textView != null) {
                IActivityHybridComponent b7 = CommonIconModel.this.getB();
                if ((b7 != null ? b7.b() : null) == b.b.b) {
                    cls = CharSequence.class;
                    str = "lynx";
                } else {
                    cls = CharSequence.class;
                    str = "h5";
                }
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, cls, "com.byted.broadcast.lite"));
            }
            CommonIconModel.this.e();
        }

        /* compiled from: CommonIconModel.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "kotlin.jvm.PlatformType", "event", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$d$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                l.b(motionEvent, "event");
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.e.c(CommonIconModel.this.getI());
                CommonIconModel.this.performClick();
                return false;
            }
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel.b
        public void a() {
            CommonIconModel commonIconModel = CommonIconModel.this;
            commonIconModel.a(commonIconModel.getI());
        }
    }

    public void e() {
        IActivityHybridComponent iActivityHybridComponent = this.b;
        if (iActivityHybridComponent != null) {
            iActivityHybridComponent.a("changeShortTouchSize", (e.b) ZeusTransformUtils.preCheckCast(new k(), e.b.class, "com.byted.broadcast.lite"));
        }
    }

    public final void c(int i2) {
        r<IShortTermIndicatorManager> k2;
        IShortTermIndicatorManager iShortTermIndicatorManager;
        if (i2 == getG()) {
            return;
        }
        if (i2 != 0) {
            a(i2);
        }
        CommonIconTemplate commonIconTemplate = this.d;
        if (commonIconTemplate != null) {
            if (ZeusTransformUtils.instanceOf(commonIconTemplate.getParent(), ViewGroup.class)) {
                ViewParent parent = commonIconTemplate.getParent();
                if (parent == null) {
                    throw new u("null cannot be cast to non-null type android.view.ViewGroup");
                }
                ViewGroup.LayoutParams layoutParams = ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = getG();
                    ViewParent parent2 = commonIconTemplate.getParent();
                    if (parent2 == null) {
                        throw new u("null cannot be cast to non-null type android.view.ViewGroup");
                    }
                    a((View) ZeusTransformUtils.preCheckCast((ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite"), View.class, "com.byted.broadcast.lite"));
                }
            }
            commonIconTemplate.requestLayout();
        }
        RoomContext a2 = RoomContext.a.a(RoomContext.b, this.j, 0L, 2, null);
        if (a2 == null || (k2 = a2.k()) == null || (iShortTermIndicatorManager = (IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(k2.c(), IShortTermIndicatorManager.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        iShortTermIndicatorManager.refresh();
    }

    public final void a(View view) {
        l.d(view, "view");
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 1073741824), 0, getG()), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 1073741824), 0, getH()));
    }

    public IIconModel.EntryView a(int i2, Integer num) {
        CommonIconEntryView a2;
        if (i2 != 0 || !com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.e.a(this.i)) {
            return null;
        }
        com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.e.b(this.i);
        if (ShortTouchUtils.a.a(this.i.g)) {
            BigCardComponent bigCardComponent = new BigCardComponent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.i, this.j);
            this.c = bigCardComponent;
            if (bigCardComponent == null || (a2 = bigCardComponent.a()) == null) {
                return null;
            }
            return new IIconModel.EntryView((View) ZeusTransformUtils.preCheckCast(a2, View.class, "com.byted.broadcast.lite"), 500 + this.i.g.e, false, 4, (kotlin.jvm.internal.g) null);
        }
        CommonIconEntryView commonIconEntryView = new CommonIconEntryView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), null, 0, 6, null);
        String str = this.i.f.f_;
        l.b(str, "info.shortTouchInfo.imageUrl");
        commonIconEntryView.a(str, this.i.f.g);
        return new IIconModel.EntryView((View) ZeusTransformUtils.preCheckCast(commonIconEntryView, View.class, "com.byted.broadcast.lite"), 0L, false, 6, (kotlin.jvm.internal.g) null);
    }

    public void onAppear() {
        super.onAppear();
        IActivityHybridComponent iActivityHybridComponent = this.b;
        if (iActivityHybridComponent != null) {
            iActivityHybridComponent.a("hybird_shortTouch_appear", (String) new JSONObject());
        }
    }

    public void a(Integer num, int i2, IconTemplate iconTemplate) {
        if (i2 == 2) {
            requestDispose();
        }
    }

    public void onDestroy() {
        View c2;
        View c3;
        IActivityHybridComponent iActivityHybridComponent = this.b;
        ViewParent parent = (iActivityHybridComponent == null || (c3 = iActivityHybridComponent.c()) == null) ? null : c3.getParent();
        if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
        if (viewGroup != null) {
            IActivityHybridComponent iActivityHybridComponent2 = this.b;
            viewGroup.removeView(iActivityHybridComponent2 != null ? iActivityHybridComponent2.c() : null);
        }
        IActivityHybridComponent iActivityHybridComponent3 = this.b;
        if (iActivityHybridComponent3 != null && (c2 = iActivityHybridComponent3.c()) != null) {
            c2.setOnTouchListener(null);
        }
        IActivityHybridComponent iActivityHybridComponent4 = this.b;
        if (iActivityHybridComponent4 != null) {
            iActivityHybridComponent4.d();
        }
        this.b = (IActivityHybridComponent) ZeusTransformUtils.preCheckCast((Object) null, IActivityHybridComponent.class, "com.byted.broadcast.lite");
        this.d = (CommonIconTemplate) ZeusTransformUtils.preCheckCast((Object) null, CommonIconTemplate.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast((Object) null, TextView.class, "com.byted.broadcast.lite");
        super.onDestroy();
        BigCardComponent bigCardComponent = this.c;
        if (bigCardComponent != null) {
            bigCardComponent.b();
        }
    }

    public final void a(c cVar) {
        this.f = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
    }

    public final void a(com.bytedance.android.live.base.model.f fVar) {
        l.d(fVar, "info");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "init");
        jSONObject.put("data", c(fVar));
        IActivityHybridComponent iActivityHybridComponent = this.b;
        if (iActivityHybridComponent != null) {
            iActivityHybridComponent.a("H5_shortTouchMessage", (String) jSONObject);
        }
        String jSONObject2 = jSONObject.toString();
        l.b(jSONObject2, "data.toString()");
        a("init short touch info", jSONObject2);
    }

    public final void b(com.bytedance.android.live.base.model.f fVar) {
        l.d(fVar, "info");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "refresh");
        jSONObject.put("data", c(fVar));
        IActivityHybridComponent iActivityHybridComponent = this.b;
        if (iActivityHybridComponent != null) {
            iActivityHybridComponent.a("H5_shortTouchMessage", (String) jSONObject);
        }
        String jSONObject2 = jSONObject.toString();
        l.b(jSONObject2, "data.toString()");
        a("refresh short touch info", jSONObject2);
    }

    public final void f() {
        moveToState(2);
    }

    public final void g() {
        activateIcon();
    }

    public final void h() {
        IconTemplate currentView = getCurrentView();
        if (currentView == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconTemplate");
        }
        ((CommonIconTemplate) ZeusTransformUtils.preCheckCast(currentView, CommonIconTemplate.class, "com.byted.broadcast.lite")).a();
    }

    private final JSONObject c(com.bytedance.android.live.base.model.f fVar) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", fVar.a);
        jSONObject.put("priority", fVar.b);
        jSONObject.put("min_webcast_sdk_version", fVar.c);
        jSONObject.put("current_time", String.valueOf(br.a()));
        jSONObject.put("short_touch_type", fVar.d);
        if (fVar.f != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("short_touch_url", fVar.f.a);
            jSONObject2.put("short_touch_fallback_url", fVar.f.b);
            jSONObject2.put("container_type", fVar.f.c);
            jSONObject2.put("width", fVar.f.d);
            jSONObject2.put("height", fVar.f.e);
            jSONObject2.put("img_url", fVar.f.f);
            jSONObject2.put("jump_schema", fVar.f.h);
            jSONObject2.put("show_animation", fVar.f.i);
            jSONObject2.put("animation_type", fVar.f.j);
            if (fVar.f.k != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = fVar.f.k_.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
                }
                jSONObject2.put("sub_item_list", jSONArray);
            }
            jSONObject.put("short_touch_info", jSONObject2);
        }
        if (fVar.g != null) {
            ShortTouchUtils shortTouchUtils = ShortTouchUtils.a;
            com.bytedance.android.live.base.model.g gVar = fVar.g;
            l.b(gVar, "info.shortTouchBigCard");
            jSONObject.put("short_touch_big_card", shortTouchUtils.a((Object) gVar));
        }
        if (fVar.h != null) {
            jSONObject.put("container_payload", fVar.h);
        }
        return jSONObject;
    }

    private final String a(String str) {
        String id;
        String str2 = "";
        if (str == null) {
            return "";
        }
        Uri.Builder appendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("request_page", "top").appendQueryParameter("enter_from_merge", n.a()).appendQueryParameter("enter_method", n.d()).appendQueryParameter("action_type", n.e());
        Object b2 = this.j.b("data_room", new Room());
        l.b(b2, "dataCenter.get(WidgetConstant.DATA_ROOM, Room())");
        Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("request_id", ((Room) ZeusTransformUtils.preCheckCast(b2, Room.class, "com.byted.broadcast.lite")).getRequestId());
        Object b3 = this.j.b("data_room", new Room());
        l.b(b3, "dataCenter.get(WidgetConstant.DATA_ROOM, Room())");
        Uri.Builder appendQueryParameter3 = appendQueryParameter2.appendQueryParameter(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(((Room) ZeusTransformUtils.preCheckCast(b3, Room.class, "com.byted.broadcast.lite")).getId()));
        Object b4 = this.j.b("data_room", new Room());
        l.b(b4, "dataCenter.get(WidgetConstant.DATA_ROOM, Room())");
        User owner = ((Room) ZeusTransformUtils.preCheckCast(b4, Room.class, "com.byted.broadcast.lite")).getOwner();
        if (owner != null && (id = owner.getId()) != null) {
            str2 = id;
        }
        Uri.Builder appendQueryParameter4 = appendQueryParameter3.appendQueryParameter("anchor_id", str2);
        com.bytedance.android.livesdk.user.f g2 = TTLiveSDKContext.getHostService().g();
        l.b(g2, "TTLiveSDKContext.getHostService().user()");
        Uri.Builder appendQueryParameter5 = appendQueryParameter4.appendQueryParameter("user_id", g2.b()).appendQueryParameter("app_name", ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appName());
        l.b(appendQueryParameter5, "Uri.parse(url).buildUpon…t::class.java).appName())");
        String builder = appendQueryParameter5.toString();
        l.b(builder, "builder.toString()");
        return builder;
    }

    private final void a(int i2, String str, String str2, b bVar) {
        View a2;
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (i2 == 1) {
            IActivityHybridComponent a3 = ActivityHybridLoader.a();
            if (a3 != null) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context != null) {
                    a3.a((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), -1, str, !b(str), x.a, (w) ZeusTransformUtils.preCheckCast(new h(this, str2, bVar2), w.class, "com.byted.broadcast.lite"));
                } else {
                    throw new u("null cannot be cast to non-null type android.app.Activity");
                }
            }
            if (a3 != null) {
                SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_SHORT_TOUCH_LYNX_NEW_INIT_STYLE;
                l.b(settingKey, "LIVE_SHORT_TOUCH_LYNX_NEW_INIT_STYLE");
                Object value = settingKey.getValue();
                l.b(value, "LIVE_SHORT_TOUCH_LYNX_NEW_INIT_STYLE.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    a3.a(str, d(this.i));
                } else {
                    a3.a(str);
                }
                bVar2.a(a3);
                return;
            }
            a(str2, bVar2);
            return;
        }
        IActivityHybridComponent a4 = ActivityHybridLoader.a();
        if (a4 != null) {
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context2 != null) {
                a4.a((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), str, (IBrowserService.d) ZeusTransformUtils.preCheckCast(new g(this, str, bVar2), IBrowserService.d.class, "com.byted.broadcast.lite"), (IBrowserService.c) ZeusTransformUtils.preCheckCast(new i(), IBrowserService.c.class, "com.byted.broadcast.lite"), i());
                if (Build.VERSION.SDK_INT <= 19 && (a2 = a4.a()) != null) {
                    a2.setLayerType(1, null);
                }
                View c2 = a4.c();
                if (c2 != null) {
                    c2.setBackgroundColor(0);
                }
                a4.a(str);
                bVar2.a(a4);
                return;
            }
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: CommonIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$loadHybridComponent$1", "Lcom/bytedance/android/live/browser/LynxCallback;", "onFallback", "", "onRuntimeReady", "lynxView", "Landroid/view/View;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends w {
        final /* synthetic */ CommonIconModel a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        h(CommonIconModel commonIconModel, String str, b bVar) {
            b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            this.a = commonIconModel;
            this.b = str;
            this.c = bVar2;
        }

        /* compiled from: CommonIconModel.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$h$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                CommonIconModel.a(h.this.a, h.this.b, h.this.c);
            }
        }

        public void a() {
            new Handler().post((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"));
        }

        public void c(View view) {
            l.d(view, "lynxView");
            this.c.a();
            this.a.a(true);
        }
    }

    /* compiled from: CommonIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$loadHybridComponent$2$1", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "onPageFinished", "", "webView", "Landroid/webkit/WebView;", IHostAction.BUNDLE_URL, "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements IBrowserService.d {
        final /* synthetic */ CommonIconModel a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        g(CommonIconModel commonIconModel, String str, b bVar) {
            b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            this.a = commonIconModel;
            this.b = str;
            this.c = bVar2;
        }

        public void onPageFinished(WebView webView, String url) {
            l.d(webView, "webView");
            l.d(url, IHostAction.BUNDLE_URL);
            this.c.a();
            this.a.a(true);
        }
    }

    /* compiled from: CommonIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$loadHybridComponent$2$2", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "onReceiveError", "", "webView", "Landroid/webkit/WebView;", IHostAction.BUNDLE_URL, "", "msg", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements IBrowserService.c {
        public void onReceiveError(WebView webView, String url, String msg) {
            l.d(webView, "webView");
            l.d(url, IHostAction.BUNDLE_URL);
            l.d(msg, "msg");
        }

        i() {
        }
    }

    private final void a(String str, b bVar) {
        View a2;
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        IActivityHybridComponent a3 = ActivityHybridLoader.a();
        if (a3 != null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context != null) {
                IActivityHybridComponent.a.a(a3, (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), str, (IBrowserService.d) ZeusTransformUtils.preCheckCast(new e(this, str, bVar2), IBrowserService.d.class, "com.byted.broadcast.lite"), (IBrowserService.c) ZeusTransformUtils.preCheckCast(new f(), IBrowserService.c.class, "com.byted.broadcast.lite"), null, 16, null);
                if (Build.VERSION.SDK_INT <= 19 && (a2 = a3.a()) != null) {
                    a2.setLayerType(1, null);
                }
                View c2 = a3.c();
                if (c2 != null) {
                    c2.setBackgroundColor(0);
                }
                a3.a(str);
                bVar2.a(a3);
                return;
            }
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: CommonIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$loadBackHybridComponent$1$1", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "onPageFinished", "", "webView", "Landroid/webkit/WebView;", IHostAction.BUNDLE_URL, "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements IBrowserService.d {
        final /* synthetic */ CommonIconModel a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        e(CommonIconModel commonIconModel, String str, b bVar) {
            b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            this.a = commonIconModel;
            this.b = str;
            this.c = bVar2;
        }

        public void onPageFinished(WebView webView, String url) {
            l.d(webView, "webView");
            l.d(url, IHostAction.BUNDLE_URL);
            this.c.a();
        }
    }

    /* compiled from: CommonIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$loadBackHybridComponent$1$2", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "onReceiveError", "", "webView", "Landroid/webkit/WebView;", IHostAction.BUNDLE_URL, "", "msg", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements IBrowserService.c {
        public void onReceiveError(WebView webView, String url, String msg) {
            l.d(webView, "webView");
            l.d(url, IHostAction.BUNDLE_URL);
            l.d(msg, "msg");
        }

        f() {
        }
    }

    private final boolean b(String str) {
        try {
            return ax.a(Uri.parse(str), "load_taro", 1) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    private final void a(String str, String str2) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("event_name", str);
        map.put("event_info", str2);
        com.bytedance.android.livesdk.log.j.b().a("ttlive_short_touch", map);
    }

    public void onResume() {
        super.onResume();
        BigCardComponent bigCardComponent = this.c;
        if (bigCardComponent != null) {
            bigCardComponent.onResume();
        }
        com.bytedance.android.live.core.b_.a.b("CommonIconModel", "on resume");
        a(true);
    }

    public void onPause() {
        super.onPause();
        BigCardComponent bigCardComponent = this.c;
        if (bigCardComponent != null) {
            bigCardComponent.onPause();
        }
        com.bytedance.android.live.core.b_.a.b("CommonIconModel", "on pause");
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", z);
            IActivityHybridComponent iActivityHybridComponent = this.b;
            if (iActivityHybridComponent != null) {
                iActivityHybridComponent.a("H5_visibilityChange", (String) jSONObject);
            }
        } catch (JSONException e2) {
            com.bytedance.android.live.core.b_.a.b("CommonIconModel", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    private final Map<String, Object> d(com.bytedance.android.live.base.model.f fVar) {
        try {
            ShortTouchUtils shortTouchUtils = ShortTouchUtils.a;
            JSONObject jSONObject = new JSONObject(ShortTouchUtils.a.a(fVar));
            jSONObject.put("current_time", String.valueOf(br.a()));
            return shortTouchUtils.a(jSONObject);
        } catch (Throwable th) {
            com.bytedance.android.live.core.b_.a.b("CommonIconModel", th);
            return null;
        }
    }
}
