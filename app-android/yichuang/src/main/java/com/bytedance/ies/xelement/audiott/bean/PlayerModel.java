package com.bytedance.ies.xelement.audiott.bean;

import android.content.res.AssetFileDescriptor;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: Playable.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\u0006\u0010\u001e\u001a\u00020\u001aJ\u0006\u0010\u001f\u001a\u00020\u001aJ\u0006\u0010 \u001a\u00020\u001aJ\u0006\u0010!\u001a\u00020\u001aJ\u0006\u0010\"\u001a\u00020\u001aJ\b\u0010#\u001a\u00020\u0003H\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006$"}, d2 = {"Lcom/bytedance/ies/xelement/audiott/bean/Playable;", "", "playUrl", "", "localFilePath", "cacheKey", "assetFd", "Landroid/content/res/AssetFileDescriptor;", "playModel", "Lcom/bytedance/ies/xelement/audiott/bean/PlayModel;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/res/AssetFileDescriptor;Lcom/bytedance/ies/xelement/audiott/bean/PlayModel;)V", "getAssetFd", "()Landroid/content/res/AssetFileDescriptor;", "getCacheKey", "()Ljava/lang/String;", "getLocalFilePath", "getPlayModel", "()Lcom/bytedance/ies/xelement/audiott/bean/PlayModel;", "getPlayUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "isCanPlayAssetFd", "isCanPlayLocal", "isCanUseCache", "isCanUsePlayUrl", "isCanUseVideoModel", "toString", "x-element-audio-tt_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.audiott.bean.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class PlayerModel {

    /* renamed from: a, reason: from toString */
    private final String playUrl;

    /* renamed from: b, reason: from toString */
    private final String localFilePath;

    /* renamed from: c, reason: from toString */
    private final String cacheKey;

    /* renamed from: d, reason: from toString */
    private final AssetFileDescriptor assetFd;
    private final PlayModel e;

    public PlayerModel() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PlayerModel.class)) {
            return false;
        }
        PlayerModel playerModel = (PlayerModel) ZeusTransformUtils.preCheckCast(other, PlayerModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.playUrl, playerModel.playUrl) && l.a(this.localFilePath, playerModel.localFilePath) && l.a(this.cacheKey, playerModel.cacheKey) && l.a(this.assetFd, playerModel.assetFd) && l.a(this.e, playerModel.e);
    }

    public int hashCode() {
        String str = this.playUrl;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.localFilePath;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.cacheKey;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        AssetFileDescriptor assetFileDescriptor = this.assetFd;
        int hashCode4 = (hashCode3 + (assetFileDescriptor != null ? assetFileDescriptor.hashCode() : 0)) * 31;
        PlayModel playModel = this.e;
        return hashCode4 + (playModel != null ? playModel.hashCode() : 0);
    }

    public PlayerModel(String str, String str2, String str3, AssetFileDescriptor assetFileDescriptor, PlayModel playModel) {
        this.playUrl = str;
        this.localFilePath = str2;
        this.cacheKey = str3;
        this.assetFd = assetFileDescriptor;
        this.e = playModel;
    }

    /* renamed from: f, reason: from getter */
    public final String getPlayUrl() {
        return this.playUrl;
    }

    public /* synthetic */ PlayerModel(String str, String str2, String str3, AssetFileDescriptor assetFileDescriptor, PlayModel playModel, int i, g gVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : str2, (i & 4) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : str3, (i & 8) != 0 ? (AssetFileDescriptor) ZeusTransformUtils.preCheckCast((Object) null, AssetFileDescriptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : assetFileDescriptor, (i & 16) != 0 ? (PlayModel) ZeusTransformUtils.preCheckCast((Object) null, PlayModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : playModel);
    }

    /* renamed from: g, reason: from getter */
    public final String getLocalFilePath() {
        return this.localFilePath;
    }

    /* renamed from: h, reason: from getter */
    public final String getCacheKey() {
        return this.cacheKey;
    }

    /* renamed from: i, reason: from getter */
    public final AssetFileDescriptor getAssetFd() {
        return this.assetFd;
    }

    /* renamed from: j, reason: from getter */
    public final PlayModel getE() {
        return this.e;
    }

    public String toString() {
        return "PlayerModel(playUrl=" + this.playUrl + ", localFilePath=" + this.localFilePath + ", cacheKey=" + this.cacheKey + ", assetFd=" + this.assetFd + ')';
    }

    public final boolean a() {
        return this.assetFd != null;
    }

    public final boolean b() {
        String str = this.localFilePath;
        if (str != null) {
            return ((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0;
        }
        return false;
    }

    public final boolean c() {
        String str = this.cacheKey;
        if (str != null) {
            return (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) && d();
        }
        return false;
    }

    public final boolean d() {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.playUrl, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return !(charSequence == null || charSequence.length() == 0);
    }

    public final boolean e() {
        PlayModel playModel = this.e;
        return (playModel != null ? playModel.getVideoModelJsonObj() : null) != null;
    }
}
