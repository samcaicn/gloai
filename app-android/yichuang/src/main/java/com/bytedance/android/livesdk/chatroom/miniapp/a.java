package com.bytedance.android.livesdk.chatroom.miniapp;

import android.app.Activity;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.miniapp.util.MiniAppActivityExitHelper;
import com.bytedance.android.livesdk.chatroom.miniapp.views.LiveMiniAppRoundedImageView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.ILiveWindow;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.n;

/* compiled from: AppBrandLiveWindow.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements ILiveWindow {
    private final Activity a;
    private final String b;
    private final String c;
    private boolean d;
    private View e;
    private View f;
    private View g;
    private View h;
    private View i;
    private String j;
    private ILivePlayerClient k;
    private LivePlayerView l;
    private final LiveRequest m;
    private boolean n;
    private volatile boolean o;
    private AudioManager p;
    private AudioManager.OnAudioFocusChangeListener q;
    private final LiveStreamEndReceiver r;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(int i) {
    }

    public boolean isShowing() {
        return false;
    }

    public a(Activity activity, String str, String str2, String str3, boolean z) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        this.d = false;
        this.n = false;
        this.o = false;
        this.j = str;
        this.a = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
        this.m = new LiveRequest.Builder().streamData(str).preview(true).inBackground(true).build();
        this.b = str2;
        this.c = str3;
        this.d = z;
        e();
        this.r = new LiveStreamEndReceiver(this);
    }

    public static void a(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.height == i2 && layoutParams.width == i) {
            return;
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }

    private void e() {
        this.p = (AudioManager) ZeusTransformUtils.preCheckCast(this.a.getSystemService("audio"), AudioManager.class, "com.byted.broadcast.lite");
        this.q = new AudioManager.OnAudioFocusChangeListener() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$840hyf0rJ2hvq85EtvlG2nJyFko
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                a.a(i);
            }
        };
    }

    private void f() {
        this.p.requestAudioFocus(this.q, 3, 1);
    }

    public void a() {
        g();
        if (!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fU.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            b();
            com.bytedance.android.livesdk.ao.b.fU.setValue(true);
        } else {
            c();
        }
        ((TextView) ZeusTransformUtils.preCheckCast(this.i.findViewById(ZeusTransformUtils.mapRes(R.id.microapp_m_live_name, "id", "microapp_m_live_name")), TextView.class, "com.byted.broadcast.lite")).setText(this.b);
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$-QwGUorPbF7TXCXMnRQ7EuwhTg4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.c(view);
            }
        });
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$5GcrOCn_iAydxOCK5VlJD9X3Isc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.b(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        a(true);
    }

    /* JADX WARN: Type inference failed for: r1v24, types: [com.bytedance.android.livesdk.chatroom.miniapp.views.LiveMiniAppRoundedImageView, android.widget.ImageView] */
    private void g() {
        this.i = ZeusTransformUtils.inflate((LayoutInflater) ZeusTransformUtils.preCheckCast(this.a.getSystemService("layout_inflater"), LayoutInflater.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_microapp_view_live_window, "layout", "ttlive_microapp_view_live_window"), (ViewGroup) null, "com.byted.broadcast.lite");
        ((ViewGroup) ZeusTransformUtils.preCheckCast(this.a.findViewById(android.R.id.content), ViewGroup.class, "com.byted.broadcast.lite")).addView(this.i);
        View findViewById = this.i.findViewById(ZeusTransformUtils.mapRes(R.id.microapp_m_float_video_close, "id", "microapp_m_float_video_close"));
        this.f = this.i.findViewById(ZeusTransformUtils.mapRes(R.id.microapp_m_live_window_mask, "id", "microapp_m_live_window_mask"));
        this.g = this.i.findViewById(ZeusTransformUtils.mapRes(R.id.microapp_m_live_window_new_user, "id", "microapp_m_live_window_new_user"));
        this.h = this.i.findViewById(ZeusTransformUtils.mapRes(R.id.microapp_m_live_window_end, "id", "microapp_m_live_window_end"));
        this.e = this.i.findViewById(ZeusTransformUtils.mapRes(R.id.microapp_m_out_box, "id", "microapp_m_out_box"));
        this.l = (LivePlayerView) ZeusTransformUtils.preCheckCast(this.i.findViewById(ZeusTransformUtils.mapRes(R.id.live_window_player_view, "id", "live_window_player_view")), LivePlayerView.class, "com.byted.broadcast.lite");
        var r1 = (LiveMiniAppRoundedImageView) ZeusTransformUtils.preCheckCast(this.i.findViewById(ZeusTransformUtils.mapRes(R.id.microapp_m_live_avatar, "id", "microapp_m_live_avatar")), LiveMiniAppRoundedImageView.class, "com.byted.broadcast.lite");
        if (this.d) {
            a(this.e, an.a(160.0f), an.a(90.0f));
        }
        r1.setIsOval(true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.c);
        l.a((ImageView) r1, new ImageModel((String) null, arrayList));
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$6d_ZpKUM8Lb_lwPkqTqbdsIXPfk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.n = true;
        a(false);
        f();
    }

    private void a(boolean z) {
        dismissLiveWindow();
        if (z) {
            MiniAppActivityExitHelper.a.a(this.a, true, false, true);
        }
    }

    private void h() {
        if (this.o) {
            return;
        }
        this.o = true;
        this.a.runOnUiThread(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$7hiAl4y9Go-nxr5_66NUsIACG94
            @Override // java.lang.Runnable
            public final void run() {
                a.this.s();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.e.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.rightMargin = -an.a(this.d ? 160.0f : 90.0f);
        this.e.setLayoutParams(layoutParams);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, an.a(this.d ? 170.0f : 100.0f) * (-1), 0.0f, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.a.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                a.this.e.clearAnimation();
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(a.this.e.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams2.rightMargin = an.a(10.0f);
                a.this.e.setLayoutParams(layoutParams2);
            }
        });
        this.e.setAnimation(translateAnimation);
        translateAnimation.startNow();
    }

    public void showLiveWindow() {
        if (this.i == null) {
            a();
        }
        if (this.m != null && this.k == null) {
            this.i.setVisibility(4);
            this.l.setVisibility(4);
            l();
            k();
        }
        i();
    }

    public void dismissLiveWindow() {
        if (this.k == null || this.i == null) {
            return;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new y(48));
        this.k.stopAndRelease(this.a);
        this.k = null;
        this.i.setVisibility(8);
        this.l.setVisibility(8);
        j();
    }

    public void b() {
        this.a.runOnUiThread(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$kMKxmlm9VmN2o0NWDWhCeWFmWU4
            @Override // java.lang.Runnable
            public final void run() {
                a.this.q();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        this.f.setBackgroundResource(ZeusTransformUtils.mapRes(R.color.ttlive_microapp_m_p_80000000, "color", "ttlive_microapp_m_p_80000000"));
        this.f.setVisibility(0);
        this.g.setVisibility(0);
        this.f.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$cZbOXL6zAJok6Znl_F0ap_04VGc
            @Override // java.lang.Runnable
            public final void run() {
                a.this.r();
            }
        }, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        View view = this.f;
        if (view == null || this.g == null) {
            return;
        }
        view.setVisibility(8);
        this.g.setVisibility(8);
    }

    public void c() {
        this.a.runOnUiThread(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$M7aPD1GE8TEFuxijjE5pUhe2ynk
            @Override // java.lang.Runnable
            public final void run() {
                a.this.p();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        this.f.setVisibility(8);
        this.g.setVisibility(8);
    }

    public void showEndView() {
        this.a.runOnUiThread(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$srmz5f4vgVlSlcoj5XRO4QRMvQM
            @Override // java.lang.Runnable
            public final void run() {
                a.this.o();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        this.f.setBackgroundResource(ZeusTransformUtils.mapRes(R.color.black, "color", "black"));
        this.f.setVisibility(0);
        this.h.setVisibility(0);
    }

    public void play() {
        ILivePlayerClient iLivePlayerClient = this.k;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.stream(this.m, (Function1) null);
            com.bytedance.android.livesdk.ak.a.a().a(new y(47));
            this.k.unmute();
        }
    }

    public void d() {
        ILivePlayerClient iLivePlayerClient = this.k;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.stop();
        }
    }

    private void i() {
        if (this.r == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.bytedance.android.livesdk.chatroom.miniapp.LiveStreamEndReceiver");
        ZeusTransformUtils.registerReceiver(this.a, this.r, intentFilter, "com.byted.broadcast.lite");
    }

    private void j() {
        LiveStreamEndReceiver liveStreamEndReceiver = this.r;
        if (liveStreamEndReceiver == null) {
            return;
        }
        ZeusTransformUtils.unregisterReceiver(this.a, liveStreamEndReceiver, "com.byted.broadcast.lite");
    }

    private void k() {
        String[] strArr = {"android.permission.MODIFY_AUDIO_SETTINGS", "android.permission.ACCESS_NETWORK_STATE"};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            if (!(ContextCompat.checkSelfPermission(this.a, str) == 0)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        String[] strArr2 = new String[arrayList.size()];
        arrayList.toArray(strArr2);
        ActivityCompat.requestPermissions(this.a, strArr2, 123);
    }

    private void l() {
        this.k = this.l.getClient();
        m();
    }

    private void m() {
        this.k.getEventHub().getPlayPrepared().observe(this.k.getLifecycleOwner(), new Observer() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$zL8P4zcmv-BSBiKpEC_AQut3uRc
            public final void onChanged(Object obj) {
                a.this.a((Boolean) obj);
            }
        });
        this.k.getEventHub().getVideoSizeChanged().observe(this.k.getLifecycleOwner(), new Observer() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$3J_0LPANlAGXgoaiLZhi-uZy1-o
            public final void onChanged(Object obj) {
                a.this.a((n) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) {
        this.a.runOnUiThread(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$3rdVFLjIBK5QAq88qPHOZjNxvnU
            @Override // java.lang.Runnable
            public final void run() {
                a.this.n();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.i.setVisibility(0);
        this.l.setVisibility(0);
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(n nVar) {
        if (nVar == null) {
            return;
        }
        final int intValue = ((Integer) ZeusTransformUtils.preCheckCast(nVar.a(), Integer.class, "com.byted.broadcast.lite")).intValue();
        final int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(nVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.a.runOnUiThread(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.miniapp.-$$Lambda$a$D8XTUVkXEI_GtplO22YdOUB2KcA
            @Override // java.lang.Runnable
            public final void run() {
                a.this.a(intValue, intValue2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, int i2) {
        if (i > i2 && !this.d) {
            a(this.e, an.a(160.0f), an.a(90.0f));
            this.d = true;
        } else {
            if (i >= i2 || !this.d) {
                return;
            }
            a(this.e, an.a(90.0f), an.a(160.0f));
            this.d = false;
        }
    }

    public boolean isCloseLiveWindowByUserClick() {
        return this.n;
    }
}
