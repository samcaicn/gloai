package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.avframework.livestreamv2.tinyjson.Serialized;
import kotlin.Metadata;

/* compiled from: QuicParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b_\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001e\u0010!\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001e\u0010$\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001e\u0010'\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001e\u0010*\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\u001e\u0010-\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\bR\u001e\u00100\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR\u001e\u00103\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0006\"\u0004\b5\u0010\bR\u001e\u00106\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0006\"\u0004\b8\u0010\bR\u001e\u00109\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0006\"\u0004\b;\u0010\bR\u001e\u0010<\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0006\"\u0004\b>\u0010\bR\u001e\u0010?\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0006\"\u0004\bA\u0010\bR\u001e\u0010B\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0006\"\u0004\bD\u0010\bR\u001e\u0010E\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0006\"\u0004\bG\u0010\bR\u001e\u0010H\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0006\"\u0004\bJ\u0010\bR\u001e\u0010K\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u0006\"\u0004\bM\u0010\bR\u001e\u0010N\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u0006\"\u0004\bP\u0010\bR\u001e\u0010Q\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u0006\"\u0004\bS\u0010\bR\u001e\u0010T\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\u0006\"\u0004\bV\u0010\bR\u001e\u0010W\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0006\"\u0004\bY\u0010\bR\u001e\u0010Z\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u0006\"\u0004\b\\\u0010\bR\u001e\u0010]\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010\u0006\"\u0004\b_\u0010\bR\u001e\u0010`\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010\u0006\"\u0004\bb\u0010\b¨\u0006c"}, d2 = {"Lcom/ss/avframework/livestreamv2/sdkparams/QuicParams;", "", "()V", "abkeyProtocolDowngrade", "", "getAbkeyProtocolDowngrade", "()I", "setAbkeyProtocolDowngrade", "(I)V", "adatEstBwToQuicBw", "getAdatEstBwToQuicBw", "setAdatEstBwToQuicBw", "bwWindowSize", "getBwWindowSize", "setBwWindowSize", "congestionType", "getCongestionType", "setCongestionType", "defaultRetransmitTime", "getDefaultRetransmitTime", "setDefaultRetransmitTime", "disableIpv6", "getDisableIpv6", "setDisableIpv6", "enableCertVerify", "getEnableCertVerify", "setEnableCertVerify", "enableIpSwitch", "getEnableIpSwitch", "setEnableIpSwitch", "enableMtuDiscovery", "getEnableMtuDiscovery", "setEnableMtuDiscovery", "enableSaveScfg", "getEnableSaveScfg", "setEnableSaveScfg", "enbaleBbrInfoReport", "getEnbaleBbrInfoReport", "setEnbaleBbrInfoReport", "enbaleBbrOptimize", "getEnbaleBbrOptimize", "setEnbaleBbrOptimize", "fixPacketWriter", "getFixPacketWriter", "setFixPacketWriter", "fixStreamFinAndRst", "getFixStreamFinAndRst", "setFixStreamFinAndRst", "ignoreSocketWriterError", "getIgnoreSocketWriterError", "setIgnoreSocketWriterError", "initCwnd", "getInitCwnd", "setInitCwnd", "initMtu", "getInitMtu", "setInitMtu", "logLevel", "getLogLevel", "setLogLevel", "lossDetectionType", "getLossDetectionType", "setLossDetectionType", "openTimeOut", "getOpenTimeOut", "setOpenTimeOut", "probeBwRandomCycleLength", "getProbeBwRandomCycleLength", "setProbeBwRandomCycleLength", "probeRttGain", "getProbeRttGain", "setProbeRttGain", "protocolDowngrade", "getProtocolDowngrade", "setProtocolDowngrade", "protocolRetryTimes", "getProtocolRetryTimes", "setProtocolRetryTimes", "quicVersion", "getQuicVersion", "setQuicVersion", "recvBufferSize", "getRecvBufferSize", "setRecvBufferSize", DBDefinition.RETRY_COUNT, "getRetryCount", "setRetryCount", "rttWindowSize", "getRttWindowSize", "setRttWindowSize", "rwTimeOut", "getRwTimeOut", "setRwTimeOut", "sendBufferSize", "getSendBufferSize", "setSendBufferSize", "useContextV3", "getUseContextV3", "setUseContextV3", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.i.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class QuicParams {

    @Serialized(name = "enable_save_scfg")
    private int a = Integer.MAX_VALUE;

    @Serialized(name = "congestion_type")
    private int b = Integer.MAX_VALUE;

    @Serialized(name = "loss_detection_type")
    private int c = Integer.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    @Serialized(name = "quic_version")
    private int f830d = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    @Serialized(name = "log_level")
    private int f831e = Integer.MAX_VALUE;

    /* renamed from: f, reason: collision with root package name */
    @Serialized(name = "adapt_est_bw_to_quic_bw")
    private int f832f = Integer.MAX_VALUE;

    /* renamed from: g, reason: collision with root package name */
    @Serialized(name = "enable_cert_verify")
    private int f833g = Integer.MAX_VALUE;

    @Serialized(name = "init_mtu")
    private int h = Integer.MAX_VALUE;

    @Serialized(name = "enable_mtu_discovery")
    private int i = Integer.MAX_VALUE;

    @Serialized(name = "init_cwnd")
    private int j = Integer.MAX_VALUE;

    @Serialized(name = "default_retransmit_time")
    private int k = Integer.MAX_VALUE;

    @Serialized(name = "fix_stream_fin_and_rst")
    private int l = Integer.MAX_VALUE;

    @Serialized(name = "send_buffer_size")
    private int m = Integer.MAX_VALUE;

    @Serialized(name = "recv_buffer_size")
    private int n = Integer.MAX_VALUE;

    @Serialized(name = "fix_packet_writer")
    private int o = Integer.MAX_VALUE;

    @Serialized(name = "ignore_socket_write_error")
    private int p = Integer.MAX_VALUE;

    @Serialized(name = "bw_window_size")
    private int q = Integer.MAX_VALUE;

    @Serialized(name = "rtt_window_size")
    private int r = Integer.MAX_VALUE;

    @Serialized(name = "probe_bw_random_cycle_length")
    private int s = Integer.MAX_VALUE;

    @Serialized(name = "probe_rtt_gain")
    private int t = Integer.MAX_VALUE;

    @Serialized(name = "protocol_downgrade")
    private int u = Integer.MAX_VALUE;

    @Serialized(name = "protocol_retryTimes")
    private int v = Integer.MAX_VALUE;

    @Serialized(name = "use_context_v3")
    private int w = Integer.MAX_VALUE;

    @Serialized(name = "enable_ip_switch_opt")
    private int x = Integer.MAX_VALUE;

    @Serialized(name = "disable_ipv6")
    private int y = Integer.MAX_VALUE;

    @Serialized(name = MonitorConstants.EXTRA_DOWNLOAD_RETRY_COUNT)
    private int z = Integer.MAX_VALUE;

    @Serialized(name = "abkey_protocol_downgrade")
    private int A = Integer.MAX_VALUE;

    @Serialized(name = "enable_bbrinfo_report")
    private int B = Integer.MAX_VALUE;

    @Serialized(name = "enable_bbr_optimize")
    private int C = Integer.MAX_VALUE;

    @Serialized(name = "open_timeout")
    private int D = Integer.MAX_VALUE;

    @Serialized(name = "read_write_timeout")
    private int E = Integer.MAX_VALUE;

    /* renamed from: a, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final int getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final int getF830d() {
        return this.f830d;
    }

    /* renamed from: e, reason: from getter */
    public final int getF831e() {
        return this.f831e;
    }

    /* renamed from: f, reason: from getter */
    public final int getF832f() {
        return this.f832f;
    }

    /* renamed from: g, reason: from getter */
    public final int getF833g() {
        return this.f833g;
    }

    /* renamed from: h, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* renamed from: i, reason: from getter */
    public final int getI() {
        return this.i;
    }

    /* renamed from: j, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    /* renamed from: k, reason: from getter */
    public final int getK() {
        return this.k;
    }

    /* renamed from: l, reason: from getter */
    public final int getL() {
        return this.l;
    }

    /* renamed from: m, reason: from getter */
    public final int getM() {
        return this.m;
    }

    /* renamed from: n, reason: from getter */
    public final int getN() {
        return this.n;
    }

    /* renamed from: o, reason: from getter */
    public final int getO() {
        return this.o;
    }

    /* renamed from: p, reason: from getter */
    public final int getP() {
        return this.p;
    }

    /* renamed from: q, reason: from getter */
    public final int getQ() {
        return this.q;
    }

    /* renamed from: r, reason: from getter */
    public final int getR() {
        return this.r;
    }

    /* renamed from: s, reason: from getter */
    public final int getS() {
        return this.s;
    }

    /* renamed from: t, reason: from getter */
    public final int getT() {
        return this.t;
    }

    /* renamed from: u, reason: from getter */
    public final int getU() {
        return this.u;
    }

    /* renamed from: v, reason: from getter */
    public final int getV() {
        return this.v;
    }

    /* renamed from: w, reason: from getter */
    public final int getW() {
        return this.w;
    }

    /* renamed from: x, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* renamed from: y, reason: from getter */
    public final int getY() {
        return this.y;
    }

    /* renamed from: z, reason: from getter */
    public final int getZ() {
        return this.z;
    }

    /* renamed from: A, reason: from getter */
    public final int getA() {
        return this.A;
    }

    /* renamed from: B, reason: from getter */
    public final int getB() {
        return this.B;
    }

    /* renamed from: C, reason: from getter */
    public final int getC() {
        return this.C;
    }

    /* renamed from: D, reason: from getter */
    public final int getD() {
        return this.D;
    }

    /* renamed from: E, reason: from getter */
    public final int getE() {
        return this.E;
    }
}
