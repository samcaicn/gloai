package com.ss.android.videoshop.c;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import com.ss.android.videoshop.context.VideoContext;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: HeadsetHelperOpt.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private static volatile b h;
    private MediaSession a;
    private Context c;

    /* renamed from: d, reason: collision with root package name */
    private WeakReference<VideoContext> f326d;

    /* renamed from: f, reason: collision with root package name */
    private a f328f;
    private boolean b = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f327e = false;

    /* renamed from: g, reason: collision with root package name */
    private List<c> f329g = new ArrayList();

    private b() {
    }

    public static b a() {
        if (h == null) {
            synchronized (b.class) {
                if (h == null) {
                    h = new b();
                }
            }
        }
        return h;
    }

    public void a(VideoContext videoContext) {
        this.f326d = new WeakReference<>(videoContext);
        if (this.b) {
            return;
        }
        c(videoContext);
    }

    public void b(VideoContext videoContext) {
        WeakReference<VideoContext> weakReference = this.f326d;
        if (weakReference == null || weakReference.get() != videoContext) {
            return;
        }
        this.f326d = null;
    }

    private void c(VideoContext videoContext) {
        if (videoContext == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(videoContext.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(videoContext.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.c = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(videoContext.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        c();
        b();
        this.b = true;
    }

    public void b() {
        IntentFilter intentFilter = new IntentFilter("android.media.AUDIO_BECOMING_NOISY");
        a aVar = new a();
        this.f328f = aVar;
        try {
            ZeusTransformUtils.registerReceiver(this.c, aVar, intentFilter, "com.byted.broadcast.lite");
        } catch (Exception unused) {
            this.f328f = null;
        }
    }

    private void c() {
        if (this.a != null) {
            return;
        }
        try {
            MediaSession mediaSession = new MediaSession(this.c, "Xigua.MediaSession");
            this.a = mediaSession;
            mediaSession.setFlags(3);
            this.a.setMediaButtonReceiver(null);
            this.a.setPlaybackState(new PlaybackState.Builder().setActions(566L).build());
            this.a.setCallback(new C0018b());
            this.a.setActive(true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HeadsetHelperOpt.java */
    /* renamed from: com.ss.android.videoshop.c.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class C0018b extends MediaSession.Callback {
        private C0018b() {
        }

        @Override // android.media.session.MediaSession.Callback
        public void onPlay() {
            a();
            Iterator it = b.this.f329g.iterator();
            while (it.hasNext()) {
                ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).a();
            }
        }

        @Override // android.media.session.MediaSession.Callback
        public void onPause() {
            a();
            Iterator it = b.this.f329g.iterator();
            while (it.hasNext()) {
                ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).b();
            }
        }

        @Override // android.media.session.MediaSession.Callback
        public void onSkipToNext() {
            Iterator it = b.this.f329g.iterator();
            while (it.hasNext()) {
                ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).c();
            }
        }

        @Override // android.media.session.MediaSession.Callback
        public void onSkipToPrevious() {
            Iterator it = b.this.f329g.iterator();
            while (it.hasNext()) {
                ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).d();
            }
        }

        @Override // android.media.session.MediaSession.Callback
        public boolean onMediaButtonEvent(Intent intent) {
            return super.onMediaButtonEvent(intent);
        }

        private void a() {
            VideoContext videoContext;
            if (b.this.f326d == null || (videoContext = (VideoContext) ZeusTransformUtils.preCheckCast(b.this.f326d.get(), VideoContext.class, "com.byted.broadcast.lite")) == null || !videoContext.r() || videoContext.q() || videoContext.p()) {
                return;
            }
            if (videoContext.o()) {
                videoContext.w();
            } else if (videoContext.x()) {
                videoContext.m();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HeadsetHelperOpt.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a extends PluginBroadcastReceiver {
        private a() {
        }

        public void onReceive(Context context, Intent intent) {
            VideoContext videoContext;
            if (!"android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction()) || b.this.f326d == null || (videoContext = (VideoContext) ZeusTransformUtils.preCheckCast(b.this.f326d.get(), VideoContext.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            videoContext.w();
        }
    }
}
