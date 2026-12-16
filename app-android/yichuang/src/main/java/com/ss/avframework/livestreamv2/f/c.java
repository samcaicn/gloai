package com.ss.avframework.livestreamv2.f;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.VideoFrameStatistics;
import com.ss.avframework.livestreamv2.c.f;
import com.ss.avframework.livestreamv2.c.i;
import com.ss.avframework.livestreamv2.c.j;
import com.ss.avframework.livestreamv2.d.e;
import com.ss.avframework.livestreamv2.h;
import com.ss.avframework.livestreamv2.n;
import com.ss.avframework.opengl.VideoColorRange;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.Monitor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.TimeUtils;
import com.ss.ttm.player.C;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.annotations.SchedulerSupport;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.wschannel.WsClientConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveStreamLogService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements Handler.Callback {
    private WeakReference<i> A;
    private long B;
    private long C;
    private int D;
    private int E;
    private boolean F;
    private int G;
    private long H;
    private long I;
    private long J;
    private long K;
    private long L;
    private int M;
    private int N;
    private int O;
    private long P;
    private long Q;
    private long R;
    private double S;
    private boolean T;
    private boolean U;
    protected final Handler a;
    protected Handler b;
    private h c;

    /* renamed from: d, reason: collision with root package name */
    private j f748d;

    /* renamed from: e, reason: collision with root package name */
    private com.ss.avframework.livestreamv2.j f749e;

    /* renamed from: f, reason: collision with root package name */
    private n f750f;

    /* renamed from: g, reason: collision with root package name */
    private n f751g;
    private n h;
    private long i;
    private com.ss.avframework.livestreamv2.f.a j;
    private long k;
    private String l;
    private double m;
    private double n;
    private double o;
    private double p;
    private int q;
    private long r;
    private int s;
    private int t;
    private int u;
    private int v;
    private StringBuffer w;
    private StringBuffer x;
    private Monitor y;
    private AtomicInteger z;

    public c(h hVar, com.ss.avframework.livestreamv2.f.a aVar, long j, j jVar, HandlerThread handlerThread, HandlerThread handlerThread2) {
        com.ss.avframework.livestreamv2.f.a aVar2 = (com.ss.avframework.livestreamv2.f.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.avframework.livestreamv2.f.a.class, "com.byted.broadcast.lite");
        this.k = 0L;
        this.l = "";
        this.m = 0.0d;
        this.n = 0.0d;
        this.o = 0.0d;
        this.p = 0.0d;
        this.q = 0;
        this.r = 0L;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = new StringBuffer();
        this.x = new StringBuffer();
        this.B = 0L;
        this.C = 0L;
        this.D = MediaPlayer.MEDIA_PLAYER_OPTION_LOADER_TYPE;
        this.E = 0;
        this.F = false;
        this.G = 0;
        this.K = 0L;
        this.L = 0L;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = -1L;
        this.Q = 0L;
        this.R = 0L;
        this.S = 0.0d;
        this.T = false;
        this.U = true;
        this.f748d = jVar;
        this.a = handlerThread2 != null ? new Handler(handlerThread2.getLooper(), this) : new Handler(this);
        this.b = handlerThread != null ? new Handler(handlerThread.getLooper(), this) : new Handler(this);
        this.i = j <= 0 ? 5000L : j;
        this.c = hVar;
        if (hVar != null) {
            this.U = hVar.p().A().bd;
        }
        this.j = aVar2;
        this.y = new Monitor();
        this.f749e = new com.ss.avframework.livestreamv2.j();
        this.f750f = new n();
        this.f751g = new n();
        this.h = new n();
        this.z = new AtomicInteger(0);
        if (!AVLog.b()) {
            AVLog.a(new a(this));
        }
        AVLog.a a2 = AVLog.a();
        if (ZeusTransformUtils.instanceOf(a2, a.class)) {
            ((a) ZeusTransformUtils.preCheckCast(a2, a.class, "com.byted.broadcast.lite")).a(this);
        }
    }

    private boolean d(int i) {
        return (i & this.z.get()) > 0;
    }

    private boolean d() {
        return d(3);
    }

    public void a(int i, boolean z) {
        if (i == 2 || i == 1) {
            if (z) {
                AtomicInteger atomicInteger = this.z;
                atomicInteger.set((i ^ 65535) & atomicInteger.get());
            } else {
                if (!d()) {
                    this.a.removeMessages(101);
                    AtomicInteger atomicInteger2 = this.z;
                    atomicInteger2.set(i | atomicInteger2.get());
                    this.a.sendEmptyMessageDelayed(101, this.i);
                    return;
                }
                AtomicInteger atomicInteger3 = this.z;
                atomicInteger3.set(i | atomicInteger3.get());
            }
        }
    }

    public void a(int i) {
        this.O = i;
    }

    public void a(boolean z, int i) {
        if (z) {
            this.M = i;
        } else {
            this.N = i;
        }
    }

    public void a(final boolean z) {
        final long a2 = TimeUtils.a() / C.MICROS_PER_SECOND;
        final long currentTimeMillis = System.currentTimeMillis();
        this.a.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.f.c.2
            @Override // java.lang.Runnable
            public void run() {
                JSONObject a3 = c.this.a(currentTimeMillis);
                if (a3 != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("clockMs", a2);
                        jSONObject.put("interrupt", z);
                        a3.put("event_key", "session_interrupt").put("message", jSONObject.toString());
                    } catch (JSONException unused) {
                        return;
                    }
                }
                if (c.this.j != null) {
                    c.this.j.a(a3);
                }
            }
        });
    }

    /* compiled from: LiveStreamLogService.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class a implements AVLog.a {
        private WeakReference<c> a;

        public a(c cVar) {
            a(cVar);
        }

        public void a(c cVar) {
            this.a = new WeakReference<>(cVar);
        }

        @Override // com.ss.avframework.utils.AVLog.a
        public void a(int i, String str, String str2, Throwable th) {
            if (th != null) {
                str2 = str2 + " Cause:" + Log.getStackTraceString(th);
            }
            c cVar = (c) ZeusTransformUtils.preCheckCast(this.a.get(), c.class, "com.byted.broadcast.lite");
            if (cVar != null) {
                cVar.a(i, str, str2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i, final String str, final String str2) {
        final long a2 = TimeUtils.a() / C.MICROS_PER_SECOND;
        final long currentTimeMillis = System.currentTimeMillis();
        this.a.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.f.c.4
            @Override // java.lang.Runnable
            public void run() {
                JSONObject a3 = c.this.a(currentTimeMillis);
                if (a3 != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("clockMs", a2);
                        jSONObject.put("level", i);
                        jSONObject.put("tag", str);
                        jSONObject.put("msg", str2);
                        a3.put("event_key", "live_sdk_log").put("message", jSONObject.toString());
                    } catch (JSONException unused) {
                        return;
                    }
                }
                if (c.this.j != null) {
                    c.this.j.a(a3);
                }
            }
        });
    }

    public void a(String str, String str2) {
        h hVar = this.c;
        if ((hVar == null || hVar.p() == null || this.c.p().aO() == null) ? false : this.c.p().aO().getF821f()) {
            AVLog.b(5, str, str2, null);
        }
    }

    public void a(final int i, final int i2) {
        final long currentTimeMillis = System.currentTimeMillis();
        this.a.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.f.c.5
            @Override // java.lang.Runnable
            public void run() {
                JSONObject a2 = c.this.a(currentTimeMillis);
                if (a2 != null) {
                    try {
                        a2.put("event_key", "protocol_downgrade").put(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, i2).put("error_count", i);
                        c.this.j.a(a2);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        });
    }

    public void a(final int i, final int i2, Exception exc) {
        final long currentTimeMillis = System.currentTimeMillis();
        final String exc2 = exc != null ? exc.toString() : null;
        this.a.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.f.c.6
            @Override // java.lang.Runnable
            public void run() {
                JSONObject a2 = c.this.a(currentTimeMillis);
                if (a2 != null) {
                    try {
                        a2.put("event_key", "live_ext_shutdown").put("error_type", i).put(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, i2).put("msg", exc2);
                        c.this.j.a(a2);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        });
    }

    public void a(final int i, final int i2, final int i3, final int i4, final String str) {
        this.q++;
        final long currentTimeMillis = System.currentTimeMillis();
        this.a.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.f.c.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject a2 = c.this.a(currentTimeMillis);
                if (a2 != null) {
                    try {
                        a2.put("event_key", "fps_adjust").put("fps_beforeadjust", i).put("fps_afteradjust", i2).put("min_fps", i3).put("max_fps", i4).put("adjustment", str).put("adjust_step", Math.abs(i2 - i));
                        c.this.j.a(a2);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        });
    }

    public void a() {
        this.v++;
    }

    public void b(final int i) {
        if (this.k == 0) {
            return;
        }
        final long j = this.H;
        final float f2 = j == 0 ? 0.0f : (((float) this.I) * 1.0f) / ((float) j);
        final float f3 = j == 0 ? 0.0f : (((float) this.J) * 1.0f) / ((float) j);
        final long currentTimeMillis = System.currentTimeMillis();
        if (this.O > 0 && this.C == 0) {
            this.C = currentTimeMillis;
        }
        this.a.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.f.c.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject a2 = c.this.a(currentTimeMillis);
                if (a2 != null) {
                    try {
                        a2.put("event_key", "connect_end").put(WsClientConstants.KEY_CONNECTION_STATE, i).put("reconnect_count", c.this.v).put(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, c.this.D).put("error_count", c.this.E).put("first_connect", c.this.F).put("rate_adjust_times", c.this.s).put("rate_adjust_up_times", c.this.t).put("rate_adjust_down_times", c.this.s - c.this.t).put("fps_adjust_times", c.this.q).put("video_encode_error_code", c.this.L).put("audio_encode_error_code", c.this.K).put("send_package_slow_times", c.this.u).put("push_duration", currentTimeMillis - c.this.k).put("push_stream_count", j).put("capture_0fps_ratio", f2).put("encode_0fps_ratio", f3);
                        if (c.this.O > 0 && c.this.f750f != null && c.this.f751g != null && c.this.h != null) {
                            c.this.f751g.a(c.this.f750f);
                            c.this.f751g.a(a2);
                            c.this.h.a(c.this.f751g);
                            c.this.f751g.a();
                        }
                        c.this.b(a2);
                        c.this.j.a(a2);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                    c.this.k = 0L;
                    c.this.D = MediaPlayer.MEDIA_PLAYER_OPTION_LOADER_TYPE;
                    c.this.E = 0;
                    c.this.F = false;
                    c.this.H = 0L;
                    c.this.I = 0L;
                    c.this.J = 0L;
                }
            }
        });
    }

    public void a(JSONObject jSONObject) {
        n nVar;
        if (this.O <= 0 || (nVar = this.h) == null) {
            return;
        }
        nVar.a(jSONObject);
    }

    private void e() {
        if (this.f748d == null || this.j == null || this.f749e == null || !d()) {
            return;
        }
        try {
            j jVar = this.f748d;
            if (jVar != null) {
                jVar.a(this.f749e);
            }
            this.j.a(a(this.f749e));
        } catch (JSONException unused) {
        }
        this.a.sendEmptyMessageDelayed(101, this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        h hVar = this.c;
        com.ss.avframework.livestreamv2.i p = hVar != null ? hVar.p() : null;
        if (p == null) {
            return;
        }
        String[] strArr = {"", "h264", "bytevc1"};
        String[] strArr2 = {"", "base", "main", "high", "main", "main10"};
        String[] strArr3 = {"", "LC", "HE", "HEv2"};
        String[] strArr4 = {"", "", "", ""};
        int i = 1;
        strArr4[1] = "aacFdk";
        strArr4[2] = "aacMediaCodec";
        strArr4[3] = "aacFFmpeg";
        try {
            JSONObject put = jSONObject.put("audio_codec", strArr4[p.aj()]).put("audio_profile", strArr3[p.an()]).put("video_codec", strArr[p.U()]).put("video_profile", strArr2[p.ac()]);
            if (!p.ax()) {
                i = 0;
            }
            put.put("hardware", i);
        } catch (ArrayIndexOutOfBoundsException | JSONException unused) {
        }
    }

    private JSONObject a(com.ss.avframework.livestreamv2.j jVar) throws JSONException {
        h hVar;
        String str;
        String str2;
        String str3;
        Object obj;
        n nVar;
        JSONObject a2 = a(System.currentTimeMillis());
        if (a2 == null || jVar == null || (hVar = this.c) == null) {
            return null;
        }
        com.ss.avframework.livestreamv2.i p = hVar.p();
        com.ss.avframework.livestreamv2.b.a k = this.c.k();
        if (p == null) {
            return null;
        }
        if (d(3)) {
            b(a2);
            a2 = a2.put("video_capture_type", p.E()).put("audio_capture_type", p.O()).put("cpu", Monitor.b()).put("memory", Monitor.e());
        }
        int j = k == null ? -1 : (int) k.j();
        int h = (int) jVar.h();
        int c = (int) jVar.c();
        if (this.k != 0) {
            this.H++;
            if (j == 0) {
                this.I++;
            }
            if (h != 0 && c == 0) {
                this.J++;
            }
        }
        int a3 = p.ax() ? -1 : VideoColorRange.a();
        String str4 = a3 == 0 ? "FullRange" : a3 == 1 ? "VideoRange" : "Unknown";
        if (d(1)) {
            c(a2);
            JSONObject put = a2.put("event_key", "push_stream").put("audio_channel", p.al()).put("audio_enc_bitrate", ((int) jVar.g()) / 1000).put("audio_sample_rate", p.ak()).put("audio_source_live", this.c.R() ? 1 : 0).put("audio_capture_channel", p.R()).put("audio_capture_sample", p.P()).put("drop_source_fps", (int) jVar.i()).put("drop_count", ((int) jVar.l()) + ((int) jVar.m())).put("transport_drop_count", (int) jVar.m()).put("duration", jVar.k()).put("encode_fps", c).put("height", p.W()).put("i_key_frame_max", p.ae() != 0 ? this.c.z() / p.ae() : 0).put("in_cap_fps", j).put("live_status", this.c.S()).put("meta_audio_bitrate", p.aD() / 1000).put("meta_video_bitrate", this.c.O() / 1000).put("meta_video_framerate", p.ae()).put("preview_fps", h).put("out_cap_fps", (int) jVar.h()).put("package_delay", (int) (jVar.j() + 0.5d)).put("push_type", g()).put("real_bitrate", ((int) jVar.f()) / 1000).put("real_video_framerate", (int) jVar.e()).put("rtmp_buffer_time", this.c.d(1)).put("venc_max_cont_b", this.c.d(1001));
            StringBuffer stringBuffer = this.w;
            String str5 = "null";
            JSONObject put2 = put.put("transport_layer_status", (stringBuffer == null || stringBuffer.length() == 0) ? "null" : this.w.toString());
            StringBuffer stringBuffer2 = this.x;
            if (stringBuffer2 != null && stringBuffer2.length() != 0) {
                str5 = this.x.toString();
            }
            a2 = put2.put("push_stream_stall_status", str5).put("video_capture_width", p.F()).put("video_capture_height", p.G()).put("video_capture_fps", p.H()).put("video_enc_bitrate", ((int) jVar.d()) / 1000).put("video_source_live", this.c.Q() ? 1 : 0).put("camera_start_error_code", this.N).put("mic_start_error_code", this.M).put("width", p.V()).put("transform_color_range", str4).put("iframe_psnr", jVar.o()).put("pframe_psnr", jVar.p());
            if (this.O > 0 && (nVar = this.f750f) != null && this.f751g != null) {
                nVar.a(a2);
                this.f751g.a(this.f750f);
                this.f750f.a();
            }
            if (this.k != 0) {
                a2.put("time_diff", System.currentTimeMillis() - this.k);
            }
            JSONObject jSONObject = new JSONObject();
            j jVar2 = this.f748d;
            AudioDeviceModule r = jVar2 != null ? jVar2.r() : null;
            if (r != null) {
                int a4 = (int) r.a(1);
                int a5 = (int) r.a(2);
                int a6 = (int) r.a(3);
                int n = jVar.n();
                int a7 = (int) r.a(9);
                str3 = "com.byted.broadcast.lite";
                int a8 = (int) r.a(8);
                StringBuilder sb = new StringBuilder();
                sb.append("");
                sb.append(a4);
                sb.append(",");
                sb.append(a5);
                sb.append(",");
                str = "event_key";
                sb.append(a6);
                sb.append(",");
                sb.append(n);
                sb.append(",");
                sb.append(a7);
                sb.append(",");
                sb.append(a8);
                a2.put("rms", sb.toString());
                jSONObject.put("local_mic_db", "" + a4 + "," + a5 + "," + a6 + "," + n);
                jSONObject.put("adm_status", r.s());
                jSONObject.put("mic_start_error_code", (int) r.a(10));
                jSONObject.put("au_ahs", r.b());
                jSONObject.put("enable_ear_monitoring", r.l());
                jSONObject.put("au_rnfe", (int) r.a(12));
                jSONObject.put("au_pnfe", (int) r.a(13));
                jSONObject.put("au_pe", (int) r.a(14));
                jSONObject.put("au_iee", (int) r.a(15));
                r.y();
            } else {
                str = "event_key";
                str3 = "com.byted.broadcast.lite";
            }
            int E = p.E();
            if (E == 1 || E == 2) {
                JSONObject k2 = k != null ? k.k() : null;
                if (k2 == null) {
                    k2 = new JSONObject();
                }
                k2.put("expected_camera_type", p.l() ? 2 : 1);
                jSONObject.put("camera", k2);
            }
            if (p.U() == 1 && !p.ax()) {
                jSONObject.put("video_codec", p.ay() ? "bytevc0" : "x264");
            }
            int aw = p.aw();
            if (aw != 0) {
                TEBundle av = p.av();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("roi_on", aw);
                jSONObject2.put("roi_qp", av.a("roi_qp"));
                jSONObject2.put("roi_bitrate_ratio", av.c("roi_bitrate_ratio"));
                jSONObject.put("roi", jSONObject2);
                av.a();
            }
            jSONObject.put("native_live_sdk_version", MediaEngineFactory.a());
            if (p.bN()) {
                jSONObject.put("video_frame_elapse", jVar.v());
            }
            jSONObject.put("cur_categoty", this.c.o());
            Object e2 = this.c.e(3);
            if (e2 != null) {
                jSONObject.put("video_cplx_performance", e2);
            }
            e i = this.c.i();
            if (ZeusTransformUtils.instanceOf(i, com.ss.avframework.livestreamv2.d.b.class)) {
                str2 = str3;
                obj = ((com.ss.avframework.livestreamv2.d.b) ZeusTransformUtils.preCheckCast(i, com.ss.avframework.livestreamv2.d.b.class, str2)).f();
            } else {
                str2 = str3;
                obj = null;
            }
            if (obj != null) {
                jSONObject.put("video_filter", obj);
            }
            a2.put("message", jSONObject.toString());
        } else {
            str = "event_key";
            str2 = "com.byted.broadcast.lite";
        }
        if (d(2)) {
            WeakReference<i> weakReference = this.A;
            i iVar = weakReference != null ? (i) ZeusTransformUtils.preCheckCast(weakReference.get(), i.class, str2) : null;
            a2 = a2.put(str, "game_stream").put("render_fps", (int) (jVar.b() + 0.5d)).put("stream_type", (iVar == null || !iVar.h()) ? 2 : 1);
        }
        this.w.setLength(0);
        this.x.setLength(0);
        if (p.bN()) {
            VideoFrameStatistics.a();
        }
        return a2;
    }

    private void f() {
        f t;
        if (this.T) {
            h hVar = this.c;
            if (hVar != null) {
                hVar.T();
            }
        } else {
            j jVar = this.f748d;
            if (jVar != null && (t = jVar.t()) != null) {
                t.c();
            }
        }
        this.T = !this.T;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (101 != message.what) {
            return true;
        }
        e();
        if (!this.U) {
            return true;
        }
        f();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject a(long r23) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.f.c.a(long):org.json.JSONObject");
    }

    private String g() {
        h hVar = this.c;
        com.ss.avframework.livestreamv2.i p = hVar != null ? hVar.p() : null;
        if (p == null) {
            return SchedulerSupport.NONE;
        }
        boolean z = p.E() != 0;
        boolean z2 = p.O() != 0;
        return (!z2 || z) ? (z2 && z) ? "avo" : (!z || z2) ? SchedulerSupport.NONE : MediaFormat.KEY_VIDEO : MediaFormat.KEY_AUDIO;
    }

    private void c(JSONObject jSONObject) {
        h hVar = this.c;
        if (hVar == null) {
            return;
        }
        long d2 = hVar.d(2999);
        long d3 = this.c.d(2001);
        long d4 = this.c.d(DownloadErrorCode.ERROR_CRONET_ERROR_BASE);
        long d5 = this.c.d(2001);
        if (d2 != 0) {
            this.R = d3 / d2;
            this.Q = d4 / d2;
            this.S = d5 / (d2 * 100);
            this.c.P();
        }
        try {
            jSONObject.put("rtt", this.R).put("bwe", this.Q).put("lossRate", this.S);
        } catch (JSONException unused) {
        }
    }

    public void b() {
        this.r = 0L;
        this.s = 0;
        this.t = 0;
        this.q = 0;
        this.u = 0;
        this.v = 0;
        this.B = 0L;
        this.C = 0L;
        this.D = MediaPlayer.MEDIA_PLAYER_OPTION_LOADER_TYPE;
        this.E = 0;
        this.F = false;
        this.K = 0L;
        this.L = 0L;
        this.M = 0;
        this.N = 0;
        this.P = -1L;
        this.O = 0;
    }

    public void c(int i) {
        this.G = i;
    }

    public void c() {
        try {
            this.a.removeMessages(101);
            this.a.removeMessages(102);
        } catch (Throwable unused) {
        }
        b();
    }
}
