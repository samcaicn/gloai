package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Environment;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.q;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.LandscapeRootViewChangeEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarLandscapeBlockEvent;
import com.bytedance.android.livesdk.chatroom.event.aa;
import com.bytedance.android.livesdk.chatroom.record.IRecordDialog;
import com.bytedance.android.livesdk.chatroom.record.LiveRecordPreviewDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.LiveRecordWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.widget.LiveCircleProgressView;
import com.bytedance.android.livesdk.chatroom.widget.i;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.record.a;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.utils.bv;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveRecordWidget extends LiveRecyclableWidget implements DialogInterface.OnDismissListener, View.OnClickListener, WeakHandler.IHandler {
    private static int r = 73728;
    private static int s = 2097152;
    private static int t = 25;
    private static int u = 35;
    private static int v = 576;
    private static int w = 1024;
    private boolean A;
    private com.bytedance.android.live.pushstream.b B;
    private Intent C;
    private View E;
    private View F;
    private LiveCircleProgressView G;
    private View I;
    private View J;
    private View K;
    private TextView L;
    private TextView M;
    private View N;
    private View O;
    private boolean R;
    private Runnable T;
    private View U;
    private TextView a;
    private View b;
    private TextView c;
    private TextView d;
    private boolean e;
    private boolean f;
    private WeakHandler g;
    private com.bytedance.android.livesdk.record.a h;
    private IRecordDialog l;
    private String m;
    private boolean o;
    private boolean p;
    private a.b q;
    private Room z;
    private int i = 0;
    private int j = 5;
    private int k = 15;
    private boolean n = true;
    private int x = v;
    private int y = w;
    private boolean D = false;
    private boolean H = false;
    private long P = 0;
    private ValueAnimator Q = null;
    private CompositeDisposable S = new CompositeDisposable();
    private Observer<com.bytedance.ies.sdk.widgets.d> V = new Observer<com.bytedance.ies.sdk.widgets.d>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRecordWidget.1
        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
        }

        public void a(com.bytedance.ies.sdk.widgets.d dVar) {
            if (!LiveRecordWidget.this.isViewValid() || dVar == null) {
                return;
            }
            LiveRecordWidget.this.o = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
    };
    private a.b W = new AnonymousClass3();
    private i.a X = new i.a() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRecordWidget.4
        @Override // com.bytedance.android.livesdk.chatroom.widget.i.a
        public void a(String str) {
            if (LiveRecordWidget.this.l != null && LiveRecordWidget.this.l.a()) {
                LiveRecordWidget.this.l.dismissAllowingStateLoss();
                LiveRecordWidget.a(LiveRecordWidget.this, (IRecordDialog) null);
            }
            HashMap hashMap = new HashMap();
            hashMap.put("anchor_id", LiveRecordWidget.this.z.author().getId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(LiveRecordWidget.this.z.getId()));
            hashMap.put("clear_status", LiveRecordWidget.this.A ? "clear" : "not_clear");
            boolean z = LiveRecordWidget.this.f;
            String str2 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
            hashMap.put("is_anchor", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            if (LiveRecordWidget.this.w()) {
                str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            hashMap.put("room_orientation", str2);
            com.bytedance.android.livesdk.u.h.a().a("livesdk_pm_live_record_finish_save", hashMap, new Object[]{new s()});
        }

        @Override // com.bytedance.android.livesdk.chatroom.widget.i.a
        public void a(Object obj) {
            com.bytedance.android.live.core.b.a.e("LiveRecordWidget", "onSaveFailure:" + obj);
        }
    };

    static /* synthetic */ IRecordDialog a(LiveRecordWidget liveRecordWidget, IRecordDialog iRecordDialog) {
        IRecordDialog iRecordDialog2 = (IRecordDialog) ZeusTransformUtils.wrapperContextForParams(iRecordDialog, IRecordDialog.class, "com.byted.broadcast.lite");
        liveRecordWidget.l = iRecordDialog2;
        return iRecordDialog2;
    }

    public LiveRecordWidget(boolean z) {
        this.f = z;
        this.S.add(com.bytedance.android.livesdk.ak.a.a().a(LandscapeRootViewChangeEvent.class).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$lz0aEkzcyYLH_QuJvHOKNGjPWS0
            public final void accept(Object obj) {
                LiveRecordWidget.this.a((LandscapeRootViewChangeEvent) obj);
            }
        }));
    }

    public void a(com.bytedance.android.live.pushstream.b bVar) {
        this.B = (com.bytedance.android.live.pushstream.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite");
    }

    public void a(a.b bVar) {
        this.q = (a.b) ZeusTransformUtils.wrapperContextForParams(bVar, a.b.class, "com.byted.broadcast.lite");
    }

    public void a(View view) {
        this.K = view;
    }

    public void a(Object[] objArr) {
        this.z = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.g = new WeakHandler(this);
        d();
    }

    public void b(Object[] objArr) {
        this.R = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        DisplayMetrics a = an.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.context), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
        int i = a.heightPixels;
        int i2 = a.widthPixels;
        if (this.R) {
            int i3 = v;
            this.x = i3;
            this.y = (int) (i3 * (i / i2));
        } else {
            int i4 = v;
            this.y = i4;
            this.x = (int) (i4 * (i2 / i));
        }
        getDataCenter().b("data_keyboard_status", this.V);
        a(ToolbarLandscapeBlockEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRecordWidget$ynJWu-PIHtQXoaM1AVPeFyrmB18
            public final void accept(Object obj) {
                LiveRecordWidget.this.a((ToolbarLandscapeBlockEvent) obj);
            }
        });
        a(aa.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRecordWidget$29vyaJz898U1df7VvyLSJPSg6ec
            public final void accept(Object obj) {
                LiveRecordWidget.this.a((aa) obj);
            }
        });
    }

    public int getLayoutId() {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.z = room;
        if (this.f && (room == null || room.getStreamType() != LiveMode.THIRD_PARTY)) {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_record_bottom_bar_broadcast, "layout", "ttlive_view_live_record_bottom_bar_broadcast");
        }
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_record_bottom_bar, "layout", "ttlive_view_live_record_bottom_bar");
    }

    private void d() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_RECORD_MIN_DURATION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_RECORD_MAX_DURATION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue < 1 || intValue > intValue2) {
            return;
        }
        this.j = intValue;
        this.k = intValue2;
    }

    private void e() {
        if (this.e) {
            return;
        }
        this.a = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.record_hint, "id", "record_hint")), TextView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.record_watch, "id", "record_watch")), TextView.class, "com.byted.broadcast.lite");
        this.E = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ll_record_watch, "id", "ll_record_watch"));
        this.F = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_start, "id", "iv_start"));
        this.U = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.record_bottom_bar, "id", "record_bottom_bar"));
        this.I = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.new_bg_dismiss_view, "id", "new_bg_dismiss_view"));
        this.b = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel"));
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_clear_screen, "id", "tv_clear_screen")), TextView.class, "com.byted.broadcast.lite");
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.F.setOnClickListener(this);
        this.E.setOnClickListener(this);
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.dismiss_view, "id", "dismiss_view"));
        this.O = findViewById;
        findViewById.setOnClickListener(this);
        View findViewById2 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.bg_interaction_view, "id", "bg_interaction_view"));
        this.N = findViewById2;
        findViewById2.setOnClickListener(this);
        LiveCircleProgressView liveCircleProgressView = (LiveCircleProgressView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.record_progress, "id", "record_progress")), LiveCircleProgressView.class, "com.byted.broadcast.lite");
        this.G = liveCircleProgressView;
        liveCircleProgressView.setProgressColor(-1);
        this.G.setCircleWidth(an.a(2.0f));
        this.G.setBgCircleWidth(an.a(2.0f));
        this.G.setBgCircleColor(1308622847);
        this.G.setMaxProgress(this.k * 1000);
        this.J = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ll_record_user_info, "id", "ll_record_user_info"));
        Room room = this.z;
        if (room != null && room.getOwner() != null) {
            this.L = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark_label, "id", "tv_water_mark_label")), TextView.class, "com.byted.broadcast.lite");
            this.M = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark_id, "id", "tv_water_mark_id")), TextView.class, "com.byted.broadcast.lite");
            UIUtils.setText(this.L, ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_water_mark_label, "string", "ttlive_live_record_water_mark_label"), this.z.getOwner().getNickName()));
            UIUtils.setText(this.M, ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_water_mark_id, "string", "ttlive_live_record_water_mark_id"), this.z.getOwner().displayId));
        }
        this.J.setVisibility(8);
        if (com.bytedance.android.livesdk.utils.b.a.a(w())) {
            UIUtils.setViewVisibility(this.I, 0);
            this.U.setBackground(null);
            this.I.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_landscape_record_gradient_new, "drawable", "ttlive_bg_landscape_record_gradient_new")));
            this.N.setBackgroundColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_transparent, "color", "ttlive_transparent")));
            UIUtils.updateLayoutMargin(this.E, -3, an.a(15.0f), -3, -3);
        }
        this.e = true;
        if (this.T == null || com.bytedance.android.livesdk.utils.b.b.a(this.f, this.z.isMediaRoom())) {
            return;
        }
        this.T.run();
    }

    private void f() {
        if (w() || !com.bytedance.android.livesdk.utils.b.b.a(this.f, this.z.isMediaRoom())) {
            return;
        }
        if (this.A || ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.du.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            a(an.a(14.0f));
        } else {
            a(an.a(188.0f));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int mapRes = ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel");
        int id = view.getId();
        String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        if (mapRes == id || ZeusTransformUtils.mapRes(R.id.dismiss_view, "id", "dismiss_view") == view.getId()) {
            o();
            HashMap hashMap = new HashMap();
            hashMap.put("anchor_id", this.z.author().getId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.z.getId()));
            hashMap.put("is_recording", IHostAction.IBeautyValueChangeService.GENDER_MALE);
            hashMap.put("is_anchor", this.f ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            if (w()) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            hashMap.put("room_orientation", str);
            com.bytedance.android.livesdk.u.h.a().a("livesdk_pm_live_record_cancel_click", hashMap, new Object[]{new s()});
            return;
        }
        if (ZeusTransformUtils.mapRes(R.id.tv_clear_screen, "id", "tv_clear_screen") == view.getId()) {
            a(true);
            return;
        }
        if (ZeusTransformUtils.mapRes(R.id.iv_start, "id", "iv_start") == view.getId()) {
            k();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("anchor_id", this.z.author().getId());
            hashMap2.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.z.getId()));
            hashMap2.put("is_anchor", this.f ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            if (w()) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            hashMap2.put("room_orientation", str);
            com.bytedance.android.livesdk.u.h.a().a("livesdk_pm_live_record_button_click", hashMap2, new Object[]{new s()});
            return;
        }
        if (ZeusTransformUtils.mapRes(R.id.ll_record_watch, "id", "ll_record_watch") == view.getId()) {
            if (this.i < this.j) {
                au.a(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_3s_hint, "string", "ttlive_live_record_3s_hint"), Integer.valueOf(this.j)));
                return;
            }
            b(true);
            HashMap hashMap3 = new HashMap();
            hashMap3.put("anchor_id", this.z.author().getId());
            hashMap3.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.z.getId()));
            hashMap3.put("clear_status", this.A ? "clear" : "not_clear");
            hashMap3.put("is_anchor", this.f ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            if (w()) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            hashMap3.put("room_orientation", str);
            com.bytedance.android.livesdk.u.h.a().a("livesdk_pm_live_record_finish", hashMap3, new Object[]{new s()});
        }
    }

    private void a(boolean z) {
        int i;
        String str;
        this.A = !this.A;
        com.bytedance.android.livesdk.al.h.k().j().setClearScreen(this.A);
        TextView textView = this.c;
        if (this.A) {
            i = R.drawable.ttlive_ic_live_clear_screen_on;
            str = "ttlive_ic_live_clear_screen_on";
        } else {
            i = R.drawable.ttlive_ic_live_clear_screen_off;
            str = "ttlive_ic_live_clear_screen_off";
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(0, ZeusTransformUtils.mapRes(i, "drawable", str), 0, 0);
        View view = this.J;
        if (view != null) {
            view.setVisibility(this.A ? 0 : 8);
        }
        f();
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.an(this.A));
        if (z) {
            HashMap hashMap = new HashMap();
            hashMap.put("anchor_id", this.z.author().getId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.z.getId()));
            String str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            hashMap.put("is_recording", IHostAction.IBeautyValueChangeService.GENDER_MALE);
            hashMap.put("is_anchor", this.f ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            if (!w()) {
                str2 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
            }
            hashMap.put("room_orientation", str2);
            com.bytedance.android.livesdk.u.h.a().a("livesdk_pm_live_record_clear_button_click", hashMap, new Object[]{new s()});
        }
    }

    public void handleMsg(Message message) {
        if (isViewValid()) {
            int i = message.what;
            if (i == 1) {
                b(true);
            } else {
                if (i != 2) {
                    return;
                }
                a(SystemClock.uptimeMillis() - ((Long) ZeusTransformUtils.preCheckCast(message.obj, Long.class, "com.byted.broadcast.lite")).longValue(), ((Long) ZeusTransformUtils.preCheckCast(message.obj, Long.class, "com.byted.broadcast.lite")).longValue());
            }
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        com.bytedance.android.livesdk.al.h.k().j().setRecordStatus(ILiveRecordService.RecordStatus.FINISH);
        m();
        this.m = null;
        com.bytedance.android.livesdk.c.a().c();
    }

    private boolean j() {
        if (this.C != null) {
            return false;
        }
        ZeusTransformUtils.startActivityForResult(this, ((MediaProjectionManager) ZeusTransformUtils.preCheckCast(this.context.getSystemService("media_projection"), MediaProjectionManager.class, "com.byted.broadcast.lite")).createScreenCaptureIntent(), 42342, "com.byted.broadcast.lite");
        return true;
    }

    private void k() {
        if (this.p) {
            return;
        }
        com.bytedance.android.livesdk.ad.f.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.context), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).a(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRecordWidget$9H6dw-JBmt6_tJ8WUtdk7FTaO7A
            @Override // java.lang.Runnable
            public final void run() {
                LiveRecordWidget.A();
            }
        }).b(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRecordWidget$mKaDgvE6OKOVPYamE6b8NRgwF80
            @Override // java.lang.Runnable
            public final void run() {
                LiveRecordWidget.z();
            }
        }).a(new com.bytedance.android.livesdk.ad.b.f() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRecordWidget.2
            @Override // com.bytedance.android.livesdk.ad.b.f
            public void a(String... strArr) {
                LiveRecordWidget.this.n();
            }

            @Override // com.bytedance.android.livesdk.ad.b.f
            public void b(String... strArr) {
                LiveRecordWidget.a("android.permission.WRITE_EXTERNAL_STORAGE", bv.a.e, null, "cancel");
            }
        }, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A() {
        a("android.permission.WRITE_EXTERNAL_STORAGE", bv.a.b, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z() {
        a("android.permission.WRITE_EXTERNAL_STORAGE", bv.a.e, null, "confirm");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRecordWidget$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass3 implements a.b {
        AnonymousClass3() {
        }

        @Override // com.bytedance.android.livesdk.ai.a.b
        public void a() {
            com.bytedance.android.live.core.b.a.b("LiveRecordWidget", "start record");
            if (LiveRecordWidget.this.q != null) {
                LiveRecordWidget.this.q.a();
            }
        }

        @Override // com.bytedance.android.livesdk.ai.a.b
        public void b() {
            com.bytedance.android.live.core.b.a.b("LiveRecordWidget", "record started");
            if (LiveRecordWidget.this.q != null) {
                LiveRecordWidget.this.q.b();
            }
            LiveRecordWidget.this.g.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRecordWidget$3$z7LAuJMmVa1ncbrZtfpMjB0ej7s
                @Override // java.lang.Runnable
                public final void run() {
                    LiveRecordWidget.AnonymousClass3.this.c();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            if (LiveRecordWidget.this.isViewValid()) {
                com.bytedance.android.livesdk.u.h.a().a("livesdk_live_record", new Object[]{Room.class, new s()});
                com.bytedance.android.livesdk.al.h.k().j().setRecordStatus(ILiveRecordService.RecordStatus.RECORDING);
                LiveRecordWidget.this.p = true;
                LiveRecordWidget.this.P = System.currentTimeMillis();
                LiveRecordWidget.this.l();
            }
        }

        @Override // com.bytedance.android.livesdk.ai.a.b
        public void a(String str) {
            com.bytedance.android.live.core.b.a.b("LiveRecordWidget", "record stoped");
            com.bytedance.android.livesdk.al.h.k().j().addNeedDeleteVideoPath(str);
            if (LiveRecordWidget.this.q != null) {
                LiveRecordWidget.this.q.a(str);
            }
        }

        @Override // com.bytedance.android.livesdk.ai.a.b
        public void a(final int i, Exception exc) {
            com.bytedance.android.live.core.b.a.e("LiveRecordWidget", "recorderError     errorCode：" + i + "，e：" + exc.toString());
            LiveRecordWidget.this.g.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRecordWidget$3$TxKbfXQtMJcth5K3kXJ2TQMwBQY
                @Override // java.lang.Runnable
                public final void run() {
                    LiveRecordWidget.AnonymousClass3.this.a(i);
                }
            });
            if (LiveRecordWidget.this.q != null) {
                LiveRecordWidget.this.q.a(i, exc);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i) {
            com.bytedance.android.livesdk.al.h.k().j().setRecordStatus(ILiveRecordService.RecordStatus.FINISH);
            if (LiveRecordWidget.this.isViewValid()) {
                if (i == -4) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_start_record_failed, "string", "ttlive_live_record_start_record_failed"));
                } else {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_start_record_failed_retry, "string", "ttlive_live_record_start_record_failed_retry"));
                }
                LiveRecordWidget liveRecordWidget = LiveRecordWidget.this;
                liveRecordWidget.b(liveRecordWidget.i >= LiveRecordWidget.this.j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (!this.R) {
            al.a().a(ToolbarButton.RECORD_LANDSCAPE, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.a(false));
        }
        if (!this.R) {
            al.c().b(ExtendedToolbarButton.a(ToolbarButton.RECORD_LANDSCAPE));
        }
        if (com.bytedance.android.livesdk.utils.b.a.a(w())) {
            UIUtils.setViewVisibility(this.I, 8);
        }
        this.O.setVisibility(8);
        this.contentView.setBackgroundResource(0);
        this.F.setVisibility(8);
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.a.setVisibility(8);
        View view = this.N;
        if (view != null) {
            view.setVisibility(8);
        }
        this.E.setVisibility(0);
        WeakHandler weakHandler = this.g;
        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(2, Long.valueOf(SystemClock.uptimeMillis())), 10L);
        p();
    }

    private void a(long j, long j2) {
        long j3 = j / 1000;
        int i = (int) j3;
        this.i = i;
        if (i >= this.k) {
            this.g.sendEmptyMessage(1);
        }
        this.d.setText(String.format("%02d", Long.valueOf(j3 / 60)) + String.format(":%02d ", Long.valueOf(j3 % 60)));
        WeakHandler weakHandler = this.g;
        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(2, Long.valueOf(j2)), 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.O.setVisibility(0);
        this.F.setVisibility(0);
        this.c.setVisibility(0);
        this.b.setVisibility(0);
        this.E.setVisibility(8);
        if (!this.R) {
            al.c().a(ExtendedToolbarButton.a(ToolbarButton.RECORD_LANDSCAPE));
        }
        View view = this.N;
        if (view != null) {
            view.setVisibility(0);
        }
        if (com.bytedance.android.livesdk.utils.b.a.a(w())) {
            UIUtils.setViewVisibility(this.I, 0);
        }
        this.i = 0;
        this.p = false;
        this.g.removeMessages(2);
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(aa aaVar) {
        if (!this.p || w() || com.bytedance.android.livesdk.utils.b.b.a()) {
            return;
        }
        if (aaVar.b) {
            UIUtils.setViewVisibility(this.E, 8);
        } else {
            UIUtils.setViewVisibility(this.E, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ToolbarLandscapeBlockEvent toolbarLandscapeBlockEvent) {
        f();
    }

    public <T> void a(Class<T> cls, Consumer<T> consumer) {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        Intent intent;
        if (!isViewValid() || this.p) {
            return;
        }
        String a = com.bytedance.android.livesdk.chatroom.record.h.a(this.context, "record" + System.currentTimeMillis() + ".mp4");
        this.m = a;
        Logger.d("LiveRecordWidget", a);
        if (b() < 20.0f) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_in_progress_failed, "string", "ttlive_live_record_in_progress_failed"));
            return;
        }
        if (this.m == null) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_cache_path_null, "string", "ttlive_live_record_cache_path_null"));
            m();
            return;
        }
        if ((Build.VERSION.SDK_INT <= 21 || !j()) && (intent = this.C) != null) {
            this.p = true;
            com.bytedance.android.livesdk.record.b bVar = new com.bytedance.android.livesdk.record.b(intent, this.context, this.B);
            this.h = bVar;
            bVar.a(this.W);
            a.C0039a b = this.h.b();
            b.b = true;
            b.h = true;
            b.l = false;
            b.c = this.x;
            b.d = this.y;
            b.e = s;
            b.k = r;
            b.f = t;
            this.h.a(b);
            this.i = 0;
            try {
                com.bytedance.android.live.core.b.a.b("LiveRecordWidget", "call startRecord");
                this.h.a(this.m);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        boolean z2;
        if (isViewValid()) {
            com.bytedance.android.livesdk.c.a().b();
            o();
            com.bytedance.android.livesdk.record.a aVar = this.h;
            if (aVar != null) {
                aVar.a();
            }
            com.bytedance.android.livesdk.al.h.k().j().setRecordStatus(ILiveRecordService.RecordStatus.FINISH);
            if (!z || q.a(this.m)) {
                z2 = z;
            } else {
                com.bytedance.android.live.core.b.a.e("LiveRecordWidget", "stopRecord, but file is not exit");
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_unknown_failed, "string", "ttlive_live_record_unknown_failed"));
                z2 = false;
            }
            if (z2) {
                HashMap hashMap = new HashMap();
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.z.getId()));
                hashMap.put("anchor_id", this.z.getOwner().getId());
                hashMap.put("time", String.valueOf(this.i));
                boolean z3 = this.f;
                String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
                hashMap.put("is_anchor", z3 ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
                if (w()) {
                    str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                }
                hashMap.put("room_orientation", str);
                com.bytedance.android.livesdk.u.h.a().a("livesdk_pm_live_record_time", hashMap, new Object[]{new s()});
                IRecordDialog iRecordDialog = this.l;
                if (iRecordDialog != null && iRecordDialog.a()) {
                    return;
                }
                if (com.bytedance.android.livesdk.chatroom.record.h.a(this.f, this.z)) {
                    this.l = LiveRecordPreviewDialog.a(this.m, x(), this.X, this.f, this.z, this.R, this.dataCenter, this.x, this.y, this.P, System.currentTimeMillis(), this.A);
                } else {
                    this.l = new com.bytedance.android.livesdk.chatroom.widget.h((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.context), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), this.z, this.X, this.f, 1, this.m);
                }
                this.l.setOnDismissListener(this);
                this.contentView.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LiveRecordWidget.5
                    @Override // java.lang.Runnable
                    public void run() {
                        LiveRecordWidget.this.m();
                        if (LiveRecordWidget.this.isViewValid()) {
                            if ((LiveRecordWidget.this.l == null || !LiveRecordWidget.this.l.a()) && !com.bytedance.android.livesdk.al.h.k().j().isPreview()) {
                                com.bytedance.android.livesdk.al.h.k().j().setRecordStatus(ILiveRecordService.RecordStatus.PREVIEW);
                                Fragment findFragmentByTag = ((FragmentActivity) ZeusTransformUtils.preCheckCast(LiveRecordWidget.this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager().findFragmentByTag(IRecordDialog.class.getSimpleName());
                                if (findFragmentByTag != null && findFragmentByTag.isAdded()) {
                                    com.bytedance.android.live.core.b.a.e("LiveRecordWidget", "Fragment " + findFragmentByTag + " already added.");
                                    return;
                                }
                                com.bytedance.android.live.core.b.a.e("LiveRecordWidget", "Show record share dialog " + LiveRecordWidget.this.l);
                                LiveRecordWidget.this.l.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(LiveRecordWidget.this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), IRecordDialog.class.getSimpleName());
                            }
                        }
                    }
                }, 100L);
            } else {
                m();
            }
            this.p = false;
        }
    }

    public float b() {
        return (float) ((Environment.getDataDirectory().getFreeSpace() * 1.0d) / 1048576.0d);
    }

    public void c() {
        com.bytedance.android.livesdk.c.a().b();
        if (this.f && !com.bytedance.android.livesdk.s.a.a.a("broadcast_has_used_record", false)) {
            com.bytedance.android.livesdk.s.a.a.b("broadcast_has_used_record", true);
        }
        com.bytedance.android.livesdk.al.h.k().j().setRecordStatus(ILiveRecordService.RecordStatus.READY);
        e();
        this.b.setVisibility(0);
        if (!this.H) {
            this.a.setText(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_start_hint, "string", "ttlive_live_record_start_hint"), Integer.valueOf(this.k)));
            this.a.setVisibility(0);
        }
        this.A = false;
        com.bytedance.android.livesdk.al.h.k().j().setClearScreen(this.A);
        this.c.setCompoundDrawablesWithIntrinsicBounds(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_clear_screen_off, "drawable", "ttlive_ic_live_clear_screen_off"), 0, 0);
        if (!com.bytedance.android.livesdk.utils.b.a.a(w())) {
            this.contentView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_record_mask, "drawable", "ttlive_bg_live_record_mask"));
        }
        this.containerView.setVisibility(0);
        this.O.setVisibility(0);
        View view = this.J;
        if (view != null) {
            view.setVisibility(8);
        }
        f();
        if (this.f) {
            return;
        }
        a(false);
    }

    private void o() {
        com.bytedance.android.livesdk.c.a().c();
        if (!this.R) {
            al.a().a(ToolbarButton.RECORD, 0);
            al.a().a(ToolbarButton.RECORD_LANDSCAPE, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.a(true));
        }
        com.bytedance.android.livesdk.al.h.k().j().setRecordStatus(ILiveRecordService.RecordStatus.FINISH);
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.an(false));
        this.containerView.setVisibility(8);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i != 42342) {
            return;
        }
        if (i2 == 0) {
            Logger.d("LiveRecordWidget", "hookActivityResult, resultCode = " + i2);
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_media_projection_failed, "string", "ttlive_live_record_media_projection_failed"));
            m();
            return;
        }
        this.C = intent;
        if (this.contentView != null) {
            this.contentView.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRecordWidget$47Nx_04ApilU5HPGpvIatLkKz1Y
                @Override // java.lang.Runnable
                public final void run() {
                    LiveRecordWidget.this.y();
                }
            }, 300L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        if (this.p || !isViewValid()) {
            return;
        }
        k();
    }

    public void onStop() {
        super.onStop();
        if (this.p) {
            b(this.i >= this.j);
        }
    }

    public void q_() {
        super.q_();
        this.S.dispose();
    }

    public void a_() {
        b(false);
        this.l.dismissAllowingStateLoss();
        getDataCenter().c("data_keyboard_status", this.V);
        this.g.removeCallbacksAndMessages((Object) null);
        this.m = null;
    }

    public static void a(String str, bv.a aVar, String str2, String str3) {
        String str4;
        if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
            str4 = "system_position";
        } else if (str.equals("android.permission.READ_PHONE_STATE")) {
            str4 = "call";
        } else {
            str4 = str.equals("android.permission.WRITE_EXTERNAL_STORAGE") ? "save" : null;
        }
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        s sVar = new s();
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str2)) {
            sVar.d(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            sVar.g(str3);
        }
        hashMap.put("popup_type", str4);
        com.bytedance.android.livesdk.u.h.a().a("system_popup", hashMap, new Object[]{sVar.b(FileUtils.VIDEO).f(aVar.getType())});
    }

    private void p() {
        if (this.G == null || !isViewValid()) {
            return;
        }
        ValueAnimator valueAnimator = this.Q;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.Q.cancel();
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(0, this.k * 1000);
        this.Q = ofInt;
        ofInt.setDuration(this.k * 1000);
        this.Q.setInterpolator(new LinearInterpolator());
        this.Q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRecordWidget$JAxEsGed7py1-asusenYIPHrlPk
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                LiveRecordWidget.this.a(valueAnimator2);
            }
        });
        this.Q.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        if (this.G == null || !isViewValid()) {
            return;
        }
        this.G.setProgress(((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
    }

    private void q() {
        ValueAnimator valueAnimator = this.Q;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.Q.cancel();
    }

    private RectF x() {
        Rect rect = new Rect();
        if (this.A) {
            this.J.getGlobalVisibleRect(rect);
        } else {
            this.K.getGlobalVisibleRect(rect);
        }
        DisplayMetrics a = an.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.context), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
        float f = (this.y * 1.0f) / a.heightPixels;
        RectF rectF = new RectF((rect.left * f) / (this.x * 1.0f), (rect.top * f) / (this.y * 1.0f), (rect.right * f) / (this.x * 1.0f), (rect.bottom * f) / (this.y * 1.0f));
        com.bytedance.android.live.core.b.a.b("LiveRecordWidget", "rect:" + rect + " rectF:" + rectF + " zoom:" + f + " height:" + a.heightPixels + " width:" + a.widthPixels + " vWidth:" + this.x + " vHeight:" + this.y);
        return rectF;
    }

    public void a(int i) {
        UIUtils.updateLayoutMargin(this.E, -3, -3, i, -3);
    }

    public void a(LandscapeRootViewChangeEvent landscapeRootViewChangeEvent) {
        if (!com.bytedance.android.livesdk.utils.b.a.a(w()) || com.bytedance.android.livesdk.utils.b.b.a(this.f, this.z.isMediaRoom())) {
            return;
        }
        final int marginEnd = landscapeRootViewChangeEvent.getMarginEnd() + an.a(14.0f);
        if (!this.e) {
            this.T = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LiveRecordWidget$PwC-7iA1U7R1E6x-L3iDf72noQc
                @Override // java.lang.Runnable
                public final void run() {
                    LiveRecordWidget.this.b(marginEnd);
                }
            };
        } else {
            a(marginEnd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i) {
        a(i);
        this.T = null;
    }
}
