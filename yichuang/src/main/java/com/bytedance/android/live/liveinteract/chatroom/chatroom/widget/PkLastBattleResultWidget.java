package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.widget.widget.PKLastBattleResultLayout;
import com.bytedance.android.livesdk.chatroom.widget.RoomWidget;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PkLastBattleResultWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PkLastBattleResultWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/RoomWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "needLog", "", "resultLayout", "Lcom/bytedance/android/live/liveinteract/widget/widget/PKLastBattleResultLayout;", "handlePosition", "", "onChanged", "t", "onCreate", "onDestroy", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkLastBattleResultWidget extends RoomWidget implements Observer<d> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5324a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private PKLastBattleResultLayout f5325b;

    /* renamed from: c, reason: collision with root package name */
    private CompositeDisposable f5326c = new CompositeDisposable();

    /* compiled from: PkLastBattleResultWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PkLastBattleResultWidget$Companion;", "", "()V", "DEFAULT_MARGIN", "", "RESULT_HEIGHT", "RESULT_WIDTH", "TAG", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(d dVar) {
        a((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"));
    }

    public void onCreate() {
        super.onCreate();
        Context context = this.context;
        l.b(context, "context");
        this.f5325b = new PKLastBattleResultLayout(context, (AttributeSet) null, 0, 6, (g) null);
        this.containerView.addView((View) ZeusTransformUtils.preCheckCast(this.f5325b, View.class, "com.byted.broadcast.lite"), new ViewGroup.LayoutParams(an.a(80.0f), an.a(24.0f)));
        com.bytedance.android.live.linkpk.c.h().a("data_pk_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        a();
    }

    public void onDestroy() {
        com.bytedance.android.live.linkpk.c.h().a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.f5326c.clear();
        super.onDestroy();
    }

    private final void a() {
        ViewGroup viewGroup = this.containerView;
        ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
        ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent, ViewGroup.class) ? parent : null, ViewGroup.class, "com.byted.broadcast.lite");
        if (viewGroup2 != null) {
            int width = viewGroup2.getWidth();
            if (width == -1) {
                width = an.b();
            }
            int i = width / 4;
            UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), -3, -3, ((width - an.a(80.0f)) / 2) + 0, an.a(10.0f) + 0);
        }
    }

    public void a(d dVar) {
        BattleSetting battleSetting;
        if ((dVar != null ? dVar.b() : null) == null) {
            return;
        }
        if (l.a(dVar != null ? dVar.a() : null, "data_pk_state")) {
            a();
            if (((c.f) ZeusTransformUtils.preCheckCast(dVar.b(), c.f.class, "com.byted.broadcast.lite")) == c.f.FINISHED && (battleSetting = com.bytedance.android.live.linkpk.c.h().bn) != null && battleSetting.needShowLastResult()) {
                ViewGroup viewGroup = this.containerView;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                PKLastBattleResultLayout pKLastBattleResultLayout = this.f5325b;
                if (pKLastBattleResultLayout != null) {
                    pKLastBattleResultLayout.a();
                    return;
                }
                return;
            }
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
        }
    }
}
