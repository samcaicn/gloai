package com.bytedance.android.live.liveinteract.videotalk.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.ss.avframework.livestreamv2.c_.b_.e_.c;
import com.ss.avframework.livestreamv2.c_.j;
import com.ss.avframework.livestreamv2.d_;
import com.ss.avframework.mixer.VideoMixer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: VideoTalkAudioMixer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u00016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0010\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\nH\u0002J\u0010\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0018\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\t2\u0006\u0010)\u001a\u00020*H\u0002J\u0012\u0010,\u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020\u0005H\u0002J \u0010-\u001a\u00020.2\u0006\u0010$\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0006\u00100\u001a\u00020.J\u0018\u00101\u001a\u00020.2\u0006\u0010)\u001a\u00020*2\u0006\u0010/\u001a\u00020\u0019H\u0002J\u0010\u00102\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0019H\u0002J\u0014\u00103\u001a\u00020.2\f\u00104\u001a\b\u0012\u0004\u0012\u00020*05R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\bj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0013*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0013*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00190\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0019`\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001c0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001c`\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/utils/VideoTalkAudioMixer;", "", "liveCore", "Lcom/ss/avframework/livestreamv2/core/LiveCore;", "ver", "", "(Lcom/ss/avframework/livestreamv2/core/LiveCore;I)V", "bitmapCache", "Ljava/util/HashMap;", "", "Landroid/graphics/Bitmap;", "Lkotlin/collections/HashMap;", "buffer", "Ljava/nio/ByteBuffer;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "configMap", "Lcom/bytedance/android/live/liveinteract/videotalk/utils/VideoTalkAudioMixer$AudioImageConfig;", "emptyBitmap", "kotlin.jvm.PlatformType", "foregroundBitmap", "paint", "Landroid/graphics/Paint;", "silenceBitmap", "streamMap", "Lcom/ss/avframework/livestreamv2/IInputVideoStream;", "textBgBitmap", "viewMap", "Landroid/view/ViewGroup;", "encodeYUV420P", "", "argb", "", "width", "height", "getArgbFromBitmap", "bitmap", "getAudioStream", "position", "getBitmap", "avatarBitmap", "info", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getBitmapKey", "getTextBgBitmap", "pushBitmapFrame", "", "stream", "releaseAll", "startPushFrame", "stopPushFrame", "updateAudioStream", "guestList", "", "AudioImageConfig", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkAudioMixer {
    private HashMap<String, Bitmap> bitmapCache;
    private ByteBuffer buffer;
    private CompositeDisposable compositeDisposable;
    private final HashMap<Integer, AudioImageConfig> configMap;
    private final Bitmap emptyBitmap;
    private final Bitmap foregroundBitmap;
    private j liveCore;
    private final Paint paint;
    private final Bitmap silenceBitmap;
    private HashMap<String, d> streamMap;
    private Bitmap textBgBitmap;
    private final int ver;
    private HashMap<String, ViewGroup> viewMap;

    public VideoTalkAudioMixer(j jVar, int i) {
        l.d(jVar, "liveCore");
        this.liveCore = jVar;
        this.ver = i;
        this.streamMap = new HashMap<>();
        this.viewMap = new HashMap<>();
        this.bitmapCache = new HashMap<>();
        this.paint = new Paint(1);
        HashMap<Integer, AudioImageConfig> hashMap = new HashMap<>();
        this.configMap = hashMap;
        this.emptyBitmap = BitmapFactory.decodeResource(an.getResources(), ZeusTransformUtils.mapRes(R.drawable.ttlive_video_talk_empty_stream_icon, "drawable", "ttlive_video_talk_empty_stream_icon"));
        this.silenceBitmap = BitmapFactory.decodeResource(an.getResources(), ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_video_silence, "drawable", "ttlive_icon_video_silence"));
        this.foregroundBitmap = BitmapFactory.decodeResource(an.getResources(), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_cover_common_brick_34, "drawable", "ttlive_bg_cover_common_brick_34"));
        this.compositeDisposable = new CompositeDisposable();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        AudioImageConfig audioImageConfig = new AudioImageConfig(0.56f, 0.2f);
        audioImageConfig.setWidth(ay.b(88));
        audioImageConfig.setHeight(ay.b(88));
        map.put(10, audioImageConfig);
    }

    private final d getAudioStream(int i) {
        d dVar = (d) ZeusTransformUtils.preCheckCast(this.streamMap.get(String.valueOf(i)), d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            l.b(dVar, "it");
            return dVar;
        }
        d m = this.liveCore.m();
        m.a();
        Map map = (Map) ZeusTransformUtils.preCheckCast(this.streamMap, Map.class, "com.byted.broadcast.lite");
        String valueOf = String.valueOf(i);
        l.b(m, "stream");
        map.put(valueOf, m);
        return m;
    }

    public final void updateAudioStream(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> guestList) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(guestList, List.class, "com.byted.broadcast.lite");
        l.d(list, "guestList");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            d audioStream = getAudioStream(dVar.c);
            if (dVar.y == 1) {
                stopPushFrame(audioStream);
            } else {
                startPushFrame(dVar, audioStream);
            }
        }
    }

    private final void startPushFrame(final com.bytedance.android.live.liveinteract.plantform.model.d dVar, d dVar2) {
        final d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(this.bitmapCache.get(getBitmapKey(dVar)), Bitmap.class, "com.byted.broadcast.lite");
        if (bitmap != null) {
            l.b(bitmap, "it");
            pushBitmapFrame(bitmap, dVar3, dVar.c);
            return;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.e, CharSequence.class, "com.byted.broadcast.lite"))) {
            AudioImageConfig audioImageConfig = (AudioImageConfig) ZeusTransformUtils.preCheckCast(this.configMap.get(Integer.valueOf(this.ver)), AudioImageConfig.class, "com.byted.broadcast.lite");
            if (audioImageConfig == null) {
                float f = 0.0f;
                audioImageConfig = new AudioImageConfig(f, f, 3, null);
            }
            l.b(audioImageConfig, "configMap[ver] ?: AudioImageConfig()");
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.emptyBitmap, audioImageConfig.getWidth(), audioImageConfig.getHeight(), false);
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.bitmapCache, Map.class, "com.byted.broadcast.lite");
            String bitmapKey = getBitmapKey(dVar);
            l.b(createScaledBitmap, "bitmap");
            map.put(bitmapKey, createScaledBitmap);
            pushBitmapFrame(createScaledBitmap, dVar3, dVar.c);
            return;
        }
        User a = dVar.a();
        l.b(a, "info.user");
        this.compositeDisposable.add(com.bytedance.android.livesdk.chatroom.utils.l.a(a.getAvatarMedium()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Bitmap>(this, dVar, dVar3) { // from class: com.bytedance.android.live.liveinteract.videotalk.utils.VideoTalkAudioMixer$startPushFrame$2
            final /* synthetic */ com.bytedance.android.live.liveinteract.plantform.model.d $info;
            final /* synthetic */ d $stream;
            final /* synthetic */ VideoTalkAudioMixer this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                d dVar4 = (d) ZeusTransformUtils.wrapperContextForParams(dVar3, d.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.$stream = dVar4;
            }

            public /* synthetic */ void accept(Object obj) {
                accept((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Bitmap bitmap2) {
                Bitmap bitmap3;
                HashMap hashMap;
                String bitmapKey2;
                VideoTalkAudioMixer videoTalkAudioMixer = this.this$0;
                l.b(bitmap2, "it");
                bitmap3 = videoTalkAudioMixer.getBitmap(bitmap2, this.$info);
                hashMap = this.this$0.bitmapCache;
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                bitmapKey2 = this.this$0.getBitmapKey(this.$info);
                map2.put(bitmapKey2, bitmap3);
                this.this$0.pushBitmapFrame(bitmap3, (d) ZeusTransformUtils.wrapperContextForParams(this.$stream, d.class, "com.byted.broadcast.lite"), this.$info.c);
            }
        }, Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getBitmapKey(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.d());
        sb.append(dVar.d == 0);
        sb.append(this.ver);
        return sb.toString();
    }

    private final void stopPushFrame(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
        videoMixerDescription.f = 8L;
        dVar2.a(videoMixerDescription);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pushBitmapFrame(Bitmap bitmap, d dVar, int i) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        byte[] encodeYUV420P = encodeYUV420P(getArgbFromBitmap(bitmap), bitmap.getWidth(), bitmap.getHeight());
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(encodeYUV420P.length);
        this.buffer = allocateDirect;
        if (allocateDirect != null) {
            allocateDirect.put(encodeYUV420P);
        }
        ByteBuffer byteBuffer = this.buffer;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
        c a = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.d.a(i - 1, this.ver);
        if (a != null) {
            videoMixerDescription.a = (float) a.d();
            videoMixerDescription.c = videoMixerDescription.a + ((float) a.f());
            videoMixerDescription.b = (float) a.e();
            videoMixerDescription.d = videoMixerDescription.b + ((float) a.g());
        }
        dVar2.a(videoMixerDescription);
        dVar2.a(this.buffer, bitmap.getWidth(), bitmap.getHeight(), 0, 1000 * System.currentTimeMillis());
    }

    public final void releaseAll() {
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        Iterator<d> it = this.streamMap.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(it.next(), d.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                dVar.g();
            }
        }
        this.streamMap.clear();
        this.viewMap.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap getBitmap(Bitmap bitmap, com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        AudioImageConfig audioImageConfig = (AudioImageConfig) ZeusTransformUtils.preCheckCast(this.configMap.get(Integer.valueOf(this.ver)), AudioImageConfig.class, "com.byted.broadcast.lite");
        g gVar = null;
        if (audioImageConfig == null) {
            float f = 0.0f;
            audioImageConfig = new AudioImageConfig(f, f, 3, gVar);
        }
        l.b(audioImageConfig, "configMap[ver] ?: AudioImageConfig()");
        Bitmap createBitmap = Bitmap.createBitmap(audioImageConfig.getWidth(), audioImageConfig.getHeight(), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, audioImageConfig.getWidth(), audioImageConfig.getHeight(), false);
        NativeBlurFilter.a(createScaledBitmap, 4, 20);
        Rect rect = new Rect(0, 0, audioImageConfig.getWidth(), audioImageConfig.getHeight());
        canvas.drawBitmap(createScaledBitmap, (Rect) null, rect, this.paint);
        canvas.drawBitmap(this.foregroundBitmap, (Rect) null, rect, this.paint);
        float avatarRadio = ((1 - audioImageConfig.getAvatarRadio()) * audioImageConfig.getWidth()) / 2;
        float avatarTop = audioImageConfig.getAvatarTop() * audioImageConfig.getHeight();
        canvas.drawBitmap(an.a(bitmap), (Rect) null, new Rect((int) avatarRadio, (int) avatarTop, (int) ((audioImageConfig.getAvatarRadio() * audioImageConfig.getWidth()) + avatarRadio), (int) ((audioImageConfig.getAvatarRadio() * audioImageConfig.getWidth()) + avatarTop)), this.paint);
        if (dVar.d != 0) {
            canvas.drawBitmap(this.silenceBitmap, (Rect) null, new Rect(audioImageConfig.getWidth() - ay.b(20), ay.b(4), audioImageConfig.getWidth() - ay.b(4), ay.b(20)), this.paint);
        }
        if (this.textBgBitmap == null) {
            this.textBgBitmap = getTextBgBitmap(audioImageConfig.getWidth());
        }
        Bitmap bitmap2 = this.textBgBitmap;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, (Rect) null, new Rect(0, audioImageConfig.getHeight() - ay.b(16), audioImageConfig.getWidth(), audioImageConfig.getHeight()), this.paint);
        }
        this.paint.setTextSize(ay.a(10));
        this.paint.setColor(-1);
        User a = dVar.a();
        l.b(a, "info.user");
        String nickName = a.getNickName();
        if ((nickName != null ? nickName.length() : 0) >= 10) {
            StringBuilder sb = new StringBuilder();
            User a2 = dVar.a();
            l.b(a2, "info.user");
            String nickName2 = a2.getNickName();
            l.b(nickName2, "info.user.nickName");
            Objects.requireNonNull(nickName2, "null cannot be cast to non-null type java.lang.String");
            String substring = nickName2.substring(0, 9);
            l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb.append(substring);
            sb.append("...");
            nickName = sb.toString();
        }
        canvas.drawText(nickName, ay.a(6), audioImageConfig.getHeight() - ay.a(5), this.paint);
        l.b(createBitmap, "outputBitmap");
        return createBitmap;
    }

    private final byte[] encodeYUV420P(int[] argb, int width, int height) {
        int i = width * height;
        byte[] bArr = new byte[(i * 3) / 2];
        int i2 = (i * 5) / 4;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < height; i5++) {
            int i6 = 0;
            while (i6 < width) {
                int i7 = argb[i3];
                int i8 = (argb[i3] & 16711680) >> 16;
                int i9 = (argb[i3] & 65280) >> 8;
                int i10 = argb[i3];
                int i11 = NormalGiftView.ALPHA_255;
                int i12 = (i10 & NormalGiftView.ALPHA_255) >> 0;
                int i13 = (((((i8 * 66) + (i9 * 129)) + (i12 * 25)) + 128) >> 8) + 16;
                int i14 = (((((i8 * (-38)) - (i9 * 74)) + (i12 * 112)) + 128) >> 8) + 128;
                int i15 = (((((i8 * 112) - (i9 * 94)) - (i12 * 18)) + 128) >> 8) + 128;
                int i16 = i4 + 1;
                if (i13 < 0) {
                    i13 = 0;
                } else if (i13 > 255) {
                    i13 = NormalGiftView.ALPHA_255;
                }
                bArr[i4] = (byte) i13;
                if (i5 % 2 == 0 && i3 % 2 == 0) {
                    int i17 = i2 + 1;
                    if (i15 < 0) {
                        i15 = 0;
                    } else if (i15 > 255) {
                        i15 = NormalGiftView.ALPHA_255;
                    }
                    bArr[i2] = (byte) i15;
                    int i18 = i + 1;
                    if (i14 < 0) {
                        i11 = 0;
                    } else if (i14 <= 255) {
                        i11 = i14;
                    }
                    bArr[i] = (byte) i11;
                    i = i18;
                    i2 = i17;
                }
                i3++;
                i6++;
                i4 = i16;
            }
        }
        return bArr;
    }

    private final int[] getArgbFromBitmap(Bitmap bitmap) {
        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        return iArr;
    }

    private final Bitmap getTextBgBitmap(int width) {
        try {
            Drawable c = an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_guest_camera_user_info, "drawable", "ttlive_bg_guest_camera_user_info"));
            Bitmap createBitmap = Bitmap.createBitmap(width, ay.b(16), Bitmap.Config.ARGB_8888);
            l.b(createBitmap, "Bitmap.createBitmap(widt… Bitmap.Config.ARGB_8888)");
            Canvas canvas = new Canvas(createBitmap);
            c.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            c.draw(canvas);
            return createBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* compiled from: VideoTalkAudioMixer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u001c\u0010\f\u001a\u00020\r8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u00020\r8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/utils/VideoTalkAudioMixer$AudioImageConfig;", "", "avatarRadio", "", "avatarTop", "(FF)V", "getAvatarRadio", "()F", "setAvatarRadio", "(F)V", "getAvatarTop", "setAvatarTop", "height", "", "getHeight", "()I", "setHeight", "(I)V", "width", "getWidth", "setWidth", "getEvent", "num", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class AudioImageConfig {
        private float avatarRadio;
        private float avatarTop;
        private int height;
        private int width;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public AudioImageConfig() {
            /*
                r3 = this;
                r0 = 0
                r1 = 3
                r2 = 0
                r3.<init>(r0, r0, r1, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.utils.VideoTalkAudioMixer.AudioImageConfig.<init>():void");
        }

        public AudioImageConfig(float f, float f2) {
            this.avatarRadio = f;
            this.avatarTop = f2;
        }

        public final float getAvatarRadio() {
            return this.avatarRadio;
        }

        public final void setAvatarRadio(float f) {
            this.avatarRadio = f;
        }

        public /* synthetic */ AudioImageConfig(float f, float f2, int i, g gVar) {
            this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2);
        }

        public final float getAvatarTop() {
            return this.avatarTop;
        }

        public final void setAvatarTop(float f) {
            this.avatarTop = f;
        }

        public final void setWidth(int i) {
            this.width = i;
        }

        public final int getWidth() {
            return getEvent(this.width);
        }

        public final void setHeight(int i) {
            this.height = i;
        }

        public final int getHeight() {
            return getEvent(this.height);
        }

        private final int getEvent(int num) {
            return num - (num % 16);
        }
    }
}
