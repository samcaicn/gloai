package com.ss.avframework.engine;

import com.ss.avframework.effect.c;
import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.JniCommon;
import com.ss.avframework.utils.b;
import com.ss.avframework.utils.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class MediaEngineFactory {
    private static List<String> a;
    private long b;

    private static native int nativeCheckLicense(String str);

    private native long nativeCreateAudioTrack(long j, AudioSource audioSource, String str);

    private native long nativeCreateMediaEncodeStream(long j, VideoEncoderFactory videoEncoderFactory, AudioEncoderFactory audioEncoderFactory, Transport transport);

    private native long nativeCreateVideoTrack(long j, VideoSource videoSource, String str);

    private static native long nativeGetMediaEngineFactory();

    private static native String nativeGetVersion();

    private static native void nativeSetupClassLoader();

    static {
        List asList = Arrays.asList("c++_shared", "aaudio", "ttcrypto", "bytenn", "yuv", "fdk-aac", "bytevc0", "bytevc1enc", "iesapplogger", "ttboringssl", "lens", "ttffmpeg", "ttquic", "IESSaliency");
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.addAll(asList);
        a.add("audioeffect");
        a.add("byteaudio");
        List<String> b = c.b();
        if (b != null && !b.isEmpty()) {
            int size = b.size();
            for (int i = 0; i < size; i++) {
                if (!a.contains(b.get(i))) {
                    a.add(b.get(i));
                }
            }
        }
        a.add("avframework");
        Iterator<String> it = a.iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (str.equals("byteaudio")) {
                try {
                    System.loadLibrary("byteaudio");
                } catch (Throwable unused) {
                }
            }
            if (!a(str)) {
                try {
                    System.loadLibrary(str);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public MediaEngineFactory(long j) {
        this.b = j;
    }

    private static boolean a(String str) {
        try {
            boolean a2 = d.a(str);
            b.a(5, "MediaEngineFactory", "Loading library lib" + str + ".so done (" + a2 + ")", null);
            return a2;
        } catch (Throwable th) {
            b.a(5, "MediaEngineFactory", "Loading library lib" + str + ".so error (" + th.getMessage() + ")", th);
            return false;
        }
    }

    public static String a() {
        return nativeGetVersion();
    }

    public static void b() {
        nativeSetupClassLoader();
    }

    public static MediaEngineFactory c() {
        long nativeGetMediaEngineFactory = nativeGetMediaEngineFactory();
        if (nativeGetMediaEngineFactory != 0) {
            return new MediaEngineFactory(nativeGetMediaEngineFactory);
        }
        return null;
    }

    public VideoTrack a(VideoSource videoSource) {
        return a(videoSource, (String) null);
    }

    public AudioTrack a(AudioSource audioSource) {
        return a(audioSource, (String) null);
    }

    public VideoTrack a(VideoSource videoSource, String str) {
        long nativeCreateVideoTrack = nativeCreateVideoTrack(this.b, videoSource, str);
        if (nativeCreateVideoTrack != 0) {
            return new VideoTrack(nativeCreateVideoTrack, videoSource);
        }
        return null;
    }

    public AudioTrack a(AudioSource audioSource, String str) {
        long nativeCreateAudioTrack = nativeCreateAudioTrack(this.b, audioSource, str);
        if (nativeCreateAudioTrack != 0) {
            return new AudioTrack(nativeCreateAudioTrack, audioSource);
        }
        return null;
    }

    public MediaEncodeStream a(VideoEncoderFactory videoEncoderFactory, AudioEncoderFactory audioEncoderFactory, Transport transport) {
        long nativeCreateMediaEncodeStream = nativeCreateMediaEncodeStream(this.b, videoEncoderFactory, audioEncoderFactory, transport);
        MediaEncodeStream mediaEncodeStream = nativeCreateMediaEncodeStream != 0 ? new MediaEncodeStream(nativeCreateMediaEncodeStream, transport) : null;
        if (transport != null && mediaEncodeStream != null) {
            transport.a(new VsyncModule(mediaEncodeStream.nativeGetVsyncModule(nativeCreateMediaEncodeStream)));
        }
        return mediaEncodeStream;
    }

    public synchronized void d() {
        long j = this.b;
        if (j != 0) {
            JniCommon.nativeReleaseRef(j);
            this.b = 0L;
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }
}
