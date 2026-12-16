package com.bytedance.android.livesdk.chatroom.backtrack;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livesdk.chatroom.record.j;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveAnchorBacktrackPreviewView extends ConstraintLayout {
    private SurfaceView a;
    private View b;
    private View c;
    private View d;
    private TextView e;
    private MediaPlayer f;
    private boolean g;
    private boolean h;
    private Bitmap i;
    private int j;
    private a k;
    private Handler l;
    private Runnable m;
    private int n;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Message message) {
    }

    static /* synthetic */ MediaPlayer a(LiveAnchorBacktrackPreviewView liveAnchorBacktrackPreviewView, MediaPlayer mediaPlayer) {
        MediaPlayer mediaPlayer2 = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mediaPlayer, MediaPlayer.class, "com.byted.broadcast.lite");
        liveAnchorBacktrackPreviewView.f = mediaPlayer2;
        return mediaPlayer2;
    }

    public LiveAnchorBacktrackPreviewView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.g = false;
        this.h = false;
        this.i = null;
        this.j = 0;
        this.l = new WeakHandler(new WeakHandler.IHandler() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.-$$Lambda$LiveAnchorBacktrackPreviewView$ujor5qdEtBMRaBhaBOfhQuhLWrg
            public final void handleMsg(Message message) {
                LiveAnchorBacktrackPreviewView.a(message);
            }
        });
        this.m = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.LiveAnchorBacktrackPreviewView.1
            @Override // java.lang.Runnable
            public void run() {
                if (LiveAnchorBacktrackPreviewView.this.f == null || !LiveAnchorBacktrackPreviewView.this.f.isPlaying()) {
                    return;
                }
                LiveAnchorBacktrackPreviewView.this.a(LiveAnchorBacktrackPreviewView.this.f.getCurrentPosition());
                LiveAnchorBacktrackPreviewView.this.l.postDelayed(this, 1000L);
            }
        };
        this.n = 1;
        c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_backtrack_preview, "layout", "ttlive_view_backtrack_preview"), this, true, "com.byted.broadcast.lite");
        this.a = (SurfaceView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.video, "id", FileUtils.VIDEO)), SurfaceView.class, "com.byted.broadcast.lite");
        this.b = findViewById(ZeusTransformUtils.mapRes(R.id.video_player_btn, "id", "video_player_btn"));
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.video_time, "id", "video_time")), TextView.class, "com.byted.broadcast.lite");
        this.d = findViewById(ZeusTransformUtils.mapRes(R.id.first_frame, "id", "first_frame"));
        this.c = findViewById(ZeusTransformUtils.mapRes(R.id.video_background, "id", "video_background"));
        this.a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.LiveAnchorBacktrackPreviewView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LiveAnchorBacktrackPreviewView.this.n == 2 || LiveAnchorBacktrackPreviewView.this.f == null || !LiveAnchorBacktrackPreviewView.this.g) {
                    return;
                }
                if (LiveAnchorBacktrackPreviewView.this.f.isPlaying()) {
                    LiveAnchorBacktrackPreviewView.this.b.setVisibility(0);
                    LiveAnchorBacktrackPreviewView.this.f.pause();
                    return;
                }
                LiveAnchorBacktrackPreviewView.this.b.setVisibility(8);
                LiveAnchorBacktrackPreviewView.this.d.setVisibility(8);
                LiveAnchorBacktrackPreviewView.this.f.start();
                LiveAnchorBacktrackPreviewView liveAnchorBacktrackPreviewView = LiveAnchorBacktrackPreviewView.this;
                liveAnchorBacktrackPreviewView.j = liveAnchorBacktrackPreviewView.f.getDuration();
                LiveAnchorBacktrackPreviewView.this.l.post(LiveAnchorBacktrackPreviewView.this.m);
            }
        });
        this.a.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.LiveAnchorBacktrackPreviewView.3
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
                if (surfaceHolder2 == null || LiveAnchorBacktrackPreviewView.this.k == null) {
                    return;
                }
                if (LiveAnchorBacktrackPreviewView.this.f != null) {
                    LiveAnchorBacktrackPreviewView.this.f.reset();
                } else {
                    LiveAnchorBacktrackPreviewView liveAnchorBacktrackPreviewView = LiveAnchorBacktrackPreviewView.this;
                    LiveAnchorBacktrackPreviewView.a(liveAnchorBacktrackPreviewView, j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveAnchorBacktrackPreviewView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
                }
                LiveAnchorBacktrackPreviewView.this.f.setSurface(surfaceHolder2.getSurface());
                try {
                    LiveAnchorBacktrackPreviewView.this.f.setIntOption(36, 1);
                    LiveAnchorBacktrackPreviewView.this.f.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.LiveAnchorBacktrackPreviewView.3.1
                        public void onCompletion(MediaPlayer mediaPlayer) {
                            MediaPlayer mediaPlayer2 = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mediaPlayer, MediaPlayer.class, "com.byted.broadcast.lite");
                            if (mediaPlayer2 == null) {
                                return;
                            }
                            mediaPlayer2.start();
                            LiveAnchorBacktrackPreviewView.this.j = mediaPlayer2.getDuration();
                            LiveAnchorBacktrackPreviewView.this.l.post(LiveAnchorBacktrackPreviewView.this.m);
                        }
                    });
                    LiveAnchorBacktrackPreviewView.this.f.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.LiveAnchorBacktrackPreviewView.3.2
                        public void onPrepared(MediaPlayer mediaPlayer) {
                            if (((MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mediaPlayer, MediaPlayer.class, "com.byted.broadcast.lite")) == null) {
                                return;
                            }
                            LiveAnchorBacktrackPreviewView.this.e();
                            LiveAnchorBacktrackPreviewView.this.g = true;
                        }
                    });
                    LiveAnchorBacktrackPreviewView.this.f.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.bytedance.android.livesdk.chatroom.backtrack.LiveAnchorBacktrackPreviewView.3.3
                        public boolean onError(MediaPlayer mediaPlayer, int i4, int i5) {
                            MediaPlayer mediaPlayer2 = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mediaPlayer, MediaPlayer.class, "com.byted.broadcast.lite");
                            if (mediaPlayer2 != null) {
                                mediaPlayer2.release();
                            }
                            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_video_play_failed, "string", "ttlive_live_record_video_play_failed"));
                            return false;
                        }
                    });
                    if (LiveAnchorBacktrackPreviewView.this.k.a == 1) {
                        LiveAnchorBacktrackPreviewView.this.f.setDataSource((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveAnchorBacktrackPreviewView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(LiveAnchorBacktrackPreviewView.this.k.b));
                    } else {
                        LiveAnchorBacktrackPreviewView.this.f.setDataSource(LiveAnchorBacktrackPreviewView.this.k.b);
                    }
                    LiveAnchorBacktrackPreviewView.this.f.prepareAsync();
                    LiveAnchorBacktrackPreviewView.this.d();
                } catch (IOException unused) {
                    LiveAnchorBacktrackPreviewView.a(LiveAnchorBacktrackPreviewView.this, (MediaPlayer) null);
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_video_play_failed, "string", "ttlive_live_record_video_play_failed"));
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                if (LiveAnchorBacktrackPreviewView.this.f != null) {
                    LiveAnchorBacktrackPreviewView.this.f.stop();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.n == 2) {
            this.b.setVisibility(8);
            this.e.setText("");
        } else {
            this.b.setVisibility(0);
            this.e.setText("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.k.a == 1) {
            MediaPlayer mediaPlayer = this.f;
            if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                this.f.start();
                this.f.pause();
            }
            this.d.setVisibility(8);
            return;
        }
        if (this.h) {
            return;
        }
        if (this.i == null) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    mediaMetadataRetriever.setDataSource(this.k.b);
                    this.i = mediaMetadataRetriever.getFrameAtTime(0L, 3);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                mediaMetadataRetriever.release();
            }
        }
        if (this.i != null) {
            this.d.setBackground(new BitmapDrawable(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"), this.i));
            this.d.setVisibility(0);
            this.h = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        String d = br.d(i / 1000);
        String d2 = br.d(this.j / 1000);
        this.e.setText(d + "/" + d2);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MediaPlayer mediaPlayer = this.f;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f.release();
            this.f = null;
        }
    }

    public void a() {
        this.n = 1;
        this.b.setVisibility(0);
    }

    public void b() {
        this.n = 2;
        this.b.setVisibility(8);
    }

    public void setOrientation(boolean z) {
        if (z) {
            ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
            layoutParams.height = an.a(136.0f);
            layoutParams.width = an.a(245.0f);
            this.c.setLayoutParams(layoutParams);
            setPadding(0, an.a(30.0f), 0, an.a(30.0f));
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
        layoutParams2.height = an.a(192.0f);
        layoutParams2.width = an.a(108.0f);
        this.c.setLayoutParams(layoutParams2);
        setPadding(0, 0, 0, 0);
    }

    public void setDataSource(a aVar) {
        this.k = aVar;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        private int a;
        private String b;

        public a(int i, String str) {
            this.a = i;
            this.b = str;
        }
    }
}
