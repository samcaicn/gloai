package com.bytedance.android.livesdk.preview.video;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.preview.video.VideoTalkGuestAdapter;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: VideoTalkPreviewManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0006\u0018\u0000 E2\u00020\u0001:\u0001EB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010,\u001a\u00020-H\u0002J\u0016\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u0010J\b\u00101\u001a\u00020-H\u0002J\u000e\u00102\u001a\u00020-2\u0006\u00103\u001a\u000204J\b\u00105\u001a\u00020-H\u0002J\b\u00106\u001a\u00020\bH\u0016J\u0006\u00107\u001a\u00020-J\u0018\u00108\u001a\u00020-2\u0006\u00109\u001a\u0002042\u0006\u0010:\u001a\u00020\u0010H\u0002J\u0006\u0010;\u001a\u00020-J%\u0010<\u001a\u00020-2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010@¢\u0006\u0002\u0010AJ\u000e\u0010B\u001a\u00020-2\u0006\u0010C\u001a\u00020&J,\u0010D\u001a\u00020-2\"\u0010$\u001a\u001e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00100%j\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0010`'H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010$\u001a\u001e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00100%j\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0010`'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006F"}, d2 = {"Lcom/bytedance/android/livesdk/preview/video/VideoTalkPreviewManager;", "Lcom/bytedance/android/livesdk/preview/video/BaseLinkPreviewManager;", "mcontext", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "adapter", "Lcom/bytedance/android/livesdk/preview/video/BasePreviewAdapter;", "contentView", "Landroid/view/ViewGroup;", "getContentView", "()Landroid/view/ViewGroup;", "setContentView", "(Landroid/view/ViewGroup;)V", "isInVideoTalk", "", "()Z", "setInVideoTalk", "(Z)V", "mCoverView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mIsLiveAlive", "mLinkMicList", "Landroidx/recyclerview/widget/RecyclerView;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mVideoBgTop", "Landroid/widget/ImageView;", "mVideoTalkBg", "getMcontext", "()Landroid/content/Context;", "setMcontext", "(Landroid/content/Context;)V", "talkStateMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "beginVideoTalk", "", "bind", "room", "isLiveAlive", "bindLinkMicModel", "changeStateByVersion", "version", "", "endVideoTalk", "getAdapter", "onDestroy", "onGuestTalkStateChanged", "position", "isTalking", "onOnlineListChangeBySei", "onTalkStateUpdated", "ids", "", "talkStates", "", "([Ljava/lang/String;[Z)V", "parseSeiData", "sei", "updateTalkState", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.preview.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class VideoTalkPreviewManager extends BaseLinkPreviewManager {
    private static int o = 0;
    private static int p = 0;
    private final RecyclerView b;
    private final ImageView c;
    private Room d;
    private boolean e;
    private boolean f;
    private HashMap<String, Boolean> g;
    private BasePreviewAdapter h;
    private final HSImageView i;
    private final HSImageView j;
    private Disposable k;
    private Context l;
    private View m;
    public static final a a = new a(null);
    private static int n = 550;
    private static final int q = 50;
    private static final int r = 6;

    /* compiled from: VideoTalkPreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "s", "", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.a.e$b */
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

    /* compiled from: VideoTalkPreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "jsonObject", "Lorg/json/JSONObject;", "test"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.a.e$c */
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

    /* compiled from: VideoTalkPreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.a.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d<T> implements Consumer<JSONObject> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(JSONObject jSONObject) {
            VideoTalkPreviewManager.this.g();
        }
    }

    /* compiled from: VideoTalkPreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.a.e$e */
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

    /* compiled from: VideoTalkPreviewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0006\"\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/preview/video/VideoTalkPreviewManager$Companion;", "", "()V", "TOP_MARGIN", "", "getTOP_MARGIN", "()I", "VIDEO_HEIGHT", "getVIDEO_HEIGHT", "setVIDEO_HEIGHT", "(I)V", "VIEWHOLDER_HEIGHT", "getVIEWHOLDER_HEIGHT", "setVIEWHOLDER_HEIGHT", "VIEWHOLDER_NUMBER", "getVIEWHOLDER_NUMBER", "VIEWHOLDER_WIDTH", "getVIEWHOLDER_WIDTH", "setVIEWHOLDER_WIDTH", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.preview.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTalkPreviewManager(Context context, View view) {
        super(view);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "mcontext");
        l.d(view, "view");
        this.l = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.m = view;
        this.b = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rv_video_talkroom_guest_window, "id", "rv_video_talkroom_guest_window")), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = (ImageView) ZeusTransformUtils.preCheckCast(this.m.findViewById(ZeusTransformUtils.mapRes(R.id.video_top_bg, "id", "video_top_bg")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g = new HashMap<>(7);
        this.h = (BasePreviewAdapter) ZeusTransformUtils.preCheckCast(new VideoTalkGuestAdapter(this.l, 1, ay.b(o), ay.b(p)), BasePreviewAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = (HSImageView) ZeusTransformUtils.preCheckCast(this.m.findViewById(ZeusTransformUtils.mapRes(R.id.video_talk_cover, "id", "video_talk_cover")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.j = (HSImageView) ZeusTransformUtils.preCheckCast(this.m.findViewById(ZeusTransformUtils.mapRes(R.id.riv_cover, "id", "riv_cover")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    static {
        int i = 550 / 6;
        o = i;
        p = i;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getF() {
        return this.f;
    }

    public final void a(Room room, boolean z) {
        l.d(room, "room");
        this.d = room;
        this.e = z;
        g();
    }

    private final void e() {
        int b2 = (com.bytedance.android.uicomponent.b_.b(this.l, this.m.getHeight() > 0 ? this.m.getHeight() : com.bytedance.android.uicomponent.b_.a(this.l)) - q) / r;
        o = b2;
        p = b2;
        this.h = (BasePreviewAdapter) ZeusTransformUtils.preCheckCast(new VideoTalkGuestAdapter(this.l, 1, ay.b(b2), ay.b(p)), BasePreviewAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = true;
        f();
        HSImageView hSImageView = this.j;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        HSImageView hSImageView2 = this.i;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(0);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    private final void f() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getD().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), RecyclerView.LayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.h, RecyclerView.Adapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        Room room = this.d;
        if (room != null) {
            long id = room.getId();
            User owner = room.getOwner();
            l.b(owner, "it.owner");
            String idStr = owner.getIdStr();
            l.b(idStr, "it.owner.idStr");
            a(id, idStr);
        }
    }

    @Override // com.bytedance.android.livesdk.preview.video.BaseLinkPreviewManager
    /* renamed from: a, reason: from getter */
    public BasePreviewAdapter getH() {
        return this.h;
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
        List<com.bytedance.android.live.liveinteract.plantform.model.d> a2 = this.h.a();
        int size = ((Collection) ZeusTransformUtils.preCheckCast(a2, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).size();
        for (int i = 0; i < size; i++) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(a2.get(i), com.bytedance.android.live.liveinteract.plantform.model.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(hashMap.get(dVar.d()), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && bool != null && (!bool.booleanValue() || (!l.a(bool, Boolean.valueOf(dVar.b()))))) {
                dVar.x = bool.booleanValue() ? 1 : 0;
                a(i, dVar.b());
            }
        }
    }

    private final void a(int i, boolean z) {
        RecyclerView recyclerView = this.b;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null;
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, VideoTalkGuestAdapter.c.class)) {
            ((VideoTalkGuestAdapter.c) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, VideoTalkGuestAdapter.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(z);
        }
    }

    public final void a(int i) {
        if (i == 5) {
            if (this.f) {
                return;
            }
            e();
        } else if (this.f) {
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        this.f = false;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        HSImageView hSImageView = this.i;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        HSImageView hSImageView2 = this.j;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(0);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final void a(String str) {
        l.d(str, "sei");
        this.k = Single.just(str).map((Function) ZeusTransformUtils.preCheckCast(new b(str), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).filter((Predicate) ZeusTransformUtils.preCheckCast(c.a, Predicate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void d() {
        Room room = this.d;
        if (room == null) {
            l.a();
        }
        long id = room.getId();
        Room room2 = this.d;
        if (room2 == null) {
            l.a();
        }
        User owner = room2.getOwner();
        l.b(owner, "mRoom!!.owner");
        String idStr = owner.getIdStr();
        l.b(idStr, "mRoom!!.owner.idStr");
        b(id, idStr);
    }
}
