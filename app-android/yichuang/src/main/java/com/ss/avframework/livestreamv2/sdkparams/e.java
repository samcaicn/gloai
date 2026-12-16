package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.avframework.livestreamv2.tinyjson.Serialized;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LiveSdkSetting.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {

    @Serialized(name = "enable_siti")
    public boolean a = false;

    @Serialized(name = "enc_strategy_config")
    public EncStrategyConfig b = new EncStrategyConfig();

    @Serialized(name = "siti_config")
    public SitiConfig c = new SitiConfig();

    /* renamed from: d, reason: collision with root package name */
    @Serialized(name = "Common")
    public CommonParams f815d = new CommonParams();

    /* renamed from: e, reason: collision with root package name */
    @Serialized(name = "Switch")
    public SwitchParams f816e = new SwitchParams();

    /* renamed from: f, reason: collision with root package name */
    @Serialized(name = "rtmpk")
    public d f817f = new d();

    /* renamed from: g, reason: collision with root package name */
    @Serialized(name = "rtmpq")
    public QuicParams f818g = new QuicParams();

    @Serialized(name = "node_opt")
    public NodeOptParams h = new NodeOptParams();

    @Serialized(name = "sandbox")
    public SandboxParams i = new SandboxParams();

    @Serialized(name = "reconnect")
    public ReconnectConfig j = new ReconnectConfig();

    @Serialized(name = "rtmp_cache_cfg")
    public RtmpCacheConfig k = new RtmpCacheConfig();

    @Serialized(name = "SuggestProtocol")
    public String l = "";

    @Serialized(name = "RtmpPorts")
    public Map<String, Integer> m = new HashMap();

    @Serialized(name = "CaptureBase")
    public a n = new a();

    @Serialized(name = "PushBase")
    public h o = new h();

    @Serialized(name = "Interact")
    public o p = new o();

    @Serialized(name = "enable_global_gl_shared_context_mutex")
    public boolean q = false;

    @Serialized(name = "enable_gl_tracer")
    public boolean r = false;

    @Serialized(name = "psnr_statistics")
    public PsnrStatisics s = new PsnrStatisics();

    @Serialized(name = "logLevel")
    public int t = Integer.MAX_VALUE;

    @Serialized(name = "live_enable_karaoke_regulator")
    public boolean u = true;

    @Serialized(name = "enable_rtc_push_frame_statics")
    public boolean v = true;

    @Serialized(name = "enable_aec_v2")
    public boolean w = true;

    @Serialized(name = "adm_enable_ns")
    public int x = 0;

    @Serialized(name = "adm_enable_agc")
    public boolean y = false;

    @Serialized(name = "adm_recording_type")
    public String z = "opensles";

    @Serialized(name = "adm_player_type")
    public String A = "opensles";

    @Serialized(name = "adm_render_mix_enable_read_mode")
    public boolean B = true;

    @Serialized(name = "adaptLiveV2Device")
    public boolean C = false;
}
