package com.bytedance.android.live.effect;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.effect.a.a;
import com.bytedance.android.live.effect.api.IHostLiveService;
import com.bytedance.android.live.effect.api.ILiveComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.api.i;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys;
import com.bytedance.android.live.effect.beauty.PreViewBeautyFragment;
import com.bytedance.android.live.effect.beauty.PreViewFilterFragment;
import com.bytedance.android.live.effect.beauty.PreViewMakeupsBeautyFragment;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyVideoV2Fragment;
import com.bytedance.android.live.effect.monitor.LiveComposerMonitor;
import com.bytedance.android.live.effect.template.BeautyFilterDialogTemplate;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.u;

/* compiled from: LiveBeautyFilterDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¯\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0011\u0018\u0000 T2\u00020\u0001:\u0002STB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010%\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u000fH\u0002J\b\u0010)\u001a\u00020&H\u0002J\u0018\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020&H\u0002J\u0010\u00100\u001a\u00020&2\u0006\u0010(\u001a\u00020\u000fH\u0002J\b\u00101\u001a\u00020&H\u0002J\b\u00102\u001a\u00020&H\u0002J\b\u00103\u001a\u00020&H\u0002J\u0012\u00104\u001a\u00020&2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0012\u00107\u001a\u00020&2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0012\u00108\u001a\u0002092\b\u00105\u001a\u0004\u0018\u000106H\u0016J&\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u0010@\u001a\u00020&H\u0016J\b\u0010A\u001a\u00020&H\u0016J\u0012\u0010B\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u0010\u0010E\u001a\u00020&2\u0006\u0010F\u001a\u00020GH\u0002J\u001a\u0010H\u001a\u00020&2\u0006\u0010I\u001a\u00020;2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u0010J\u001a\u00020&H\u0002J\u0018\u0010K\u001a\u00020&2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0002J\u000e\u0010P\u001a\u00020&2\u0006\u0010Q\u001a\u00020RR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\b\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/bytedance/android/live/effect/LiveBeautyFilterDialogFragment;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "beautyFragment", "Lcom/bytedance/android/live/effect/beauty/PreViewBeautyFragment;", "getBeautyFragment", "()Lcom/bytedance/android/live/effect/beauty/PreViewBeautyFragment;", "beautyFragment$delegate", "Lkotlin/Lazy;", "beautyV2Fragment", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyVideoV2Fragment;", "getBeautyV2Fragment", "()Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyVideoV2Fragment;", "beautyV2Fragment$delegate", "currentContentType", "Lcom/bytedance/android/live/effect/LiveBeautyFilterDialogFragment$BeautyFilterContentType;", "currentStickerChangeListener", "com/bytedance/android/live/effect/LiveBeautyFilterDialogFragment$currentStickerChangeListener$1", "Lcom/bytedance/android/live/effect/LiveBeautyFilterDialogFragment$currentStickerChangeListener$1;", "eventPage", "", "filterFragment", "Lcom/bytedance/android/live/effect/beauty/PreViewFilterFragment;", "getFilterFragment", "()Lcom/bytedance/android/live/effect/beauty/PreViewFilterFragment;", "filterFragment$delegate", "makeupsBeautyFragment", "Lcom/bytedance/android/live/effect/beauty/PreViewMakeupsBeautyFragment;", "getMakeupsBeautyFragment", "()Lcom/bytedance/android/live/effect/beauty/PreViewMakeupsBeautyFragment;", "makeupsBeautyFragment$delegate", "onFilterItemClickListener", "Lcom/bytedance/android/live/effect/adapter/LiveFilterAdapter$OnItemClickListener;", "subscribe", "Lio/reactivex/disposables/Disposable;", "template", "Lcom/bytedance/android/live/effect/template/BeautyFilterDialogTemplate;", "changeFilterDotVisibility", "", "changeFragment", "type", "changeMakeupsDotVisibility", "changeTypeFace", "tv", "Landroid/widget/TextView;", "normal", "", "changeView", "changeViewVisibility", "hideAllBt", "initBtVisibility", "initView", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onDestroyView", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/bytedance/android/live/effect/beauty/LiveBeautyEvent;", "onViewCreated", "view", "registerEvent", "showRedPoint", "response", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectChannelResponse;", "i", "", "updateEffectEnterContext", "clickTime", "", "BeautyFilterContentType", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveBeautyFilterDialogFragment extends com.bytedance.android.livesdk.h {

    /* renamed from: a, reason: collision with root package name */
    public static final b f3768a = new b(null);

    /* renamed from: b, reason: collision with root package name */
    private Disposable f3769b;
    private a.InterfaceC0104a i;
    private a k;
    private HashMap l;

    /* renamed from: c, reason: collision with root package name */
    private String f3770c = "";
    private final kotlin.g d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new l(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g f = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new g(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g g = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(d.f3781a, Function0.class, "com.byted.broadcast.lite"));
    private f h = new f();
    private BeautyFilterDialogTemplate j = new BeautyFilterDialogTemplate(s.a(a.BEAUTY));

    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/effect/LiveBeautyFilterDialogFragment$BeautyFilterContentType;", "", "(Ljava/lang/String;I)V", "BEAUTY", "FILTER", "MAKEUPS", "BEAUTY_V2", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        BEAUTY,
        FILTER,
        MAKEUPS,
        BEAUTY_V2;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "disableDragDown"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class m implements g.c {

        /* renamed from: a, reason: collision with root package name */
        public static final m f3791a = new m();

        m() {
        }

        public /* synthetic */ boolean a(int i) {
            return g.c.-CC.$default$a(this, i);
        }

        public final boolean disableDragDown() {
            return true;
        }
    }

    private final PreViewBeautyFragment a() {
        return (PreViewBeautyFragment) ZeusTransformUtils.preCheckCast(this.d.a(), PreViewBeautyFragment.class, "com.byted.broadcast.lite");
    }

    private final PreViewMakeupsBeautyFragment b() {
        return (PreViewMakeupsBeautyFragment) ZeusTransformUtils.preCheckCast(this.e.a(), PreViewMakeupsBeautyFragment.class, "com.byted.broadcast.lite");
    }

    private final PreViewFilterFragment c() {
        return (PreViewFilterFragment) ZeusTransformUtils.preCheckCast(this.f.a(), PreViewFilterFragment.class, "com.byted.broadcast.lite");
    }

    private final LiveSmallItemBeautyVideoV2Fragment d() {
        return (LiveSmallItemBeautyVideoV2Fragment) ZeusTransformUtils.preCheckCast(this.g.a(), LiveSmallItemBeautyVideoV2Fragment.class, "com.byted.broadcast.lite");
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i2) {
        if (this.l == null) {
            this.l = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.l.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.l.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_EVENT, "Lcom/bytedance/android/live/effect/beauty/LiveBeautyEvent;", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class n<T> implements Consumer<com.bytedance.android.live.effect.beauty.a> {
        n() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.effect.beauty.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.effect.beauty.a.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.effect.beauty.a aVar) {
            kotlin.jvm.internal.l.d(aVar, NotificationCompat.CATEGORY_EVENT);
            LiveBeautyFilterDialogFragment.this.a(aVar);
        }
    }

    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/beauty/PreViewBeautyFragment;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<PreViewBeautyFragment> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PreViewBeautyFragment invoke() {
            return PreViewBeautyFragment.f3881a.a(LiveBeautyFilterDialogFragment.this.j.getF4007b());
        }
    }

    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/beauty/PreViewMakeupsBeautyFragment;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class l extends kotlin.jvm.internal.m implements Function0<PreViewMakeupsBeautyFragment> {
        l() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PreViewMakeupsBeautyFragment invoke() {
            return PreViewMakeupsBeautyFragment.f3943a.a(LiveBeautyFilterDialogFragment.this.f3770c, LiveBeautyFilterDialogFragment.this.j.getF4007b());
        }
    }

    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/beauty/PreViewFilterFragment;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g extends kotlin.jvm.internal.m implements Function0<PreViewFilterFragment> {
        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PreViewFilterFragment invoke() {
            return PreViewFilterFragment.f3937a.a((a.InterfaceC0104a) ZeusTransformUtils.preCheckCast(new a.InterfaceC0104a() { // from class: com.bytedance.android.live.effect.a.g.1
                @Override // com.bytedance.android.live.effect.a.a.InterfaceC0104a
                public final void onItemClick(int i) {
                    LiveBeautyFilterDialogFragment.this.j();
                    a.InterfaceC0104a interfaceC0104a = LiveBeautyFilterDialogFragment.this.i;
                    if (interfaceC0104a != null) {
                        interfaceC0104a.onItemClick(i);
                    }
                }
            }, a.InterfaceC0104a.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyVideoV2Fragment;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<LiveSmallItemBeautyVideoV2Fragment> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f3781a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveSmallItemBeautyVideoV2Fragment invoke() {
            return LiveSmallItemBeautyVideoV2Fragment.f3924a.a();
        }
    }

    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/effect/LiveBeautyFilterDialogFragment$currentStickerChangeListener$1", "Lcom/bytedance/android/live/effect/api/ILiveComposerManager$CurrentStickerChangeListener;", "onChange", "", "isAdd", "", "panel", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements ILiveComposerManager.b {
        f() {
        }

        @Override // com.bytedance.android.live.effect.api.ILiveComposerManager.b
        public void a(boolean z, String str, Sticker sticker) {
            if (z && StringUtils.equal(str, StickerPanel.f)) {
                LiveBeautyFilterDialogFragment.this.k();
            }
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_effect_live_sticker_dialog, "style", "ttlive_effect_live_sticker_dialog"));
        setCancelable(true);
        e();
    }

    private final void e() {
        this.f3769b = com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.effect.beauty.a.class).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new n(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.effect.beauty.a aVar) {
        List<Sticker> subStickers;
        String name;
        int a2 = aVar.a();
        if (a2 != 1) {
            if (a2 != 2) {
                return;
            }
            f();
            b(a.BEAUTY);
            return;
        }
        Sticker b2 = aVar.b();
        g();
        b(a.BEAUTY_V2);
        if (b2 != null && (name = b2.getName()) != null) {
            d().a(name);
        }
        if (b2 == null || (subStickers = b2.getSubStickers()) == null) {
            return;
        }
        d().a(b2, subStickers);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        Window window;
        Window window2;
        Window window3;
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null && (window3 = dialog.getWindow()) != null) {
            window3.setLayout(-1, -1);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
                window2.addFlags(Integer.MIN_VALUE);
            }
            Dialog dialog3 = getDialog();
            if (dialog3 == null || (window = dialog3.getWindow()) == null) {
                return;
            }
            window.setStatusBarColor(0);
        }
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setCanceledOnTouchOutside(true);
        ak.a(onCreateDialog, 1);
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            window.setSoftInputMode(3);
        }
        return onCreateDialog;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        if (LiveComposerMonitor.b()) {
            return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_effect_dialog_beauty_filter_video, "layout", "ttlive_effect_dialog_beauty_filter_video"), container, false, "com.byted.broadcast.lite");
        }
        if (this.j.b().size() == 1) {
            return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_effect_dialog_beauty_filter_single, "layout", "ttlive_effect_dialog_beauty_filter_single"), container, false, "com.byted.broadcast.lite");
        }
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_effect_dialog_beauty_filter, "layout", "ttlive_effect_dialog_beauty_filter"), container, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        h();
        LiveEffectContext.f3807a.b().a((ILiveComposerManager.b) ZeusTransformUtils.preCheckCast(this.h, ILiveComposerManager.b.class, "com.byted.broadcast.lite"));
        setBottomSheetSlideProcessor((g.c) ZeusTransformUtils.preCheckCast(m.f3791a, g.c.class, "com.byted.broadcast.lite"));
    }

    public void onDestroyView() {
        LiveEffectContext.f3807a.b().b((ILiveComposerManager.b) ZeusTransformUtils.preCheckCast(this.h, ILiveComposerManager.b.class, "com.byted.broadcast.lite"));
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void onDismiss(DialogInterface dialog) {
        DialogInterface dialogInterface = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite");
        if (this.k == a.BEAUTY_V2) {
            this.k = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite");
        }
        super.onDismiss(dialogInterface);
    }

    public void onDestroy() {
        Disposable disposable = this.f3769b;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        super.onDestroy();
    }

    private final void f() {
        Iterator<a> it = this.j.b().iterator();
        while (it.hasNext()) {
            int i2 = com.bytedance.android.live.effect.b.f3796a[((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).ordinal()];
            if (i2 == 1) {
                ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_beauty, "id", "bt_beauty")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout, "bt_beauty");
                constraintLayout.setVisibility(0);
            } else if (i2 == 2) {
                ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_filter, "id", "bt_filter")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout2, "bt_filter");
                constraintLayout2.setVisibility(0);
            } else if (i2 == 3) {
                ConstraintLayout constraintLayout3 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_makeups_beauty, "id", "bt_makeups_beauty")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout3, "bt_makeups_beauty");
                constraintLayout3.setVisibility(0);
            }
        }
    }

    private final void g() {
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_beauty, "id", "bt_beauty")), ConstraintLayout.class, "com.byted.broadcast.lite");
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_makeups_beauty, "id", "bt_makeups_beauty")), ConstraintLayout.class, "com.byted.broadcast.lite");
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_filter, "id", "bt_filter")), ConstraintLayout.class, "com.byted.broadcast.lite");
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
    }

    private final void h() {
        g();
        f();
        if (!LiveComposerMonitor.b()) {
            SettingKey<Boolean> settingKey = LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT;
            kotlin.jvm.internal.l.b(settingKey, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT");
            Boolean value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                View _$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.content_background_view, "id", "content_background_view"));
                kotlin.jvm.internal.l.b(_$_findCachedViewById, "content_background_view");
                ViewGroup.LayoutParams layoutParams = _$_findCachedViewById.getLayoutParams();
                layoutParams.height = an.a(150.0f);
                View _$_findCachedViewById2 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.content_background_view, "id", "content_background_view"));
                kotlin.jvm.internal.l.b(_$_findCachedViewById2, "content_background_view");
                _$_findCachedViewById2.setLayoutParams(layoutParams);
            }
        }
        if (this.j.b().size() == 1) {
            int i2 = com.bytedance.android.live.effect.b.f3797b[((a) ZeusTransformUtils.preCheckCast(s.g(this.j.b()), a.class, "com.byted.broadcast.lite")).ordinal()];
            if (i2 == 1) {
                ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_beauty, "id", "bt_beauty")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout, "bt_beauty");
                ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams3.endToEnd = ZeusTransformUtils.mapRes(R.id.content_background_view, "id", "content_background_view");
                ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_beauty, "id", "bt_beauty")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout2, "bt_beauty");
                constraintLayout2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                View _$_findCachedViewById3 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_beauty_indicator, "id", "iv_beauty_indicator"));
                kotlin.jvm.internal.l.b(_$_findCachedViewById3, "iv_beauty_indicator");
                _$_findCachedViewById3.setVisibility(8);
            } else if (i2 == 2) {
                ConstraintLayout constraintLayout3 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_beauty, "id", "bt_beauty")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout3, "bt_beauty");
                ViewGroup.LayoutParams layoutParams4 = constraintLayout3.getLayoutParams();
                if (layoutParams4 == null) {
                    throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams5.endToEnd = ZeusTransformUtils.mapRes(R.id.content_background_view, "id", "content_background_view");
                ConstraintLayout constraintLayout4 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_beauty, "id", "bt_beauty")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout4, "bt_beauty");
                constraintLayout4.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams5, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                View _$_findCachedViewById4 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_beauty_indicator, "id", "iv_beauty_indicator"));
                kotlin.jvm.internal.l.b(_$_findCachedViewById4, "iv_beauty_indicator");
                _$_findCachedViewById4.setVisibility(8);
            } else if (i2 == 3) {
                ConstraintLayout constraintLayout5 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_filter, "id", "bt_filter")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout5, "bt_filter");
                ViewGroup.LayoutParams layoutParams6 = constraintLayout5.getLayoutParams();
                if (layoutParams6 == null) {
                    throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams6, ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams7.endToEnd = ZeusTransformUtils.mapRes(R.id.content_background_view, "id", "content_background_view");
                ConstraintLayout constraintLayout6 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_filter, "id", "bt_filter")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout6, "bt_filter");
                constraintLayout6.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams7, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                View _$_findCachedViewById5 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_filter_indicator, "id", "iv_filter_indicator"));
                kotlin.jvm.internal.l.b(_$_findCachedViewById5, "iv_filter_indicator");
                _$_findCachedViewById5.setVisibility(8);
            } else if (i2 == 4) {
                ConstraintLayout constraintLayout7 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_makeups_beauty, "id", "bt_makeups_beauty")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout7, "bt_makeups_beauty");
                ViewGroup.LayoutParams layoutParams8 = constraintLayout7.getLayoutParams();
                if (layoutParams8 == null) {
                    throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams9 = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams8, ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams9.endToEnd = ZeusTransformUtils.mapRes(R.id.content_background_view, "id", "content_background_view");
                ConstraintLayout constraintLayout8 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_makeups_beauty, "id", "bt_makeups_beauty")), ConstraintLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(constraintLayout8, "bt_makeups_beauty");
                constraintLayout8.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams9, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                View _$_findCachedViewById6 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_makeups_beauty_indicator, "id", "iv_makeups_beauty_indicator"));
                kotlin.jvm.internal.l.b(_$_findCachedViewById6, "iv_makeups_beauty_indicator");
                _$_findCachedViewById6.setVisibility(8);
            }
        }
        ((ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_beauty, "id", "bt_beauty")), ConstraintLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_filter, "id", "bt_filter")), ConstraintLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new i(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.bt_makeups_beauty, "id", "bt_makeups_beauty")), ConstraintLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new j(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.dismiss_view, "id", "dismiss_view")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new k(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        a aVar = this.k;
        this.k = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            aVar = (a) ZeusTransformUtils.preCheckCast(s.g(this.j.b()), a.class, "com.byted.broadcast.lite");
        }
        b(aVar);
        i();
        if (this.j.b().contains(a.FILTER)) {
            j();
        }
        if (this.j.b().contains(a.MAKEUPS)) {
            k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveBeautyFilterDialogFragment.this.b(a.BEAUTY);
            LiveBeautyFilterDialogFragment.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveBeautyFilterDialogFragment.this.b(a.FILTER);
            LiveBeautyFilterDialogFragment.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveBeautyFilterDialogFragment.this.b(a.MAKEUPS);
            LiveBeautyFilterDialogFragment.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveBeautyFilterDialogFragment.this.dismiss();
        }
    }

    private final void a(a aVar) {
        if (com.bytedance.android.live.effect.b.f3798c[aVar.ordinal()] == 1) {
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.content_foreground_layout, "id", "content_foreground_layout")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            View _$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.content_background_view, "id", "content_background_view"));
            if (_$_findCachedViewById != null) {
                _$_findCachedViewById.setVisibility(8);
            }
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.content_layout, "id", "content_layout")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
                return;
            }
            return;
        }
        FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.content_foreground_layout, "id", "content_foreground_layout")), FrameLayout.class, "com.byted.broadcast.lite");
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(8);
        }
        View _$_findCachedViewById2 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.content_background_view, "id", "content_background_view"));
        if (_$_findCachedViewById2 != null) {
            _$_findCachedViewById2.setVisibility(0);
        }
        FrameLayout frameLayout4 = (FrameLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.content_layout, "id", "content_layout")), FrameLayout.class, "com.byted.broadcast.lite");
        if (frameLayout4 != null) {
            frameLayout4.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(a aVar) {
        Fragment fragment;
        Fragment findFragmentByTag;
        Fragment findFragmentByTag2;
        Fragment findFragmentByTag3;
        Fragment findFragmentByTag4;
        if (this.k == aVar) {
            return;
        }
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        kotlin.jvm.internal.l.b(beginTransaction, "childFragmentManager.beginTransaction()");
        String str = "LiveSmallItemBeautyVideoV2Fragment";
        if (aVar != a.BEAUTY_V2 && (findFragmentByTag4 = getChildFragmentManager().findFragmentByTag("LiveSmallItemBeautyVideoV2Fragment")) != null) {
            beginTransaction.hide(findFragmentByTag4);
        }
        if (aVar != a.BEAUTY && (findFragmentByTag3 = getChildFragmentManager().findFragmentByTag("PreViewBeautyFragment")) != null) {
            beginTransaction.hide(findFragmentByTag3);
        }
        if (aVar != a.FILTER && (findFragmentByTag2 = getChildFragmentManager().findFragmentByTag("PreViewFilterFragment")) != null) {
            beginTransaction.hide(findFragmentByTag2);
        }
        if (aVar != a.MAKEUPS && (findFragmentByTag = getChildFragmentManager().findFragmentByTag("PreViewMakeupsBeautyFragment")) != null) {
            beginTransaction.hide(findFragmentByTag);
        }
        int mapRes = ZeusTransformUtils.mapRes(R.id.content_layout, "id", "content_layout");
        a(aVar);
        int i2 = com.bytedance.android.live.effect.b.d[aVar.ordinal()];
        if (i2 == 1) {
            fragment = (Fragment) ZeusTransformUtils.preCheckCast(d(), Fragment.class, "com.byted.broadcast.lite");
            mapRes = ZeusTransformUtils.mapRes(R.id.content_foreground_layout, "id", "content_foreground_layout");
        } else if (i2 == 2) {
            Fragment fragment2 = (Fragment) ZeusTransformUtils.preCheckCast(a(), Fragment.class, "com.byted.broadcast.lite");
            IHostLiveService b2 = LiveEffectContext.f3807a.a().b();
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put("event_page", this.f3770c);
            b2.a("livesdk_beauty_tab_show", hashMap);
            fragment = fragment2;
            str = "PreViewBeautyFragment";
        } else if (i2 == 3) {
            Fragment fragment3 = (Fragment) ZeusTransformUtils.preCheckCast(c(), Fragment.class, "com.byted.broadcast.lite");
            IHostLiveService b3 = LiveEffectContext.f3807a.a().b();
            HashMap<String, String> hashMap2 = new HashMap<>();
            hashMap2.put("event_page", this.f3770c);
            b3.a("livesdk_filter_tab_show", hashMap2);
            fragment = fragment3;
            str = "PreViewFilterFragment";
        } else {
            if (i2 != 4) {
                throw new kotlin.l();
            }
            Fragment fragment4 = (Fragment) ZeusTransformUtils.preCheckCast(b(), Fragment.class, "com.byted.broadcast.lite");
            IHostLiveService b4 = LiveEffectContext.f3807a.a().b();
            HashMap<String, String> hashMap3 = new HashMap<>();
            hashMap3.put("event_page", this.f3770c);
            b4.a("livesdk_makeup_tab_show", hashMap3);
            fragment = fragment4;
            str = "PreViewMakeupsBeautyFragment";
        }
        Fragment findFragmentByTag5 = getChildFragmentManager().findFragmentByTag(str);
        if (findFragmentByTag5 == null) {
            beginTransaction.add(mapRes, fragment, str);
        } else {
            beginTransaction.show(findFragmentByTag5);
        }
        beginTransaction.commitNowAllowingStateLoss();
        this.k = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        if (this.k != a.BEAUTY && this.k != a.BEAUTY_V2) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_beauty, "id", "tv_beauty")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "tv_beauty");
            textView.setAlpha(0.5f);
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_beauty, "id", "tv_beauty")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView2, "tv_beauty");
            a(textView2, true);
            View _$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_beauty_indicator, "id", "iv_beauty_indicator"));
            kotlin.jvm.internal.l.b(_$_findCachedViewById, "iv_beauty_indicator");
            _$_findCachedViewById.setVisibility(8);
        }
        if (this.k != a.FILTER) {
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_filter, "id", "tv_filter")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView3, "tv_filter");
            textView3.setAlpha(0.5f);
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_filter, "id", "tv_filter")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView4, "tv_filter");
            a(textView4, true);
            View _$_findCachedViewById2 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_filter_indicator, "id", "iv_filter_indicator"));
            kotlin.jvm.internal.l.b(_$_findCachedViewById2, "iv_filter_indicator");
            _$_findCachedViewById2.setVisibility(8);
        }
        if (this.k != a.MAKEUPS) {
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_makeups_beauty, "id", "tv_makeups_beauty")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView5, "tv_makeups_beauty");
            textView5.setAlpha(0.5f);
            TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_makeups_beauty, "id", "tv_makeups_beauty")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView6, "tv_makeups_beauty");
            a(textView6, true);
            View _$_findCachedViewById3 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_makeups_beauty_indicator, "id", "iv_makeups_beauty_indicator"));
            kotlin.jvm.internal.l.b(_$_findCachedViewById3, "iv_makeups_beauty_indicator");
            _$_findCachedViewById3.setVisibility(8);
        }
        a aVar = this.k;
        if (aVar == null) {
            return;
        }
        int i2 = com.bytedance.android.live.effect.b.e[aVar.ordinal()];
        if (i2 == 1) {
            TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_beauty, "id", "tv_beauty")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView7, "tv_beauty");
            textView7.setAlpha(1.0f);
            TextView textView8 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_beauty, "id", "tv_beauty")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView8, "tv_beauty");
            a(textView8, false);
            if (this.j.b().size() != 1) {
                View _$_findCachedViewById4 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_beauty_indicator, "id", "iv_beauty_indicator"));
                kotlin.jvm.internal.l.b(_$_findCachedViewById4, "iv_beauty_indicator");
                _$_findCachedViewById4.setVisibility(0);
                return;
            }
            return;
        }
        if (i2 == 2) {
            TextView textView9 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_filter, "id", "tv_filter")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView9, "tv_filter");
            textView9.setAlpha(1.0f);
            TextView textView10 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_filter, "id", "tv_filter")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView10, "tv_filter");
            a(textView10, false);
            if (this.j.b().size() != 1) {
                View _$_findCachedViewById5 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_filter_indicator, "id", "iv_filter_indicator"));
                kotlin.jvm.internal.l.b(_$_findCachedViewById5, "iv_filter_indicator");
                _$_findCachedViewById5.setVisibility(0);
                return;
            }
            return;
        }
        if (i2 != 3) {
            return;
        }
        TextView textView11 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_makeups_beauty, "id", "tv_makeups_beauty")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView11, "tv_makeups_beauty");
        textView11.setAlpha(1.0f);
        TextView textView12 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_makeups_beauty, "id", "tv_makeups_beauty")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView12, "tv_makeups_beauty");
        a(textView12, false);
        if (this.j.b().size() != 1) {
            View _$_findCachedViewById6 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_makeups_beauty_indicator, "id", "iv_makeups_beauty_indicator"));
            kotlin.jvm.internal.l.b(_$_findCachedViewById6, "iv_makeups_beauty_indicator");
            _$_findCachedViewById6.setVisibility(0);
        }
    }

    private final void a(TextView textView, boolean z) {
        if (LiveComposerMonitor.b()) {
            textView.setTypeface(Typeface.defaultFromStyle(!z ? 1 : 0));
        } else {
            textView.setTypeface(Typeface.defaultFromStyle(0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        if (com.bytedance.android.live.effect.h.a().d()) {
            View _$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.filter_dot, "id", "filter_dot"));
            kotlin.jvm.internal.l.b(_$_findCachedViewById, "filter_dot");
            _$_findCachedViewById.setVisibility(0);
        } else {
            View _$_findCachedViewById2 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.filter_dot, "id", "filter_dot"));
            kotlin.jvm.internal.l.b(_$_findCachedViewById2, "filter_dot");
            _$_findCachedViewById2.setVisibility(8);
        }
    }

    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/effect/LiveBeautyFilterDialogFragment$changeMakeupsDotVisibility$1", "Lcom/bytedance/android/live/effect/api/ILiveStickerPresenter$SyncStickerListener;", "onSyncStickersFailed", "", "onSyncStickersSuccess", "effectCategoryResponseList", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectChannelResponse;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements i.c {
        e() {
        }

        @Override // com.bytedance.android.live.effect.b.i.c
        public void a(EffectChannelResponse effectChannelResponse) {
            if (!LiveBeautyFilterDialogFragment.this.isViewValid() || effectChannelResponse == null) {
                return;
            }
            LiveBeautyFilterDialogFragment.this.a(effectChannelResponse, 0);
        }

        @Override // com.bytedance.android.live.effect.b.i.c
        public void a() {
            if (LiveBeautyFilterDialogFragment.this.isViewValid()) {
                View _$_findCachedViewById = LiveBeautyFilterDialogFragment.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.makeups_dot, "id", "makeups_dot"));
                kotlin.jvm.internal.l.b(_$_findCachedViewById, "makeups_dot");
                _$_findCachedViewById.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        LiveEffectContext.f3807a.c().a().a(StickerPanel.f, (i.c) ZeusTransformUtils.preCheckCast(new e(), i.c.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(EffectChannelResponse effectChannelResponse, int i2) {
        if (i2 >= effectChannelResponse.getAllCategoryEffects().size() || i2 == 30) {
            if (isViewValid()) {
                View _$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.makeups_dot, "id", "makeups_dot"));
                kotlin.jvm.internal.l.b(_$_findCachedViewById, "makeups_dot");
                _$_findCachedViewById.setVisibility(8);
                return;
            }
            return;
        }
        LiveEffectContext.f3807a.c().c().a((Effect) ZeusTransformUtils.preCheckCast(effectChannelResponse.getAllCategoryEffects().get(i2), Effect.class, "com.byted.broadcast.lite"), (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.preCheckCast(new o(effectChannelResponse, i2), com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/live/effect/LiveBeautyFilterDialogFragment$showRedPoint$1", "Lcom/ss/android/ugc/effectmanager/effect/listener/IIsTagNeedUpdatedListener;", "onTagNeedNotUpdate", "", "onTagNeedUpdate", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class o implements com.ss.android.ugc.effectmanager.effect.b.e {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ EffectChannelResponse f3794b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3795c;

        o(EffectChannelResponse effectChannelResponse, int i) {
            this.f3794b = effectChannelResponse;
            this.f3795c = i;
        }

        public void a() {
            LiveBeautyFilterDialogFragment.this.a(this.f3794b, this.f3795c + 1);
        }

        public void b() {
            if (LiveBeautyFilterDialogFragment.this.isViewValid()) {
                View _$_findCachedViewById = LiveBeautyFilterDialogFragment.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.makeups_dot, "id", "makeups_dot"));
                kotlin.jvm.internal.l.b(_$_findCachedViewById, "makeups_dot");
                _$_findCachedViewById.setVisibility(0);
            }
        }
    }

    /* compiled from: LiveBeautyFilterDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/effect/LiveBeautyFilterDialogFragment$Companion;", "", "()V", "CONTENT_FRAGMENT_TAG", "", "TAG", "newInstance", "Lcom/bytedance/android/live/effect/LiveBeautyFilterDialogFragment;", "onItemClickListener", "Lcom/bytedance/android/live/effect/adapter/LiveFilterAdapter$OnItemClickListener;", "template", "Lcom/bytedance/android/live/effect/template/BeautyFilterDialogTemplate;", "eventPage", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
