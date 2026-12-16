package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.ss.avframework.livestreamv2.tinyjson.NumberInitializer;
import com.ss.avframework.livestreamv2.tinyjson.Serialized;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import org.json.JSONObject;

/* compiled from: PushBase.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h {

    @Serialized(name = "encoderDowngradeOptimize")
    public boolean A;

    @Serialized(name = "frameRateMode")
    public int B;

    @Serialized(name = "enableNTP")
    public boolean C;

    @Serialized(name = "ntpServers")
    public List<String> D;

    @Serialized(name = "vCodec")
    public String G;

    @Serialized(name = "fixHardwareEncodeDts")
    public boolean I;

    @Serialized(name = "enable_tcp_cork")
    public boolean U;

    @Serialized(name = "hwBitrateMode")
    public String W;

    @Serialized(name = "videoProfile")
    public String Y;

    @Serialized(name = "aCodec")
    public String aa;

    @Serialized(name = "audioProfile")
    public String ac;

    @Serialized(name = "enalbe_edge_render")
    public boolean aq;

    @Serialized(name = "maxBitrate")
    public int k;

    @Serialized(name = "checkEncodeFpsInterval")
    public int t;

    @Serialized(name = "changeEncodeFpsThreshold")
    public int u;

    @Serialized(name = "byteVC1MosaicIssueOptimizeLevel")
    public int y;

    @Serialized(name = "byteVC1Preset")
    public int z;

    @Serialized(name = "width")
    public int a = Integer.MAX_VALUE;

    @Serialized(name = "height")
    public int b = Integer.MAX_VALUE;

    @Serialized(name = "cap_adapted_width")
    public int c = 0;

    /* renamed from: d, reason: collision with root package name */
    @Serialized(name = "cap_adapted_height")
    public int f822d = 0;

    /* renamed from: e, reason: collision with root package name */
    @Serialized(name = "cap_adapted_quirks")
    public int f823e = 1;

    /* renamed from: f, reason: collision with root package name */
    @Serialized(name = "forceAlignTo16")
    public boolean f824f = true;

    /* renamed from: g, reason: collision with root package name */
    @Serialized(name = "retryConnectCount")
    public int f825g = 10;

    @Serialized(name = "defaultBitrate")
    public int h = 800000;

    @Serialized(name = "minBitrate")
    public int i = 0;

    @Serialized(name = "disAbleBitrateAdjust")
    public int j = 0;

    @Serialized(name = "fps")
    public int l = 25;

    @Serialized(name = "enableBFrame")
    public boolean m = true;

    @Serialized(name = "gopSec")
    public float n = 0.0f;

    @Serialized(name = "bitrate_strategy")
    public int o = 0;

    @Serialized(name = "hw_encode_oes")
    public boolean p = false;

    @Serialized(name = "yuvConverterColorRange")
    public int q = -1;

    @Serialized(name = "enableConstantTimePeriodGop")
    public boolean r = false;

    @Serialized(name = "enableMaxTimePeriodGopSec")
    public double s = 0.0d;

    @Serialized(name = "softwareEncoderMinMaxBitrateAdjust")
    public int v = 0;

    @Serialized(name = "softwareEncoderBitRateRatioMaxtoDefault")
    public double w = 1.0d;

    @Serialized(name = "softwareEncoderBitRateRatioMintoDefault")
    public double x = 1.0d;

    @Serialized(name = "enableSeiCurrentShiftDiffTime")
    public boolean E = true;
    public int F = 1;

    @Serialized(name = "useHardware")
    public boolean H = true;
    public boolean J = false;

    @Serialized(name = "useByteVC0")
    public Boolean K = null;

    @Serialized(name = "useByte264")
    public Boolean L = null;

    @Serialized(name = "video_frame_elpse")
    public boolean M = false;

    @Serialized(name = "addCropSeiInfo")
    public boolean N = true;

    @Serialized(name = "cameraSwitchInternal")
    public boolean O = true;

    @Serialized(name = "seiNeedSource")
    public boolean P = true;

    @Serialized(name = "noise_suppress")
    public double Q = -15.0d;

    @Serialized(name = "enable_auto_volume")
    public boolean R = false;

    @Serialized(name = "aecAutoSwitch")
    public boolean S = false;

    @Serialized(name = "gameOptTest")
    public boolean T = true;
    public int V = 1;
    public int X = 1;
    public int Z = 1;
    public int ab = 1;

    @Serialized(name = "audioSample")
    public int ad = 44100;

    @Serialized(name = "audioChannel")
    public int ae = 2;

    @Serialized(name = "audioBitrate")
    public int af = 32000;

    @Serialized(name = "bitrateAdaptStrategy")
    public int ag = 0;

    @Serialized(name = "swRoi")
    public Boolean ah = null;

    @Serialized(name = "hwRoi")
    public Boolean ai = null;

    @Serialized(name = "roi")
    public final b aj = new b();

    @Serialized(name = "useSelfDevelopedRtmp")
    public boolean ak = false;

    @Serialized(name = "qId")
    public String al = "";

    @Serialized(name = "transportVideoStallThres")
    public int am = MediaPlayer.MEDIA_PLAYER_OPTION_SET_MDL_PROTOCOL_HANDLE;

    @Serialized(name = "transportAudioStallThres")
    public int an = MediaPlayer.MEDIA_PLAYER_OPTION_LOADER_TYPE;

    @Serialized(name = "pitchShift")
    public boolean ao = true;

    @Serialized(name = "uploadLogInterval")
    public int ap = 5000;

    @Serialized(name = "enable_global_gl_shared_context_recycler")
    public boolean ar = false;

    @Serialized(name = "newSendCacheConfig")
    @Deprecated
    public boolean as = true;

    @Serialized(name = "enableRenderStallStats")
    public boolean at = true;

    @Serialized(name = "NeedUpdateByteAudioConfig")
    public boolean au = true;

    @Serialized(name = "audioFilterAsyncReportError")
    public boolean av = false;

    @Serialized(name = "byteaudio_internal_mix_bgm")
    public boolean aw = true;

    @Serialized(name = "byteaudio_internal_auto_volume")
    public boolean ax = true;

    @Serialized(name = "NeedChangeModeWhenTriggetEncoder")
    public boolean ay = true;

    @Serialized(name = "IsScreenRecordDisableMixer")
    public boolean az = true;

    @Serialized(name = "publishPlanarRender")
    public boolean aA = false;

    @Serialized(name = "BgPushWithAdaptedResolution")
    public boolean aB = true;

    @Serialized(name = "SettinsByteAudioConfigLevel")
    public boolean aC = true;

    @Serialized(name = "ForceGlFinish")
    public boolean aD = true;

    @Serialized(name = "YuvConverterUseBufferPool")
    public boolean aE = true;

    @Serialized(name = "EnableFindContour")
    public boolean aF = true;

    @Serialized(name = "TPThreadAliveTimeMs")
    public int aG = 0;

    @Serialized(name = "TPCrashLooperWhiteList")
    public JSONObject aH = null;

    @Serialized(name = "TPEnableThreadPoolMode")
    public boolean aI = false;

    @Serialized(name = "TPUsingNativeThread")
    public boolean aJ = false;

    @Serialized(name = "TPCheckLeakWhenRef0")
    public boolean aK = true;

    @Serialized(name = "disableDropFrames")
    public boolean aL = false;

    @Serialized(name = "disableCropScale")
    public boolean aM = false;

    @Serialized(name = "disableEffect")
    public boolean aN = false;

    @Serialized(name = "disable2DTrans")
    public boolean aO = false;

    @Serialized(name = "bgMode")
    public int aP = 1;

    @Serialized(name = "getLiveStreamInfoSyncGetMicDB")
    public boolean aQ = true;

    @Serialized(name = "adm_type")
    public int aR = 0;

    @Serialized(name = "adm_server_cfg")
    public JSONObject aS = null;

    @Serialized(name = "adm_support_hardware_ear_monitor")
    public int aT = 0;

    @Serialized(name = "adm_hardware_audio_effect_table")
    public JSONObject aU = null;

    @Serialized(name = "adm_enable_aec_on_headset_mode")
    public boolean aV = true;

    @Serialized(name = "rtsHttpTimeout")
    public int aW = DownloadErrorCode.ERROR_CRONET_HTTP_ERROR_BASE;

    @Serialized(name = "rtsIceUnwritableTimeout")
    public int aX = 10000;

    @Serialized(name = "rtsIceUnwritableMinChecks")
    public int aY = 10;

    @Serialized(name = "rtsIceInactiveTimeout")
    public int aZ = 11000;

    @Serialized(name = "rtsEngineVersion")
    public int ba = 1;

    @Serialized(name = "rtsEngineCfg")
    public String bb = "";

    @Serialized(name = "live_gl_version")
    public int bc = Integer.MAX_VALUE;

    @Serialized(name = "need_report_video_mixer")
    public boolean bd = false;

    @Serialized(name = "live_fallback_fps")
    public boolean be = false;

    @Serialized(name = "interact_fallback_fps")
    public boolean bf = false;

    @Serialized(name = "fallback_fps_map")
    public JSONObject bg = null;

    @Serialized(name = "bmf_auto_bright")
    public JSONObject bh = null;

    /* compiled from: PushBase.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {

        @Serialized(name = "roi_asset_dir")
        public String c;

        @Serialized(name = "roi_on")
        public int a = 0;

        @Serialized(name = "roi_qp")
        public int b = -100;

        /* renamed from: d, reason: collision with root package name */
        @Serialized(name = "roi_bitrate_ratio")
        public double f826d = NumberInitializer.b;
    }

    /* compiled from: PushBase.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b {

        @Serialized(name = "hardH264")
        public a a;

        @Serialized(name = "x264")
        public a b;

        @Serialized(name = "bytevc0")
        public a c;

        /* renamed from: d, reason: collision with root package name */
        @Serialized(name = "hardBytevc1")
        public a f827d;

        /* renamed from: e, reason: collision with root package name */
        @Serialized(name = "bytevc1")
        public a f828e;

        /* renamed from: f, reason: collision with root package name */
        @Serialized(name = "roi_stretch")
        public boolean f829f;

        private String b(int i, boolean z, boolean z2) {
            return i != 2 ? z ? "hardH264" : z2 ? "bytevc0" : "x264" : z ? "hardBytevc1" : "bytevc1";
        }

        public void a(String str, a aVar) {
            if (str.equals("hardH264")) {
                this.a = aVar;
            }
            if (str.equals("x264")) {
                this.b = aVar;
            }
            if (str.equals("bytevc0")) {
                this.c = aVar;
            }
            if (str.equals("hardBytevc1")) {
                this.f827d = aVar;
            }
            if (str.equals("bytevc1")) {
                this.f828e = aVar;
            }
        }

        public void a(int i, boolean z, boolean z2, a aVar) {
            a(b(i, z, z2), aVar);
        }

        public a a(String str) {
            if (str.equals("hardH264")) {
                return this.a;
            }
            if (str.equals("x264")) {
                return this.b;
            }
            if (str.equals("bytevc0")) {
                return this.c;
            }
            if (str.equals("hardBytevc1")) {
                return this.f827d;
            }
            if (str.equals("bytevc1")) {
                return this.f828e;
            }
            return null;
        }

        public a a(int i, boolean z, boolean z2) {
            return a(b(i, z, z2));
        }
    }
}
