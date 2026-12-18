package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.FansClubMember;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.debug.LiveDebugDialog;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.presenter.h;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ComponentOperate;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdk.utils.UserProfileUtil;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.model.ReportConfig;
import com.bytedance.android.livesdkapi.model.VcdOpenAuthConfig;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.d.q;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.common.util.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveProfileDialogV2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class v extends LiveDialogFragment implements View.OnClickListener, h.b, com.bytedance.android.livesdk.LiveDialogFragment.b, com.bytedance.android.livesdk.LiveDialogFragment.c {
    public static final String a = "v";
    private TextView A;
    private View B;
    private View C;
    private ViewGroup D;
    private View E;
    private TextView F;
    private View G;
    private TextView H;
    private HSImageView I;
    private LivingView J;
    private View K;
    private HSImageView L;
    private HSImageView M;
    private ImageView N;
    private WeakReference<Activity> O;
    private com.bytedance.ies.sdk.widgets.a P;
    private u Q;
    private t R;
    private boolean S;
    private String T;
    private String U;
    private View V;
    private View W;
    private a X;
    private List<com.bytedance.android.live.base.model.b> Y;
    private boolean aa;
    private boolean ac;
    private String ad;
    private int b;
    private com.bytedance.android.livesdk.chatroom.presenter.h c;
    private com.bytedance.android.livesdk.LiveDialogFragment.a d;
    private String e;
    private String f;
    private User g;
    private Room h;
    private User i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private String r;
    private String s;
    private com.bytedance.android.livesdk.chatroom.event.g u;
    private View v;
    private View w;
    private View x;
    private TextView y;
    private HSImageView z;
    private String t = "";
    private final CompositeDisposable Z = new CompositeDisposable();
    private long ab = 0;

    /* compiled from: LiveProfileDialogV2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();
    }

    public static v a(Context context, boolean z, Room room, User user, int i, UserProfileEvent userProfileEvent) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String id = userProfileEvent.user == null ? userProfileEvent.userId : userProfileEvent.user.getId();
        v vVar = new v();
        vVar.setVertical(z);
        vVar.e = id;
        vVar.f = userProfileEvent.unionId;
        vVar.k = TextUtils.equals(TTLiveSDKContext.getHostService().g().b(), id);
        vVar.h = room;
        vVar.i = user;
        vVar.c = new com.bytedance.android.livesdk.chatroom.presenter.h();
        vVar.d = new com.bytedance.android.livesdk.LiveDialogFragment.a();
        vVar.b = i;
        vVar.t = userProfileEvent.mSource;
        vVar.O = new WeakReference<>((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"));
        vVar.u = userProfileEvent.mCommentReportModel;
        vVar.T = userProfileEvent.mReportSource;
        vVar.U = userProfileEvent.mReportTypeForLog;
        vVar.ac = userProfileEvent.showSendGift;
        vVar.ad = userProfileEvent.mClickUserPosition;
        return vVar;
    }

    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.P = aVar;
    }

    public static v a(Context context, boolean z, Room room, User user, UserProfileEvent userProfileEvent) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), z, room, user, 1, userProfileEvent);
    }

    public void a(String str) {
        this.s = str;
        u uVar = this.Q;
        if (uVar != null) {
            uVar.a(str);
        }
    }

    public void b(String str) {
        this.r = str;
        u uVar = this.Q;
        if (uVar != null) {
            uVar.b(str);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle bundle) {
        int i;
        String str;
        super.onCreate(bundle);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "native");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        com.bytedance.android.live.core.monitor.f.a("ttlive_profile_create", 0, jSONObject);
        this.ab = SystemClock.uptimeMillis();
        if (getIsVertical()) {
            i = R.style.ttlive_CommonBottomDialogFast;
            str = "ttlive_CommonBottomDialogFast";
        } else {
            i = R.style.ttlive_CommonRightDialog;
            str = "ttlive_CommonRightDialog";
        }
        setStyle(1, ZeusTransformUtils.mapRes(i, "style", str));
        this.j = true;
        com.bytedance.android.livesdk.chatroom.presenter.h hVar = this.c;
        if (hVar != null) {
            hVar.attachView(this);
        }
        com.bytedance.android.livesdk.LiveDialogFragment.a aVar = this.d;
        if (aVar != null) {
            aVar.a((com.bytedance.android.livesdk.LiveDialogFragment.b) this);
            this.d.a((com.bytedance.android.livesdk.LiveDialogFragment.c) this);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog = getDialog();
        com.bytedance.android.livesdk.utils.ak.a(dialog, 1);
        dialog.setCanceledOnTouchOutside(true);
        super.onActivityCreated(bundle);
        Window window = dialog.getWindow();
        if (window != null) {
            if (!getIsVertical()) {
                window.setDimAmount(0.0f);
                window.setGravity(8388693);
                if (com.bytedance.android.livesdk.utils.b.a.a(getIsVertical())) {
                    if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.horizontalMargin = com.bytedance.android.live.core.utils.an.a(34.0f) / bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                        attributes.verticalMargin = com.bytedance.android.live.core.utils.an.a(12.0f) / bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                        window.setAttributes(attributes);
                        window.setLayout(bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) - com.bytedance.android.live.core.utils.an.a(24.0f));
                    }
                } else if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    WindowManager.LayoutParams attributes2 = window.getAttributes();
                    attributes2.verticalMargin = com.bytedance.android.live.core.utils.an.a(8.0f) / bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    window.setAttributes(attributes2);
                    window.setLayout(bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) - com.bytedance.android.live.core.utils.an.a(16.0f));
                }
            } else {
                window.setLayout(-1, com.bytedance.android.live.core.utils.an.a() - com.bytedance.android.live.core.utils.an.c());
                window.setGravity(80);
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite"));
        if (this.Q == null && this.R == null && !this.aa) {
            HashMap hashMap = new HashMap();
            hashMap.put("type", "native");
            com.bytedance.android.live.core.monitor.f.a("ttlive_profile_dismiss_while_loading", 0, SystemClock.uptimeMillis() - this.ab, hashMap);
        }
        a aVar = this.X;
        if (aVar != null) {
            aVar.a();
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_live_profile_v2, "layout", "ttlive_dialog_live_profile_v2"), viewGroup, false, "com.byted.broadcast.lite");
        this.V = inflate;
        return inflate;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.h == null) {
            return;
        }
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.live_profile_head, "id", "live_profile_head"));
        this.C = findViewById;
        findViewById.setOnClickListener(this);
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.profile_header_view, "id", "profile_header_view"));
        this.W = findViewById2;
        findViewById2.setOnClickListener(this);
        this.D = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.loading_view, "id", "loading_view")), ViewGroup.class, "com.byted.broadcast.lite");
        View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.progress, "id", "progress"));
        this.v = findViewById3;
        findViewById3.setVisibility(8);
        DouyinLoadingLayout douyinLoadingLayout = new DouyinLoadingLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.v = douyinLoadingLayout;
        this.D.addView(douyinLoadingLayout);
        View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.retry, "id", "retry"));
        this.w = findViewById4;
        findViewById4.setOnClickListener(this);
        this.v.setVisibility(0);
        this.w.setVisibility(8);
        this.x = view.findViewById(ZeusTransformUtils.mapRes(R.id.report, "id", "report"));
        this.y = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.report_text, "id", "report_text")), TextView.class, "com.byted.broadcast.lite");
        this.z = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.report_icon, "id", "report_icon")), HSImageView.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.slient, "id", "slient")), TextView.class, "com.byted.broadcast.lite");
        this.A = textView;
        textView.setOnClickListener(this);
        View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.debug_view, "id", "debug_view"));
        this.E = findViewById5;
        findViewById5.setOnClickListener(this);
        this.F = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.manage, "id", "manage")), TextView.class, "com.byted.broadcast.lite");
        this.G = view.findViewById(ZeusTransformUtils.mapRes(R.id.manager_divider, "id", "manager_divider"));
        this.B = view.findViewById(ZeusTransformUtils.mapRes(R.id.silent_divider, "id", "silent_divider"));
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fans_club_setting, "id", "fans_club_setting")), TextView.class, "com.byted.broadcast.lite");
        this.H = textView2;
        textView2.setOnClickListener(this);
        this.H.setVisibility(8);
        this.I = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar")), HSImageView.class, "com.byted.broadcast.lite");
        this.J = (LivingView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.living_view, "id", "living_view")), LivingView.class, "com.byted.broadcast.lite");
        this.K = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar_white_border, "id", "iv_avatar_white_border"));
        this.L = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar_border, "id", "iv_avatar_border")), HSImageView.class, "com.byted.broadcast.lite");
        this.M = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fullscreen_background_image, "id", "fullscreen_background_image")), HSImageView.class, "com.byted.broadcast.lite");
        this.N = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.fullscreen_background_color, "id", "fullscreen_background_color")), ImageView.class, "com.byted.broadcast.lite");
        this.I.setOnClickListener(this);
        b();
        String b = TTLiveSDKContext.getHostService().g().b();
        if (this.h.getOwner() == null) {
            this.o = false;
        } else {
            this.o = TextUtils.equals(b, this.h.getOwner().getId());
        }
        if (this.o) {
            this.p = true;
        } else {
            User user = this.i;
            if (user != null && user.getUserAttr() != null) {
                this.q = false;
                this.p = this.i.getUserAttr().b();
            }
        }
        f();
    }

    private void b() {
        this.C.setVisibility(8);
        this.D.setVisibility(0);
    }

    private void c() {
        if (this.h == null || this.g == null) {
            return;
        }
        this.D.setVisibility(4);
        this.v.setVisibility(4);
        LiveAccessibilityHelper.a(this.I, this.g.getNickNameByRoomAuth(this.h.mRoomAuthStatus), false);
        this.D.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.v.1
            @Override // java.lang.Runnable
            public void run() {
                v.this.C.setVisibility(0);
                com.bytedance.android.livesdk.chatroom.utils.l.a(v.this.I, v.this.g.getAvatarThumbByRoomAuth(v.this.h.mRoomAuthStatus));
                if (v.this.O == null || v.this.O.get() == null || ((Activity) ZeusTransformUtils.preCheckCast(v.this.O.get(), Activity.class, "com.byted.broadcast.lite")).getRequestedOrientation() != 0) {
                    UIUtils.setViewVisibility(v.this.K, 0);
                    if (v.this.K != null) {
                        if (v.this.g.getBorder() != null) {
                            UIUtils.setViewVisibility(v.this.K, 8);
                            com.bytedance.android.live.core.utils.x.b(v.this.L, v.this.g.getBorder().a());
                        } else {
                            UIUtils.setViewVisibility(v.this.K, 0);
                        }
                    }
                } else if (v.this.g.getBorder() != null) {
                    UIUtils.setViewVisibility(v.this.K, 8);
                    v.this.I.setPadding(0, 0, 0, 0);
                    v.this.I.setBackgroundResource(0);
                    com.bytedance.android.live.core.utils.x.b(v.this.L, v.this.g.getBorder().a());
                } else {
                    v.this.I.setBackgroundResource(0);
                    UIUtils.setViewVisibility(v.this.K, 0);
                }
                v.this.I.setTag(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar"), v.this.g);
                if (v.this.h.getOwner() == null) {
                    v.this.l = false;
                } else {
                    v vVar = v.this;
                    vVar.l = TextUtils.equals(vVar.h.getOwner().getId(), v.this.e);
                }
                if (v.this.l) {
                    v.this.m = true;
                } else if (v.this.g != null && v.this.g.getUserAttr() != null) {
                    v vVar2 = v.this;
                    vVar2.m = vVar2.g.getUserAttr().b();
                    v.this.n = false;
                }
                v.this.d();
                if (v.this.Q != null) {
                    v.this.Q.a(v.this.g, false);
                } else if (v.this.g.adversaryUserStatus == 3) {
                    v.this.R.a(v.this.g);
                }
                if (v.this.g.getPersonalCard() != null) {
                    v vVar3 = v.this;
                    vVar3.a(vVar3.g.getPersonalCard());
                }
                if (v.this.h.isMediaRoom()) {
                    UIUtils.setViewVisibility(v.this.L, 8);
                    UIUtils.setViewVisibility(v.this.J, 8);
                }
                UIUtils.setViewVisibility(v.this.E, com.bytedance.android.livesdk.utils.k.a() ? 0 : 8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        boolean z;
        int i;
        String str;
        ReportConfig reportConfig = (ReportConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.REPORT_CONFIG.getValue(), ReportConfig.class, "com.byted.broadcast.lite");
        if (!this.g.isVcdContentAuthorized()) {
            this.F.setVisibility(8);
            this.G.setVisibility(8);
            this.H.setVisibility(8);
            if (this.o) {
                this.A.setVisibility(this.k ? 8 : 0);
                if (this.A.getVisibility() == 0) {
                    UIUtils.setViewVisibility(this.B, 0);
                }
                TextView textView = this.A;
                if (this.S) {
                    i = R.string.ttlive_anonymous_profile_unslient;
                    str = "ttlive_anonymous_profile_unslient";
                } else {
                    i = R.string.ttlive_anonymous_profile_slient;
                    str = "ttlive_anonymous_profile_slient";
                }
                textView.setText(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(i, "string", str)));
            }
            if (reportConfig == null || reportConfig.personalCardConfig == null || !reportConfig.personalCardConfig.enableAuthorization) {
                UIUtils.setViewVisibility(this.x, 8);
                return;
            }
            a(reportConfig);
            this.x.setOnClickListener(new h() { // from class: com.bytedance.android.livesdk.chatroom.ui.v.2
                @Override // com.bytedance.android.livesdk.chatroom.ui.h
                public void a(View view) {
                    v.this.h();
                }
            });
            b(this.t, this.U);
            return;
        }
        if (this.k) {
            this.x.setVisibility(8);
        } else {
            this.x.setVisibility(0);
            this.x.setOnClickListener(new h() { // from class: com.bytedance.android.livesdk.chatroom.ui.v.3
                @Override // com.bytedance.android.livesdk.chatroom.ui.h
                public void a(View view) {
                    v.this.h();
                }
            });
            b(this.t, this.U);
        }
        if (this.l || ((this.n && !this.k) || ((!this.p && !this.q) || ((!(z = this.o) && !this.q && this.m) || ((!z && !this.q && this.k) || TextUtils.equals(com.bytedance.android.live.linkpk.c.h().e, this.g.getId()) || this.b == 2))))) {
            this.F.setVisibility(8);
        } else {
            if (this.o || this.q) {
                this.F.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_manage, "string", "ttlive_live_profile_manage"));
            } else if (this.g.getUserAttr() != null && this.g.getUserAttr().a()) {
                this.F.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_manage_cancel_mute, "string", "ttlive_live_profile_manage_cancel_mute"));
            } else {
                this.F.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_mute, "string", "ttlive_live_profile_mute"));
            }
            this.F.setVisibility(0);
            this.F.setOnClickListener(this);
        }
        if (reportConfig != null && reportConfig.personalCardConfig != null) {
            if (!reportConfig.personalCardConfig.enable) {
                UIUtils.setViewVisibility(this.x, 8);
            }
            a(reportConfig);
        }
        if (this.F.getVisibility() == 0 && (this.x.getVisibility() == 0 || this.H.getVisibility() == 0)) {
            this.G.setVisibility(0);
        } else {
            this.G.setVisibility(8);
        }
    }

    private void a(ReportConfig reportConfig) {
        if (reportConfig == null || reportConfig.personalCardConfig == null) {
            return;
        }
        if (reportConfig.personalCardConfig.showIcon) {
            UIUtils.setViewVisibility(this.z, 0);
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.z, reportConfig.personalCardConfig.icon);
        } else {
            UIUtils.setViewVisibility(this.z, 8);
        }
        if (!TextUtils.isEmpty(reportConfig.personalCardConfig.text)) {
            UIUtils.setText(this.y, reportConfig.personalCardConfig.text);
        }
        if (TextUtils.isEmpty(reportConfig.personalCardConfig.textColor)) {
            return;
        }
        try {
            this.y.setTextColor(Color.parseColor(reportConfig.personalCardConfig.textColor));
        } catch (Throwable th) {
            Logger.e(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ImageModel imageModel) {
        if (imageModel == null || this.W == null || this.M == null || this.N == null) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(imageModel).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$v$3IKX0raP3G0yBb3CBQ_p5YgdXKo
            public final void accept(Object obj) {
                v.this.a((Bitmap) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$v$KtkDVuk0QLlOdAW_p8V6griIi5E
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Bitmap bitmap) throws Exception {
        if (bitmap == null || !this.j) {
            return;
        }
        this.M.setBackgroundDrawable(new BitmapDrawable(bitmap));
        e();
    }

    private void e() {
        UIUtils.updateLayout(this.M, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 106.0f));
        UIUtils.updateLayoutMargin(this.M, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 25.0f), -3, -3);
        this.M.setVisibility(0);
        com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(this.M.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
        aVar.a(q.b.a);
        this.M.setHierarchy(aVar);
        UIUtils.updateLayoutMargin(this.N, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 75.0f), -3, -3);
        this.N.setVisibility(0);
        this.N.setBackgroundColor(-1);
        View view = this.W;
        if (view != null) {
            view.setBackgroundColor(0);
        }
    }

    private void a(int i) {
        if (i != 100) {
            if (i == 101) {
                t a2 = t.a((Activity) ZeusTransformUtils.preCheckCast(this.O.get(), Activity.class, "com.byted.broadcast.lite"), this.g.getNickNameByRoomAuth(this.h.mRoomAuthStatus), this.g.getSignatureByRoomAuth(this.h.mRoomAuthStatus), this.g, this.ab, getIsVertical());
                this.R = a2;
                a((Fragment) a2);
                return;
            }
            return;
        }
        u a3 = u.a((Activity) ZeusTransformUtils.preCheckCast(this.O.get(), Activity.class, "com.byted.broadcast.lite"), this.g, this.h, getIsVertical(), this.b, this.c, this.P, this.ab, this.ac, this.ad);
        this.Q = a3;
        a3.b(this.r);
        this.Q.a(this.s);
        this.Q.c(this.t);
        com.bytedance.android.livesdk.chatroom.presenter.h hVar = this.c;
        if (hVar != null) {
            hVar.a(this.Q);
            this.Q.b(this.c.a());
        }
        if (com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.u.c.c.class) != null && com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.u.c.c.class).a() != null) {
            com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.u.c.c.class).a("click_user_position", this.t);
        }
        a((Fragment) this.Q);
    }

    private void a(Fragment fragment) {
        if (fragment != null) {
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            beginTransaction.replace(ZeusTransformUtils.mapRes(R.id.profile_fragment_container, "id", "profile_fragment_container"), fragment);
            beginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar")) {
            if (!this.g.isVcdContentAuthorized()) {
                if (this.g.adversaryUserStatus != 3 || this.o) {
                    return;
                }
                au.a(((VcdOpenAuthConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_OPEN_AUTHORIZE_CONFIG.getValue(), VcdOpenAuthConfig.class, "com.byted.broadcast.lite")).userpreviewToast);
                return;
            }
            if (!ZeusTransformUtils.instanceOf(view.getTag(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar")), User.class)) {
                return;
            }
            if (this.o) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_can_not_jump, "string", "ttlive_anchor_can_not_jump"));
                return;
            }
            User user = (User) ZeusTransformUtils.preCheckCast(view.getTag(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar")), User.class, "com.byted.broadcast.lite");
            if (bu.a.a(bu.a.a(user), this.ad, this.l) != 0) {
                a(user);
                dismiss();
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_version_no_support, "string", "ttlive_version_no_support"));
            }
        }
        if (id == ZeusTransformUtils.mapRes(R.id.retry, "id", "retry")) {
            this.v.setVisibility(0);
            this.w.setVisibility(8);
            f();
            HashMap hashMap = new HashMap();
            hashMap.put("type", "native");
            com.bytedance.android.live.core.monitor.f.a("ttlive_profile_error_retry", 0, hashMap);
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.manage, "id", "manage")) {
            j();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.fans_club_setting, "id", "fans_club_setting")) {
            g();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.live_profile_head, "id", "live_profile_head")) {
            dismiss();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.slient, "id", "slient")) {
            k();
            l();
        } else if (id == ZeusTransformUtils.mapRes(R.id.debug_view, "id", "debug_view")) {
            WeakReference<Activity> weakReference = this.O;
            if (weakReference != null && weakReference.get() != null) {
                new LiveDebugDialog().show(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "");
            }
            dismiss();
        }
    }

    private void f() {
        if (this.h == null) {
            return;
        }
        if (TextUtils.isEmpty(this.f)) {
            this.f = TTLiveSDKContext.getHostService().g().a(this.e);
        }
        com.bytedance.android.livesdk.chatroom.presenter.h hVar = this.c;
        if (hVar != null) {
            hVar.a(this.e, this.f, this.h.getId(), this.h.getOwnerUserId(), this.h.getOwnerUnionId());
            if (!this.o || this.k) {
                return;
            }
            if (this.h.getStreamType() == LiveMode.THIRD_PARTY || this.h.getStreamType() == LiveMode.SCREEN_RECORD) {
                this.c.a(this.h.getId(), this.e, this.P);
            }
        }
    }

    private void g() {
        dismiss();
        if (!this.k || this.P == null) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.event.l lVar = new com.bytedance.android.livesdk.chatroom.event.l();
        lVar.b = this.Y;
        User user = this.g;
        if (user != null && user.getFansClub() != null) {
            FansClubMember fansClub = this.g.getFansClub();
            lVar.a = (fansClub.getPreferData() == null || fansClub.getPreferData().size() <= 0) ? null : (FansClubData) ZeusTransformUtils.preCheckCast(fansClub.getPreferData().get(0), FansClubData.class, "com.byted.broadcast.lite");
        }
        this.P.a("cmd_show_fans_club_setting", lVar);
    }

    private void a(User user) {
        if (this.h == null) {
            return;
        }
        if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_can_not_jump, "string", "ttlive_live_interact_guest_can_not_jump"));
            return;
        }
        if (com.bytedance.android.livesdk.al.h.k().j().isRecording()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_recording_jump_other_room_tip, "string", "ttlive_record_recording_jump_other_room_tip"));
            return;
        }
        HashMap hashMap = new HashMap(1);
        com.bytedance.ies.sdk.widgets.a aVar = this.P;
        if (aVar != null) {
            hashMap.put("log_enter_live_source", aVar.e("log_enter_live_source"));
        } else {
            hashMap.put("log_enter_live_source", this.t);
        }
        hashMap.put("sec_user_id", user.getId());
        a(user.getIdStr(), this.l);
        bu.a.a(hashMap, user);
        bu.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), user.getId(), hashMap, bu.a.a(bu.a.a(user), this.ad, this.l));
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        long j;
        String str6;
        String str7;
        if (this.h == null) {
            return;
        }
        if (!TTLiveSDKContext.getHostService().g().d()) {
            TTLiveSDKContext.getHostService().g().a((Context) ZeusTransformUtils.preCheckCast(this.O.get(), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_message, "string", "ttlive_core_login_dialog_message"))).setFromType(-1).setEnterFrom("live_detail").setActionType("user_report").setSource("report").build()).subscribe(new com.bytedance.android.livesdk.user.g<com.bytedance.android.live.base.model.user.h>() { // from class: com.bytedance.android.livesdk.chatroom.ui.v.4
                public void onSubscribe(Disposable disposable) {
                    Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
                    super.onSubscribe(disposable2);
                    v.this.Z.add(disposable2);
                }
            });
            return;
        }
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            return;
        }
        if (TTLiveSDKContext.getHostService().e() == null) {
            return;
        }
        String str8 = this.e;
        if (this.l) {
            Room room = this.h;
            str2 = room != null ? String.valueOf(room.getId()) : str8;
            str = "live";
        } else {
            str = "user";
            str2 = str8;
        }
        if (TextUtils.equals(UserProfileEvent.SOURCE_COMMENT, this.t)) {
            str = "live_comment";
        }
        TextUtils.equals(UserProfileEvent.SOURCE_BARRAGE, this.t);
        a(this.t, this.e);
        if (com.bytedance.android.livesdk.chatroom.event.ap.a(this.T) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ANCHOR_REPORT_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
            String id = this.h.getOwner().getId();
            long id2 = this.h.getId();
            String id3 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId();
            if ("pk".equals(this.T) || "anchor_linkmic".equals(this.T)) {
                String id4 = this.g.getId();
                String id5 = this.g.getId();
                long liveRoomId = this.g.getLiveRoomId();
                str3 = id4;
                str4 = id5;
                str5 = this.T;
                j = liveRoomId;
                str6 = "";
            } else {
                if ("audience_audio".equals(this.T) || "audience_linkmic".equals(this.T)) {
                    String id6 = this.g.getId();
                    str3 = id;
                    str4 = id3;
                    str7 = this.g.getId();
                    j = id2;
                    str6 = id6;
                    str5 = this.T;
                    com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.ap(str3, j, str4, str5, str6, str7, this.U, this.g.isVcdContentAuthorized()));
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
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.ap(str3, j, str4, str5, str6, str7, this.U, this.g.isVcdContentAuthorized()));
            dismiss();
            return;
        }
        if (this.l && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ANCHOR_REPORT_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.ap(this.h.getOwner().getId(), this.h.getId(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId(), "", "", "", this.U, false));
            dismiss();
        } else {
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_COMMENT_REPORT_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite")) && this.u != null && (TextUtils.equals(UserProfileEvent.SOURCE_COMMENT, this.t) || TextUtils.equals(UserProfileEvent.SOURCE_BARRAGE, this.t))) {
                i();
                return;
            }
            ShareParams.Builder userId = ShareParams.buildUponParams(str2, str8).setUserId(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId());
            Room room2 = this.h;
            userId.setRoomId(room2 == null ? 0L : room2.getId());
            com.bytedance.android.livesdk.al.h.k().c().b().a((Activity) ZeusTransformUtils.preCheckCast(this.O.get(), Activity.class, "com.byted.broadcast.lite"), userId.build(), str);
        }
    }

    private void i() {
        UrlBuilder urlBuilder = new UrlBuilder((String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_COMMENT_REPORT_URL.getValue(), String.class, "com.byted.broadcast.lite"));
        urlBuilder.addParam("comment", Uri.encode(this.u.c()));
        if (!TextUtils.isEmpty(this.u.b())) {
            urlBuilder.addParam("sec_reported_user_id", this.u.b());
        } else {
            urlBuilder.addParam("reported_user_id", this.u.b());
        }
        urlBuilder.addParam("msg_id", this.u.d());
        urlBuilder.addParam("chat_type", this.u.getType());
        urlBuilder.addParam(DefaultLivePlayerActivity.ROOM_ID, this.h.getId());
        urlBuilder.addParam("comment_ab_type", ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.REPORT_COMMENT_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
        urlBuilder.addParam("show_type", this.U);
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class);
        if (ZeusTransformUtils.instanceOf(a2, com.bytedance.android.livesdk.log.filter.t.class)) {
            com.bytedance.android.livesdk.log.filter.t tVar = (com.bytedance.android.livesdk.log.filter.t) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.livesdk.log.filter.t.class, "com.byted.broadcast.lite");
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
        com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (ZeusTransformUtils.instanceOf(a3, com.bytedance.android.livesdk.log.filter.y.class)) {
            com.bytedance.android.livesdk.log.filter.y yVar = (com.bytedance.android.livesdk.log.filter.y) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.livesdk.log.filter.y.class, "com.byted.broadcast.lite");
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
        urlBuilder.addParam("is_reported_user_authorized", this.g.isVcdContentAuthorized() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        urlBuilder.addParam("room_layout", ((long) this.h.getRoomLayout()) == 1 ? "media" : "normal");
        int i = AnonymousClass8.a[this.h.getStreamType().ordinal()];
        urlBuilder.addParam("live_type", i != 1 ? i != 2 ? "video_live" : "third_party" : "voice_live");
        urlBuilder.addParam("report_type", "report_message");
        urlBuilder.addParam(IHostAction.BUNDLE_HIDE_NAV_BAR, 1);
        TTLiveSDKContext.getHostService().f().openLiveBrowser(urlBuilder.build(), new Bundle(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveProfileDialogV2.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.v$8, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass8 {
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
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_user_report", hashMap, new Object[]{Room.class, new com.bytedance.android.livesdk.log.model.s(), com.bytedance.android.livesdk.log.model.j.a()});
    }

    private void b(String str, String str2) {
        boolean z = TextUtils.equals(UserProfileEvent.SOURCE_COMMENT, str) || TextUtils.equals(UserProfileEvent.SOURCE_BARRAGE, str);
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        if (currentRoom == null || a2 == null) {
            return;
        }
        boolean z2 = this.g != null && TextUtils.equals(currentRoom.getOwnerUserId(), this.g.getId());
        HashMap hashMap = new HashMap();
        hashMap.put("report_type", z ? "report_message" : z2 ? "report_anchor" : "report_user");
        hashMap.put("show_type", str2);
        User user = this.g;
        hashMap.put("to_user_id", user != null ? user.getId() : "");
        hashMap.put("is_reported_user_authorized", this.g.isVcdContentAuthorized() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("room_layout", ((long) currentRoom.getRoomLayout()) == 1 ? "media" : "normal");
        int i = AnonymousClass8.a[currentRoom.getStreamType().ordinal()];
        hashMap.put("live_type", i != 1 ? i != 2 ? "video_live" : "third_party" : "voice_live");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_report_icon_show", hashMap, new Object[]{Room.class, new com.bytedance.android.livesdk.log.model.s()});
    }

    private void j() {
        if (this.h == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            return;
        }
        boolean z = true;
        if (this.o || this.q) {
            dismiss();
            User user = this.i;
            boolean z2 = (user == null || this.g == null || !TextUtils.equals(user.getId(), this.g.getId())) ? false : true;
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PROFILE_MANAGE_DIALOG_STYLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
            if (this.q || intValue == 0) {
                new w((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.h, this.g, z2, getIsVertical()).show();
                return;
            } else {
                new LiveProfileManageDialogV2((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.h, this.g, z2, getIsVertical()).show();
                return;
            }
        }
        if (this.p) {
            if (this.g.getUserAttr() != null && this.g.getUserAttr().a()) {
                z = false;
            }
            com.bytedance.android.livesdk.LiveDialogFragment.a aVar = this.d;
            if (aVar != null) {
                aVar.a(z, this.h.getId(), this.e);
            }
        }
    }

    private void k() {
        HashMap hashMap = new HashMap();
        hashMap.put("mute_type", this.S ? "unmute" : "mute");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_mute_click", hashMap, new Object[]{Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("mute_type", this.S ? "unmute" : "mute");
        hashMap.put("click_type", str);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_mute_toast_click", hashMap, new Object[]{Room.class});
    }

    private void l() {
        String a2;
        j.a aVar = new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4);
        if (this.S) {
            a2 = com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_unslient_anonymous_description, "string", "ttlive_unslient_anonymous_description"));
        } else {
            a2 = com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_slient_anonymous_description, "string", "ttlive_slient_anonymous_description"));
        }
        aVar.b(a2).a(0, com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_text_ensure, "string", "ttlive_text_ensure")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.v.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                v.this.c("confirm");
                if (v.this.d != null) {
                    v.this.d.a(!v.this.S, v.this.h.getId());
                }
                dialogInterface2.dismiss();
            }
        }).a(1, com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_text_cancel, "string", "ttlive_text_cancel")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.v.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                v.this.c("cancel");
                dialogInterface2.dismiss();
            }
        }).a(new DialogInterface.OnCancelListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.v.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                v.this.c("cancel");
            }
        }).a().show();
        HashMap hashMap = new HashMap();
        hashMap.put("mute_type", this.S ? "unmute" : "mute");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_mute_toast_show", hashMap, new Object[]{Room.class});
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.h.b
    public void a(com.bytedance.android.live.base.model.user.h hVar, boolean z) {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        if (this.j) {
            if (hVar2 != null && !TextUtils.isEmpty(hVar2.getId())) {
                this.g = User.from(hVar2);
                RoomAuthStatus roomAuthStatus = this.h.getRoomAuthStatus();
                if (roomAuthStatus != null && roomAuthStatus.useHostInfo == 1 && !TextUtils.equals(this.h.getOwner().getId(), this.g.getId())) {
                    this.g.setHideHostInfoForProfile(true);
                }
                this.S = z;
                a(this.g.isVcdContentAuthorized() ? 100 : ComponentOperate.InitMorePanelData);
                c();
                if (this.g.getFollowInfo() == null || !this.l) {
                    return;
                }
                this.P.a("data_xt_followed_change", Long.valueOf(this.g.getFollowInfoByRoomAuth(this.h.mRoomAuthStatus).getFollowerCount()));
                return;
            }
            a(new IllegalArgumentException("User is invalid"));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.h.b
    public void a(Throwable th) {
        if (this.j) {
            if (!this.aa) {
                this.aa = true;
                HashMap hashMap = new HashMap();
                hashMap.put("type", "native");
                com.bytedance.android.live.core.monitor.f.a("ttlive_profile_first_screen_fail", 0, hashMap);
            }
            if (this.w.getVisibility() == 8) {
                if (ZeusTransformUtils.instanceOf(this.w, TextView.class) && ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) && !StringUtils.isEmpty(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c())) {
                    ((TextView) ZeusTransformUtils.preCheckCast(this.w, TextView.class, "com.byted.broadcast.lite")).setText(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
                }
                this.v.setVisibility(8);
                this.w.setVisibility(0);
                return;
            }
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
                au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_load_error_toast, "string", "ttlive_live_profile_load_error_toast"));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.h.b
    public void a() {
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment.b
    public void a(boolean z) {
        int i;
        String str;
        if (this.j) {
            if (this.g.getUserAttr() == null) {
                this.g.setUserAttr(new com.bytedance.android.live.base.model.user.k());
            }
            this.g.getUserAttr().a(z);
            TextView textView = this.F;
            if (z) {
                i = R.string.ttlive_live_profile_manage_cancel_mute;
                str = "ttlive_live_profile_manage_cancel_mute";
            } else {
                i = R.string.ttlive_live_profile_mute;
                str = "ttlive_live_profile_mute";
            }
            textView.setText(ZeusTransformUtils.mapRes(i, "string", str));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment.b
    public void b(boolean z, Exception exc) {
        if (this.j) {
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), exc, ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_action_error, "string", "ttlive_live_profile_action_error"));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment.c
    public void b(boolean z) {
        int i;
        String str;
        int i2;
        String str2;
        if (this.j) {
            if (z) {
                i = R.string.ttlive_anonymous_profile_slient_success;
                str = "ttlive_anonymous_profile_slient_success";
            } else {
                i = R.string.ttlive_anonymous_profile_unslient_success;
                str = "ttlive_anonymous_profile_unslient_success";
            }
            au.a(ZeusTransformUtils.mapRes(i, "string", str));
            TextView textView = this.A;
            if (z) {
                i2 = R.string.ttlive_anonymous_profile_unslient;
                str2 = "ttlive_anonymous_profile_unslient";
            } else {
                i2 = R.string.ttlive_anonymous_profile_slient;
                str2 = "ttlive_anonymous_profile_slient";
            }
            textView.setText(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(i2, "string", str2)));
            this.S = z;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment.c
    public void a(boolean z, Exception exc) {
        if (this.j) {
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), exc, ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_action_error, "string", "ttlive_live_profile_action_error"));
        }
    }

    public void onDestroy() {
        com.bytedance.android.livesdk.chatroom.presenter.h hVar = this.c;
        if (hVar != null) {
            hVar.detachView();
        }
        com.bytedance.android.livesdk.LiveDialogFragment.a aVar = this.d;
        if (aVar != null) {
            aVar.a((com.bytedance.android.livesdk.LiveDialogFragment.b) null);
        }
        this.j = false;
        this.Z.clear();
        super.onDestroy();
    }

    public void a(String str, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("to_user_id", str);
        hashMap.put("is_anchor", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("enter_position", "personal_profile_head");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_enter_personal_detail", hashMap, new Object[]{com.bytedance.android.livesdk.log.model.s.class, com.bytedance.android.livesdk.u.c.c.class, Room.class});
    }
}
