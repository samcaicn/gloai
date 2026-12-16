package com.bytedance.android.live.liveinteract.pk.utils;

import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.i;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.g.a.w;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PkRivalsPreLoadUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/utils/PkRivalsPreLoadUtils;", "", "()V", "clickPkTimeStamp", "", "getClickPkTimeStamp", "()J", "setClickPkTimeStamp", "(J)V", "disposable", "Lio/reactivex/disposables/Disposable;", "listener", "Lcom/bytedance/android/live/liveinteract/pk/utils/PkPreLoadListener;", "dispose", "", "onPkClick", "setListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.pk.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkRivalsPreLoadUtils {
    public static final PkRivalsPreLoadUtils a = new PkRivalsPreLoadUtils();
    private static long b;
    private static Disposable c;
    private static PkPreLoadListener d;

    /* compiled from: PkRivalsPreLoadUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/interact/model/RivalRankRecommendResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<d<w>> {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
        }

        public final void a(d<w> dVar) {
            w wVar;
            if (dVar == null || (wVar = (w) ZeusTransformUtils.preCheckCast(dVar.data, w.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            PkPreLoadListener a2 = PkRivalsPreLoadUtils.a(PkRivalsPreLoadUtils.a);
            if (a2 != null) {
                a2.onPreLoadSuccess(wVar);
            }
            PkRivalsPreLoadUtils.a.a(0L);
        }
    }

    /* compiled from: PkRivalsPreLoadUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.c.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            PkRivalsPreLoadUtils.a.a(0L);
        }
    }

    private PkRivalsPreLoadUtils() {
    }

    public static final /* synthetic */ PkPreLoadListener a(PkRivalsPreLoadUtils pkRivalsPreLoadUtils) {
        return d;
    }

    public final long a() {
        return b;
    }

    public final void a(long j) {
        b = j;
    }

    public final void b() {
        b = System.currentTimeMillis();
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_PK_PANEL_PRELOAD_ENABLE;
        l.b(settingKey, "LiveSettingKeys.LIVE_PK_PANEL_PRELOAD_ENABLE");
        if (((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            Disposable disposable = c;
            if (disposable != null) {
                disposable.dispose();
            }
            c = ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).searchRankRecommendRivals(1, "", c.h().ar.a(System.currentTimeMillis(), false), i.a.a.ordinal()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(a.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(PkPreLoadListener pkPreLoadListener) {
        PkPreLoadListener pkPreLoadListener2 = (PkPreLoadListener) ZeusTransformUtils.wrapperContextForParams(pkPreLoadListener, PkPreLoadListener.class, "com.byted.broadcast.lite");
        l.d(pkPreLoadListener2, "listener");
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_PK_PANEL_PRELOAD_ENABLE;
        l.b(settingKey, "LiveSettingKeys.LIVE_PK_PANEL_PRELOAD_ENABLE");
        if (((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            d = pkPreLoadListener2;
        }
    }

    public final void c() {
        d = (PkPreLoadListener) ZeusTransformUtils.preCheckCast((Object) null, PkPreLoadListener.class, "com.byted.broadcast.lite");
        Disposable disposable = c;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
