package com.bytedance.android.livesdk.chatroom.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.PointF;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.q;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.ui.ac;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;

/* compiled from: LiveRecordShareDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i extends Dialog implements SurfaceHolder.Callback, View.OnClickListener, WeakHandler.IHandler, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener {
    private static final String a = "i";
    private final Activity b;
    private boolean c;
    private HSImageView d;
    private SurfaceView e;
    private View f;
    private View g;
    private boolean h;
    private int i;
    private String j;
    private MediaPlayer k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private WeakHandler p;
    private Dialog q;
    private String r;
    private String s;
    private boolean t;
    private int u;
    private Room v;
    private CompositeDisposable w;
    private a x;

    /* compiled from: LiveRecordShareDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(Object obj);

        void a(String str);
    }

    private void d() {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i(android.app.Activity r7, com.bytedance.android.livesdkapi.depend.model.live.Room r8, boolean r9, int r10, java.lang.String r11) {
        /*
            r6 = this;
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            android.app.Activity r7 = (android.app.Activity) r7
            int r0 = com.byted.broadcast.lite.R.style.ttlive_live_record_share_dialog
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlive_live_record_share_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r6.<init>(r7, r0)
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r6.w = r0
            r0 = 1134100480(0x43990000, float:306.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r7, r0)
            int r0 = (int) r0
            r2 = 1141325824(0x44074000, float:541.0)
            float r2 = com.bytedance.common.utility.UIUtils.dip2Px(r7, r2)
            int r2 = (int) r2
            android.view.ViewGroup$LayoutParams r3 = new android.view.ViewGroup$LayoutParams
            r3.<init>(r0, r2)
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r7)
            int r2 = com.byted.broadcast.lite.R.layout.ttlive_dialog_live_record_share
            java.lang.String r4 = "layout"
            java.lang.String r5 = "ttlive_dialog_live_record_share"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r4, r5)
            r4 = 0
            android.view.View r0 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r0, r2, r4, r1)
            r6.setContentView(r0, r3)
            r0 = 0
            r6.setCancelable(r0)
            if (r10 == 0) goto L5b
            r0 = 1
            if (r10 != r0) goto L53
            goto L5b
        L53:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Type is illegal"
            r7.<init>(r8)
            throw r7
        L5b:
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 != 0) goto L77
            r6.v = r8
            r6.h = r9
            r6.i = r10
            r6.j = r11
            com.bytedance.common.utility.collection.WeakHandler r8 = new com.bytedance.common.utility.collection.WeakHandler
            r8.<init>(r6)
            r6.p = r8
            android.app.Activity r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext2Activity(r7, r1)
            r6.b = r7
            return
        L77:
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            java.lang.String r8 = "File path is empty"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.i.<init>(android.app.Activity, com.bytedance.android.livesdkapi.depend.model.live.Room, boolean, int, java.lang.String):void");
    }

    public void a(a aVar) {
        this.x = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.close, "id", "close"));
        this.d = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.image, "id", "image")), HSImageView.class, "com.byted.broadcast.lite");
        this.e = (SurfaceView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.video, "id", FileUtils.VIDEO)), SurfaceView.class, "com.byted.broadcast.lite");
        this.f = findViewById(ZeusTransformUtils.mapRes(R.id.anchor_action_container, "id", "anchor_action_container"));
        this.g = findViewById(ZeusTransformUtils.mapRes(R.id.audience_action_container, "id", "audience_action_container"));
        ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(this.d.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite")).a(new PointF(0.5f, 0.0f));
        if (this.i == 0) {
            this.d.setVisibility(0);
            this.e.setVisibility(8);
        } else {
            this.d.setVisibility(8);
            this.e.setVisibility(0);
            this.e.getHolder().addCallback(this);
        }
        findViewById.setOnClickListener(this);
        if (this.h) {
            b();
        } else {
            c();
        }
    }

    private void b() {
        this.g.setVisibility(8);
        this.f.setVisibility(0);
        this.f.setOnClickListener(this);
    }

    private void c() {
        if (1 == this.i) {
            this.f.setVisibility(0);
            this.g.setVisibility(8);
            this.f.setOnClickListener(this);
            return;
        }
        this.g.setVisibility(0);
        this.f.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.chatroom.record.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.tencent.mm")) {
            linearLayout.addView(a(1));
            linearLayout.addView(a(2));
        }
        if (com.bytedance.android.livesdk.chatroom.record.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.tencent.mobileqq")) {
            linearLayout.addView(a(3));
        }
        linearLayout.addView(a(4));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (ZeusTransformUtils.mapRes(R.id.close, "id", "close") == view.getId()) {
            dismiss();
        } else if (ZeusTransformUtils.mapRes(R.id.anchor_action_container, "id", "anchor_action_container") == view.getId()) {
            e();
        }
        if (ZeusTransformUtils.instanceOf(view.getTag(), Integer.class)) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(view.getTag(), Integer.class, "com.byted.broadcast.lite")).intValue();
            switch (intValue) {
                case 1:
                    a(intValue, IHostShare.WEIXIN, "user_weixin");
                    return;
                case 2:
                    a(intValue, IHostShare.WEIXIN_MOMENT, "user_weixin_moment");
                    return;
                case 3:
                    a(intValue, IHostShare.QQ, "user_qq");
                    return;
                case 4:
                    if (!TTLiveSDKContext.getHostService().e().a(this.b, IHostShare.WEIBO)) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_weibo_client_not_available, "string", "ttlive_weibo_client_not_available"));
                        return;
                    } else {
                        a(intValue, IHostShare.WEIBO, "user_weibo");
                        return;
                    }
                case 5:
                    a(intValue, IHostShare.QZONE, "user_qzone");
                    return;
                case 6:
                    e();
                    return;
                case 7:
                    f();
                    return;
                default:
                    return;
            }
        }
    }

    public void handleMsg(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 2) {
                return;
            }
            if (ZeusTransformUtils.instanceOf(message.obj, String.class)) {
                this.s = (String) ZeusTransformUtils.preCheckCast(message.obj, String.class, "com.byted.broadcast.lite");
                return;
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_create_thumbnail_failed, "string", "ttlive_live_record_create_thumbnail_failed"));
                return;
            }
        }
        this.l = false;
        a(false);
        if (ZeusTransformUtils.instanceOf(message.obj, File.class)) {
            File file = (File) ZeusTransformUtils.preCheckCast(message.obj, File.class, "com.byted.broadcast.lite");
            this.j = file.getAbsolutePath();
            a(file);
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_save_success, "string", "ttlive_live_record_save_success"));
            this.m = true;
            a aVar = this.x;
            if (aVar != null) {
                aVar.a(this.j);
                return;
            }
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_save_failed, "string", "ttlive_live_record_save_failed"));
        a aVar2 = this.x;
        if (aVar2 != null) {
            aVar2.a(message.obj);
        }
    }

    private void a(File file) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 19) {
            MediaScannerConnection.scanFile(context, new String[]{file.getAbsolutePath()}, new String[]{MimeTypeMap.getSingleton().getMimeTypeFromExtension("3gp"), MimeTypeMap.getSingleton().getMimeTypeFromExtension("mp4")}, new MediaScannerConnection.OnScanCompletedListener(this, context) { // from class: com.bytedance.android.livesdk.chatroom.widget.i.1
                final /* synthetic */ Context a;
                final /* synthetic */ i b;

                {
                    Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
                    this.b = this;
                    this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
                }

                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public void onScanCompleted(String str, Uri uri) {
                    Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                    intent.setData(uri);
                    this.a.sendBroadcast(intent);
                    com.bytedance.android.live.core.b_.a.b(i.a, "onScanCompleted,path=" + str);
                }
            });
        } else {
            ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
        }
    }

    private void a(final int i, String str, String str2) {
        if (this.i == 0) {
            TTLiveSDKContext.getHostService().e().a(this.b, ShareParams.builder().setPlatform(str).setLocalFilePath(this.j).build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<Object>() { // from class: com.bytedance.android.livesdk.chatroom.widget.i.2
                public void onSuccess(Object obj) {
                }

                public void onSubscribe(Disposable disposable) {
                    i.this.w.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
                }

                public void onError(Throwable th) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_share_failed, "string", "ttlive_live_record_share_failed"));
                }
            });
            return;
        }
        if (TextUtils.isEmpty(this.s)) {
            new com.bytedance.android.livesdk.chatroom.record.a(this.p, 2).execute1(new String[]{this.j});
        } else if (TextUtils.isEmpty(this.r)) {
            d();
        } else {
            TTLiveSDKContext.getHostService().e().a(this.b, ShareParams.builder().setPlatform(str).setLocalFilePath(this.s).build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<Object>() { // from class: com.bytedance.android.livesdk.chatroom.widget.i.3
                public void onSubscribe(Disposable disposable) {
                    i.this.w.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
                }

                public void onSuccess(Object obj) {
                    i.this.t = true;
                    i.this.u = i;
                }

                public void onError(Throwable th) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_share_failed, "string", "ttlive_live_record_share_failed"));
                }
            });
        }
    }

    private void e() {
        if (this.l || this.n) {
            return;
        }
        if (this.m) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_save_success, "string", "ttlive_live_record_save_success"));
            return;
        }
        this.l = true;
        a(true);
        new com.bytedance.android.livesdk.chatroom.record.k(this.p, 0).execute1(new String[]{this.j});
    }

    private void f() {
        if (this.l || this.n) {
            return;
        }
        if (this.o) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_publish_success, "string", "ttlive_live_record_publish_success"));
            return;
        }
        MediaPlayer mediaPlayer = this.k;
        if (mediaPlayer != null) {
            int duration = mediaPlayer.getDuration();
            if (duration <= 0 || duration > 15000) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_more_than_15s, "string", "ttlive_live_record_more_than_15s"));
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c = true;
        if (this.i == 0) {
            this.d.setImageURI(Uri.fromFile(new File(this.j)));
        } else {
            this.e.getHolder().addCallback(this);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        MediaPlayer mediaPlayer;
        super.onDetachedFromWindow();
        this.p.removeCallbacksAndMessages((Object) null);
        this.c = false;
        Dialog dialog = this.q;
        if (dialog != null && dialog.isShowing()) {
            this.q.dismiss();
        }
        if (1 == this.i && (mediaPlayer = this.k) != null) {
            mediaPlayer.stop();
            this.k.release();
        }
        if (this.t) {
            com.bytedance.android.livesdk.chatroom.bl.e.a().a((Handler) null, this.v.getId(), this.u, 3);
        }
        this.w.clear();
    }

    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        MediaPlayer mediaPlayer2 = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mediaPlayer, MediaPlayer.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.b_.a.e(a, "MediaPlayer onError, what = " + i + " extra = " + i2 + " ,fileExist=" + q.a(this.j));
        mediaPlayer2.release();
        this.k = null;
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_video_play_failed, "string", "ttlive_live_record_video_play_failed"));
        return false;
    }

    public void onCompletion(MediaPlayer mediaPlayer) {
        MediaPlayer mediaPlayer2 = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mediaPlayer, MediaPlayer.class, "com.byted.broadcast.lite");
        if (this.c) {
            mediaPlayer2.start();
        }
    }

    public void onPrepared(MediaPlayer mediaPlayer) {
        MediaPlayer mediaPlayer2 = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mediaPlayer, MediaPlayer.class, "com.byted.broadcast.lite");
        if (this.c) {
            mediaPlayer2.start();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
        if (this.i != 1) {
            return;
        }
        MediaPlayer mediaPlayer = this.k;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        } else {
            this.k = com.bytedance.android.livesdk.chatroom.record.j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
        this.k.setSurface(surfaceHolder2.getSurface());
        try {
            this.k.setIntOption(36, 1);
            this.k.setOnCompletionListener(this);
            this.k.setOnPreparedListener(this);
            this.k.setOnErrorListener(this);
            this.k.setDataSource(this.j);
            this.k.setVolume(0.0f, 0.0f);
            this.k.prepareAsync();
        } catch (IOException e) {
            this.k = null;
            String str = a;
            Logger.e(str, e.toString());
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_video_play_failed, "string", "ttlive_live_record_video_play_failed"));
            com.bytedance.android.live.core.b_.a.b(str, "surfaceChanged-exception", e);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        MediaPlayer mediaPlayer = this.k;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    private View a(int i) {
        int mapRes;
        int mapRes2;
        View inflate = ZeusTransformUtils.inflate(getLayoutInflater(), ZeusTransformUtils.mapRes(R.layout.ttlive_view_record_share_item, "layout", "ttlive_view_record_share_item"), (ViewGroup) null, "com.byted.broadcast.lite");
        inflate.setTag(Integer.valueOf(i));
        inflate.setOnClickListener(this);
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.image, "id", "image")), ImageView.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.text, "id", "text")), TextView.class, "com.byted.broadcast.lite");
        switch (i) {
            case 1:
                mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_share_weixin_new, "drawable", "ttlive_icon_share_weixin_new");
                mapRes2 = ZeusTransformUtils.mapRes(R.string.ttlive_live_record_share_wechat, "string", "ttlive_live_record_share_wechat");
                break;
            case 2:
                mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_share_weixin_circle_new, "drawable", "ttlive_icon_share_weixin_circle_new");
                mapRes2 = ZeusTransformUtils.mapRes(R.string.ttlive_live_record_share_moments, "string", "ttlive_live_record_share_moments");
                break;
            case 3:
                mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_share_qq_new, "drawable", "ttlive_icon_share_qq_new");
                mapRes2 = ZeusTransformUtils.mapRes(R.string.ttlive_live_record_share_qq, "string", "ttlive_live_record_share_qq");
                break;
            case 4:
                mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_share_weibo_new, "drawable", "ttlive_icon_share_weibo_new");
                mapRes2 = ZeusTransformUtils.mapRes(R.string.ttlive_weibo, "string", "ttlive_weibo");
                break;
            case 5:
                mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_share_qzone_new, "drawable", "ttlive_icon_share_qzone_new");
                mapRes2 = ZeusTransformUtils.mapRes(R.string.ttlive_live_record_share_qzone, "string", "ttlive_live_record_share_qzone");
                break;
            case 6:
                mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_record_save, "drawable", "ttlive_ic_live_record_save");
                mapRes2 = ZeusTransformUtils.mapRes(R.string.ttlive_live_record_share_save, "string", "ttlive_live_record_share_save");
                break;
            case 7:
                mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_record_publish, "drawable", "ttlive_ic_live_record_publish");
                mapRes2 = ZeusTransformUtils.mapRes(R.string.ttlive_live_record_share_publish, "string", "ttlive_live_record_share_publish");
                break;
            default:
                mapRes = -1;
                mapRes2 = -1;
                break;
        }
        if (mapRes != -1) {
            imageView.setImageResource(mapRes);
        }
        if (mapRes2 != -1) {
            textView.setText(mapRes2);
        }
        return inflate;
    }

    private void a(boolean z) {
        if (!z) {
            Dialog dialog = this.q;
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            this.q.dismiss();
            return;
        }
        Dialog dialog2 = this.q;
        if (dialog2 == null) {
            ac acVar = new ac((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
            acVar.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_saving, "string", "ttlive_live_record_saving")));
            acVar.setCancelable(false);
            acVar.show();
            this.q = acVar;
            return;
        }
        if (dialog2.isShowing()) {
            return;
        }
        this.q.show();
    }
}
