package com.bytedance.android.live.liveinteract.multianchor.pk.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.multianchor.g.m;
import com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorPkDataContext;
import com.bytedance.android.live.liveinteract.multianchor.pk.j;
import com.bytedance.android.live.liveinteract.multianchor.ui.IPlayWidget;
import com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow;
import com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindowManger;
import com.bytedance.android.live.liveinteract.multianchor.ui.TitleLayoutParams;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomWidget;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.BattleScorePair;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: MultiAnchorPkWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0002J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020 H\u0016J\u0006\u0010\"\u001a\u00020 J\u0006\u0010#\u001a\u00020 J\u0015\u0010$\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&¢\u0006\u0002\u0010'J\u0015\u0010(\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010*R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/pk/widget/MultiAnchorPkWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/RoomWidget;", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/IPlayWidget;", "windowManager", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindowManger;", "pkDataContext", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;", "isStarter", "", "(Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindowManger;Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;Z)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "isAnchor", "()Z", "setAnchor", "(Z)V", "getPkDataContext", "()Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;", "setPkDataContext", "(Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;)V", "getHeightPreview", "", "twoHeight", "thrHeight", "getLayoutId", "getTitleLayoutParams", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/TitleLayoutParams;", "isPortrait", "isPadOptimizeV2", "onCreate", "", "onDestroy", "showPenalAnim", "showPkStartAnim", "updateLeftTime", "timeLeft", "", "(Ljava/lang/Long;)V", "updatePkState", "state", "(Ljava/lang/Integer;)V", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MultiAnchorPkWidget extends RoomWidget implements IPlayWidget {
    public static final a a = new a(null);
    private final CompositeDisposable b;
    private boolean c;
    private final MultiAnchorWindowManger d;
    private MultiAnchorPkDataContext e;
    private final boolean f;

    private final boolean c() {
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.ui.IPlayWidget
    public int a(int i, int i2) {
        return i;
    }

    /* compiled from: MultiAnchorPkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Long;)V", "com/bytedance/android/live/liveinteract/multianchor/pk/widget/MultiAnchorPkWidget$onCreate$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<Long> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            MultiAnchorPkWidget.this.a(l);
        }
    }

    /* compiled from: MultiAnchorPkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleScorePair;", "onChanged", "com/bytedance/android/live/liveinteract/multianchor/pk/widget/MultiAnchorPkWidget$onCreate$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Observer<List<? extends BattleScorePair>> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final void a(List<? extends BattleScorePair> list) {
            List<? extends BattleScorePair> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.core.b_.a.e(MultiAnchorPkDataContext.b.a(), "update score" + String.valueOf(list2));
            MultiAnchorWindowManger multiAnchorWindowManger = MultiAnchorPkWidget.this.d;
            if (multiAnchorWindowManger != null) {
                if (list2 == null) {
                    list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                }
                multiAnchorWindowManger.d(list2);
            }
        }
    }

    /* compiled from: MultiAnchorPkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Integer;)V", "com/bytedance/android/live/liveinteract/multianchor/pk/widget/MultiAnchorPkWidget$onCreate$1$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Observer<Integer> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            com.bytedance.android.live.core.b_.a.e(MultiAnchorPkDataContext.b.a(), "update pkstate" + String.valueOf(num));
            MultiAnchorPkWidget.this.a(num);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorPkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "aLong", "", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Long> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            BattleSetting k;
            HSImageView hSImageView;
            ViewGroup viewGroup = MultiAnchorPkWidget.this.containerView;
            if (viewGroup != null && (hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.pk_center_result, "id", "pk_center_result")), HSImageView.class, "com.byted.broadcast.lite")) != null) {
                hSImageView.setVisibility(4);
            }
            MultiAnchorPkDataContext context = MultiAnchorPkDataContext.b.getContext();
            if (context == null || (k = context.getK()) == null || !k.punishOptimizeOn) {
                return;
            }
            String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
            com.bytedance.android.livesdk.ao.c<HashMap<String, Integer>> cVar = com.bytedance.android.livesdk.ao.b.bA;
            l.b(cVar, "LivePluginProperties.PK_DISCONNECT_TOAST_COUNT");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(cVar.getValue(), HashMap.class, "com.byted.broadcast.lite")).get(b), Integer.class, "com.byted.broadcast.lite");
            if (num == null) {
                num = 0;
            }
            l.b(num, "LivePluginProperties.PK_…value[currentUserId] ?: 0");
            int intValue = num.intValue();
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(k.disconnectToastContent, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                return;
            }
            SettingKey<Integer> settingKey = LiveConfigSettingKeys.LIVE_PK_DISCONNECT_TOAST_COUNT_CONTROL;
            l.b(settingKey, "LiveConfigSettingKeys.LI…NNECT_TOAST_COUNT_CONTROL");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.LI…TOAST_COUNT_CONTROL.value");
            if (l.a(intValue, ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue()) < 0) {
                au.a(k.disconnectToastContent, 5);
                com.bytedance.android.livesdk.ao.c<HashMap<String, Integer>> cVar2 = com.bytedance.android.livesdk.ao.b.bA;
                l.b(cVar2, "LivePluginProperties.PK_DISCONNECT_TOAST_COUNT");
                HashMap<String, Integer> hashMap = (HashMap) ZeusTransformUtils.preCheckCast(cVar2.getValue(), HashMap.class, "com.byted.broadcast.lite");
                l.b(hashMap, "countMap");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(b, Integer.valueOf(intValue + 1));
                com.bytedance.android.livesdk.ao.c<HashMap<String, Integer>> cVar3 = com.bytedance.android.livesdk.ao.b.bA;
                l.b(cVar3, "LivePluginProperties.PK_DISCONNECT_TOAST_COUNT");
                cVar3.setValue(hashMap);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorPkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<Long> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            ViewGroup viewGroup = MultiAnchorPkWidget.this.containerView;
            l.b(viewGroup, "containerView");
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.pk_center_result, "id", "pk_center_result")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView != null) {
                hSImageView.setVisibility(4);
            }
        }
    }

    public MultiAnchorPkWidget(MultiAnchorWindowManger multiAnchorWindowManger, MultiAnchorPkDataContext multiAnchorPkDataContext, boolean z) {
        l.d(multiAnchorWindowManger, "windowManager");
        l.d(multiAnchorPkDataContext, "pkDataContext");
        this.d = multiAnchorWindowManger;
        this.e = multiAnchorPkDataContext;
        this.f = z;
        this.b = new CompositeDisposable();
    }

    /* compiled from: MultiAnchorPkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/pk/widget/MultiAnchorPkWidget$Companion;", "", "()V", "SIZE_PAD_LAND_MULTIANCHOR_TITLE_MARGIN_TOP_DP", "", "SIZE_PAD_PORTRAIT_MULTIANCHOR_TITLE_MARGIN_TOP_DP", "URL_MVP_RANK_LIST_DOUYIN", "", "URL_MVP_RANK_LIST_HOTSOON", "URL_MVP_RANK_LIST_XT", "getMvpUrl", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final String a() {
            SettingKey<String> settingKey = LiveConfigSettingKeys.PK_MVP_CLICK_URL;
            l.b(settingKey, "LiveConfigSettingKeys.PK_MVP_CLICK_URL");
            String str = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                return "https://webcast.amemv.com/falcon/webcast_douyin/page/pk_mvp_rank/index.html";
            }
            l.b(str, IHostAction.BUNDLE_URL);
            return str;
        }
    }

    public void onCreate() {
        com.bytedance.ies.sdk.widgets.e<Integer> b2;
        com.bytedance.ies.sdk.widgets.e<Integer> b3;
        com.bytedance.ies.sdk.widgets.e<List<BattleScorePair>> d2;
        List<? extends BattleScorePair> list;
        com.bytedance.ies.sdk.widgets.e<List<BattleScorePair>> d3;
        com.bytedance.ies.sdk.widgets.e<Long> c2;
        com.bytedance.ies.sdk.widgets.e<Long> c3;
        q<Boolean> h;
        super.onCreate();
        RoomContext roomContext = getDataContext();
        this.c = (roomContext == null || (h = roomContext.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? false : true;
        this.d.a((IPlayWidget) ZeusTransformUtils.preCheckCast(this, IPlayWidget.class, "com.byted.broadcast.lite"));
        if (getDataContext() != null) {
            MultiAnchorPkDataContext multiAnchorPkDataContext = this.e;
            Integer num = null;
            a((multiAnchorPkDataContext == null || (c3 = multiAnchorPkDataContext.c()) == null) ? null : (Long) ZeusTransformUtils.preCheckCast(c3.getValue(), Long.class, "com.byted.broadcast.lite"));
            MultiAnchorPkDataContext multiAnchorPkDataContext2 = this.e;
            if (multiAnchorPkDataContext2 != null && (c2 = multiAnchorPkDataContext2.c()) != null) {
                c2.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite"));
            }
            MultiAnchorWindowManger multiAnchorWindowManger = this.d;
            if (multiAnchorWindowManger != null) {
                MultiAnchorPkDataContext multiAnchorPkDataContext3 = this.e;
                if (multiAnchorPkDataContext3 == null || (d3 = multiAnchorPkDataContext3.d()) == null || (list = (List) ZeusTransformUtils.preCheckCast(d3.getValue(), List.class, "com.byted.broadcast.lite")) == null) {
                    list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                }
                multiAnchorWindowManger.d(list);
            }
            MultiAnchorPkDataContext multiAnchorPkDataContext4 = this.e;
            if (multiAnchorPkDataContext4 != null && (d2 = multiAnchorPkDataContext4.d()) != null) {
                d2.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite"));
            }
            MultiAnchorPkDataContext multiAnchorPkDataContext5 = this.e;
            if (multiAnchorPkDataContext5 != null && (b3 = multiAnchorPkDataContext5.b()) != null) {
                num = (Integer) ZeusTransformUtils.preCheckCast(b3.getValue(), Integer.class, "com.byted.broadcast.lite");
            }
            a(num);
            MultiAnchorPkDataContext multiAnchorPkDataContext6 = this.e;
            if (multiAnchorPkDataContext6 != null && (b2 = multiAnchorPkDataContext6.b()) != null) {
                b2.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new d(), Observer.class, "com.byted.broadcast.lite"));
            }
        }
        ViewGroup viewGroup = this.containerView;
        l.b(viewGroup, "containerView");
        UIUtils.updateLayout((FrameLayout) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.pk_cantainer, "id", "pk_cantainer")), FrameLayout.class, "com.byted.broadcast.lite"), UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), (int) this.d.getO());
        ViewGroup viewGroup2 = this.containerView;
        l.b(viewGroup2, "containerView");
        UIUtils.updateLayoutMargin((FrameLayout) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.pk_cantainer, "id", "pk_cantainer")), FrameLayout.class, "com.byted.broadcast.lite"), 0, (int) this.d.getM(), 0, -3);
    }

    public final void a(Long l) {
        com.bytedance.android.live.liveinteract.multianchor.e r;
        if (l == null) {
            return;
        }
        MultiAnchorWindowManger multiAnchorWindowManger = this.d;
        if (multiAnchorWindowManger != null && (r = multiAnchorWindowManger.getR()) != null) {
            r.a(l.longValue());
        }
        Iterator<MultiAnchorWindow> it = this.d.g().iterator();
        while (it.hasNext()) {
            ((MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite")).a(l.longValue());
        }
    }

    public final void a(Integer num) {
        String str;
        MultiAnchorPkDataContext multiAnchorPkDataContext;
        HashMap<String, Integer> h;
        w<Room> a2;
        Room room;
        Iterator<MultiAnchorWindow> it = this.d.g().iterator();
        while (true) {
            str = null;
            Integer num2 = null;
            str = null;
            str = null;
            if (!it.hasNext()) {
                break;
            }
            MultiAnchorWindow multiAnchorWindow = (MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite");
            int intValue = num != null ? num.intValue() : j.a();
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.e.e().getValue(), Map.class, "com.byted.broadcast.lite");
            if (map != null) {
                num2 = (Integer) ZeusTransformUtils.preCheckCast(map.get(multiAnchorWindow.getUid()), Integer.class, "com.byted.broadcast.lite");
            }
            multiAnchorWindow.a(intValue, num2);
        }
        int a3 = j.a();
        if ((num == null || num.intValue() != a3) && (multiAnchorPkDataContext = this.e) != null && (h = multiAnchorPkDataContext.h()) != null) {
            Iterator<MultiAnchorWindow> it2 = this.d.g().iterator();
            while (it2.hasNext()) {
                MultiAnchorWindow multiAnchorWindow2 = (MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it2.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite");
                multiAnchorWindow2.setRole((Integer) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(h, Map.class, "com.byted.broadcast.lite")).get(multiAnchorWindow2.getUid()), Integer.class, "com.byted.broadcast.lite"));
            }
        }
        int b2 = j.b();
        if (num != null && num.intValue() == b2) {
            a();
        }
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(this.e.h(), Map.class, "com.byted.broadcast.lite");
        RoomContext roomContext = getDataContext();
        if (roomContext != null && (a2 = roomContext.a()) != null && (room = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) != null) {
            str = room.getOwnerUserId();
        }
        Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(map2.get(str), Integer.class, "com.byted.broadcast.lite");
        int c2 = j.c();
        if (num != null && num.intValue() == c2) {
            if (m.a(num3 != null ? num3.intValue() : 0)) {
                return;
            }
            b();
        }
    }

    public final void a() {
        long a2;
        ViewGroup viewGroup = this.containerView;
        l.b(viewGroup, "containerView");
        UIUtils.updateLayout((HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.pk_center_result, "id", "pk_center_result")), HSImageView.class, "com.byted.broadcast.lite"), ay.b(90), ay.b(90));
        ViewGroup viewGroup2 = this.containerView;
        l.b(viewGroup2, "containerView");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.pk_center_result, "id", "pk_center_result")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        SettingKey<com.bytedance.android.livesdk.ITobTaskMgrProxy.b> settingKey = LiveSettingKeys.ASSET_ANIM_ID_MAP;
        l.b(settingKey, "LiveSettingKeys.ASSET_ANIM_ID_MAP");
        if (settingKey.getValue() == null) {
            a2 = 0;
        } else {
            SettingKey<com.bytedance.android.livesdk.ITobTaskMgrProxy.b> settingKey2 = LiveSettingKeys.ASSET_ANIM_ID_MAP;
            l.b(settingKey2, "LiveSettingKeys.ASSET_ANIM_ID_MAP");
            Object value = settingKey2.getValue();
            l.b(value, "LiveSettingKeys.ASSET_ANIM_ID_MAP.value");
            a2 = ((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(value, com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).a();
        }
        ViewGroup viewGroup3 = this.containerView;
        l.b(viewGroup3, "containerView");
        com.bytedance.android.live.liveinteract.plantform.utils.m.a((SimpleDraweeView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup3, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.pk_center_result, "id", "pk_center_result")), HSImageView.class, "com.byted.broadcast.lite"), a2);
        ((y) ZeusTransformUtils.preCheckCast(Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void b() {
        Object obj;
        long e2;
        HSImageView hSImageView;
        w<Room> a2;
        Room room;
        SettingKey<com.bytedance.android.livesdk.ITobTaskMgrProxy.b> settingKey = LiveSettingKeys.ASSET_ANIM_ID_MAP;
        l.b(settingKey, "LiveSettingKeys.ASSET_ANIM_ID_MAP");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.ASSET_ANIM_ID_MAP.value");
        ((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(value, com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).e();
        RoomContext roomContext = getDataContext();
        if (roomContext == null || (a2 = roomContext.a()) == null || (room = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) == null || (obj = room.getOwnerUserId()) == null) {
            obj = 0L;
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(this.e.e().getValue(), Map.class, "com.byted.broadcast.lite");
        Integer num = map != null ? (Integer) ZeusTransformUtils.preCheckCast(map.get(obj), Integer.class, "com.byted.broadcast.lite") : null;
        int b2 = MultiAnchorPkDataContext.b.b();
        if (num != null && num.intValue() == b2) {
            SettingKey<com.bytedance.android.livesdk.ITobTaskMgrProxy.b> settingKey2 = LiveSettingKeys.ASSET_ANIM_ID_MAP;
            l.b(settingKey2, "LiveSettingKeys.ASSET_ANIM_ID_MAP");
            Object value2 = settingKey2.getValue();
            l.b(value2, "LiveSettingKeys.ASSET_ANIM_ID_MAP.value");
            e2 = ((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(value2, com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).c();
        } else {
            int c2 = MultiAnchorPkDataContext.b.c();
            if (num != null && num.intValue() == c2) {
                SettingKey<com.bytedance.android.livesdk.ITobTaskMgrProxy.b> settingKey3 = LiveSettingKeys.ASSET_ANIM_ID_MAP;
                l.b(settingKey3, "LiveSettingKeys.ASSET_ANIM_ID_MAP");
                Object value3 = settingKey3.getValue();
                l.b(value3, "LiveSettingKeys.ASSET_ANIM_ID_MAP.value");
                e2 = ((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(value3, com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).d();
            } else {
                SettingKey<com.bytedance.android.livesdk.ITobTaskMgrProxy.b> settingKey4 = LiveSettingKeys.ASSET_ANIM_ID_MAP;
                l.b(settingKey4, "LiveSettingKeys.ASSET_ANIM_ID_MAP");
                Object value4 = settingKey4.getValue();
                l.b(value4, "LiveSettingKeys.ASSET_ANIM_ID_MAP.value");
                e2 = ((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(value4, com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).e();
            }
        }
        ViewGroup viewGroup = this.containerView;
        l.b(viewGroup, "containerView");
        UIUtils.updateLayout((HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.pk_center_result, "id", "pk_center_result")), HSImageView.class, "com.byted.broadcast.lite"), ay.b(90), ay.b(90));
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null && (hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.pk_center_result, "id", "pk_center_result")), HSImageView.class, "com.byted.broadcast.lite")) != null) {
            hSImageView.setVisibility(0);
        }
        ViewGroup viewGroup3 = this.containerView;
        l.b(viewGroup3, "containerView");
        com.bytedance.android.live.liveinteract.plantform.utils.m.a((SimpleDraweeView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup3, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.pk_center_result, "id", "pk_center_result")), HSImageView.class, "com.byted.broadcast.lite"), e2);
        this.b.add(Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite")));
    }

    public void onDestroy() {
        super.onDestroy();
        this.b.dispose();
        this.d.p();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_multi_anchor_pk_widget, "layout", "ttlive_multi_anchor_pk_widget");
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.ui.IPlayWidget
    public TitleLayoutParams a(boolean z) {
        int a2;
        boolean c2 = c();
        if (z) {
            a2 = an.a(16.0f);
        } else {
            a2 = an.a(8.0f);
        }
        return new TitleLayoutParams(c2, a2, c2 ? Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_multi_anchor_link_title_pad, "drawable", "ttlive_bg_multi_anchor_link_title_pad")) : null);
    }
}
