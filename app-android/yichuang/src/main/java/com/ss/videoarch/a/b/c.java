package com.ss.videoarch.a.b;

import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.ss.mediakit.medialoader.AVMDLDataLoaderListener;
import com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo;
import com.ss.ttm.player.MediaPlayer;
import com.ss.videoarch.a.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URLEncoder;

/* compiled from: MediaLoaderWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements AVMDLDataLoaderListener {
    public AVMDLDataLoaderConfigure a;
    private volatile boolean b;
    private volatile com.ss.videoarch.a.b.a c;

    /* renamed from: d, reason: collision with root package name */
    private b f1279d;

    /* renamed from: e, reason: collision with root package name */
    private MediaPlayer f1280e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1281f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1282g;

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public String getCheckSumInfo(String str) {
        return null;
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public String getStringValue(int i, long j, String str) {
        return null;
    }

    /* compiled from: MediaLoaderWrapper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class a {
        private static c a = new c();
    }

    private c() {
        this.b = false;
        this.c = null;
        this.f1281f = false;
        this.f1282g = false;
        this.a = AVMDLDataLoaderConfigure.getDefaultonfigure();
    }

    public static c a() {
        return a.a;
    }

    public void a(MediaPlayer mediaPlayer) {
        this.f1280e = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mediaPlayer, MediaPlayer.class, "com.byted.broadcast.lite");
    }

    public void a(b bVar) {
        this.f1279d = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        try {
            AVMDLDataLoader.getInstance().setListener(AVMDLDataLoader.KeyIsSetLiveListener, this);
        } catch (Exception e2) {
            e2.printStackTrace();
            d.b("MediaLoaderWrapper", String.format("create loader failed: exception is" + e2.toString(), new Object[0]));
        }
    }

    public boolean b() {
        if (AVMDLDataLoader.getInstance() == null) {
            return false;
        }
        return AVMDLDataLoader.getInstance().isRunning();
    }

    public long a(int i) {
        d.b("MediaLoaderWrapper", "get long value from loader");
        AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.getInstance();
        if (i == 7218) {
            if (aVMDLDataLoader == null) {
                return -1L;
            }
            return aVMDLDataLoader.getLongValue(AVMDLDataLoader.KeyIsGetMdlProtocolHandle);
        }
        switch (i) {
            case AVMDLDataLoader.KeyIsLiveLoaderEnable /* 8100 */:
                if (aVMDLDataLoader == null) {
                    return -1L;
                }
                return aVMDLDataLoader.getLongValue(AVMDLDataLoader.KeyIsLiveLoaderEnable);
            case AVMDLDataLoader.KeyIsLiveLoaderP2pEnable /* 8101 */:
                if (aVMDLDataLoader == null) {
                    return -1L;
                }
                return aVMDLDataLoader.getLongValue(AVMDLDataLoader.KeyIsLiveLoaderP2pEnable);
            case AVMDLDataLoader.KeyIsLiveEnableMdlProto /* 8102 */:
                return (aVMDLDataLoader != null ? aVMDLDataLoader.getLongValue(AVMDLDataLoader.KeyIsLiveEnableMdlProto) : -1L) == 1 ? 1L : 0L;
            default:
                return -1L;
        }
    }

    public String b(int i) {
        d.b("MediaLoaderWrapper", "get string value from loader");
        AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.getInstance();
        if (i == 11 && aVMDLDataLoader != null) {
            return aVMDLDataLoader.getStringValue(11);
        }
        return null;
    }

    public void a(int i, long j) {
        AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.getInstance();
        if (aVMDLDataLoader != null && i == 59) {
            aVMDLDataLoader.setLongValue(AVMDLDataLoader.KeyIsSetAlogFuncPtr, j);
        }
    }

    public void a(int i, String str, int i2) {
        AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.getInstance();
        if (aVMDLDataLoader == null) {
            return;
        }
        if (i == 7213 || i == 7215) {
            aVMDLDataLoader.setInt64ValueByStrKey(i, str, i2);
        } else {
            aVMDLDataLoader.setInt64ValueByStrKey(i, str, System.currentTimeMillis());
        }
    }

    public void a(int i, String str) {
        AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.getInstance();
        if (aVMDLDataLoader == null) {
            return;
        }
        aVMDLDataLoader.setStringValue(i, str);
    }

    public String a(String str, Boolean bool) {
        String str2 = null;
        if (str == null) {
            return null;
        }
        if (!a(str)) {
            return str;
        }
        String localAddr = AVMDLDataLoader.getInstance().getLocalAddr();
        if (TextUtils.isEmpty(localAddr)) {
            return null;
        }
        try {
            str2 = URLEncoder.encode(str, "UTF-8");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String str3 = localAddr + "?rk=v02004b50000bh9ajqhdli3lfv2rgsgg&k=426161df8c5ce110209a6fc6641e049ddfrfgaf&u0=" + str2;
        if (bool.booleanValue()) {
            return "mdl://" + str3;
        }
        return "http://" + str3;
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return (lowerCase.startsWith("http://127.0.0.1") || lowerCase.startsWith("http://localhost") || lowerCase.startsWith("file://") || lowerCase.startsWith("/") || lowerCase.endsWith(".mpd") || lowerCase.contains(".mpd?") || lowerCase.contains(".m3u8?") || lowerCase.endsWith(".m3u8")) ? false : true;
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public void onNotify(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (aVMDLDataLoaderNotifyInfo == null || this.f1279d == null) {
            return;
        }
        d.b("MediaLoaderWrapper", "what:" + aVMDLDataLoaderNotifyInfo.what);
        int i = aVMDLDataLoaderNotifyInfo.what;
        if (i == 9) {
            b bVar = this.f1279d;
            if (bVar != null) {
                bVar.a((int) aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo);
            }
            d.b("MediaLoaderWrapper", "live loader errorCode:" + aVMDLDataLoaderNotifyInfo.parameter + " errorInfo:" + aVMDLDataLoaderNotifyInfo.logInfo);
            return;
        }
        if (i != 12) {
            return;
        }
        b bVar2 = this.f1279d;
        if (bVar2 != null) {
            bVar2.b((int) aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo);
        }
        d.b("MediaLoaderWrapper", "switch reason:" + aVMDLDataLoaderNotifyInfo.parameter + " switchInfo:" + aVMDLDataLoaderNotifyInfo.logInfo);
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public long getInt64Value(int i, long j) {
        b bVar;
        d.b("MediaLoaderWrapper", "getInt64Value:" + i);
        if (i != 8003) {
            return (i == 8004 && (bVar = this.f1279d) != null) ? bVar.a(0, j) : j;
        }
        MediaPlayer mediaPlayer = this.f1280e;
        return mediaPlayer != null ? mediaPlayer.getLongOption(73, 0L) : j;
    }
}
