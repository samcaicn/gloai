package com.bytedance.android.live.liveinteract.widget.widget;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkGradeView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.utils.LargeFontUtils;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: PkGuestInfoLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001+B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0012J\b\u0010\u001f\u001a\u00020\u001bH\u0002J\b\u0010 \u001a\u00020\u001bH\u0014J\u0006\u0010!\u001a\u00020\u001bJ\u000e\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\u001bJ\u0016\u0010&\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0012J\u000e\u0010'\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0012J\u000e\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020*R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006,"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkGuestInfoLayout;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "hasScaled", "", "getHasScaled", "()Z", "setHasScaled", "(Z)V", "hasSetLabelText", "getHasSetLabelText", "setHasSetLabelText", "follow", "", "user", "Lcom/bytedance/android/live/base/model/user/User;", "isAnchor", "init", "onDetachedFromWindow", "playGuestInfoAnimation", "setConsecutiveWinCount", "winCount", "", "setConsecutiveWinInterrupt", "setUser", "updateFollow", "updateGrade", "battleUserInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleUserInfo;", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkGuestInfoLayout extends RelativeLayout {
    public static final a a = new a(null);
    private CompositeDisposable b;
    private boolean c;
    private boolean d;
    private HashMap e;

    public View a(int i) {
        if (this.e == null) {
            this.e = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkGuestInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "followPair", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<FollowPair> {
        public static final b a = new b();

        b() {
        }

        public final void a(FollowPair followPair) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkGuestInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
            if (!ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
                th = null;
            }
            com.bytedance.android.live.base.c_.b bVar = (com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PkGuestInfoLayout.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bVar.c());
            } else {
                com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PkGuestInfoLayout.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_live_follow_failed, "string", "ttlive_live_follow_failed"));
            }
        }
    }

    /* compiled from: PkGuestInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "followPair", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<FollowPair> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
        }

        public final void a(FollowPair followPair) {
            kotlin.jvm.internal.l.d(followPair, "followPair");
            PkGuestInfoLayout.this.a(followPair.followStatus > 0);
        }
    }

    /* compiled from: PkGuestInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkGuestInfoLayout$Companion;", "", "()V", "HEAD_VIEW_SIZE_SCALE_BEFORE", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* renamed from: getCompositeDisposable, reason: from getter */
    public final CompositeDisposable getB() {
        return this.b;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        kotlin.jvm.internal.l.d(compositeDisposable, "<set-?>");
        this.b = compositeDisposable;
    }

    /* renamed from: getHasScaled, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    public final void setHasScaled(boolean z) {
        this.c = z;
    }

    /* renamed from: getHasSetLabelText, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    public final void setHasSetLabelText(boolean z) {
        this.d = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkGuestInfoLayout(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4)
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.b = r3
            r2.c()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PkGuestInfoLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void c() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_guestinfo, "layout", "ttlive_view_pk_guestinfo"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
        this.c = false;
        this.d = false;
    }

    public final void a(User user, boolean z) {
        kotlin.jvm.internal.l.d(user, "user");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "tv_nick_name");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(user.getRealNickName(), CharSequence.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.chatroom.utils.l.b((VHeadView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), VHeadView.class, "com.byted.broadcast.lite"), user.getAvatarThumb(), an.a(28.0f), an.a(28.0f), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        float a2 = af.a();
        if (a2 > 1) {
            int i = (int) (28 * a2);
            UIUtils.updateLayout((VHeadView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), VHeadView.class, "com.byted.broadcast.lite"), i, i);
        }
        PkGradeView pkGradeView = (PkGradeView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_container, "id", "grade_container")), PkGradeView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(pkGradeView, "grade_container");
        if (pkGradeView.getVisibility() == 0) {
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView2, "tv_address");
            textView2.setVisibility(8);
        } else {
            String city = user.getCity();
            kotlin.jvm.internal.l.b(city, "user.city");
            if (((CharSequence) ZeusTransformUtils.preCheckCast(city, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                if (!this.c) {
                    TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(textView3, "tv_address");
                    textView3.setVisibility(0);
                }
                if (!this.d) {
                    TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(textView4, "tv_address");
                    textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(user.getCity(), CharSequence.class, "com.byted.broadcast.lite"));
                }
                this.d = true;
            } else if (!this.d) {
                TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView5, "tv_address");
                textView5.setVisibility(8);
            }
        }
        if (user.isVcdContentAuthorized() && user.isVcdRelationAuthorized()) {
            a(user.isFollowing());
            ((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_follow, "id", "iv_follow")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(user, z), View.OnClickListener.class, "com.byted.broadcast.lite"));
            a(ZeusTransformUtils.mapRes(R.id.view_follow, "id", "view_follow")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(user, z), View.OnClickListener.class, "com.byted.broadcast.lite"));
            this.b.add(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().c(user.getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite")));
            return;
        }
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_follow, "id", "iv_follow")), ImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(imageView, "iv_follow");
        imageView.setVisibility(8);
        View a3 = a(ZeusTransformUtils.mapRes(R.id.view_follow, "id", "view_follow"));
        kotlin.jvm.internal.l.b(a3, "view_follow");
        a3.setVisibility(4);
    }

    /* compiled from: PkGuestInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        final /* synthetic */ User b;
        final /* synthetic */ boolean c;

        d(User user, boolean z) {
            this.b = user;
            this.c = z;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PkGuestInfoLayout.this.b(this.b, this.c);
        }
    }

    /* compiled from: PkGuestInfoLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements View.OnClickListener {
        final /* synthetic */ User b;
        final /* synthetic */ boolean c;

        e(User user, boolean z) {
            this.b = user;
            this.c = z;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PkGuestInfoLayout.this.b(this.b, this.c);
        }
    }

    public final void setConsecutiveWinCount(long winCount) {
        if (winCount > 99) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "tv_address");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_consecutive_upper_limit_win_count, "string", "ttlive_interact_pk_consecutive_upper_limit_win_count")), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView2, "tv_address");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_consecutive_win_count, "string", "ttlive_interact_pk_consecutive_win_count"), new Object[]{Long.valueOf(winCount)}), CharSequence.class, "com.byted.broadcast.lite"));
        }
        this.d = true;
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView3, "tv_address");
        textView3.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_guest_consecutive_win_info, "drawable", "ttlive_bg_pk_guest_consecutive_win_info")));
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#B3000000"));
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite")).setTextSize(1, 8.0f);
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite")).setPadding(an.a(5.0f), 0, an.a(5.0f), 0);
        if (!this.c) {
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView4, "tv_address");
            textView4.setVisibility(0);
        }
        PkGradeView pkGradeView = (PkGradeView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_container, "id", "grade_container")), PkGradeView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(pkGradeView, "grade_container");
        if (pkGradeView.getVisibility() == 0) {
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView5, "tv_address");
            textView5.setVisibility(8);
        }
    }

    public final void a() {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "tv_address");
        textView.setVisibility(8);
    }

    public final void b(User user, boolean z) {
        kotlin.jvm.internal.l.d(user, "user");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("to_user_id", user.getId().toString());
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        String linkConnectionType = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getLinkConnectionType();
        kotlin.jvm.internal.l.b(linkConnectionType, "ServiceManager.getServic….java).linkConnectionType");
        map.put("connection_type", linkConnectionType);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        String linkAnchorCount = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkAnchorCount();
        kotlin.jvm.internal.l.b(linkAnchorCount, "ServiceManager.getServic…ass.java).linkAnchorCount");
        map2.put("anchor_cnt", linkAnchorCount);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_follow", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class, com.bytedance.android.livesdk.log.model.LiveShareLog.class, u.class, com.bytedance.android.livesdk.log.model.j.a(), com.bytedance.android.livesdk.u.c.m.class});
        HashMap hashMap2 = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("follow_anchor_id", user.getId().toString());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("follow_identity", z ? "anchor" : "audience");
        com.bytedance.android.livesdk.log.h a4 = com.bytedance.android.livesdk.log.h.a();
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        kotlin.jvm.internal.l.b(h, "LinkCrossRoomDataHolder.inst()");
        a4.a("livesdk_connection_counterpart_follow", map3, new Object[]{h.l(), Room.class, s.class});
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_2_1_follow, "string", "ttlive_core_login_dialog_2_1_follow"))).setFromType(-1).setEnterFrom("pk").setSource("guest").build()).subscribe((Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), Observer.class, "com.byted.broadcast.lite"));
        } else {
            this.b.add(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(((b.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.user.m.a().a(user.getId()), b.a.class, "com.byted.broadcast.lite")).c()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    public final void a(boolean z) {
        if (z) {
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_follow, "id", "iv_follow")), ImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(imageView, "iv_follow");
            imageView.setVisibility(8);
            View a2 = a(ZeusTransformUtils.mapRes(R.id.view_follow, "id", "view_follow"));
            kotlin.jvm.internal.l.b(a2, "view_follow");
            a2.setVisibility(4);
            return;
        }
        ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_follow, "id", "iv_follow")), ImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(imageView2, "iv_follow");
        imageView2.setVisibility(0);
        View a3 = a(ZeusTransformUtils.mapRes(R.id.view_follow, "id", "view_follow"));
        kotlin.jvm.internal.l.b(a3, "view_follow");
        a3.setVisibility(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.clear();
    }

    public final void a(BattleUserInfo battleUserInfo) {
        List list;
        kotlin.jvm.internal.l.d(battleUserInfo, "battleUserInfo");
        if (!PkStarActivityInfoLayout.a.a() || (list = battleUserInfo.tagList) == null) {
            return;
        }
        if (!(list.size() > 0)) {
            list = null;
        }
        if (list != null) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_address, "id", "tv_address")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "tv_address");
            textView.setVisibility(8);
            PkGradeView pkGradeView = (PkGradeView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_container, "id", "grade_container")), PkGradeView.class, "com.byted.broadcast.lite");
            Object obj = list.get(0);
            kotlin.jvm.internal.l.b(obj, "it[0]");
            pkGradeView.a((BattleRivalTag) ZeusTransformUtils.preCheckCast(obj, BattleRivalTag.class, "com.byted.broadcast.lite"), 2);
            PkGradeView pkGradeView2 = (PkGradeView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_container, "id", "grade_container")), PkGradeView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(pkGradeView2, "grade_container");
            pkGradeView2.setVisibility(0);
        }
    }
}
