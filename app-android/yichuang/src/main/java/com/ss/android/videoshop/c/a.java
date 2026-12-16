package com.ss.android.videoshop.c;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import com.ss.android.videoshop.context.VideoContext;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: HeadsetHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private MediaSession a;
    private Context b;
    private VideoContext c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f323d;

    /* renamed from: e, reason: collision with root package name */
    private C0017a f324e;

    /* renamed from: f, reason: collision with root package name */
    private List<c> f325f;

    public a(Context context, VideoContext videoContext) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f323d = false;
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.c = videoContext;
        this.f325f = new ArrayList();
    }

    public void a() {
        if (this.f323d) {
            return;
        }
        g();
        this.f323d = true;
    }

    public void b() {
        if (this.f323d) {
            h();
            this.f323d = false;
        }
    }

    public void c() {
        if (this.f323d) {
            h();
        }
    }

    public void d() {
        if (this.f323d) {
            g();
        }
    }

    public void e() {
        IntentFilter intentFilter = new IntentFilter("android.media.AUDIO_BECOMING_NOISY");
        C0017a c0017a = new C0017a();
        this.f324e = c0017a;
        try {
            ZeusTransformUtils.registerReceiver(this.b, c0017a, intentFilter, "com.byted.broadcast.lite");
        } catch (Exception unused) {
            this.f324e = null;
        }
    }

    public void f() {
        C0017a c0017a = this.f324e;
        if (c0017a != null) {
            ZeusTransformUtils.unregisterReceiver(this.b, c0017a, "com.byted.broadcast.lite");
            this.f324e = null;
        }
    }

    private void g() {
        if (this.a != null) {
            return;
        }
        try {
            MediaSession mediaSession = new MediaSession(this.b, "Xigua.MediaSession");
            this.a = mediaSession;
            mediaSession.setFlags(3);
            this.a.setMediaButtonReceiver(null);
            this.a.setPlaybackState(new PlaybackState.Builder().setActions(566L).build());
            this.a.setCallback(new b(this.c));
            this.a.setActive(true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void h() {
        MediaSession mediaSession = this.a;
        if (mediaSession == null) {
            return;
        }
        mediaSession.release();
        this.a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HeadsetHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class b extends MediaSession.Callback {
        private VideoContext b;

        public b(VideoContext videoContext) {
            this.b = videoContext;
        }

        @Override // android.media.session.MediaSession.Callback
        public void onPlay() {
            a();
            Iterator it = a.this.f325f.iterator();
            while (it.hasNext()) {
                ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).a();
            }
        }

        @Override // android.media.session.MediaSession.Callback
        public void onPause() {
            a();
            Iterator it = a.this.f325f.iterator();
            while (it.hasNext()) {
                ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).b();
            }
        }

        @Override // android.media.session.MediaSession.Callback
        public void onSkipToNext() {
            Iterator it = a.this.f325f.iterator();
            while (it.hasNext()) {
                ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).c();
            }
        }

        @Override // android.media.session.MediaSession.Callback
        public void onSkipToPrevious() {
            Iterator it = a.this.f325f.iterator();
            while (it.hasNext()) {
                ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).d();
            }
        }

        @Override // android.media.session.MediaSession.Callback
        public boolean onMediaButtonEvent(Intent intent) {
            return super.onMediaButtonEvent(intent);
        }

        private void a() {
            if (!this.b.r() || this.b.q() || this.b.p()) {
                return;
            }
            if (this.b.o()) {
                this.b.w();
            } else if (this.b.x()) {
                this.b.m();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HeadsetHelper.java */
    /* renamed from: com.ss.android.videoshop.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class C0017a extends PluginBroadcastReceiver {
        private C0017a() {
        }

        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                a.this.c.w();
            }
        }
    }
}
