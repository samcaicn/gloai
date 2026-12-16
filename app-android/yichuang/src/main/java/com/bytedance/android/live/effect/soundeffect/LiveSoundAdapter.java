package com.bytedance.android.live.effect.soundeffect;

import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.i;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.android.livesdk.popup.d;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveSoundAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002DEB\u000f\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010%\u001a\u00020\u0019H\u0016J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0018\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0019H\u0016J\u0018\u0010-\u001a\u00020\u00022\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0019H\u0016J\b\u00101\u001a\u00020'H\u0016J\u0006\u00102\u001a\u00020'J\u001a\u00103\u001a\u00020'2\u0006\u00104\u001a\u00020\u00192\b\u00105\u001a\u0004\u0018\u00010\u0002H\u0016J\u0006\u00106\u001a\u00020'J\u0010\u00107\u001a\u00020'2\u0006\u00108\u001a\u00020\rH\u0016J\u001c\u00109\u001a\u00020'2\b\u00108\u001a\u0004\u0018\u00010\r2\b\u0010:\u001a\u0004\u0018\u00010;H\u0002J\u0018\u0010<\u001a\u00020'2\u0006\u00108\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u0011H\u0002J\"\u0010>\u001a\u00020'2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010#2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010AJ\u0010\u0010B\u001a\u00020'2\u0006\u0010+\u001a\u00020\u0002H\u0002J\u0010\u0010C\u001a\u00020\u00192\u0006\u00108\u001a\u00020\rH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u0013\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00112\u000e\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/LiveSoundAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/live/effect/soundeffect/LiveSoundAdapter$ViewHolder;", "Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper$LiveSoundItemDownloadCallback;", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler$IHandler;", "helper", "Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper;", "(Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectHelper;)V", "context", "Landroid/content/Context;", "longPressPopup", "Lcom/bytedance/android/livesdk/popup/LiveRepelPopup;", "mDownloadingSticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "mHandler", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "value", "", "kotlin.jvm.PlatformType", "needShowTip", "getNeedShowTip", "()Ljava/lang/Boolean;", "setNeedShowTip", "(Ljava/lang/Boolean;)V", "selectIndex", "", "getSelectIndex", "()I", "setSelectIndex", "(I)V", "selectedSticker", "getSelectedSticker", "()Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "soundEffectHelper", "soundItemList", "", "viewHolderLayoutID", "getItemCount", "handleMsg", "", NotificationCompat.CATEGORY_MESSAGE, "Landroid/os/Message;", "onBindViewHolder", "viewholer", "position", "onCreateViewHolder", "view", "Landroid/view/ViewGroup;", "type", "onError", "onPause", "onProgress", NotificationCompat.CATEGORY_PROGRESS, "viewHolder", "onResume", "onSuccess", "sticker", "redPointShow", "listener", "Lcom/ss/android/ugc/effectmanager/effect/listener/IIsTagNeedUpdatedListener;", "selectSoundEffect", "isSelected", "setData", "list", "isfirst", "Ljava/util/concurrent/atomic/AtomicBoolean;", "showLongPressTip", "updateSticker", "Companion", "ViewHolder", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.soundeffect.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSoundAdapter extends RecyclerView.Adapter<b> implements LiveSoundEffectHelper.c, WeakHandler.IHandler {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4046a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private Context f4047b;

    /* renamed from: c, reason: collision with root package name */
    private final LiveSoundEffectHelper f4048c;
    private List<Sticker> d;
    private Sticker e;
    private final int f;
    private final WeakHandler g;
    private int h;
    private com.bytedance.android.livesdk.popup.d i;

    public static final /* synthetic */ void a(LiveSoundAdapter liveSoundAdapter, Sticker sticker, com.ss.android.ugc.effectmanager.effect.b.e eVar) {
        liveSoundAdapter.a(sticker, (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(b bVar, int i) {
        a((b) ZeusTransformUtils.preCheckCast(bVar, b.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.bytedance.android.live.effect.soundeffect.a$b] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveSoundAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/LiveSoundAdapter$Companion;", "", "()V", "DISMISS_LONGPRESS_TIP", "", "TAG", "", "TAG_RED_DOT", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* renamed from: a, reason: from getter */
    public final int getH() {
        return this.h;
    }

    public final void a(int i) {
        this.h = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Sticker c() {
        int i = this.h;
        if (i >= 0 && i <= this.d.size()) {
            return (Sticker) ZeusTransformUtils.preCheckCast(this.d.get(this.h), Sticker.class, "com.byted.broadcast.lite");
        }
        com.bytedance.android.live.core.b.a.e("LiveSoundAdapter", "selectIndex illegal, index:" + this.h + ",length = " + this.d.size());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean d() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.live.effect.base.a.a.t;
        l.b(cVar, "LivePluginProperties.LIV…FFECT_SHOW_AUDITION_POPUP");
        return (Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Boolean bool) {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.live.effect.base.a.a.t;
        l.b(cVar, "LivePluginProperties.LIV…FFECT_SHOW_AUDITION_POPUP");
        cVar.setValue(bool);
    }

    public b a(ViewGroup viewGroup, int i) {
        l.d(viewGroup, "view");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "view.context");
        this.f4047b = ZeusTransformUtils.wrapperContext(context, "com.byted.broadcast.lite");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), this.f, viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(view…derLayoutID, view, false)");
        return new b(inflate);
    }

    public void a(b bVar, int i) {
        l.d(bVar, "viewholer");
        Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(this.d.get(i), Sticker.class, "com.byted.broadcast.lite");
        i icon = sticker.getIcon();
        if (icon != null) {
            com.bytedance.android.livesdk.chatroom.n.l.a(bVar.getF4049a(), icon.c());
        }
        LiveSoundEffectLogger.f(sticker);
        bVar.getG().setText((CharSequence) ZeusTransformUtils.preCheckCast(sticker.getName(), CharSequence.class, "com.byted.broadcast.lite"));
        if (sticker.isDownloaded()) {
            bVar.getE().setVisibility(8);
            bVar.getF().setVisibility(8);
        } else {
            bVar.getE().setVisibility(0);
        }
        LiveSoundEffectHelper liveSoundEffectHelper = this.f4048c;
        if (liveSoundEffectHelper != null && liveSoundEffectHelper.a(sticker)) {
            bVar.getE().setVisibility(8);
            bVar.getF().setVisibility(8);
        }
        bVar.b(Sticker.Companion.equals(c(), sticker));
        a(sticker, (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.preCheckCast(new c(bVar), com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite"));
        bVar.getF4050b().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(bVar, sticker), View.OnClickListener.class, "com.byted.broadcast.lite"));
        bVar.getF4050b().setOnLongClickListener((View.OnLongClickListener) ZeusTransformUtils.preCheckCast(new e(bVar), View.OnLongClickListener.class, "com.byted.broadcast.lite"));
        bVar.getF4050b().setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new f(bVar), View.OnTouchListener.class, "com.byted.broadcast.lite"));
        bVar.setIsRecyclable(false);
    }

    /* compiled from: LiveSoundAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/live/effect/soundeffect/LiveSoundAdapter$onBindViewHolder$2", "Lcom/ss/android/ugc/effectmanager/effect/listener/IIsTagNeedUpdatedListener;", "onTagNeedNotUpdate", "", "onTagNeedUpdate", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements com.ss.android.ugc.effectmanager.effect.b.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f4052a;

        c(b bVar) {
            this.f4052a = bVar;
        }

        public void a() {
            this.f4052a.getH().setVisibility(8);
        }

        public void b() {
            this.f4052a.getH().setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSoundAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f4054b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Sticker f4055c;

        d(b bVar, Sticker sticker) {
            this.f4054b = bVar;
            this.f4055c = sticker;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveSoundEffectHelper liveSoundEffectHelper;
            try {
                if (LiveSoundAdapter.this.getH() == this.f4054b.getAdapterPosition()) {
                    return;
                }
                Sticker c2 = LiveSoundAdapter.this.c();
                if (c2 != null) {
                    LiveSoundAdapter.this.a(c2, false);
                }
                LiveSoundAdapter.this.a(this.f4054b.getAdapterPosition());
                Sticker c3 = LiveSoundAdapter.this.c();
                if (c3 != null) {
                    Boolean d = LiveSoundAdapter.this.d();
                    l.b(d, "needShowTip");
                    if (d.booleanValue() && (liveSoundEffectHelper = LiveSoundAdapter.this.f4048c) != null && !liveSoundEffectHelper.a(c3)) {
                        LiveSoundAdapter.this.a(this.f4054b);
                    }
                    LiveSoundEffectLogger.c(c3);
                    StringBuilder sb = new StringBuilder();
                    sb.append("sound viewHoler onclick, index:");
                    sb.append(LiveSoundAdapter.this.getH());
                    sb.append(" stickerId:");
                    Sticker c4 = LiveSoundAdapter.this.c();
                    sb.append(c4 != null ? Long.valueOf(c4.getId()) : null);
                    com.bytedance.android.live.core.b.a.b("LiveSoundAdapter", sb.toString());
                    LiveSoundEffectHelper liveSoundEffectHelper2 = LiveSoundAdapter.this.f4048c;
                    if (liveSoundEffectHelper2 != null) {
                        LiveSoundEffectHelper.a(liveSoundEffectHelper2, c3, null, this.f4054b, 2, null);
                    }
                    if (!c3.isDownloaded()) {
                        this.f4054b.getE().setVisibility(8);
                        this.f4054b.getF().setVisibility(0);
                    }
                    LiveEffectContext.f3807a.c().a().a(c3.getRealId(), this.f4055c.getTagsUpdatedAt(), (com.ss.android.ugc.effectmanager.effect.b.f) ZeusTransformUtils.preCheckCast(new a(c3, this), com.ss.android.ugc.effectmanager.effect.b.f.class, "com.byted.broadcast.lite"));
                }
            } catch (Throwable th) {
                com.bytedance.android.live.core.b.a.b("LiveSoundAdapter", "viewHolder onClick:", th);
            }
        }

        /* compiled from: LiveSoundAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "onFinally", "com/bytedance/android/live/effect/soundeffect/LiveSoundAdapter$onBindViewHolder$3$2$1"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.effect.soundeffect.a$d$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class a implements com.ss.android.ugc.effectmanager.effect.b.f {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Sticker f4056a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f4057b;

            a(Sticker sticker, d dVar) {
                this.f4056a = sticker;
                this.f4057b = dVar;
            }

            public final void a() {
                LiveSoundAdapter.a(LiveSoundAdapter.this, this.f4056a, (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.preCheckCast(new com.ss.android.ugc.effectmanager.effect.b.e() { // from class: com.bytedance.android.live.effect.soundeffect.a.d.a.1
                    public void a() {
                        a.this.f4057b.f4054b.getH().setVisibility(8);
                    }

                    public void b() {
                        a.this.f4057b.f4054b.getH().setVisibility(0);
                    }
                }, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSoundAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements View.OnLongClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f4060b;

        e(b bVar) {
            this.f4060b = bVar;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (LiveSoundAdapter.this.getH() != this.f4060b.getAdapterPosition()) {
                return false;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("sound viewHoler Longclick, index:");
            sb.append(LiveSoundAdapter.this.getH());
            sb.append(" stickerId:");
            Sticker c2 = LiveSoundAdapter.this.c();
            sb.append(c2 != null ? Long.valueOf(c2.getId()) : null);
            com.bytedance.android.live.core.b.a.b("LiveSoundAdapter", sb.toString());
            this.f4060b.a(true);
            LiveSoundEffectHelper liveSoundEffectHelper = LiveSoundAdapter.this.f4048c;
            if (liveSoundEffectHelper != null) {
                liveSoundEffectHelper.a();
            }
            LiveSoundAdapter.this.a((Boolean) false);
            Sticker c3 = LiveSoundAdapter.this.c();
            if (c3 != null) {
                LiveSoundEffectLogger.d(c3);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSoundAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements View.OnTouchListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f4062b;

        f(b bVar) {
            this.f4062b = bVar;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            l.b(motionEvent, NotificationCompat.CATEGORY_EVENT);
            if (motionEvent.getAction() != 1) {
                return false;
            }
            if (this.f4062b.getJ()) {
                LiveSoundEffectHelper liveSoundEffectHelper = LiveSoundAdapter.this.f4048c;
                if (liveSoundEffectHelper != null) {
                    liveSoundEffectHelper.b();
                }
                this.f4062b.a(false);
                return true;
            }
            view.performClick();
            return false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return ((Collection) ZeusTransformUtils.preCheckCast(this.d, Collection.class, "com.byted.broadcast.lite")).size();
    }

    @Override // com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper.c
    public void a(Sticker sticker) {
        l.d(sticker, "sticker");
        if (Sticker.Companion.equals(sticker, this.e)) {
            this.e = (Sticker) ZeusTransformUtils.preCheckCast((Object) null, Sticker.class, "com.byted.broadcast.lite");
        }
        int b2 = b(sticker);
        if (b2 >= 0) {
            notifyItemChanged(b2);
        }
        a((Sticker) ZeusTransformUtils.preCheckCast(this.d.get(b2), Sticker.class, "com.byted.broadcast.lite"), true);
    }

    @Override // com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper.c
    public void b() {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_download_fail_tip, "string", "ttlive_effect_live_download_fail_tip"));
        this.e = (Sticker) ZeusTransformUtils.preCheckCast((Object) null, Sticker.class, "com.byted.broadcast.lite");
        notifyDataSetChanged();
    }

    @Override // com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper.c
    public void a(int i, b bVar) {
        HollowCircleProgressView f2;
        if (bVar == null || (f2 = bVar.getF()) == null) {
            return;
        }
        f2.setProgress(i);
    }

    private final int b(Sticker sticker) {
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.d, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            if (Sticker.Companion.equals(sticker, (Sticker) ZeusTransformUtils.preCheckCast(this.d.get(i), Sticker.class, "com.byted.broadcast.lite"))) {
                this.d.set(i, sticker);
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Sticker sticker, boolean z) {
        LiveSoundEffectHelper liveSoundEffectHelper = this.f4048c;
        if (liveSoundEffectHelper != null) {
            liveSoundEffectHelper.a(sticker, z);
        }
        if (z) {
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(b bVar) {
        this.g.removeMessages(0);
        com.bytedance.android.livesdk.popup.d dVar = this.i;
        if (dVar != null) {
            dVar.j();
        }
        this.i = (com.bytedance.android.livesdk.popup.d) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.popup.d.class, "com.byted.broadcast.lite");
        d.a aVar = com.bytedance.android.livesdk.popup.d.a;
        Context context = this.f4047b;
        if (context == null) {
            l.c("context");
        }
        com.bytedance.android.livesdk.popup.d dVar2 = (com.bytedance.android.livesdk.popup.d) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.d) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.d) ZeusTransformUtils.preCheckCast(aVar.a(context, com.bytedance.android.livesdk.popup.e.f).a(ZeusTransformUtils.mapRes(R.layout.ttlive_effect_sound_effect_tip, "layout", "ttlive_effect_sound_effect_tip")), com.bytedance.android.livesdk.popup.d.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.d.class, "com.byted.broadcast.lite")).c(), com.bytedance.android.livesdk.popup.d.class, "com.byted.broadcast.lite");
        this.i = dVar2;
        if (dVar2 != null) {
            dVar2.a(bVar.getI(), 1, 3, an.a(55.0f) * (-1), 0);
        }
        Message message = new Message();
        message.what = 0;
        this.g.sendMessageDelayed(message, 3000L);
    }

    private final void a(Sticker sticker, com.ss.android.ugc.effectmanager.effect.b.e eVar) {
        com.ss.android.ugc.effectmanager.effect.b.e eVar2 = (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite");
        if (eVar2 == null) {
            return;
        }
        if (sticker != null && !Lists.isEmpty(sticker.getTags())) {
            List tags = sticker.getTags();
            if (tags == null) {
                l.a();
            }
            if (tags.contains("new")) {
                LiveEffectContext.f3807a.c().a().a(sticker.getRealId(), sticker.getTagsUpdatedAt(), eVar2);
                return;
            }
        }
        eVar2.a();
    }

    public void handleMsg(Message msg) {
        if (msg == null || msg.what != 0) {
            return;
        }
        com.bytedance.android.livesdk.popup.d dVar = this.i;
        if (dVar != null) {
            dVar.j();
        }
        this.i = (com.bytedance.android.livesdk.popup.d) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.popup.d.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveSoundAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0013H\u0002J\u0010\u00105\u001a\u0002032\u0006\u00106\u001a\u00020\u0013H\u0002R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\u0004R$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\u0004R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\u0004R\u001a\u0010&\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010\u0004R\u001a\u0010)\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0007\"\u0004\b+\u0010\u0004R\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00067"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/LiveSoundAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "downloadIcon", "getDownloadIcon", "()Landroid/view/View;", "setDownloadIcon", "icon", "Landroid/widget/ImageView;", "getIcon", "()Landroid/widget/ImageView;", "setIcon", "(Landroid/widget/ImageView;)V", "iconArea", "getIconArea", "setIconArea", "value", "", "isLongPressing", "()Z", "setLongPressing", "(Z)V", "isSelected", "setSelected", "longPressMantel", "getLongPressMantel", "setLongPressMantel", "progressBar", "Lcom/bytedance/android/live/effect/soundeffect/HollowCircleProgressView;", "getProgressBar", "()Lcom/bytedance/android/live/effect/soundeffect/HollowCircleProgressView;", "setProgressBar", "(Lcom/bytedance/android/live/effect/soundeffect/HollowCircleProgressView;)V", "redPoint", "getRedPoint", "setRedPoint", "rootView", "getRootView", "setRootView", "selectedStroke", "getSelectedStroke", "setSelectedStroke", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "setTitle", "(Landroid/widget/TextView;)V", "changeLongPressing", "", "clicking", "changeSelected", "selected", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        private ImageView f4049a;

        /* renamed from: b, reason: collision with root package name */
        private View f4050b;

        /* renamed from: c, reason: collision with root package name */
        private View f4051c;
        private View d;
        private View e;
        private HollowCircleProgressView f;
        private TextView g;
        private View h;
        private View i;
        private boolean j;
        private boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            l.d(view, "itemView");
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_icon, "id", "iv_icon"));
            l.b(findViewById, "itemView.findViewById(R.id.iv_icon)");
            this.f4049a = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.icon_area, "id", "icon_area"));
            l.b(findViewById2, "itemView.findViewById(R.id.icon_area)");
            this.f4050b = findViewById2;
            View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.bg_select, "id", "bg_select"));
            l.b(findViewById3, "itemView.findViewById(R.id.bg_select)");
            this.f4051c = findViewById3;
            View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_long_press_mantel, "id", "iv_long_press_mantel"));
            l.b(findViewById4, "itemView.findViewById(R.id.iv_long_press_mantel)");
            this.d = findViewById4;
            View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_download_icon, "id", "iv_download_icon"));
            l.b(findViewById5, "itemView.findViewById(R.id.iv_download_icon)");
            this.e = findViewById5;
            View findViewById6 = view.findViewById(ZeusTransformUtils.mapRes(R.id.loading, "id", "loading"));
            l.b(findViewById6, "itemView.findViewById(R.id.loading)");
            this.f = (HollowCircleProgressView) ZeusTransformUtils.preCheckCast(findViewById6, HollowCircleProgressView.class, "com.byted.broadcast.lite");
            View findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_sound_effect_title, "id", "tv_sound_effect_title"));
            l.b(findViewById7, "itemView.findViewById(R.id.tv_sound_effect_title)");
            this.g = (TextView) ZeusTransformUtils.preCheckCast(findViewById7, TextView.class, "com.byted.broadcast.lite");
            View findViewById8 = view.findViewById(ZeusTransformUtils.mapRes(R.id.red_point, "id", "red_point"));
            l.b(findViewById8, "itemView.findViewById(R.id.red_point)");
            this.h = findViewById8;
            View findViewById9 = view.findViewById(ZeusTransformUtils.mapRes(R.id.item_root, "id", "item_root"));
            l.b(findViewById9, "itemView.findViewById(R.id.item_root)");
            this.i = findViewById9;
        }

        /* renamed from: a, reason: from getter */
        public final ImageView getF4049a() {
            return this.f4049a;
        }

        /* renamed from: b, reason: from getter */
        public final View getF4050b() {
            return this.f4050b;
        }

        /* renamed from: c, reason: from getter */
        public final View getE() {
            return this.e;
        }

        /* renamed from: d, reason: from getter */
        public final HollowCircleProgressView getF() {
            return this.f;
        }

        /* renamed from: e, reason: from getter */
        public final TextView getG() {
            return this.g;
        }

        /* renamed from: f, reason: from getter */
        public final View getH() {
            return this.h;
        }

        /* renamed from: g, reason: from getter */
        public final View getI() {
            return this.i;
        }

        /* renamed from: h, reason: from getter */
        public final boolean getJ() {
            return this.j;
        }

        public final void a(boolean z) {
            d(z);
            this.j = z;
        }

        public final void b(boolean z) {
            c(z);
            this.k = z;
        }

        private final void c(boolean z) {
            int i;
            String str;
            TextView textView = this.g;
            if (z) {
                i = R.color.ttlive_std_brand;
                str = "ttlive_std_brand";
            } else {
                i = R.color.ttlive_std_text_2;
                str = "ttlive_std_text_2";
            }
            textView.setTextColor(an.b(ZeusTransformUtils.mapRes(i, "color", str)));
            this.f4051c.setVisibility(z ? 0 : 8);
        }

        private final void d(boolean z) {
            this.d.setVisibility(z ? 0 : 8);
            ViewParent parent = this.i.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(z);
            }
        }
    }
}
