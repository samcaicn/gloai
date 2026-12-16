package com.bytedance.ies.xelement.audiott.bean;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: XAudioSrc.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/bytedance/ies/xelement/audiott/bean/XAudioSrc;", "", "songId", "", "playUrl", "playModel", "Lcom/bytedance/ies/xelement/audiott/bean/PlayModel;", "(Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/ies/xelement/audiott/bean/PlayModel;)V", "getPlayModel", "()Lcom/bytedance/ies/xelement/audiott/bean/PlayModel;", "getPlayUrl", "()Ljava/lang/String;", "getSongId", "x-element-audio-tt_newelement"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class XAudioSrc {

    @SerializedName("play_model")
    private final PlayModel playModel;

    @SerializedName("play_url")
    private final String playUrl;

    @SerializedName("id")
    private final String songId;

    public XAudioSrc() {
        this(null, null, null, 7, null);
    }

    public XAudioSrc(String str, String str2, PlayModel playModel) {
        this.songId = str;
        this.playUrl = str2;
        this.playModel = playModel;
    }

    public final String getSongId() {
        return this.songId;
    }

    public final String getPlayUrl() {
        return this.playUrl;
    }

    public /* synthetic */ XAudioSrc(String str, String str2, PlayModel playModel, int i, g gVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? (PlayModel) ZeusTransformUtils.preCheckCast((Object) null, PlayModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : playModel);
    }

    public final PlayModel getPlayModel() {
        return this.playModel;
    }
}
