package com.bytedance.android.livesdk.preview.audio;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.n;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdkapi.degrade.IDegradeManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.lighten.a.k;
import com.bytedance.lighten.a.p;
import com.bytedance.lighten.loader.SmartImageView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: AudioLivePreviewManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0011\u0018\u0000 G2\u00020\u0001:\u0001GB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u0011J\b\u0010&\u001a\u00020#H\u0002J\b\u0010'\u001a\u00020#H\u0002J\u000e\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020\u0011H\u0002J\b\u0010,\u001a\u00020\u0011H\u0002J\u0010\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020\u0011H\u0002J\u0006\u0010/\u001a\u00020#J\u0018\u00100\u001a\u00020#2\u0006\u00101\u001a\u00020*2\u0006\u0010.\u001a\u00020\u0011H\u0002J\u0006\u00102\u001a\u00020#J%\u00103\u001a\u00020#2\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020 \u0018\u0001052\b\u00106\u001a\u0004\u0018\u000107¢\u0006\u0002\u00108J\u0012\u00109\u001a\u00020#2\b\u0010:\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010;\u001a\u00020#2\b\u0010:\u001a\u0004\u0018\u00010\u0003H\u0016J\u000e\u0010<\u001a\u00020#2\u0006\u0010=\u001a\u00020 J\b\u0010>\u001a\u00020#H\u0002J\b\u0010?\u001a\u00020#H\u0002J\b\u0010@\u001a\u00020#H\u0002J\b\u0010A\u001a\u00020#H\u0002J\b\u0010B\u001a\u00020#H\u0002J\b\u0010C\u001a\u00020#H\u0002J\u0006\u0010D\u001a\u00020#J\u0006\u0010E\u001a\u00020#J,\u0010F\u001a\u00020#2\"\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00110\u001fj\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0011`!H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00110\u001fj\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0011`!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/bytedance/android/livesdk/preview/audio/AudioLivePreviewManager;", "Lcom/bytedance/android/livesdk/preview/audio/BaseAudioLivePreviewManager;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "mAnimBackground", "Lcom/bytedance/lighten/loader/SmartImageView;", "mAnimView", "mAudioGroup", "Landroid/view/ViewGroup;", "mAvatar", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mBackground", "mContainer", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mIsAnchorTalking", "", "mIsInAudioLiveModel", "mIsInLinkMicModel", "mIsLiveAlive", "mLinkMicAnimView", "mLinkMicAvatar", "mLinkMicGroup", "mLinkMicList", "Landroidx/recyclerview/widget/RecyclerView;", "mNickName", "Landroid/widget/TextView;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "talkStateMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "bind", "", "room", "isLiveAlive", "bindAudioLiveModel", "bindLinkMicModel", "changeStateByVersion", "version", "", "checkInAudioLive", "isLinkMic", "onAnchorTalkStateChanged", "isTalking", "onDestroy", "onGuestTalkStateChanged", "position", "onOnlineListChangeBySei", "onTalkStateUpdated", "ids", "", "talkStates", "", "([Ljava/lang/String;[Z)V", "onViewAttachedToWindow", "v", "onViewDetachedFromWindow", "parseSeiData", "sei", "setAnimBackground", "setAudioLiveModelTheme", "setBackground", "setDefaultAnimation", "setDefaultBackground", "setLinkMicModelTheme", "startAnimation", "stopAnimation", "updateTalkState", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.preview.audio.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AudioLivePreviewManager extends BaseAudioLivePreviewManager {
    public static final a a = new a(null);
    private Disposable c;
    private boolean d;
    private boolean e;
    private boolean f;
    private HashMap<String, Boolean> g;
    private final ViewGroup h;
    private final HSImageView i;
    private final SmartImageView j;
    private final SmartImageView k;
    private final SmartImageView l;
    private final ViewGroup m;
    private final ViewGroup n;
    private final SmartImageView o;
    private final TextView p;
    private final SmartImageView q;
    private final RecyclerView r;
    private Room s;
    private boolean t;

    /* compiled from: AudioLivePreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "s", "", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.audio.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T, R> implements Function<T, R> {
        final /* synthetic */ String a;

        b(String str) {
            this.a = str;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final JSONObject a(String str) {
            return new JSONObject(this.a);
        }
    }

    /* compiled from: AudioLivePreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "jsonObject", "Lorg/json/JSONObject;", "test"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.audio.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c<T> implements Predicate<JSONObject> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final boolean a(JSONObject jSONObject) {
            l.d(jSONObject, "jsonObject");
            return TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Android", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Windows", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_IOS", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: AudioLivePreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.audio.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d<T> implements Consumer<JSONObject> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(JSONObject jSONObject) {
            if (AudioLivePreviewManager.this.f) {
                return;
            }
            AudioLivePreviewManager.this.l();
        }
    }

    /* compiled from: AudioLivePreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.audio.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e<T> implements Consumer<Throwable> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* compiled from: AudioLivePreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/preview/audio/AudioLivePreviewManager$Companion;", "", "()V", "LIVESDK_LIVE_THEME_PREVIEW_DURATION", "", "LIVESDK_LIVE_THEME_PREVIEW_SHOW", "SEI_VERSION_AUDIO_TALK", "", "TAG", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.audio.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioLivePreviewManager(View view) {
        super(view);
        l.d(view, "itemView");
        this.g = new HashMap<>();
        this.h = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audio_live_container, "id", "audio_live_container")), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audio_live_avatar, "id", "audio_live_avatar")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.j = (SmartImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audio_live_background, "id", "audio_live_background")), SmartImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.k = (SmartImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audio_live_anim_background, "id", "audio_live_anim_background")), SmartImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.l = (SmartImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audio_live_anim, "id", "audio_live_anim")), SmartImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.m = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audio_live_group, "id", "audio_live_group")), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.n = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.linkmic_live_group, "id", "linkmic_live_group")), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.o = (SmartImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.linkmic_live_avatar, "id", "linkmic_live_avatar")), SmartImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.p = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.linkmic_live_nickname, "id", "linkmic_live_nickname")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.q = (SmartImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.linkmic_live_anim, "id", "linkmic_live_anim")), SmartImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.r = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.linkmic_live_list, "id", "linkmic_live_list")), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(Room room, boolean z) {
        l.d(room, "room");
        this.s = room;
        this.t = z;
        if (!o()) {
            ViewGroup viewGroup = this.h;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            a();
            return;
        }
        ViewGroup viewGroup2 = this.h;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        g();
        i();
        ViewGroup viewGroup3 = this.m;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        ViewGroup viewGroup4 = this.n;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        }
        this.e = false;
        this.f = false;
    }

    private final void g() {
        ImageModel imageModel;
        Room room = this.s;
        List list = null;
        if ((room != null ? room.background : null) != null) {
            Room room2 = this.s;
            if (room2 != null && (imageModel = room2.background) != null) {
                list = imageModel.mUrls;
            }
            p.a(new com.bytedance.lighten.a.a_.a(list)).a(ContextCompat.getDrawable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getG().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audio_live_default_bg, "drawable", "ttlive_bg_audio_live_default_bg"))).a(true).a(Bitmap.Config.ARGB_8888).a((k) ZeusTransformUtils.preCheckCast(this.j, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
            return;
        }
        h();
    }

    private final void h() {
        String str = ((CharSequence) ZeusTransformUtils.preCheckCast("https://lf1-webcastcdn-tos.douyinstatic.com/obj/ttfe/ttlive/live_bg/live_audio_bg_o.png", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0 ? "https://lf1-webcastcdn-tos.douyinstatic.com/obj/ttfe/ttlive/live_bg/live_audio_bg_o.png" : null;
        if (str == null || this.j == null) {
            return;
        }
        p.a(str).a("AudioLivePreviewManager").a((k) ZeusTransformUtils.preCheckCast(this.j, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
    }

    private final void i() {
        SmartImageView smartImageView = this.k;
        if (smartImageView != null) {
            smartImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        SmartImageView smartImageView2 = this.k;
        if (smartImageView2 != null) {
            smartImageView2.setVisibility(8);
        }
    }

    private final void j() {
        User owner;
        User owner2;
        ViewGroup viewGroup = this.m;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.n;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        SmartImageView smartImageView = this.o;
        if (smartImageView != null) {
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(smartImageView, ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Room room = this.s;
            com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, (room == null || (owner2 = room.getOwner()) == null) ? null : owner2.getAvatarLarge());
        }
        TextView textView = this.p;
        if (textView != null) {
            Room room2 = this.s;
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast((room2 == null || (owner = room2.getOwner()) == null) ? null : owner.getRealNickName(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        RecyclerView recyclerView = this.r;
        if (recyclerView != null) {
            recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new GridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getG().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 4), RecyclerView.LayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        RecyclerView recyclerView2 = this.r;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(e(), RecyclerView.Adapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        Room room3 = this.s;
        if (room3 != null) {
            if ((room3 != null ? room3.getOwner() : null) != null) {
                Room room4 = this.s;
                if (room4 == null) {
                    l.a();
                }
                long id = room4.getId();
                Room room5 = this.s;
                if (room5 == null) {
                    l.a();
                }
                User owner3 = room5.getOwner();
                l.b(owner3, "mRoom!!.owner");
                String id2 = owner3.getId();
                l.b(id2, "mRoom!!.owner.id");
                a(id, id2);
            }
        }
        k();
        this.e = true;
        this.f = false;
    }

    private final void k() {
        SmartImageView smartImageView = this.q;
        ViewGroup.LayoutParams layoutParams = smartImageView != null ? smartImageView.getLayoutParams() : null;
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ConstraintLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        layoutParams2.width = ay.b(IDegradeManager.BUSINESS_BASIC_PULL);
        layoutParams2.height = ay.b(85);
        layoutParams2.topMargin = ay.b(RoomErrorKt.ERROR_CODE_MEDIA_ERROR);
        this.q.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        User owner;
        ViewGroup viewGroup = this.m;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.n;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        HSImageView hSImageView = this.i;
        if (hSImageView != null) {
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(hSImageView, ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Room room = this.s;
            com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, (room == null || (owner = room.getOwner()) == null) ? null : owner.getAvatarLarge());
        }
        m();
        this.f = true;
        this.e = false;
    }

    private final void m() {
        n();
    }

    private final void n() {
        if (this.l != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(getA(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            p.a(getA()).a("AudioLivePreviewManager").a(true).a(Bitmap.Config.ARGB_8888).a((k) ZeusTransformUtils.preCheckCast(this.l, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
        SmartImageView smartImageView = this.l;
        if (smartImageView != null) {
            smartImageView.setUserVisibleHint(true);
        }
        SmartImageView smartImageView2 = this.l;
        if (smartImageView2 != null) {
            smartImageView2.b();
        }
    }

    public final void a() {
        SmartImageView smartImageView = this.l;
        if (smartImageView != null) {
            smartImageView.setUserVisibleHint(false);
        }
        SmartImageView smartImageView2 = this.l;
        if (smartImageView2 != null) {
            smartImageView2.c();
        }
    }

    public final void b() {
        if (o()) {
            if (p()) {
                Room room = this.s;
                if (room != null) {
                    if ((room != null ? room.getOwner() : null) != null) {
                        Room room2 = this.s;
                        if (room2 == null) {
                            l.a();
                        }
                        long id = room2.getId();
                        Room room3 = this.s;
                        if (room3 == null) {
                            l.a();
                        }
                        User owner = room3.getOwner();
                        l.b(owner, "mRoom!!.owner");
                        String id2 = owner.getId();
                        l.b(id2, "mRoom!!.owner.id");
                        a(id, id2);
                        return;
                    }
                    return;
                }
                return;
            }
            SmartImageView smartImageView = this.l;
            if (smartImageView != null) {
                smartImageView.setUserVisibleHint(true);
            }
            SmartImageView smartImageView2 = this.l;
            if (smartImageView2 != null) {
                smartImageView2.b();
            }
        }
    }

    private final boolean o() {
        Room room = this.s;
        return room != null && room.isLiveTypeAudio() && this.t;
    }

    private final boolean p() {
        Room room;
        return o() && (room = this.s) != null && room.isWithLinkMic();
    }

    @Override // com.bytedance.android.livesdk.preview.audio.BaseAudioLivePreviewManager, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        super.onViewDetachedFromWindow(v);
        SmartImageView smartImageView = this.l;
        if (smartImageView != null) {
            smartImageView.setAttached(false);
        }
    }

    @Override // com.bytedance.android.livesdk.preview.audio.BaseAudioLivePreviewManager, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        super.onViewAttachedToWindow(v);
        SmartImageView smartImageView = this.l;
        if (smartImageView != null) {
            smartImageView.setAttached(true);
        }
    }

    public final void a(String[] strArr, boolean[] zArr) {
        if (strArr != null) {
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                if (zArr != null) {
                }
            }
        }
        a(this.g);
    }

    private final void a(HashMap<String, Boolean> hashMap) {
        boolean booleanValue;
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(hashMap.get(e().getB()), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bool != null && (!(booleanValue = bool.booleanValue()) || booleanValue != this.d)) {
            this.d = booleanValue;
            a(booleanValue);
        }
        List<com.bytedance.android.live.liveinteract.plantform.model.d> b2 = e().b();
        int size = ((Collection) ZeusTransformUtils.preCheckCast(b2, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).size();
        for (int i = 0; i < size; i++) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(b2.get(i), com.bytedance.android.live.liveinteract.plantform.model.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Boolean bool2 = (Boolean) ZeusTransformUtils.preCheckCast(hashMap.get(dVar.d()), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && bool2 != null && (!bool2.booleanValue() || (!l.a(bool2, Boolean.valueOf(dVar.b()))))) {
                dVar.x = bool2.booleanValue() ? 1 : 0;
                a(i, dVar.b());
            }
        }
    }

    private final void a(boolean z) {
        if (z) {
            com.facebook.drawee.b.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().b(Uri.parse((String) ZeusTransformUtils.preCheckCast(n.a("key_ttlive_sdk_setting", "live_audio_interact_avatar_effect", (Type) ZeusTransformUtils.preCheckCast(z.a.getClass(), Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/live_audio_interact_effect.webp"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))).c(true), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o();
            l.b(j, "Fresco.newDraweeControll…\n                .build()");
            com.facebook.drawee.g.a aVar = (com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SmartImageView smartImageView = this.q;
            if (smartImageView != null) {
                smartImageView.setController(aVar);
            }
            SmartImageView smartImageView2 = this.q;
            if (smartImageView2 != null) {
                smartImageView2.setVisibility(0);
                return;
            }
            return;
        }
        SmartImageView smartImageView3 = this.q;
        if (smartImageView3 != null) {
            smartImageView3.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        SmartImageView smartImageView4 = this.q;
        if (smartImageView4 != null) {
            smartImageView4.setVisibility(8);
        }
    }

    private final void a(int i, boolean z) {
        RecyclerView recyclerView = this.r;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null;
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, AudioLiveGuestViewHolder.class)) {
            ((AudioLiveGuestViewHolder) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, AudioLiveGuestViewHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(z);
        }
    }

    public final void c() {
        Room room = this.s;
        if (room == null) {
            l.a();
        }
        long id = room.getId();
        Room room2 = this.s;
        if (room2 == null) {
            l.a();
        }
        User owner = room2.getOwner();
        l.b(owner, "mRoom!!.owner");
        String id2 = owner.getId();
        l.b(id2, "mRoom!!.owner.id");
        b(id, id2);
    }

    public final void a(int i) {
        if (i != 3 || this.e) {
            return;
        }
        j();
    }

    public final void a(String str) {
        l.d(str, "sei");
        this.c = Single.just(str).map((Function) ZeusTransformUtils.preCheckCast(new b(str), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).filter((Predicate) ZeusTransformUtils.preCheckCast(c.a, Predicate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
