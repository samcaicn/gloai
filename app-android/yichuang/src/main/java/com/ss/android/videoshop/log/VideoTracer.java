package com.ss.android.videoshop.log;

import android.text.TextUtils;
import android.util.Pair;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum VideoTracer {
    INS;

    private boolean enable = true;
    private final int maxTraceNum = 3;
    private final int maxPrepareTraceNum = 5;
    private Map<PlayEntity, b> traceItemMap = new HashMap();
    private Map<PlayEntity, b> prepareTraceItemMap = new HashMap();
    private Queue<PlayEntity> playQueue = new LinkedList();
    private Queue<PlayEntity> prepareQueue = new LinkedList();

    VideoTracer() {
    }

    public static VideoTracer valueOf(String str) {
        return (VideoTracer) ZeusTransformUtils.preCheckCast(Enum.valueOf(VideoTracer.class, str), VideoTracer.class, "com.byted.broadcast.lite");
    }

    public synchronized void updateVolume(PlayEntity playEntity, float f2, float f3) {
        if (putItemIfNeed(playEntity, null)) {
            b videoTraceInfo = getVideoTraceInfo(playEntity);
            if (videoTraceInfo != null) {
                videoTraceInfo.a(f2);
                videoTraceInfo.b(f3);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        if (r10 > r6) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
    
        if (r10 > r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void updateTextureSize(com.ss.android.videoshop.entity.PlayEntity r6, int r7, int r8, int r9, int r10, float r11, android.content.Context r12) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r0, r1)     // Catch: java.lang.Throwable -> Lab
            android.content.Context r12 = (android.content.Context) r12     // Catch: java.lang.Throwable -> Lab
            com.ss.android.videoshop.log.VideoTraceState r0 = com.ss.android.videoshop.log.VideoTraceState.TEXTURE_SIZE     // Catch: java.lang.Throwable -> Lab
            boolean r0 = r5.putItemIfNeed(r6, r0)     // Catch: java.lang.Throwable -> Lab
            if (r0 != 0) goto L15
            monitor-exit(r5)
            return
        L15:
            com.ss.android.videoshop.log.b r6 = r5.getVideoTraceInfo(r6)     // Catch: java.lang.Throwable -> Lab
            if (r6 == 0) goto La9
            java.util.List r0 = r6.a()     // Catch: java.lang.Throwable -> Lab
            if (r0 != 0) goto L29
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lab
            r0.<init>()     // Catch: java.lang.Throwable -> Lab
            r6.a(r0)     // Catch: java.lang.Throwable -> Lab
        L29:
            int r6 = com.ss.android.videoshop.utils.VideoUIUtils.getScreenWidth(r12)     // Catch: java.lang.Throwable -> Lab
            int r1 = com.ss.android.videoshop.utils.VideoUIUtils.getScreenHeight(r12)     // Catch: java.lang.Throwable -> Lab
            r2 = 0
            int r12 = com.ss.android.videoshop.utils.VideoUIUtils.getCurrentOrientation(r12)     // Catch: java.lang.Throwable -> Lab
            r3 = 1
            if (r7 > r9) goto L5a
            if (r8 > r10) goto L5a
            if (r12 == r3) goto L55
            r4 = 9
            if (r12 != r4) goto L42
            goto L55
        L42:
            if (r12 == 0) goto L50
            r4 = 8
            if (r12 != r4) goto L49
            goto L50
        L49:
            int r12 = java.lang.Math.max(r9, r10)     // Catch: java.lang.Throwable -> Lab
            if (r12 > r1) goto L5a
            goto L59
        L50:
            if (r9 > r1) goto L5a
            if (r10 > r6) goto L5a
            goto L59
        L55:
            if (r9 > r6) goto L5a
            if (r10 > r1) goto L5a
        L59:
            r2 = 1
        L5a:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lab
            r12.<init>()     // Catch: java.lang.Throwable -> Lab
            java.lang.String r3 = "texture:["
            r12.append(r3)     // Catch: java.lang.Throwable -> Lab
            r12.append(r7)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r7 = ","
            r12.append(r7)     // Catch: java.lang.Throwable -> Lab
            r12.append(r8)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r7 = "];parent:["
            r12.append(r7)     // Catch: java.lang.Throwable -> Lab
            r12.append(r9)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r7 = ","
            r12.append(r7)     // Catch: java.lang.Throwable -> Lab
            r12.append(r10)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r7 = "];screen:["
            r12.append(r7)     // Catch: java.lang.Throwable -> Lab
            r12.append(r6)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r6 = ","
            r12.append(r6)     // Catch: java.lang.Throwable -> Lab
            r12.append(r1)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r6 = "];scale:"
            r12.append(r6)     // Catch: java.lang.Throwable -> Lab
            r12.append(r11)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r6 = r12.toString()     // Catch: java.lang.Throwable -> Lab
            com.ss.android.videoshop.log.a r7 = new com.ss.android.videoshop.log.a     // Catch: java.lang.Throwable -> Lab
            com.ss.android.videoshop.log.VideoTraceState r8 = com.ss.android.videoshop.log.VideoTraceState.TEXTURE_SIZE     // Catch: java.lang.Throwable -> Lab
            r9 = 0
            r7.<init>(r8, r6, r9)     // Catch: java.lang.Throwable -> Lab
            r7.a(r2)     // Catch: java.lang.Throwable -> Lab
            r0.add(r7)     // Catch: java.lang.Throwable -> Lab
        La9:
            monitor-exit(r5)
            return
        Lab:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.log.VideoTracer.updateTextureSize(com.ss.android.videoshop.entity.PlayEntity, int, int, int, int, float, android.content.Context):void");
    }

    private boolean putItemIfNeed(PlayEntity playEntity, VideoTraceState videoTraceState) {
        PlayEntity playEntity2;
        if (playEntity == null) {
            return false;
        }
        if (!this.enable) {
            clear();
            return false;
        }
        if (!this.playQueue.contains(playEntity)) {
            if (!this.prepareQueue.contains(playEntity)) {
                if (this.prepareQueue.size() >= 5) {
                    this.prepareTraceItemMap.remove((PlayEntity) ZeusTransformUtils.preCheckCast(this.prepareQueue.poll(), PlayEntity.class, "com.byted.broadcast.lite"));
                }
                this.prepareQueue.offer(playEntity);
                this.prepareTraceItemMap.put(playEntity, new b());
            }
            if (videoTraceState == VideoTraceState.LAYER_HOST_PLAY && (playEntity2 = (PlayEntity) ZeusTransformUtils.preCheckCast(this.prepareQueue.poll(), PlayEntity.class, "com.byted.broadcast.lite")) != null) {
                if (this.playQueue.size() >= 3) {
                    this.traceItemMap.remove(this.playQueue.poll());
                }
                this.playQueue.offer(playEntity2);
                this.traceItemMap.put(playEntity2, this.prepareTraceItemMap.remove(playEntity2));
            }
        }
        return this.traceItemMap.containsKey(playEntity) || this.prepareTraceItemMap.containsKey(playEntity);
    }

    private b getVideoTraceInfo(PlayEntity playEntity) {
        if (this.traceItemMap.containsKey(playEntity)) {
            return (b) ZeusTransformUtils.preCheckCast(this.traceItemMap.get(playEntity), b.class, "com.byted.broadcast.lite");
        }
        if (this.prepareTraceItemMap.containsKey(playEntity)) {
            return (b) ZeusTransformUtils.preCheckCast(this.prepareTraceItemMap.get(playEntity), b.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public synchronized void trace(PlayEntity playEntity, VideoTraceState videoTraceState, String str, Object obj, VideoStateInquirer videoStateInquirer) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (putItemIfNeed(playEntity, videoTraceState)) {
            b videoTraceInfo = getVideoTraceInfo(playEntity);
            if (videoTraceInfo != null) {
                List<a> a = videoTraceInfo.a();
                dealWithTraceState(videoTraceInfo, playEntity, videoTraceState, str, obj, videoStateInquirer2);
                if (a == null) {
                    a = new ArrayList<>();
                    videoTraceInfo.a(a);
                }
                a.add(new a(videoTraceState, str, obj));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ss.android.videoshop.log.VideoTracer$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[VideoTraceState.values().length];
            a = iArr;
            try {
                iArr[VideoTraceState.CONTROLLER_PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[VideoTraceState.CONTROLLER_ON_RENDER_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void dealWithTraceState(b bVar, PlayEntity playEntity, VideoTraceState videoTraceState, String str, Object obj, VideoStateInquirer videoStateInquirer) {
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (bVar == null || playEntity == null) {
            return;
        }
        int i = AnonymousClass1.a[videoTraceState.ordinal()];
        if (i == 1) {
            Pair<String, String> videoSourceKey = getVideoSourceKey(playEntity);
            if (videoSourceKey != null) {
                bVar.e((String) ZeusTransformUtils.preCheckCast(videoSourceKey.first, String.class, "com.byted.broadcast.lite"));
                bVar.a((String) ZeusTransformUtils.preCheckCast(videoSourceKey.second, String.class, "com.byted.broadcast.lite"));
            }
            bVar.g(playEntity.getTitle());
            bVar.f(playEntity.getTag());
            return;
        }
        if (i == 2 && videoStateInquirer2 != null) {
            VideoInfo currentVideoInfo = videoStateInquirer2.getCurrentVideoInfo();
            if (currentVideoInfo != null) {
                bVar.d(currentVideoInfo.getValueStr(7));
                bVar.c(currentVideoInfo.getValueStr(8));
                bVar.b(currentVideoInfo.getValueStr(6));
            }
            if (playEntity.isUseQualityToChooseVideoInfo()) {
                bVar.a(videoStateInquirer2.isCurrentAutoQuality());
            } else {
                bVar.a(videoStateInquirer2.getResolution() == Resolution.Auto);
            }
        }
    }

    private Pair<String, String> getVideoSourceKey(PlayEntity playEntity) {
        if (playEntity == null) {
            return null;
        }
        if (playEntity.getVideoModel() != null) {
            return new Pair<>("video_model", playEntity.getVideoId());
        }
        if (!TextUtils.isEmpty(playEntity.getLocalUrl())) {
            return new Pair<>("local_url", playEntity.getLocalUrl());
        }
        if (!TextUtils.isEmpty(playEntity.getVideoUrl())) {
            return new Pair<>("video_url", playEntity.getVideoUrl());
        }
        if (playEntity.getLocalVideoSource() != null) {
            return new Pair<>("local_video_source", playEntity.getLocalVideoSource().toString());
        }
        return new Pair<>("vid", playEntity.getVideoId());
    }

    public synchronized List<b> getTraceInfoList() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        while (!this.playQueue.isEmpty()) {
            arrayList.add(this.traceItemMap.remove(this.playQueue.poll()));
        }
        return arrayList;
    }

    private void clear() {
        this.traceItemMap.clear();
        this.playQueue.clear();
        this.prepareQueue.clear();
        this.prepareTraceItemMap.clear();
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z) {
        this.enable = z;
    }
}
