package com.bytedance.android.livesdk.chatroom.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.ap;
import com.bytedance.android.livesdk.chatroom.presenter.h;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.b.t;
import com.bytedance.android.livesdk.u.b.y;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdk.utils.ar;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.common.util.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;

/* compiled from: LiveRepoDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class j extends LiveDialogFragment implements View.OnClickListener, h.b {
    public static final String a = "j";
    private com.bytedance.android.livesdk.chatroom.presenter.h b;
    private String c;
    private String d;
    private User e;
    private Room f;
    private boolean g;
    private com.bytedance.android.livesdk.chatroom.event.g i;
    private Activity j;
    private String k;
    private String l;
    private boolean m;
    private boolean o;
    private String h = "";
    private final CompositeDisposable n = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.presenter.h.b
    public void a(Throwable th) {
    }

    public static j a(Context context, boolean z, Room room, UserProfileEvent userProfileEvent) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (userProfileEvent == null) {
            userProfileEvent = new UserProfileEvent("");
        }
        String id = userProfileEvent.user == null ? userProfileEvent.userId : userProfileEvent.user.getId();
        j jVar = new j();
        jVar.c = id;
        jVar.d = userProfileEvent.unionId;
        jVar.f = room;
        jVar.b = new com.bytedance.android.livesdk.chatroom.presenter.h();
        jVar.h = userProfileEvent.mSource;
        jVar.j = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        jVar.i = userProfileEvent.mCommentReportModel;
        jVar.k = userProfileEvent.mReportSource;
        jVar.l = userProfileEvent.mReportTypeForLog;
        jVar.o = z;
        return jVar;
    }

    public static void a(FragmentActivity fragmentActivity, boolean z, Room room, UserProfileEvent userProfileEvent) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity2 == null) {
            return;
        }
        FragmentManager supportFragmentManager = fragmentActivity2.getSupportFragmentManager();
        String str = a;
        Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag(str);
        if (findFragmentByTag == null) {
            a((Context) fragmentActivity2, z, room, userProfileEvent).show(fragmentActivity2.getSupportFragmentManager(), str);
            return;
        }
        j jVar = (j) ZeusTransformUtils.preCheckCast(findFragmentByTag, j.class, "com.byted.broadcast.lite");
        if (jVar.getDialog() == null || !jVar.getDialog().isShowing() || jVar.isRemoving()) {
            jVar.show(fragmentActivity2.getSupportFragmentManager(), str);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.g = true;
        com.bytedance.android.livesdk.chatroom.presenter.h hVar = this.b;
        if (hVar != null) {
            hVar.attachView(this);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_report, "layout", "ttlive_dialog_report"), viewGroup, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f == null) {
            return;
        }
        view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_report, "id", "tv_report")).setOnClickListener(this);
        view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel")).setOnClickListener(this);
        b();
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setCanceledOnTouchOutside(true);
        ak.a(onCreateDialog, 1);
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            if (this.o) {
                window.setGravity(80);
                window.setLayout(-1, -2);
            } else {
                window.addFlags(1024);
                int a2 = an.a();
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = 8388693;
                window.setLayout(a2, a2);
                window.setAttributes(attributes);
            }
            window.setFlags(0, 65792);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return onCreateDialog;
    }

    public void onStart() {
        super.onStart();
        if (getDialog() == null || getDialog().getWindow() == null) {
            return;
        }
        getDialog().getWindow().setLayout(-1, -2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel")) {
            dismiss();
        } else if (view.getId() == ZeusTransformUtils.mapRes(R.id.tv_report, "id", "tv_report")) {
            c();
        }
        dismiss();
    }

    private void b() {
        if (this.f == null) {
            return;
        }
        if (TextUtils.isEmpty(this.d)) {
            this.d = TTLiveSDKContext.getHostService().g().a(this.c);
        }
        com.bytedance.android.livesdk.chatroom.presenter.h hVar = this.b;
        if (hVar != null) {
            hVar.a(this.c, this.d, this.f.getId(), this.f.getOwnerUserId(), this.f.getOwnerUnionId());
        }
    }

    private void c() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        long j;
        String str6;
        String str7;
        if (this.f == null || this.j == null || this.e == null) {
            dismiss();
            return;
        }
        if (!TTLiveSDKContext.getHostService().g().d()) {
            TTLiveSDKContext.getHostService().g().a(this.j, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_message, "string", "ttlive_core_login_dialog_message"))).setFromType(-1).setEnterFrom("live_detail").setActionType("user_report").setSource("report").build()).subscribe(new com.bytedance.android.livesdk.user.g<com.bytedance.android.live.base.model.user.h>() { // from class: com.bytedance.android.livesdk.chatroom.widget.j.1
                public void onSubscribe(Disposable disposable) {
                    Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
                    super.onSubscribe(disposable2);
                    j.this.n.add(disposable2);
                }
            });
            return;
        }
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            return;
        }
        com.bytedance.android.livesdk.share.a e = TTLiveSDKContext.getHostService().e();
        if (e == null) {
            return;
        }
        String str8 = this.c;
        if (this.m) {
            Room room = this.f;
            str2 = room != null ? String.valueOf(room.getId()) : str8;
            str = "live";
        } else {
            str = "user";
            str2 = str8;
        }
        if (TextUtils.equals(UserProfileEvent.SOURCE_COMMENT, this.h)) {
            str = "live_comment";
        }
        TextUtils.equals(UserProfileEvent.SOURCE_BARRAGE, this.h);
        a(this.h, this.c);
        if (ap.a(this.k) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ANCHOR_REPORT_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
            String id = this.f.getOwner().getId();
            long id2 = this.f.getId();
            String id3 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId();
            if ("pk".equals(this.k) || "anchor_linkmic".equals(this.k)) {
                String id4 = this.e.getId();
                String id5 = this.e.getId();
                long liveRoomId = this.e.getLiveRoomId();
                str3 = id4;
                str4 = id5;
                str5 = this.k;
                j = liveRoomId;
                str6 = "";
            } else {
                if ("audience_audio".equals(this.k) || "audience_linkmic".equals(this.k)) {
                    String id6 = this.e.getId();
                    str3 = id;
                    str4 = id3;
                    str6 = id6;
                    j = id2;
                    str7 = TextUtils.isEmpty(id6) ? this.e.getIdStr() : "";
                    str5 = this.k;
                    com.bytedance.android.livesdk.ak.a.a().a(new ap(str3, j, str4, str5, str6, str7, this.l, this.e.isVcdContentAuthorized()));
                    dismiss();
                    return;
                }
                str3 = id;
                str4 = id3;
                j = id2;
                str5 = "";
                str6 = str5;
            }
            str7 = str6;
            com.bytedance.android.livesdk.ak.a.a().a(new ap(str3, j, str4, str5, str6, str7, this.l, this.e.isVcdContentAuthorized()));
            dismiss();
            return;
        }
        if (this.m && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ANCHOR_REPORT_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.livesdk.ak.a.a().a(new ap(this.f.getOwner().getId(), this.f.getId(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId()));
            dismiss();
        } else {
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_COMMENT_REPORT_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite")) && this.i != null && (TextUtils.equals(UserProfileEvent.SOURCE_COMMENT, this.h) || TextUtils.equals(UserProfileEvent.SOURCE_BARRAGE, this.h))) {
                d();
                return;
            }
            ShareParams.Builder buildUponParams = ShareParams.buildUponParams(str2, str8);
            Room room2 = this.f;
            buildUponParams.setRoomId(room2 == null ? 0L : room2.getId());
            e.a(this.j, buildUponParams.build(), str);
        }
    }

    private void d() {
        UrlBuilder urlBuilder = new UrlBuilder((String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_COMMENT_REPORT_URL.getValue(), String.class, "com.byted.broadcast.lite"));
        urlBuilder.addParam("comment", Uri.encode(this.i.c()));
        if (!TextUtils.isEmpty(this.i.b())) {
            urlBuilder.addParam("sec_reported_user_id", this.i.b());
        } else {
            urlBuilder.addParam("reported_user_id", this.i.b());
        }
        urlBuilder.addParam("msg_id", this.i.d());
        urlBuilder.addParam("chat_type", this.i.getType());
        urlBuilder.addParam(DefaultLivePlayerActivity.ROOM_ID, this.f.getId());
        urlBuilder.addParam("comment_ab_type", ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.REPORT_COMMENT_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
        urlBuilder.addParam("show_type", this.l);
        com.bytedance.android.livesdk.u.b.i a2 = com.bytedance.android.livesdk.u.h.a().a(s.class);
        if (ZeusTransformUtils.instanceOf(a2, t.class)) {
            t tVar = (t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite");
            if (tVar.a().containsKey("enter_from_merge")) {
                urlBuilder.addParam("enter_from_merge", (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite"));
            }
            if (tVar.a().containsKey("enter_method")) {
                urlBuilder.addParam("enter_method", (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_method"), String.class, "com.byted.broadcast.lite"));
            }
            if (tVar.a().containsKey("action_type")) {
                urlBuilder.addParam("action_type", (String) ZeusTransformUtils.preCheckCast(tVar.a().get("action_type"), String.class, "com.byted.broadcast.lite"));
            }
        }
        com.bytedance.android.livesdk.u.b.i a3 = com.bytedance.android.livesdk.u.h.a().a(Room.class);
        if (ZeusTransformUtils.instanceOf(a3, y.class)) {
            y yVar = (y) ZeusTransformUtils.preCheckCast(a3, y.class, "com.byted.broadcast.lite");
            if (yVar.a().containsKey("anchor_id")) {
                urlBuilder.addParam("anchor_id", (String) ZeusTransformUtils.preCheckCast(yVar.a().get("anchor_id"), String.class, "com.byted.broadcast.lite"));
            }
            if (yVar.a().containsKey(DefaultLivePlayerActivity.LOG_PB)) {
                urlBuilder.addParam(DefaultLivePlayerActivity.LOG_PB, (String) ZeusTransformUtils.preCheckCast(yVar.a().get(DefaultLivePlayerActivity.LOG_PB), String.class, "com.byted.broadcast.lite"));
            }
            if (yVar.a().containsKey("request_id")) {
                urlBuilder.addParam("request_id", (String) ZeusTransformUtils.preCheckCast(yVar.a().get("request_id"), String.class, "com.byted.broadcast.lite"));
            }
        }
        urlBuilder.addParam("is_reported_user_authorized", this.e.isVcdContentAuthorized() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        urlBuilder.addParam("room_layout", ((long) this.f.getRoomLayout()) == 1 ? "media" : "normal");
        int i = AnonymousClass2.a[this.f.getStreamType().ordinal()];
        urlBuilder.addParam("live_type", i != 1 ? i != 2 ? "video_live" : "third_party" : "voice_live");
        urlBuilder.addParam("report_type", "report_message");
        urlBuilder.addParam(IHostAction.BUNDLE_HIDE_NAV_BAR, 1);
        TTLiveSDKContext.getHostService().f().openLiveBrowser(urlBuilder.build(), new Bundle(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRepoDialog.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.j$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LiveMode.values().length];
            a = iArr;
            try {
                iArr[LiveMode.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LiveMode.THIRD_PARTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void a(String str, String str2) {
        boolean z = TextUtils.equals(UserProfileEvent.SOURCE_COMMENT, str) || TextUtils.equals(UserProfileEvent.SOURCE_BARRAGE, str);
        HashMap hashMap = new HashMap();
        hashMap.put("report_type", z ? "report_message" : "report_user");
        hashMap.put("to_user_id", String.valueOf(str2));
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.f.getId()));
        String str3 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        hashMap.put("livesdk_profile_hide_confirm", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        if (!this.f.hasCommerceGoods) {
            str3 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        hashMap.put("is_sale", str3);
        String a2 = ar.a.a(this.f.getStreamType());
        if (TextUtils.isEmpty(a2)) {
            if (this.f.getStreamType() == LiveMode.MEDIA) {
                a2 = "media";
            } else if (this.f.getStreamType() == LiveMode.OFFICIAL_ACTIVITY) {
                a2 = "official_activity";
            }
        }
        hashMap.put("live_type", a2);
        com.bytedance.android.livesdk.u.h.a().a("livesdk_live_user_report", hashMap, new Object[]{Room.class, new s(), com.bytedance.android.livesdk.u.c.j.a()});
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.h.b
    public void a(com.bytedance.android.live.base.model.user.h hVar, boolean z) {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        if (this.g) {
            if (this.f.getOwner() == null) {
                this.m = false;
            } else {
                this.m = TextUtils.equals(this.f.getOwner().getId(), this.c);
            }
            if (hVar2 == null || TextUtils.isEmpty(hVar2.getId())) {
                return;
            }
            this.e = User.from(hVar2);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.h.b
    public void a() {
        dismiss();
    }

    public void onDestroy() {
        com.bytedance.android.livesdk.chatroom.presenter.h hVar = this.b;
        if (hVar != null) {
            hVar.detachView();
        }
        this.g = false;
        this.n.clear();
        super.onDestroy();
    }
}
