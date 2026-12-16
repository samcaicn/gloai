package com.ss.android.videoshop.context;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.stub.SimpleVideoEngineFactory;
import com.ss.android.videoshop.controller.IVideoController;
import com.ss.android.videoshop.controller.VideoControllerFactory;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.android.videoshop.mediaview.TextureVideoView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VideoPrepareManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private static String a = "VideoPrepareManager";

    /* renamed from: g, reason: collision with root package name */
    private VideoContext f341g;
    private Map<PlayEntity, IVideoController> b = new HashMap();
    private Map<PlayEntity, TextureVideoView> c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private Queue<PlayEntity> f338d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    private VideoControllerFactory f339e = new VideoControllerFactory();

    /* renamed from: f, reason: collision with root package name */
    private IVideoEngineFactory f340f = new SimpleVideoEngineFactory();
    private int h = 2;
    private Handler i = new Handler(Looper.getMainLooper());

    public IVideoController a(PlayEntity playEntity) {
        if (playEntity != null) {
            VideoLogger.v(a, "retrieveVideoController vid:" + playEntity.getVideoId() + " title:" + playEntity.getTitle());
        }
        this.f338d.remove(playEntity);
        return (IVideoController) ZeusTransformUtils.preCheckCast(this.b.remove(playEntity), IVideoController.class, "com.byted.broadcast.lite");
    }

    public TextureVideoView b(PlayEntity playEntity) {
        if (playEntity != null) {
            VideoLogger.v(a, "retrieveTextureVideoView vid:" + playEntity.getVideoId() + " title:" + playEntity.getTitle());
        }
        this.f338d.remove(playEntity);
        return (TextureVideoView) ZeusTransformUtils.preCheckCast(this.c.remove(playEntity), TextureVideoView.class, "com.byted.broadcast.lite");
    }

    public void c(PlayEntity playEntity) {
        if (playEntity != null) {
            final TextureVideoView b = b(playEntity);
            if (b != null) {
                b.setSurfaceTextureListener(null);
            }
            this.i.post(new Runnable() { // from class: com.ss.android.videoshop.context.c.1
                @Override // java.lang.Runnable
                public void run() {
                    UIUtils.detachFromParent(b);
                }
            });
            IVideoController a2 = a(playEntity);
            this.f338d.remove(playEntity);
            if (a2 != null) {
                try {
                    VideoLogger.d(a, "releasePreparedVideoController vid:" + playEntity.getVideoId() + " title:" + playEntity.getTitle() + " size:" + this.f338d.size() + " context:" + ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f341g.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getClass().getSimpleName());
                } catch (Exception unused) {
                }
                a2.release();
            }
        }
    }

    public void a() {
        try {
            VideoLogger.d(a, "releaseAllPreparedVideoControllers context:" + ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f341g.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getClass().getSimpleName() + " size:" + this.f338d.size());
        } catch (Exception unused) {
        }
        this.f338d.clear();
        Iterator<Map.Entry<PlayEntity, TextureVideoView>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            TextureVideoView textureVideoView = (TextureVideoView) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), TextureVideoView.class, "com.byted.broadcast.lite");
            if (textureVideoView != null) {
                textureVideoView.setSurfaceTextureListener(null);
            }
            UIUtils.detachFromParent(textureVideoView);
        }
        this.c.clear();
        Iterator<Map.Entry<PlayEntity, IVideoController>> it2 = this.b.entrySet().iterator();
        while (it2.hasNext()) {
            ((IVideoController) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), IVideoController.class, "com.byted.broadcast.lite")).release();
        }
        this.b.clear();
    }

    public void a(VideoContext videoContext) {
        this.f341g = videoContext;
    }
}
