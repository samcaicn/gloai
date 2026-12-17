package com.bytedance.android.livesdk.chatroom.end;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.k;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.chatroom.model.RecommendedRooms;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.utils.r;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.schema.interfaces.c;
import com.bytedance.android.livesdk.u.b.i;
import com.bytedance.android.livesdk.u.c.p;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.l;
import com.bytedance.android.livesdk.utils.ar;
import com.bytedance.android.livesdk.widget.LiveCoverOptView;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: LiveEndRecommendWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004J8\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00062\b\b\u0002\u0010$\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020\u00062\b\b\u0002\u0010&\u001a\u00020\u0006H\u0002J\u0012\u0010'\u001a\u00020 2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0006H\u0002J\u0018\u0010.\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0006H\u0002J\b\u0010/\u001a\u00020\u0006H\u0016J\"\u00100\u001a\u00020 2\b\u0010,\u001a\u0004\u0018\u00010\u00132\u0006\u00101\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0006H\u0002J\u0012\u00102\u001a\u00020 2\b\u0010,\u001a\u0004\u0018\u00010\u0013H\u0002J\u001a\u00103\u001a\u00020 2\b\u0010,\u001a\u0004\u0018\u00010\u00132\u0006\u0010-\u001a\u00020\u0006H\u0002J\u0012\u00104\u001a\u00020 2\b\u00105\u001a\u0004\u0018\u00010\u0003H\u0016J\u001f\u00106\u001a\u00020 2\u0010\u00107\u001a\f\u0012\u0006\b\u0001\u0012\u000209\u0018\u000108H\u0016¢\u0006\u0002\u0010:J\u001f\u0010;\u001a\u00020 2\u0010\u00107\u001a\f\u0012\u0006\b\u0001\u0012\u000209\u0018\u000108H\u0016¢\u0006\u0002\u0010:J\b\u0010<\u001a\u00020 H\u0016J\b\u0010=\u001a\u00020 H\u0016J\u0010\u0010>\u001a\u00020 2\b\u00107\u001a\u0004\u0018\u00010\u001eJ\u0018\u0010?\u001a\u00020 2\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010AH\u0002J\u0017\u0010B\u001a\u00020 2\b\u0010C\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0002\u0010DR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013`\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/end/LiveEndRecommendWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdkapi/base/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "DEFAULT_MARGIN", "", "DT_CONTAINER_EDGE_MARGIN", "", "ITEM_MARGIN", "LIVE_END_TITLE_MIN_WIDTH", "XT_CANTAINER_ITEM_GAP", "XT_CONTAINER_EDGE_MARGIN", "XT_CONTAINER_WH_RADIO", "container1", "Landroid/widget/LinearLayout;", "container2", "indexToRoom", "Ljava/util/HashMap;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "Lkotlin/collections/HashMap;", "mIsAnchor", "", "Ljava/lang/Boolean;", "mLiveClickListener", "Landroid/view/View$OnClickListener;", "mLlRecommendTitleParent", "measureHeightRunnable", "Ljava/lang/Runnable;", "roomArgs", "Landroid/os/Bundle;", "adjustViewMargin", "", "container", "Landroid/view/ViewGroup;", "topM", "bottomM", "leftM", "rightM", "bindLiveEndInfo", "liveEndInfo", "Lcom/bytedance/android/livesdk/chatroom/model/LiveEndInfo;", "createDouInItemView", "Landroid/view/View;", "room", "roomIndex", "createXTItemView", "getLayoutId", "gotoNextRoom", "isAutoPlay", "logLiveCoverInfo", "logLiveShow", "onChanged", "t", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onResume", "onUnload", "setData", "showRecommendLive", "rooms", "", "switchToNextRoom", "toNextRoom", "(Ljava/lang/Boolean;)V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveEndRecommendWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private LinearLayout h;
    private LinearLayout i;
    private LinearLayout j;
    private Bundle m;
    private final int a = 2;
    private final float b = 290.0f;
    private final float c = 16.0f;
    private final int d = -1;
    private final float e = 3.0f;
    private final float f = 23.0f;
    private final float g = 1.16f;
    private HashMap<Integer, Room> k = new HashMap<>();
    private Boolean l = false;
    private final View.OnClickListener n = (View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite");
    private final Runnable o = (Runnable) ZeusTransformUtils.preCheckCast(new e(), Runnable.class, "com.byted.broadcast.lite");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveEndRecommendWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "", "interactInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomLinkInfo;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T, R> implements Function<T, R> {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((RoomLinkInfo) ZeusTransformUtils.preCheckCast(obj, RoomLinkInfo.class, "com.byted.broadcast.lite"));
        }

        public final HashMap<String, String> a(RoomLinkInfo roomLinkInfo) {
            l.d(roomLinkInfo, "interactInfo");
            HashMap<String, String> hashMap = new HashMap<>();
            if (roomLinkInfo.battleSetting != null && roomLinkInfo.battleSetting.duration != 0) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(roomLinkInfo.channelId));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_id", String.valueOf(roomLinkInfo.battleSetting.battleId));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_type", "pk");
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                String str = roomLinkInfo.battleSetting.theme;
                l.b(str, "interactInfo.battleSetting.theme");
                map.put(FileUtils.PICTURE_THEME, str);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_time", String.valueOf(roomLinkInfo.battleSetting.duration));
            } else {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(roomLinkInfo.channelId));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_type", "anchor");
            }
            return hashMap;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveEndRecommendWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004 \u0005*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "map", "", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Map<String, ? extends String>> {
        final /* synthetic */ HashMap a;

        b(HashMap hashMap) {
            this.a = hashMap;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite"));
        }

        public final void a(Map<String, String> map) {
            this.a.putAll((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.u.h.a().a("livesdk_live_show", (Map) ZeusTransformUtils.preCheckCast(this.a, Map.class, "com.byted.broadcast.lite"), new Object[]{p.class});
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveEndRecommendWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* compiled from: LiveEndRecommendWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lkotlin/ParameterName;", "name", "t", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class f extends j implements Function1<com.bytedance.ies.sdk.widgets.d, ab> {
        f(LiveEndRecommendWidget liveEndRecommendWidget) {
            super(1, liveEndRecommendWidget);
        }

        public final String getName() {
            return "onChanged";
        }

        public final kotlin.c.d getOwner() {
            return x.b(LiveEndRecommendWidget.class);
        }

        public final String getSignature() {
            return "onChanged(Lcom/bytedance/ies/sdk/widgets/KVData;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
            ((LiveEndRecommendWidget) ZeusTransformUtils.preCheckCast(this.receiver, LiveEndRecommendWidget.class, "com.byted.broadcast.lite")).a(dVar);
        }
    }

    /* compiled from: LiveEndRecommendWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lkotlin/ParameterName;", "name", "t", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class g extends j implements Function1<com.bytedance.ies.sdk.widgets.d, ab> {
        g(LiveEndRecommendWidget liveEndRecommendWidget) {
            super(1, liveEndRecommendWidget);
        }

        public final String getName() {
            return "onChanged";
        }

        public final kotlin.c.d getOwner() {
            return x.b(LiveEndRecommendWidget.class);
        }

        public final String getSignature() {
            return "onChanged(Lcom/bytedance/ies/sdk/widgets/KVData;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
            ((LiveEndRecommendWidget) ZeusTransformUtils.preCheckCast(this.receiver, LiveEndRecommendWidget.class, "com.byted.broadcast.lite")).a(dVar);
        }
    }

    /* compiled from: LiveEndRecommendWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lkotlin/ParameterName;", "name", "t", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class h extends j implements Function1<com.bytedance.ies.sdk.widgets.d, ab> {
        h(LiveEndRecommendWidget liveEndRecommendWidget) {
            super(1, liveEndRecommendWidget);
        }

        public final String getName() {
            return "onChanged";
        }

        public final kotlin.c.d getOwner() {
            return x.b(LiveEndRecommendWidget.class);
        }

        public final String getSignature() {
            return "onChanged(Lcom/bytedance/ies/sdk/widgets/KVData;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
            ((LiveEndRecommendWidget) ZeusTransformUtils.preCheckCast(this.receiver, LiveEndRecommendWidget.class, "com.byted.broadcast.lite")).a(dVar);
        }
    }

    public static final /* synthetic */ LinearLayout c(LiveEndRecommendWidget liveEndRecommendWidget) {
        LinearLayout linearLayout = liveEndRecommendWidget.i;
        if (linearLayout == null) {
            l.c("container2");
        }
        return linearLayout;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveEndRecommendWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            l.b(view, v.a);
            if (view.getTag() != null && ZeusTransformUtils.instanceOf(view.getTag(), Integer.class) && ZeusTransformUtils.instanceOf(view.getTag(), Integer.class)) {
                Object tag = view.getTag();
                if (tag == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(tag, Integer.class, "com.byted.broadcast.lite")).intValue();
                LiveEndRecommendWidget liveEndRecommendWidget = LiveEndRecommendWidget.this;
                liveEndRecommendWidget.a((Room) ZeusTransformUtils.preCheckCast(liveEndRecommendWidget.k.get(Integer.valueOf(intValue)), Room.class, "com.byted.broadcast.lite"), false, intValue);
            }
        }
    }

    /* compiled from: LiveEndRecommendWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (LiveEndRecommendWidget.this.isViewValid) {
                int size = LiveEndRecommendWidget.this.k.size();
                l.b(LiveEndRecommendWidget.this.contentView, "contentView");
                if ((UIUtils.getScreenHeight(LiveEndRecommendWidget.this.context) - UIUtils.getStatusBarHeight(LiveEndRecommendWidget.this.context)) - UIUtils.dip2Px(LiveEndRecommendWidget.this.context, LiveEndRecommendWidget.this.b) < r1.getMeasuredHeight()) {
                    LiveEndRecommendWidget.c(LiveEndRecommendWidget.this).setVisibility(8);
                    size = 2;
                }
                Set keySet = LiveEndRecommendWidget.this.k.keySet();
                if (keySet != null) {
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(keySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        Integer num = (Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite");
                        if (l.a(num.intValue(), size) < 0) {
                            LiveEndRecommendWidget liveEndRecommendWidget = LiveEndRecommendWidget.this;
                            Room room = (Room) ZeusTransformUtils.preCheckCast(liveEndRecommendWidget.k.get(num), Room.class, "com.byted.broadcast.lite");
                            l.b(num, "it");
                            liveEndRecommendWidget.b(room, num.intValue());
                            LiveEndRecommendWidget liveEndRecommendWidget2 = LiveEndRecommendWidget.this;
                            liveEndRecommendWidget2.a((Room) ZeusTransformUtils.preCheckCast(liveEndRecommendWidget2.k.get(num), Room.class, "com.byted.broadcast.lite"));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00de, code lost:
    
        if (kotlin.jvm.internal.l.a((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(((java.util.Map) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11.getValue(), java.util.Map.class, "com.byted.broadcast.lite")).get(r9), java.lang.Boolean.class, "com.byted.broadcast.lite"), true) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Room room, boolean z, int i) {
        if (room == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", l.a(this.l, true) ? "anchor_live_ending" : "live_end");
        bundle.putString(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        bundle.putString("request_id", room.getRequestId());
        bundle.putString("enter_from_merge", "live_end");
        bundle.putString("live.intent.extra.LOG_PB", room.getLog_pb());
        bundle.putString("live.intent.extra.REQUEST_ID", room.getRequestId());
        bundle.putString("enter_method", "live_cover");
        bundle.putString("anchor_id", room.getOwnerUserId());
        r.b(bundle, this.dataCenter);
        String a2 = l.-CC.a("enter_from_merge", com.bytedance.android.livesdk.u.h.a().a(s.class));
        String a3 = l.-CC.a("enter_method", com.bytedance.android.livesdk.u.h.a().a(s.class));
        Bundle bundle2 = this.m;
        Bundle a4 = bundle2 != null ? com.bytedance.android.livesdk.chatroom.h.a(bundle2) : null;
        String str = a2 + '_' + a3;
        if (!kotlin.jvm.internal.l.a("homepage_hot", a2) || (!kotlin.jvm.internal.l.a("live_cell", a3) && !kotlin.jvm.internal.l.a("video_head", a3))) {
            SettingKey<Map<String, Boolean>> settingKey = LiveConfigSettingKeys.LIVE_END_SLIDE_ENTRY;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_END_SLIDE_ENTRY");
        }
        if (a4 != null) {
            bundle.putBoolean("live.intent.extra.CURRENT_ROOM_IS_DRAW", a4.getBoolean("live.intent.extra.PRE_ROOM_IS_DRAW", false));
            bundle.putInt("live.intent.extra.CURRENT_ROOM_DRAW_TYPE", a4.getInt("live.intent.extra.PRE_ROOM_DRAW_TYPE", -1));
            bundle.putString("live.intent.extra.CURRENT_ROOM_INNER_URL", a4.getString("live.intent.extra.PRE_ROOM_INNER_URL", ""));
        }
        if (kotlin.jvm.internal.l.a("live_merge", a2)) {
            bundle.putString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "live_merge");
        } else if (kotlin.jvm.internal.l.a("homepage_hot", a2) && kotlin.jvm.internal.l.a("video_head", a3)) {
            bundle.putString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "feed_video_head");
        } else if (kotlin.jvm.internal.l.a("homepage_hot", a2) && kotlin.jvm.internal.l.a("live_cell", a3)) {
            bundle.putString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "feed_live_cell");
        }
        bundle.putString("live.intent.extra.LIVE_END_IS_AUTO_PLAY", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        bundle.putString("live.intent.extra.LIVE_END_ORDER", String.valueOf(i + 1));
        com.bytedance.android.livesdk.al.h.k().i().openRoom((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), new c.a().a(room.getId()).p(room.getRequestId()).e("live_end").t("live_cover").q(room.getLog_pb()).r(room.getUserFrom()).s("live_end").b(bundle).a(room));
        com.bytedance.android.livesdk.al.h.k().d().a(new com.bytedance.android.livesdk.live.b.a("live_end"));
        if (this.dataCenter != null) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar, "dataCenter");
            Object e2 = aVar.e("is_embedded_live_room");
            if (e2 == null) {
                e2 = false;
            }
            if (((Boolean) ZeusTransformUtils.preCheckCast(e2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                com.bytedance.android.livesdk.ak.a.a().a((Object) 40);
            }
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_live_end_recommend, "layout", "ttlive_layout_live_end_recommend");
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (this.isViewValid) {
            if ((dVar != null ? dVar.a() : null) == null) {
                return;
            }
            if (kotlin.jvm.internal.l.a(dVar.a(), "cmd_live_end_switch_to_next_room")) {
                a((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite"));
            } else if (kotlin.jvm.internal.l.a(dVar.a(), "data_live_end_info")) {
                a((LiveEndInfo) ZeusTransformUtils.preCheckCast(dVar.a((Object) null), LiveEndInfo.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void a(Boolean bool) {
        if (kotlin.jvm.internal.l.a(bool, false) || this.k.get(0) == null) {
            return;
        }
        a((Room) ZeusTransformUtils.preCheckCast(this.k.get(0), Room.class, "com.byted.broadcast.lite"), true, 0);
    }

    public void a(Object[] objArr) {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.recommend_live_container_1, "id", "recommend_live_container_1"));
        kotlin.jvm.internal.l.b(findViewById, "findViewById(R.id.recommend_live_container_1)");
        this.h = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.recommend_live_container_2, "id", "recommend_live_container_2"));
        kotlin.jvm.internal.l.b(findViewById2, "findViewById(R.id.recommend_live_container_2)");
        this.i = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById2, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.recommend_title, "id", "recommend_title"));
        kotlin.jvm.internal.l.b(findViewById3, "findViewById(R.id.recommend_title)");
        this.j = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById3, LinearLayout.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        k a2;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("cmd_live_end_switch_to_next_room", (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.end.e((Function1) ZeusTransformUtils.preCheckCast(new f((LiveEndRecommendWidget) ZeusTransformUtils.preCheckCast(this, LiveEndRecommendWidget.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        if (aVar2 != null) {
            aVar2.b("data_live_end_info", (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.end.e((Function1) ZeusTransformUtils.preCheckCast(new g((LiveEndRecommendWidget) ZeusTransformUtils.preCheckCast(this, LiveEndRecommendWidget.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a aVar3 = this.dataCenter;
        this.l = (aVar3 == null || (a2 = com.bytedance.android.live.core.utils.l.a(aVar3)) == null) ? null : Boolean.valueOf(a2.c());
    }

    public void a_() {
        LinearLayout linearLayout = this.h;
        if (linearLayout == null) {
            kotlin.jvm.internal.l.c("container1");
        }
        linearLayout.removeAllViews();
        LinearLayout linearLayout2 = this.i;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.l.c("container2");
        }
        linearLayout2.removeAllViews();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a((androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.end.e((Function1) ZeusTransformUtils.preCheckCast(new h((LiveEndRecommendWidget) ZeusTransformUtils.preCheckCast(this, LiveEndRecommendWidget.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        }
        View view = this.contentView;
        if (view != null) {
            view.removeCallbacks(this.o);
        }
    }

    public final void a(Bundle bundle) {
        this.m = bundle;
    }

    private final void a(LiveEndInfo liveEndInfo) {
        RecommendedRooms recommendedRooms;
        if (this.isViewValid) {
            a((List<? extends Room>) ((liveEndInfo == null || (recommendedRooms = liveEndInfo.getRecommendedRooms()) == null) ? null : recommendedRooms.a()));
        }
    }

    private final void a(List<? extends Room> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (!isViewValid() || list2 == null || list2.isEmpty()) {
            return;
        }
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        int i = 0;
        view.setVisibility(0);
        int dip2Px = (int) UIUtils.dip2Px(this.context, this.c);
        LinearLayout linearLayout = this.j;
        if (linearLayout == null) {
            kotlin.jvm.internal.l.c("mLlRecommendTitleParent");
        }
        a(this, (ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), 0, 0, dip2Px, dip2Px, 6, null);
        for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.s.b();
            }
            Room room = (Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite");
            if (i <= 3 && Room.isValid(room)) {
                ((Map) ZeusTransformUtils.preCheckCast(this.k, Map.class, "com.byted.broadcast.lite")).put(Integer.valueOf(i), room);
                View a2 = a(room, i);
                if (i < 2) {
                    LinearLayout linearLayout2 = this.h;
                    if (linearLayout2 == null) {
                        kotlin.jvm.internal.l.c("container1");
                    }
                    linearLayout2.addView(a2);
                } else {
                    LinearLayout linearLayout3 = this.i;
                    if (linearLayout3 == null) {
                        kotlin.jvm.internal.l.c("container2");
                    }
                    linearLayout3.addView(a2);
                }
            }
            i = i2;
        }
        this.contentView.post(this.o);
    }

    public void onResume() {
        super.onResume();
        this.contentView.post(this.o);
    }

    private final View a(Room room, int i) {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_end_live_item_v2, "layout", "ttlive_view_end_live_item_v2"), (ViewGroup) null, "com.byted.broadcast.lite");
        int screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            kotlin.jvm.internal.l.a();
        }
        int dip2Px = (int) UIUtils.dip2Px(context, this.a);
        float f2 = screenWidth;
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            kotlin.jvm.internal.l.a();
        }
        float f3 = 2;
        int dip2Px2 = (int) (((f2 - UIUtils.dip2Px(context2, this.c * f3)) - dip2Px) / f3);
        int i2 = (int) (dip2Px2 * 1.17d);
        kotlin.jvm.internal.l.b(inflate, "view");
        inflate.setTag(Integer.valueOf(i));
        LiveCoverOptView liveCoverOptView = (LiveCoverOptView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.live_cover_opt_view, "id", "live_cover_opt_view")), LiveCoverOptView.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.live_tag, "id", "live_tag")), TextView.class, "com.byted.broadcast.lite");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cover, "id", "cover")), HSImageView.class, "com.byted.broadcast.lite");
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.end_recommend_live_title, "id", "end_recommend_live_title")), TextView.class, "com.byted.broadcast.lite");
        if (room.getOwner() != null) {
            User owner = room.getOwner();
            kotlin.jvm.internal.l.b(owner, "room.owner");
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(owner.getNickName(), CharSequence.class, "com.byted.broadcast.lite"))) {
                User owner2 = room.getOwner();
                kotlin.jvm.internal.l.b(owner2, "room.owner");
                UIUtils.setText(textView2, (CharSequence) ZeusTransformUtils.preCheckCast(owner2.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        ImageModel cover = room.cover();
        if (cover != null) {
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, cover);
        }
        kotlin.jvm.internal.l.b(liveCoverOptView, "liveCoverOptView");
        liveCoverOptView.setVisibility(0);
        kotlin.jvm.internal.l.b(textView2, "liveTitle");
        textView2.setVisibility(8);
        kotlin.jvm.internal.l.b(textView, "liveTag");
        textView.setVisibility(8);
        liveCoverOptView.a(room);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dip2Px2, i2);
        if (i % 2 == 0) {
            layoutParams.rightMargin = dip2Px;
        }
        inflate.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        inflate.setOnClickListener(this.n);
        return inflate;
    }

    static /* synthetic */ void a(LiveEndRecommendWidget liveEndRecommendWidget, ViewGroup viewGroup, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i = liveEndRecommendWidget.d;
        }
        int i6 = i;
        if ((i5 & 4) != 0) {
            i2 = liveEndRecommendWidget.d;
        }
        int i7 = i2;
        if ((i5 & 8) != 0) {
            i3 = liveEndRecommendWidget.d;
        }
        int i8 = i3;
        if ((i5 & 16) != 0) {
            i4 = liveEndRecommendWidget.d;
        }
        liveEndRecommendWidget.a(viewGroup, i6, i7, i8, i4);
    }

    private final void a(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (!ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            layoutParams = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        if (marginLayoutParams != null) {
            if (i != this.d) {
                marginLayoutParams.topMargin = i;
            }
            if (i2 != this.d) {
                marginLayoutParams.bottomMargin = i2;
            }
            if (i3 != this.d) {
                marginLayoutParams.leftMargin = i3;
            }
            if (i4 != this.d) {
                marginLayoutParams.rightMargin = i4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Room room) {
        int userCount;
        if (room == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "click");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_id", room.getOwnerUserId());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_id", room.getRequestId());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from_merge", "live_end");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_method", "live_cover");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("content_tag", room.contentTag);
            if (!room.isMediaRoom() || room.getStats() == null) {
                userCount = room.getUserCount();
            } else {
                RoomStats stats = room.getStats();
                kotlin.jvm.internal.l.b(stats, "room.stats");
                userCount = stats.getTotalUser();
            }
            jSONObject.put("user_count", userCount);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (room.contentLabel != null) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            ImageModel imageModel = room.contentLabel;
            kotlin.jvm.internal.l.b(imageModel, "room.contentLabel");
            map.put("main_info", String.valueOf(imageModel.getImageType()));
        }
        if (room.operationLabel != null) {
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            ImageModel imageModel2 = room.operationLabel;
            kotlin.jvm.internal.l.b(imageModel2, "room.operationLabel");
            map2.put("sub_info", String.valueOf(imageModel2.getImageType()));
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("basic_info", jSONObject.toString());
        com.bytedance.android.livesdk.u.h.a().a("live_cover_info", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Room room, int i) {
        if (room == null) {
            return;
        }
        String str = kotlin.jvm.internal.l.a(this.l, true) ? "anchor_live_ending" : "live_end";
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_belong", "live_view");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "click");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from", "live_detail");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_id", room.getOwnerUserId());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_id", room.getRequestId());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", room.isLiveTypeAudio() ? "voice_live" : "video_live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from_merge", "live_end");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_method", "live_cover");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("order", String.valueOf(i + 1));
        hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(ar.a.a(room), Map.class, "com.byted.broadcast.lite"));
        i a2 = com.bytedance.android.livesdk.u.h.a().a(s.class);
        String a3 = l.-CC.a("enter_from_merge", a2);
        String a4 = l.-CC.a("enter_method", a2);
        if (kotlin.jvm.internal.l.a("live_merge", a3)) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("first_request_page", "live_merge");
        } else if (kotlin.jvm.internal.l.a("homepage_hot", a3) && kotlin.jvm.internal.l.a("video_head", a4)) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("first_request_page", "feed_video_head");
        } else if (kotlin.jvm.internal.l.a("homepage_hot", a3) && kotlin.jvm.internal.l.a("live_cell", a4)) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("first_request_page", "feed_live_cell");
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("from_room_id", l.-CC.a("from_room_id", a2));
        if (room.getLinkMicInfo() == null) {
            com.bytedance.android.livesdk.u.h.a().a("livesdk_live_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{p.class, new s()});
        } else {
            ((y) ZeusTransformUtils.preCheckCast(Observable.just(room.getLinkMicInfo()).map((Function) ZeusTransformUtils.preCheckCast(a.a, Function.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new b(hashMap), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"));
        }
    }
}
