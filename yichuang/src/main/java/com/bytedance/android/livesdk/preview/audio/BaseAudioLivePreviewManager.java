package com.bytedance.android.livesdk.preview.audio;

import android.view.View;
import com.bytedance.android.live.core.setting.n;
import com.bytedance.android.live.liveinteract.plantform.model.i;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.z;

/* compiled from: BaseAudioLivePreviewManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0016\u0018\u0000 (2\u00020\u0001:\u0001(B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0016H\u0004J\u0012\u0010$\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010&\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010\u0003H\u0016J\u0018\u0010'\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0016H\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u000f\u001a\u00020\u00108DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0015\u001a\n \u0017*\u0004\u0018\u00010\u00160\u0016X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R#\u0010\u001a\u001a\n \u0017*\u0004\u0018\u00010\u001b0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001c\u0010\u001d¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdk/preview/audio/BaseAudioLivePreviewManager;", "Landroid/view/View$OnAttachStateChangeListener;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "getDisposable", "()Lio/reactivex/disposables/Disposable;", "setDisposable", "(Lio/reactivex/disposables/Disposable;)V", "isFetching", "", "getItemView", "()Landroid/view/View;", "mAdapter", "Lcom/bytedance/android/livesdk/preview/audio/LinkAudioGuestAdapter;", "getMAdapter", "()Lcom/bytedance/android/livesdk/preview/audio/LinkAudioGuestAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "mAnimationUrl", "", "kotlin.jvm.PlatformType", "getMAnimationUrl", "()Ljava/lang/String;", "mLinkApi", "Lcom/bytedance/android/livesdk/preview/audio/LiveAudioLinkApi;", "getMLinkApi", "()Lcom/bytedance/android/livesdk/preview/audio/LiveAudioLinkApi;", "mLinkApi$delegate", "fetchLinkMicInfo", "", "roomId", "", "idStr", "onViewAttachedToWindow", "v", "onViewDetachedFromWindow", "showGuestList", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.preview.audio.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BaseAudioLivePreviewManager implements View.OnAttachStateChangeListener {
    public static final a b = new a(null);
    private final String a;
    private Disposable c;
    private boolean d;
    private final g e;
    private final g f;
    private final View g;

    private final LiveAudioLinkApi a() {
        return (LiveAudioLinkApi) ZeusTransformUtils.preCheckCast(this.e.a(), LiveAudioLinkApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final LinkAudioGuestAdapter e() {
        return (LinkAudioGuestAdapter) ZeusTransformUtils.preCheckCast(this.f.a(), LinkAudioGuestAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseAudioLivePreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.audio.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<i>> {
        final /* synthetic */ long b;

        b(long j) {
            this.b = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<i> dVar) {
            BaseAudioLivePreviewManager.this.d = false;
            i iVar = (i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iVar != null) {
                BaseAudioLivePreviewManager.this.e().a(iVar.a);
                AudioLinkInfoCache.a.a(this.b, iVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseAudioLivePreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.audio.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            BaseAudioLivePreviewManager.this.d = false;
            th.printStackTrace();
        }
    }

    public BaseAudioLivePreviewManager(View view) {
        l.d(view, "itemView");
        this.g = view;
        this.a = (String) ZeusTransformUtils.preCheckCast(n.a("key_ttlive_sdk_setting", "live_audio_live_webp", (Type) ZeusTransformUtils.preCheckCast(z.a.getClass(), Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "https://p3-webcast.douyinpic.com/img/webcast/audio_bg_default_normal_avatar.webp~tplv-obj.image"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = h.a((Function0) ZeusTransformUtils.preCheckCast(e.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.f = h.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        view.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(this, View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: f, reason: from getter */
    public final View getG() {
        return this.g;
    }

    /* compiled from: BaseAudioLivePreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/preview/audio/BaseAudioLivePreviewManager$Companion;", "", "()V", "LIVE_AUDIO_ANIMATION_URL", "", "LIVE_AUDIO_ANIMATION_URL_V2", "PAGE_TYPE_FOLLOW_FEED", "", "PAGE_TYPE_NEARBY", "PAGE_TYPE_RECOMMEND_FEED", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.audio.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* renamed from: d, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* compiled from: BaseAudioLivePreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/preview/audio/LiveAudioLinkApi;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.audio.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e extends m implements Function0<LiveAudioLinkApi> {
        public static final e a = new e();

        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveAudioLinkApi invoke() {
            return (LiveAudioLinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LiveAudioLinkApi.class), LiveAudioLinkApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: BaseAudioLivePreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/preview/audio/LinkAudioGuestAdapter;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.audio.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d extends m implements Function0<LinkAudioGuestAdapter> {
        public static final d a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinkAudioGuestAdapter invoke() {
            return new LinkAudioGuestAdapter();
        }
    }

    public final void a(long j, String str) {
        l.d(str, "idStr");
        i a2 = AudioLinkInfoCache.a.a(j);
        if (a2 != null && Lists.notEmpty(a2.a)) {
            e().a(a2.a);
        } else {
            b(j, str);
        }
    }

    public final void b(long j, String str) {
        long j2;
        l.d(str, "idStr");
        if (this.d) {
            return;
        }
        try {
            j2 = Long.parseLong(str);
        } catch (Exception unused) {
            j2 = 0;
        }
        if (j2 <= 0 || j <= 0) {
            return;
        }
        this.d = true;
        this.c = a().getList(j, str, 2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(j), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = false;
    }
}
