package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.avframework.livestreamv2.tinyjson.Serialized;
import org.json.JSONObject;

/* compiled from: VPassInteractCfg.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class o {

    @Serialized(name = "fixRemoteYuvProjection")
    public boolean a = true;

    @Serialized(name = "InteractVideoSinkUseGlFinish")
    public boolean b = true;

    @Serialized(name = "InteractDeleteTextureWhenResize")
    public boolean c = false;

    /* renamed from: d, reason: collision with root package name */
    @Serialized(name = "videoRangeModeInRtc")
    public boolean f849d = true;

    /* renamed from: e, reason: collision with root package name */
    @Serialized(name = "mixOnClient")
    public JSONObject f850e = null;

    /* renamed from: f, reason: collision with root package name */
    @Serialized(name = "enable_interact_remote_statics")
    public boolean f851f = true;

    /* renamed from: g, reason: collision with root package name */
    @Serialized(name = "enable_push_stream_switch_after_server_mix_stream")
    public boolean f852g = false;

    @Serialized(name = "RtcOnLoggerMessageLevel")
    public int h = 0;

    @Serialized(name = "enableCombineRtcSei")
    public boolean i = false;

    @Serialized(name = "EnableSendContourInfoToRtc")
    public boolean j = true;

    @Serialized(name = "interactUsingRtcClientMix")
    public boolean k = false;

    @Serialized(name = "using_share_gl_thread")
    public boolean l = false;

    @Serialized(name = "convert_texture_with_share_gl_thread")
    public boolean m = false;

    @Serialized(name = "rtcDeliverType")
    public int n = 0;
}
