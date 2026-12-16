package org.chromium.media;

import WV.AbstractC0721ah;
import WV.AbstractC1455m4;
import WV.C1910tC;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import java.io.IOException;
import java.util.HashMap;
import java.util.function.BiConsumer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MediaPlayerBridge {
    public C1910tC a;
    public MediaPlayer b;
    public long c;

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public final class AllowedOperations {
        public final boolean a;
        public final boolean b;

        public AllowedOperations(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        public final boolean canSeekBackward() {
            return this.b;
        }

        public final boolean canSeekForward() {
            return this.a;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [org.chromium.media.MediaPlayerBridge, java.lang.Object] */
    public static MediaPlayerBridge create(long j) {
        ?? obj = new Object();
        obj.c = j;
        return obj;
    }

    public final MediaPlayer a() {
        if (this.b == null) {
            this.b = new MediaPlayer();
        }
        return this.b;
    }

    public final void destroy() {
        C1910tC c1910tC = this.a;
        if (c1910tC != null) {
            c1910tC.a(true);
            this.a = null;
        }
        this.c = 0L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:5|(2:7|(7:9|10|11|(2:13|(1:15))|17|18|19))|30|10|11|(0)|17|18|19) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00bb, code lost:
    
        r8 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d3, code lost:
    
        android.util.Log.e("cr_media", "Cannot access metadata: ".concat(java.lang.String.valueOf(r8)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b9, code lost:
    
        r8 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c3, code lost:
    
        android.util.Log.e("cr_media", "Cannot find matching fields in Metadata class: ".concat(java.lang.String.valueOf(r8)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00bf, code lost:
    
        r8 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ef, code lost:
    
        android.util.Log.e("cr_media", "Cannot find getMetadata() method: ".concat(java.lang.String.valueOf(r8)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bd, code lost:
    
        r8 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e1, code lost:
    
        android.util.Log.e("cr_media", "Cannot invoke MediaPlayer.getMetadata() method: ".concat(java.lang.String.valueOf(r8)));
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a6 A[Catch: NoSuchFieldException -> 0x00b9, IllegalAccessException -> 0x00bb, InvocationTargetException -> 0x00bd, NoSuchMethodException -> 0x00bf, TRY_LEAVE, TryCatch #4 {IllegalAccessException -> 0x00bb, NoSuchFieldException -> 0x00b9, NoSuchMethodException -> 0x00bf, InvocationTargetException -> 0x00bd, blocks: (B:11:0x0096, B:13:0x00a6), top: B:10:0x0096 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.chromium.media.MediaPlayerBridge.AllowedOperations getAllowedOperations() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.media.MediaPlayerBridge.getAllowedOperations():org.chromium.media.MediaPlayerBridge$AllowedOperations");
    }

    public final int getCurrentPosition() {
        return a().getCurrentPosition();
    }

    public final int getDuration() {
        return a().getDuration();
    }

    public final boolean isPlaying() {
        return a().isPlaying();
    }

    public final void pause() {
        a().pause();
    }

    public final boolean prepareAsync() {
        try {
            a().prepareAsync();
            return true;
        } catch (IllegalStateException e) {
            Log.e("cr_media", "Unable to prepare MediaPlayer.", e);
            return false;
        } catch (Exception e2) {
            Log.e("cr_media", "Unable to prepare MediaPlayer.", e2);
            return false;
        }
    }

    public final void release() {
        C1910tC c1910tC = this.a;
        if (c1910tC != null) {
            c1910tC.a(true);
            this.a = null;
        }
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
    }

    public final void seekTo(int i) {
        a().seekTo(i);
    }

    public final boolean setDataSource(String str, String str2, String str3, boolean z, HashMap hashMap) {
        Uri parse = Uri.parse(str);
        final HashMap hashMap2 = new HashMap();
        if (z) {
            hashMap2.put("x-hide-urls-from-log", "true");
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap2.put("Cookie", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            hashMap2.put("User-Agent", str3);
        }
        hashMap2.put("android-allow-cross-domain-redirect", "0");
        hashMap.forEach(new BiConsumer() { // from class: WV.sC
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                if (!TextUtils.isEmpty(obj2.toString())) {
                    hashMap2.put(obj.toString(), obj2.toString());
                }
            }
        });
        try {
            a().setDataSource(AbstractC0721ah.a, parse, hashMap2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean setDataSourceFromFd(int i, long j, long j2) {
        try {
            ParcelFileDescriptor adoptFd = ParcelFileDescriptor.adoptFd(i);
            a().setDataSource(adoptFd.getFileDescriptor(), j, j2);
            adoptFd.close();
            return true;
        } catch (IOException e) {
            Log.e("cr_media", "Failed to set data source from file descriptor: ".concat(String.valueOf(e)));
            return false;
        }
    }

    public final boolean setDataUriDataSource(String str) {
        int indexOf;
        C1910tC c1910tC = this.a;
        if (c1910tC != null) {
            c1910tC.a(true);
            this.a = null;
        }
        if (str.startsWith("data:") && (indexOf = str.indexOf(44)) != -1) {
            String substring = str.substring(0, indexOf);
            String substring2 = str.substring(indexOf + 1);
            String[] split = substring.substring(5).split(";");
            if (split.length == 2 && "base64".equals(split[1])) {
                C1910tC c1910tC2 = new C1910tC(this, substring2);
                this.a = c1910tC2;
                c1910tC2.c(AbstractC1455m4.e);
                return true;
            }
        }
        return false;
    }

    public final void setPlaybackRate(double d) {
        try {
            MediaPlayer a = a();
            a.setPlaybackParams(a.getPlaybackParams().setSpeed((float) d));
        } catch (IllegalArgumentException e) {
            Log.e("cr_media", "Unable to set playback rate", e);
        } catch (IllegalStateException e2) {
            Log.e("cr_media", "Unable to set playback rate", e2);
        }
    }

    public final void setSurface(Surface surface) {
        a().setSurface(surface);
    }

    public final void setVolume(double d) {
        float f = (float) d;
        a().setVolume(f, f);
    }

    public final void start() {
        a().start();
    }
}
