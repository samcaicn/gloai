package com.bytedance.android.live.liveinteract.voicechat.match;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.voicechat.api.ChatApi;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveFastMatchConfig;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.w;
import org.json.JSONArray;

/* compiled from: ChatMatchViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0004\n\u0002\u0010\u000b\n\u0002\\ChatMatchLogger\\ChatMatchLogger\n\u0002\u0010\t\n\u0002\\ChatMatchLogger\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\n\n\u0002\u0010\\ChatMatchLogger\n\u0002\\ChatMatchLogger\u0006\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\t\n\u0002\u0010\u0002\n\u0002\\ChatMatchLogger\u0011\u0018\u0000 H2\u00020\u0001:\u0001HB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J*\u00107\u001a\u0002082\u0006\u0010+\u001a\u00020\u000b2\\ChatMatchLogger\\ChatMatchLogger\u0002\u0010&\u001a\u00020'2\\ChatMatchLogger\\ChatMatchLogger\u0002\u00109\u001a\u00020'2\u0006\u0010:\u001a\u00020'J\u0006\u0010;\u001a\u000208J \u0010<\u001a\u0002082\u0006\u0010-\u001a\u00020.2\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'H\u0002J\\ChatMatchLogger\u0010=\u001a\u00020\u000bH\u0002J\u0006\u0010>\u001a\u000208J\u0006\u0010?\u001a\u000208J\u001a\u0010+\u001a\u0002082\\ChatMatchLogger\u0010-\u001a\u0004\u0018\u00010.2\\ChatMatchLogger\\ChatMatchLogger\u0002\u0010&\u001a\u00020'J\u0006\u0010@\u001a\u000208J\u0010\u0010A\u001a\u0002082\\ChatMatchLogger\\ChatMatchLogger\u0002\u0010\n\u001a\u00020\u000bJ\u0006\u0010B\u001a\u000208J&\u0010C\u001a\u0002082\\ChatMatchLogger\u0010-\u001a\u0004\u0018\u00010.2\\ChatMatchLogger\\ChatMatchLogger\u0002\u0010+\u001a\u00020\u000b2\\ChatMatchLogger\\ChatMatchLogger\u0002\u0010&\u001a\u00020'H\u0007J\u0010\u0010D\u001a\u0002082\u0006\u0010E\u001a\u00020\u001cH\u0002J\u0006\u0010F\u001a\u000208J\u0006\u0010G\u001a\u000208R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\\ChatMatchLogger\n\u0000\u001a\u0004\\ChatMatchLogger\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\ChatMatchLogger\f\u0010\r\"\u0004\\ChatMatchLogger\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\ChatMatchLogger\u0011\u0010\r\"\u0004\\ChatMatchLogger\u0012\u0010\u000fR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\ChatMatchLogger\u0016\u0010\r\"\u0004\\ChatMatchLogger\u0017\u0010\u000fR\u000e\u0010\u0018\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\\ChatMatchLogger\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\\ChatMatchLogger\n\u0000\u001a\u0004\\ChatMatchLogger\u001d\u0010\u001eR \u0010\u001f\u001a\\ChatMatchLogger\u0012\u0004\u0012\u00020\u000b0\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\ChatMatchLogger \u0010\u001e\"\u0004\\ChatMatchLogger!\u0010\"R \u0010#\u001a\\ChatMatchLogger\u0012\u0004\u0012\u00020\u000b0\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\ChatMatchLogger$\u0010\u001e\"\u0004\\ChatMatchLogger%\u0010\"R\u0017\u0010&\u001a\\ChatMatchLogger\u0012\u0004\u0012\u00020'0\u001b¢\u0006\\ChatMatchLogger\n\u0000\u001a\u0004\\ChatMatchLogger(\u0010\u001eR\u0017\u0010)\u001a\\ChatMatchLogger\u0012\u0004\u0012\u00020\u000b0\u001b¢\u0006\\ChatMatchLogger\n\u0000\u001a\u0004\\ChatMatchLogger*\u0010\u001eR\u0017\u0010+\u001a\\ChatMatchLogger\u0012\u0004\u0012\u00020\u000b0\u001b¢\u0006\\ChatMatchLogger\n\u0000\u001a\u0004\\ChatMatchLogger,\u0010\u001eR\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\u00020\u0014X\u0086D¢\u0006\\ChatMatchLogger\n\u0000\u001a\u0004\b1\u00102R \u00103\u001a\\ChatMatchLogger\u0012\u0004\u0012\u00020'0\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001e\"\u0004\b5\u0010\"R\u0010\u00106\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchViewModel;", "Lcom/bytedance/live/datacontext/DataContext;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "autoDismissDisposable", "Lio/reactivex/disposables/Disposable;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "fastMatchDisposable", "fromApplyReason", "", "getFromApplyReason", "()Z", "setFromApplyReason", "(Z)V", "hasAutoApply", "getHasAutoApply", "setHasAutoApply", "interval", "", "intervalDisposable", "isAnchor", "setAnchor", "isFirst", "loadShakeSettingDisposable", "matchData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/bytedance/android/live/liveinteract/voicechat/match/model/FastMatchData;", "getMatchData", "()Landroid/arch/lifecycle/MutableLiveData;", "matchDialogState", "getMatchDialogState", "setMatchDialogState", "(Landroid/arch/lifecycle/MutableLiveData;)V", "matchError", "getMatchError", "setMatchError", "matchType", "", "getMatchType", "matchingState", "getMatchingState", "rematch", "getRematch", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "startMatchTime", "waitTime", "getWaitTime", "()J", "waitingCount", "getWaitingCount", "setWaitingCount", "waitingDisposable", "cityMatch", "", "scene", "cityCode", "dismissMatchDialog", "fastMatch", "isCityMatchMode", "loadShakeSetting", "release", "reset", "showMatchDialog", "startAutoDismissCount", "startMatch", "startWait", "fastMatchData", "stopAutoDismissCount", "stopMatch", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ChatMatchViewModel extends com.bytedance.live.datacontext.DataContext {
    public static final a a = new a(null);
    private final MutableLiveData<com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a> ChatMatchLogger;
    private final MutableLiveData<Boolean> c;
    private MutableLiveData<Boolean> d;
    private MutableLiveData<Integer> e;
    private final MutableLiveData<Boolean> f;
    private final MutableLiveData<Integer> g;
    private MutableLiveData<Boolean> h;
    private Room i;
    private boolean j;
    private boolean k;
    private final long l;
    private final long m;
    private boolean n;
    private long o;
    private Disposable p;
    private Disposable q;
    private Disposable r;
    private Disposable s;
    private Disposable t;
    private boolean u;
    private final com.bytedance.ies.sdk.widgets.a v;

    public final boolean s() {
        return false;
    }

    /* compiled from: ChatMatchViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/voicechat/match/model/FastMatchData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c$ChatMatchLogger */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ChatMatchLogger<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a>> {
        final /* synthetic */ int ChatMatchLogger;
        final /* synthetic */ boolean c;

        ChatMatchLogger(int i, boolean z) {
            this.ChatMatchLogger = i;
            this.c = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a> dVar) {
            com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar;
            if (ChatMatchViewModel.this.n) {
                ChatMatchLogger.a.a(null, ChatMatchLogger.a.a(Integer.valueOf(this.ChatMatchLogger), Boolean.valueOf(this.c)).a(), true);
                ChatMatchViewModel.this.n = false;
            }
            if (dVar != null && (aVar = (com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a.class, "com.byted.broadcast.lite")) != null) {
                if (aVar.a) {
                    au.a(aVar.d);
                    ChatMatchViewModel.this.p();
                } else if (aVar.c > 0 && aVar.ChatMatchLogger != null) {
                    ChatMatchViewModel.this.p();
                    ChatMatchViewModel.this.a().setValue(aVar);
                    ChatMatchViewModel.a(ChatMatchViewModel.this, false, 1, (Object) null);
                    ChatMatchViewModel.this.a(aVar);
                    ChatMatchLogger.a.a(null, ChatMatchLogger.a.a(Integer.valueOf(this.ChatMatchLogger), Boolean.valueOf(this.c)).a(), System.currentTimeMillis() - ChatMatchViewModel.this.o, true);
                }
            }
            ChatMatchViewModel.this.g().setValue(false);
        }
    }

    /* compiled from: ChatMatchViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            ChatMatchViewModel.this.g().setValue(true);
        }
    }

    /* compiled from: ChatMatchViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/voicechat/match/model/FastMatchData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a>> {
        final /* synthetic */ Room ChatMatchLogger;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;

        d(Room room, int i, boolean z) {
            this.ChatMatchLogger = room;
            this.c = i;
            this.d = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a> dVar) {
            com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar;
            if (ChatMatchViewModel.this.n) {
                ChatMatchLogger.a.a(ChatMatchLogger.a, this.ChatMatchLogger, ChatMatchLogger.a.a(Integer.valueOf(this.c), Boolean.valueOf(this.d)).a(), false, 4, null);
                ChatMatchViewModel.this.n = false;
            }
            if (dVar == null || (aVar = (com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            if (aVar.a) {
                au.a(aVar.d);
                ChatMatchViewModel.this.p();
            } else {
                if (aVar.c <= 0 || aVar.ChatMatchLogger == null) {
                    return;
                }
                ChatMatchViewModel.this.p();
                ChatMatchViewModel.this.a().setValue(aVar);
                ChatMatchViewModel.a(ChatMatchViewModel.this, false, 1, (Object) null);
                ChatMatchViewModel.this.a(aVar);
                ChatMatchLogger.a.a(this.ChatMatchLogger, ChatMatchLogger.a.a(Integer.valueOf(this.c), Boolean.valueOf(this.d)).a(), System.currentTimeMillis() - ChatMatchViewModel.this.o, (r12 & 8) != 0 ? false : false);
            }
        }
    }

    /* compiled from: ChatMatchViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        public static final e a = new e();

        e() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMatchViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/LinkmicAudienceSettingResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<com.bytedance.android.live.network.response.d<LinkmicAudienceSettingResponse>> {
        public static final f a = new f();

        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<LinkmicAudienceSettingResponse> dVar) {
            List<LinkmicAudienceSetting> a2;
            Integer a3;
            LinkmicAudienceSettingResponse linkmicAudienceSettingResponse = (LinkmicAudienceSettingResponse) ZeusTransformUtils.preCheckCast(dVar.data, LinkmicAudienceSettingResponse.class, "com.byted.broadcast.lite");
            if (linkmicAudienceSettingResponse == null || (a2 = linkmicAudienceSettingResponse.a()) == null) {
                return;
            }
            Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                LinkmicAudienceSetting linkmicAudienceSetting = (LinkmicAudienceSetting) ZeusTransformUtils.preCheckCast(it.next(), LinkmicAudienceSetting.class, "com.byted.broadcast.lite");
                Integer a4 = linkmicAudienceSetting.getA();
                if (a4 != null && a4.intValue() == 3) {
                    com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.ChatMatchLogger.gs;
                    kotlin.jvm.internal.l.ChatMatchLogger(cVar, "LivePluginProperties.ENABLE_SHAKE_FAST_MATCH");
                    LinkmicAudienceSetting.ChatMatchLogger ChatMatchLogger = linkmicAudienceSetting.getB();
                    cVar.setValue(Boolean.valueOf(((ChatMatchLogger == null || (a3 = ChatMatchLogger.getA()) == null) ? LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal() : a3.intValue()) == LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal()));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMatchViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Throwable> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMatchViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\\ChatMatchLogger\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\\ChatMatchLogger\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<Long> {
        final /* synthetic */ w.ChatMatchLogger ChatMatchLogger;

        h(w.ChatMatchLogger bVar) {
            this.ChatMatchLogger = bVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            w.ChatMatchLogger bVar = this.ChatMatchLogger;
            bVar.a--;
            if (this.ChatMatchLogger.a == 0) {
                Disposable disposable = ChatMatchViewModel.this.s;
                if (disposable != null) {
                    disposable.dispose();
                }
                ChatMatchViewModel.this.l();
            }
        }
    }

    /* compiled from: ChatMatchViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\\ChatMatchLogger\u0003\n\u0002\\ChatMatchLogger\u0003\n\u0002\\ChatMatchLogger\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\\ChatMatchLogger\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "aLong", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V", "com/bytedance/android/live/liveinteract/voicechat/match/ChatMatchViewModel$startMatch$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Consumer<Long> {
        final /* synthetic */ Room a;
        final /* synthetic */ ChatMatchViewModel ChatMatchLogger;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;

        i(Room room, ChatMatchViewModel chatMatchViewModel, int i, boolean z) {
            this.a = room;
            this.ChatMatchLogger = chatMatchViewModel;
            this.c = i;
            this.d = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            int i;
            long longValue = l.longValue();
            SettingKey<Long> settingKey = LiveConfigSettingKeys.LINK_CHAT_MATCH_COUNT;
            kotlin.jvm.internal.l.ChatMatchLogger(settingKey, "LiveConfigSettingKeys.LINK_CHAT_MATCH_COUNT");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.ChatMatchLogger(value, "LiveConfigSettingKeys.LINK_CHAT_MATCH_COUNT.value");
            if (longValue < ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).longValue()) {
                if (!this.ChatMatchLogger.s()) {
                    this.ChatMatchLogger.ChatMatchLogger(this.a, this.d, this.c);
                    return;
                }
                IHostContext appContext = TTLiveSDK.hostService().appContext();
                kotlin.jvm.internal.l.ChatMatchLogger(appContext, "TTLiveSDK.hostService().appContext()");
                String nearbyCityCode = appContext.getNearbyCityCode();
                ChatMatchViewModel chatMatchViewModel = this.ChatMatchLogger;
                boolean z = this.d;
                int i2 = this.c;
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(nearbyCityCode, CharSequence.class, "com.byted.broadcast.lite"))) {
                    i = 0;
                } else {
                    kotlin.jvm.internal.l.ChatMatchLogger(nearbyCityCode, "cityCode");
                    i = Integer.parseInt(nearbyCityCode);
                }
                chatMatchViewModel.a(z, i2, 1, i);
                return;
            }
            new ChatMatchLogger(this.a).ChatMatchLogger(ChatMatchLogger.a.a(Integer.valueOf(this.c), Boolean.valueOf(this.d)).a(), "over_time", this.ChatMatchLogger.s());
            this.ChatMatchLogger.p();
        }
    }

    /* compiled from: ChatMatchViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Consumer<Throwable> {
        public static final j a = new j();

        j() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ChatMatchViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\\ChatMatchLogger\u0003"}, d2 = {"<anonymous>", "", "aLong", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T, R> implements Function<T, R> {
        k() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return Long.valueOf(a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue()));
        }

        public final long a(long j) {
            return ChatMatchViewModel.this.getM() - j;
        }
    }

    /* compiled from: ChatMatchViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\\ChatMatchLogger\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\\ChatMatchLogger\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l<T> implements Consumer<Long> {
        l() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            ChatMatchViewModel.this.d().setValue(Integer.valueOf((int) l.longValue()));
            if (l.longValue() <= 0) {
                Disposable disposable = ChatMatchViewModel.this.q;
                if (disposable != null) {
                    disposable.dispose();
                }
                com.bytedance.android.live.core.ChatMatchLogger.a.c("ChatMatchViewModel", "auto jump.");
            }
        }
    }

    public ChatMatchViewModel(com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        this.v = aVar;
        this.ChatMatchLogger = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(false);
        this.c = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(false);
        this.d = mutableLiveData2;
        this.e = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(false);
        this.f = mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4 = new MutableLiveData<>();
        mutableLiveData4.setValue(0);
        this.g = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        mutableLiveData5.setValue(false);
        this.h = mutableLiveData5;
        this.l = 3L;
        this.m = 3L;
        this.n = true;
    }

    public final MutableLiveData<com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a> a() {
        return this.ChatMatchLogger;
    }

    public final MutableLiveData<Boolean> ChatMatchLogger() {
        return this.c;
    }

    public final MutableLiveData<Boolean> c() {
        return this.d;
    }

    public final MutableLiveData<Integer> d() {
        return this.e;
    }

    public final MutableLiveData<Boolean> e() {
        return this.f;
    }

    public final MutableLiveData<Integer> f() {
        return this.g;
    }

    public final MutableLiveData<Boolean> g() {
        return this.h;
    }

    public final void a(boolean z) {
        this.j = z;
    }

    /* renamed from: h */
    public final boolean getJ() {
        return this.j;
    }

    /* renamed from: i */
    public final boolean getK() {
        return this.k;
    }

    /* renamed from: j */
    public final long getM() {
        return this.m;
    }

    public final void ChatMatchLogger(boolean z) {
        this.u = z;
    }

    /* renamed from: k */
    public final boolean getU() {
        return this.u;
    }

    /* compiled from: ChatMatchViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\\ChatMatchLogger\u0002\n\u0002\u0010\u000e\n\u0002\\ChatMatchLogger\u0002\\ChatMatchLogger\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\\ChatMatchLogger\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchViewModel$Companion;", "", "()V", "ENTER_METHOD_MATCH", "", "ENTER_METHOD_SHAKE", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public static /* synthetic */ void a(ChatMatchViewModel chatMatchViewModel, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        chatMatchViewModel.c(z);
    }

    public final void c(boolean z) {
        this.k = z;
        this.d.setValue(true);
    }

    public final void l() {
        this.d.setValue(false);
    }

    public final void m() {
        this.t = ((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.ChatMatchLogger.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).getAudienceSettings(new JSONArray().toString()).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(glide.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    public static /* synthetic */ void a(ChatMatchViewModel chatMatchViewModel, Room room, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        chatMatchViewModel.a(room, i2);
    }

    public final void a(Room room, int i2) {
        q();
        a(room, true, i2);
    }

    public static /* synthetic */ void a(ChatMatchViewModel chatMatchViewModel, Room room, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        chatMatchViewModel.a(room, z, i2);
    }

    public final void a(Room room, boolean z, int i2) {
        this.i = room;
        this.f.setValue(Boolean.valueOf(z));
        this.g.setValue(Integer.valueOf(i2));
        if (room != null) {
            this.c.setValue(true);
            Disposable disposable = this.r;
            if (disposable != null) {
                disposable.dispose();
            }
            this.n = true;
            this.o = System.currentTimeMillis();
            this.r = com.bytedance.android.livesdk.utils.c.ChatMatchLogger.a(1L, this.l, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new i(room, this, i2, z), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(j.a, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    public final void ChatMatchLogger(Room room, boolean z, int i2) {
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        this.p = ((ChatApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.ChatMatchLogger.a().a(ChatApi.class), ChatApi.class, "com.byted.broadcast.lite")).fastMatch(room.getId(), room.getOwnerUserId(), this.n, z, i2).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(room, i2, z), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void a(boolean z, int i2, int i3, int i4) {
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        this.p = ((ChatApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.ChatMatchLogger.a().a(ChatApi.class), ChatApi.class, "com.byted.broadcast.lite")).cityFastMatch(0L, "", this.n, z, i2, i3, i4).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new ChatMatchLogger(i2, z), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void a(com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar) {
        long j2 = this.m;
        this.e.setValue(Integer.valueOf((int) j2));
        if (this.u) {
            return;
        }
        this.q = com.bytedance.android.livesdk.utils.c.ChatMatchLogger.a(0L, 1L, TimeUnit.SECONDS).take(j2 + 1).map((Function) ZeusTransformUtils.preCheckCast(new k(), Function.class, "com.byted.broadcast.lite")).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new l(), Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void n() {
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
        w.ChatMatchLogger bVar = new w.ChatMatchLogger();
        SettingKey<LiveFastMatchConfig> settingKey = LiveSettingKeys.LIVE_FAST_MATCH_SETTINGS;
        kotlin.jvm.internal.l.ChatMatchLogger(settingKey, "LiveSettingKeys.LIVE_FAST_MATCH_SETTINGS");
        bVar.a = ((LiveFastMatchConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveFastMatchConfig.class, "com.byted.broadcast.lite")).getA();
        if (bVar.a <= 0) {
            return;
        }
        this.s = com.bytedance.android.livesdk.utils.c.ChatMatchLogger.a(1L, 1L, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new h(bVar), Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void o() {
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void p() {
        this.c.setValue(false);
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.p;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void q() {
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.r;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.p;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        Disposable disposable4 = this.t;
        if (disposable4 != null) {
            disposable4.dispose();
        }
        r();
    }

    public final void r() {
        this.ChatMatchLogger.setValue((Object) null);
        this.e.setValue((Object) null);
        this.c.setValue(false);
    }
}
