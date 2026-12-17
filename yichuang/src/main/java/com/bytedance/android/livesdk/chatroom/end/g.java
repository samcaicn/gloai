package com.bytedance.android.livesdk.chatroom.end;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: NewLiveBroadcastEndFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends d implements com.bytedance.android.live.room.g {
    private FrameLayout e;
    private View f;
    private View g;
    private com.bytedance.android.live.browser.webview.e h;
    private long i;
    private long j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private boolean p = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(WebView webView, String str) {
    }

    private void e() {
    }

    public void setArguments(Bundle bundle) {
        super.setArguments(bundle);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_live_end_new, "layout", "ttlive_fragment_live_end_new"), viewGroup, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.k = getArguments().getString("live_end_finish_url");
        this.l = getArguments().getString("live_end_room_id");
        this.o = getArguments().getString("live_end_room_owner_id");
        this.m = getArguments().getString("live_end_anchor_avatar");
        this.n = getArguments().getString("live_end_stream_type");
        this.p = getArguments().getBoolean("live_end_in_open_lite_broadcast", false);
        if (TextUtils.isEmpty(this.k) || TextUtils.isEmpty(this.l)) {
            return;
        }
        a();
        e();
        h();
        com.bytedance.android.livesdk.chatroom.backtrack.c.a(com.bytedance.android.livesdk.utils.b.c(), this.o, String.valueOf(this.l), this.n);
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.d
    public void onResume() {
        super.onResume();
        this.i = SystemClock.elapsedRealtime();
    }

    public void onPause() {
        super.onPause();
        this.j += SystemClock.elapsedRealtime() - this.i;
    }

    private void a() {
        this.e = (FrameLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.adapted_end_container, "id", "adapted_end_container")), FrameLayout.class, "com.byted.broadcast.lite");
        View b = b(ZeusTransformUtils.mapRes(R.id.back_to_main, "id", "back_to_main"));
        this.f = b;
        LiveAccessibilityHelper.a(b, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_back_to_main, "string", "ttlive_broadcast_back_to_main")));
        this.g = b(ZeusTransformUtils.mapRes(R.id.status_bg, "id", "status_bg"));
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.end.-$$Lambda$g$CetZZnEQpJyr93gYfnECxOcyeAo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.this.a(view);
            }
        });
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        g();
    }

    private void b() {
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        if (this.h == null) {
            this.h = iBrowserService.createWebViewRecord((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), new IBrowserService.d() { // from class: com.bytedance.android.livesdk.chatroom.end.-$$Lambda$g$mANKWgXZb7jUlc0G2ICC8MSH2ic
                public final void onPageFinished(WebView webView, String str) {
                    g.a(webView, str);
                }
            });
            if (Build.VERSION.SDK_INT <= 19) {
                this.h.a().setLayerType(1, null);
            }
            this.h.a().setBackgroundColor(0);
            this.h.a().setLayoutParams(this.e.getLayoutParams());
            this.e.addView(this.h.a());
        }
        Uri.Builder c = c();
        a(c.build());
        this.h.a(c.toString());
    }

    private void a(Uri uri) {
        if (uri == null || TextUtils.isEmpty(uri.getQueryParameter("web_bg_color")) || getView() == null) {
            return;
        }
        try {
            getView().setBackgroundColor(Color.parseColor(uri.getQueryParameter("web_bg_color")));
            this.g.setBackgroundColor(Color.parseColor(uri.getQueryParameter("status_bar_bg_color")));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Uri.Builder c() {
        Uri.Builder buildUpon = Uri.parse(this.k).buildUpon();
        if (!TextUtils.isEmpty(this.m)) {
            buildUpon.appendQueryParameter("anchor_avatar", this.m);
        }
        buildUpon.appendQueryParameter("user_id", this.o);
        buildUpon.appendQueryParameter(DefaultLivePlayerActivity.ROOM_ID, this.l);
        buildUpon.appendQueryParameter("webcast_app_id", String.valueOf(((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appId()));
        buildUpon.appendQueryParameter("union_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().c());
        return buildUpon;
    }

    public void onDestroy() {
        super.onDestroy();
        com.bytedance.android.live.browser.webview.e eVar = this.h;
        if (eVar != null) {
            eVar.e();
        }
        d();
    }

    private void d() {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", String.valueOf(this.j));
        h.a().a("live_end_duration", hashMap, new Object[]{s.class, Room.class});
    }

    private void h() {
        h.a().a("live_over", new HashMap(), new Object[]{Room.class});
    }
}
