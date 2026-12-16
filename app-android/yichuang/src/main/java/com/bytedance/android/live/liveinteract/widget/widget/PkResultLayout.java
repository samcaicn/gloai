package com.bytedance.android.live.liveinteract.widget.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkGradeChangeResultView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.BattleStarActivityGradeChange;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: PkResultLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0014J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J2\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001d\u001a\u00020\u0012J\u001c\u0010\u001e\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkResultLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "TRANSLATEX", "", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "init", "", "isInTeamPk", "", "anchorInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleUserInfo;", "onDetachedFromWindow", "playGradeChangeResultAnim", "setResult", "result", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder$PkResult;", "skinType", "", "starCount", "isAnchor", "teamPkResultAnim", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkResultLayout extends ConstraintLayout {
    public static final a a = new a(null);
    private static String d = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/DY_pk_draw.webp";
    private static String e = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/DY_pk_win.webp";
    private static String f = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/DY_pk_lose.webp";
    private final float b;
    private CompositeDisposable c;
    private HashMap g;

    /* JADX WARN: Multi-variable type inference failed */
    public View a(int i) {
        if (this.g == null) {
            this.g = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.g.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: PkResultLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* compiled from: PkResultLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "aLong", "", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<Long> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            BattleSetting battleSetting;
            PkResultLayout pkResultLayout = PkResultLayout.this;
            if (pkResultLayout == null) {
                return;
            }
            UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(pkResultLayout.a(ZeusTransformUtils.mapRes(R.id.result_center, "id", "result_center")), HSImageView.class, "com.byted.broadcast.lite"), 4);
            UIUtils.setViewVisibility((PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(PkResultLayout.this.a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite"), 8);
            UIUtils.setViewVisibility((TextView) ZeusTransformUtils.preCheckCast(PkResultLayout.this.a(ZeusTransformUtils.mapRes(R.id.tv_score, "id", "tv_score")), TextView.class, "com.byted.broadcast.lite"), 4);
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            if (h == null || (battleSetting = h.bn) == null || !battleSetting.punishOptimizeOn) {
                return;
            }
            String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
            com.bytedance.android.livesdk.ao.c<HashMap<String, Integer>> cVar = com.bytedance.android.livesdk.ao.b.bA;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.PK_DISCONNECT_TOAST_COUNT");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(cVar.getValue(), HashMap.class, "com.byted.broadcast.lite")).get(b), Integer.class, "com.byted.broadcast.lite");
            if (num == null) {
                num = 0;
            }
            kotlin.jvm.internal.l.b(num, "LivePluginProperties.PK_…value[currentUserId] ?: 0");
            int intValue = num.intValue();
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(battleSetting.disconnectToastContent, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                return;
            }
            SettingKey<Integer> settingKey = LiveConfigSettingKeys.LIVE_PK_DISCONNECT_TOAST_COUNT_CONTROL;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…NNECT_TOAST_COUNT_CONTROL");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…TOAST_COUNT_CONTROL.value");
            if (kotlin.jvm.internal.l.a(intValue, ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue()) < 0) {
                au.a(battleSetting.disconnectToastContent, 5);
                com.bytedance.android.livesdk.ao.c<HashMap<String, Integer>> cVar2 = com.bytedance.android.livesdk.ao.b.bA;
                kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.PK_DISCONNECT_TOAST_COUNT");
                HashMap<String, Integer> hashMap = (HashMap) ZeusTransformUtils.preCheckCast(cVar2.getValue(), HashMap.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(hashMap, "countMap");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(b, Integer.valueOf(intValue + 1));
                com.bytedance.android.livesdk.ao.c<HashMap<String, Integer>> cVar3 = com.bytedance.android.livesdk.ao.b.bA;
                kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.PK_DISCONNECT_TOAST_COUNT");
                cVar3.setValue(hashMap);
            }
        }
    }

    /* compiled from: PkResultLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<Long> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            PkResultConsecutiveVictoryInfoLayout pkResultConsecutiveVictoryInfoLayout = (PkResultConsecutiveVictoryInfoLayout) ZeusTransformUtils.preCheckCast(PkResultLayout.this.a(ZeusTransformUtils.mapRes(R.id.layout_consecutive_victory_result, "id", "layout_consecutive_victory_result")), PkResultConsecutiveVictoryInfoLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(pkResultConsecutiveVictoryInfoLayout, "layout_consecutive_victory_result");
            pkResultConsecutiveVictoryInfoLayout.setVisibility(0);
            ((PkResultConsecutiveVictoryInfoLayout) ZeusTransformUtils.preCheckCast(PkResultLayout.this.a(ZeusTransformUtils.mapRes(R.id.layout_consecutive_victory_result, "id", "layout_consecutive_victory_result")), PkResultConsecutiveVictoryInfoLayout.class, "com.byted.broadcast.lite")).a();
        }
    }

    /* compiled from: PkResultLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<Throwable> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* compiled from: PkResultLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h<T> implements Consumer<Long> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            ((PkResultConsecutiveVictoryInfoLayout) ZeusTransformUtils.preCheckCast(PkResultLayout.this.a(ZeusTransformUtils.mapRes(R.id.layout_consecutive_victory_result, "id", "layout_consecutive_victory_result")), PkResultConsecutiveVictoryInfoLayout.class, "com.byted.broadcast.lite")).b();
        }
    }

    /* compiled from: PkResultLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PkResultLayout$Companion;", "", "()V", "PK_RESULT_CONSECUTIVE_WIN_INFO_ANIMATION_BEGIN_IN_TIME", "", "PK_RESULT_CONSECUTIVE_WIN_INFO_ANIMATION_BEGIN_OUT_TIME", "RESULT_DRAW_URL", "", "getRESULT_DRAW_URL", "()Ljava/lang/String;", "setRESULT_DRAW_URL", "(Ljava/lang/String;)V", "RESULT_LOSE_URL", "getRESULT_LOSE_URL", "setRESULT_LOSE_URL", "RESULT_WIN_URL", "getRESULT_WIN_URL", "setRESULT_WIN_URL", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkResultLayout(android.content.Context r3, android.util.AttributeSet r4) {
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
            r3 = 16
            float r3 = com.bytedance.android.live.core.utils.ay.a(r3)
            r2.b = r3
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.c = r3
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PkResultLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void a() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_result, "layout", "ttlive_view_pk_result"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setResult(com.bytedance.android.live.linkpk.c.e r17, long r18, long r20, com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 1262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PkResultLayout.setResult(com.bytedance.android.live.linkpk.c$e, long, long, com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo, boolean):void");
    }

    /* compiled from: PkResultLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0005H\u0014J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¨\u0006\u000b"}, d2 = {"com/bytedance/android/live/liveinteract/widget/widget/PkResultLayout$setResult$1", "Lcom/facebook/imagepipeline/datasource/BaseBitmapDataSubscriber;", "onFailureImpl", "", "dataSource", "Lcom/facebook/datasource/DataSource;", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "onNewResultImpl", "bitmap", "Landroid/graphics/Bitmap;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends com.facebook.imagepipeline.d.b {
        public void onFailureImpl(com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar) {
        }

        /* compiled from: PkResultLayout.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/graphics/Bitmap;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a<T> implements Consumer<Bitmap> {
            a() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
            }

            public final void a(Bitmap bitmap) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(PkResultLayout.this.a(ZeusTransformUtils.mapRes(R.id.tv_score, "id", "tv_score")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView, "tv_score");
                textView.setBackground((Drawable) ZeusTransformUtils.preCheckCast(new BitmapDrawable(bitmap), Drawable.class, "com.byted.broadcast.lite"));
            }
        }

        c() {
        }

        public void onNewResultImpl(Bitmap bitmap) {
            Disposable subscribe = Observable.just(bitmap != null ? bitmap.copy(Bitmap.Config.ARGB_8888, true) : null).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"));
            if (subscribe != null) {
                com.bytedance.android.live.core.rxutils.k.a(subscribe, PkResultLayout.this.c);
            }
        }
    }

    private final boolean a(BattleUserInfo battleUserInfo) {
        String str;
        if (battleUserInfo != null && (str = battleUserInfo.teamCoachScore) != null) {
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                str = null;
            }
            if (str != null) {
                return true;
            }
        }
        return false;
    }

    private final void a(BattleUserInfo battleUserInfo, c.e eVar) {
        String str;
        if (battleUserInfo == null || (str = battleUserInfo.teamCoachScore) == null) {
            return;
        }
        if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
            str = null;
        }
        if (str != null) {
            PkGradeChangeResultView pkGradeChangeResultView = (PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(pkGradeChangeResultView, "grade_change_result");
            pkGradeChangeResultView.setVisibility(0);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_score, "id", "tv_score")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "tv_score");
            textView.setVisibility(8);
            PkResultConsecutiveVictoryInfoLayout pkResultConsecutiveVictoryInfoLayout = (PkResultConsecutiveVictoryInfoLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.layout_consecutive_victory_result, "id", "layout_consecutive_victory_result")), PkResultConsecutiveVictoryInfoLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(pkResultConsecutiveVictoryInfoLayout, "layout_consecutive_victory_result");
            pkResultConsecutiveVictoryInfoLayout.setVisibility(8);
            ((PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite")).a(battleUserInfo.teamCoachScore, eVar);
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.c.isDisposed()) {
            return;
        }
        this.c.dispose();
    }

    private final void b(BattleUserInfo battleUserInfo) {
        String str;
        if (battleUserInfo != null) {
            PkGradeChangeResultView pkGradeChangeResultView = (PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(pkGradeChangeResultView, "grade_change_result");
            pkGradeChangeResultView.setVisibility(0);
            IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom != null) {
                User owner = currentRoom.getOwner();
                kotlin.jvm.internal.l.b(owner, "currentRoom.owner");
                str = owner.getId();
                kotlin.jvm.internal.l.b(str, "currentRoom.owner.id");
            } else {
                str = "";
            }
            BattleStarActivityGradeChange battleStarActivityGradeChange = (BattleStarActivityGradeChange) ZeusTransformUtils.preCheckCast((Object) null, BattleStarActivityGradeChange.class, "com.byted.broadcast.lite");
            if (com.bytedance.android.live.linkpk.c.h().aa != null) {
                battleStarActivityGradeChange = (BattleStarActivityGradeChange) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().aa.get(str), BattleStarActivityGradeChange.class, "com.byted.broadcast.lite");
            }
            if (battleStarActivityGradeChange != null) {
                ((PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite")).a(battleStarActivityGradeChange);
            } else {
                ((PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite")).a(battleUserInfo.gradeChange);
            }
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite"), "alpha", 0.0f, 1.0f);
        kotlin.jvm.internal.l.b(ofFloat, "alphaInAnimator");
        ofFloat.setDuration(300L);
        ofFloat.setStartDelay(50L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat((PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite"), "scaleX", 1.4f, 0.9f);
        kotlin.jvm.internal.l.b(ofFloat2, "ObjectAnimator.ofFloat(g…, SHRINK_FROM, SHRINK_TO)");
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite");
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat((PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite"), "scaleY", 1.4f, 0.9f);
        animator.setDuration(250L);
        kotlin.jvm.internal.l.b(ofFloat3, "shrinkScaleYAnimator");
        ofFloat3.setDuration(250L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animator, (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite"));
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat((PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite"), "scaleX", 0.9f, 1.0f);
        kotlin.jvm.internal.l.b(ofFloat4, "ObjectAnimator.ofFloat(g… ENLARGE_FROM, ONE_SCALE)");
        Animator animator2 = (Animator) ZeusTransformUtils.preCheckCast(ofFloat4, Animator.class, "com.byted.broadcast.lite");
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat((PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite"), "scaleY", 0.9f, 1.0f);
        animator2.setDuration(150L);
        kotlin.jvm.internal.l.b(ofFloat5, "enlargeScaleYAnimator");
        ofFloat5.setDuration(150L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(animator2, (Animator) ZeusTransformUtils.preCheckCast(ofFloat5, Animator.class, "com.byted.broadcast.lite"));
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat((PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite"), "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat((PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite"), "scaleX", 1.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat7, "ObjectAnimator.ofFloat(g…result, \"scaleX\", 1f, 0f)");
        Animator animator3 = (Animator) ZeusTransformUtils.preCheckCast(ofFloat7, Animator.class, "com.byted.broadcast.lite");
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat((PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite"), "scaleY", 1.0f, 0.0f);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat6, Animator.class, "com.byted.broadcast.lite"), animator3, (Animator) ZeusTransformUtils.preCheckCast(ofFloat8, Animator.class, "com.byted.broadcast.lite"));
        animatorSet3.setDuration(200L);
        animatorSet3.setStartDelay(1950L);
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(animatorSet2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(animatorSet3, Animator.class, "com.byted.broadcast.lite"));
        if (Build.VERSION.SDK_INT >= 21) {
            animatorSet4.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.4f, 0.8f, 0.74f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        animatorSet4.start();
        animatorSet4.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PkResultLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/liveinteract/widget/widget/PkResultLayout$playGradeChangeResultAnim$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            PkGradeChangeResultView pkGradeChangeResultView = (PkGradeChangeResultView) ZeusTransformUtils.preCheckCast(PkResultLayout.this.a(ZeusTransformUtils.mapRes(R.id.grade_change_result, "id", "grade_change_result")), PkGradeChangeResultView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(pkGradeChangeResultView, "grade_change_result");
            pkGradeChangeResultView.setVisibility(8);
            com.bytedance.android.live.linkpk.c.h().aa = (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, "com.byted.broadcast.lite");
        }
    }
}
