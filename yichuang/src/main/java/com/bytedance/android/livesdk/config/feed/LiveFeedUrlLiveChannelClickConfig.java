package com.bytedance.android.livesdk.config.feed;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveFeedConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008d\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012¨\u00069"}, d2 = {"Lcom/bytedance/android/livesdk/config/feed/LiveFeedUrlLiveChannelClickConfig;", "", "liveChannel", "", "liveChannelVoice", "liveChannelFm", "liveChannelCity", "liveChannelFollow", "liveChannelChat", "liveChannelGame", "liveChannelShopping", "liveChannelMusic", "liveChannelScience", "liveChannelBook", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLiveChannel", "()Ljava/lang/String;", "setLiveChannel", "(Ljava/lang/String;)V", "getLiveChannelBook", "setLiveChannelBook", "getLiveChannelChat", "setLiveChannelChat", "getLiveChannelCity", "setLiveChannelCity", "getLiveChannelFm", "setLiveChannelFm", "getLiveChannelFollow", "setLiveChannelFollow", "getLiveChannelGame", "setLiveChannelGame", "getLiveChannelMusic", "setLiveChannelMusic", "getLiveChannelScience", "setLiveChannelScience", "getLiveChannelShopping", "setLiveChannelShopping", "getLiveChannelVoice", "setLiveChannelVoice", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveFeedUrlLiveChannelClickConfig {

    @SerializedName("live_channel")
    private String liveChannel;

    @SerializedName("live_channel_book")
    private String liveChannelBook;

    @SerializedName("live_channel_chat")
    private String liveChannelChat;

    @SerializedName("live_channel_city")
    private String liveChannelCity;

    @SerializedName("live_channel_fm")
    private String liveChannelFm;

    @SerializedName("live_channel_follow")
    private String liveChannelFollow;

    @SerializedName("live_channel_game")
    private String liveChannelGame;

    @SerializedName("live_channel_music")
    private String liveChannelMusic;

    @SerializedName("live_channel_science")
    private String liveChannelScience;

    @SerializedName("live_channel_shopping")
    private String liveChannelShopping;

    @SerializedName("live_channel_voice")
    private String liveChannelVoice;

    public LiveFeedUrlLiveChannelClickConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLiveChannel() {
        return this.liveChannel;
    }

    /* renamed from: component10, reason: from getter */
    public final String getLiveChannelScience() {
        return this.liveChannelScience;
    }

    /* renamed from: component11, reason: from getter */
    public final String getLiveChannelBook() {
        return this.liveChannelBook;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLiveChannelVoice() {
        return this.liveChannelVoice;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLiveChannelFm() {
        return this.liveChannelFm;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLiveChannelCity() {
        return this.liveChannelCity;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLiveChannelFollow() {
        return this.liveChannelFollow;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLiveChannelChat() {
        return this.liveChannelChat;
    }

    /* renamed from: component7, reason: from getter */
    public final String getLiveChannelGame() {
        return this.liveChannelGame;
    }

    /* renamed from: component8, reason: from getter */
    public final String getLiveChannelShopping() {
        return this.liveChannelShopping;
    }

    /* renamed from: component9, reason: from getter */
    public final String getLiveChannelMusic() {
        return this.liveChannelMusic;
    }

    public final LiveFeedUrlLiveChannelClickConfig copy(String liveChannel, String liveChannelVoice, String liveChannelFm, String liveChannelCity, String liveChannelFollow, String liveChannelChat, String liveChannelGame, String liveChannelShopping, String liveChannelMusic, String liveChannelScience, String liveChannelBook) {
        return new LiveFeedUrlLiveChannelClickConfig(liveChannel, liveChannelVoice, liveChannelFm, liveChannelCity, liveChannelFollow, liveChannelChat, liveChannelGame, liveChannelShopping, liveChannelMusic, liveChannelScience, liveChannelBook);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveFeedUrlLiveChannelClickConfig.class)) {
            return false;
        }
        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig = (LiveFeedUrlLiveChannelClickConfig) ZeusTransformUtils.preCheckCast(other, LiveFeedUrlLiveChannelClickConfig.class, "com.byted.broadcast.lite");
        return l.a(this.liveChannel, liveFeedUrlLiveChannelClickConfig.liveChannel) && l.a(this.liveChannelVoice, liveFeedUrlLiveChannelClickConfig.liveChannelVoice) && l.a(this.liveChannelFm, liveFeedUrlLiveChannelClickConfig.liveChannelFm) && l.a(this.liveChannelCity, liveFeedUrlLiveChannelClickConfig.liveChannelCity) && l.a(this.liveChannelFollow, liveFeedUrlLiveChannelClickConfig.liveChannelFollow) && l.a(this.liveChannelChat, liveFeedUrlLiveChannelClickConfig.liveChannelChat) && l.a(this.liveChannelGame, liveFeedUrlLiveChannelClickConfig.liveChannelGame) && l.a(this.liveChannelShopping, liveFeedUrlLiveChannelClickConfig.liveChannelShopping) && l.a(this.liveChannelMusic, liveFeedUrlLiveChannelClickConfig.liveChannelMusic) && l.a(this.liveChannelScience, liveFeedUrlLiveChannelClickConfig.liveChannelScience) && l.a(this.liveChannelBook, liveFeedUrlLiveChannelClickConfig.liveChannelBook);
    }

    public int hashCode() {
        String str = this.liveChannel;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.liveChannelVoice;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.liveChannelFm;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.liveChannelCity;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.liveChannelFollow;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.liveChannelChat;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.liveChannelGame;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.liveChannelShopping;
        int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.liveChannelMusic;
        int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.liveChannelScience;
        int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.liveChannelBook;
        return hashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "LiveFeedUrlLiveChannelClickConfig(liveChannel=" + this.liveChannel + ", liveChannelVoice=" + this.liveChannelVoice + ", liveChannelFm=" + this.liveChannelFm + ", liveChannelCity=" + this.liveChannelCity + ", liveChannelFollow=" + this.liveChannelFollow + ", liveChannelChat=" + this.liveChannelChat + ", liveChannelGame=" + this.liveChannelGame + ", liveChannelShopping=" + this.liveChannelShopping + ", liveChannelMusic=" + this.liveChannelMusic + ", liveChannelScience=" + this.liveChannelScience + ", liveChannelBook=" + this.liveChannelBook + ")";
    }

    public LiveFeedUrlLiveChannelClickConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.liveChannel = str;
        this.liveChannelVoice = str2;
        this.liveChannelFm = str3;
        this.liveChannelCity = str4;
        this.liveChannelFollow = str5;
        this.liveChannelChat = str6;
        this.liveChannelGame = str7;
        this.liveChannelShopping = str8;
        this.liveChannelMusic = str9;
        this.liveChannelScience = str10;
        this.liveChannelBook = str11;
    }

    public /* synthetic */ LiveFeedUrlLiveChannelClickConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, g gVar) {
        this((i & 1) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i & 2) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str2, (i & 4) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str3, (i & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str4, (i & 16) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str5, (i & 32) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str6, (i & 64) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str7, (i & 128) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str8, (i & 256) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str9, (i & 512) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str10, (i & 1024) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str11);
    }

    public final String getLiveChannel() {
        return this.liveChannel;
    }

    public final void setLiveChannel(String str) {
        this.liveChannel = str;
    }

    public final String getLiveChannelVoice() {
        return this.liveChannelVoice;
    }

    public final void setLiveChannelVoice(String str) {
        this.liveChannelVoice = str;
    }

    public final String getLiveChannelFm() {
        return this.liveChannelFm;
    }

    public final void setLiveChannelFm(String str) {
        this.liveChannelFm = str;
    }

    public final String getLiveChannelCity() {
        return this.liveChannelCity;
    }

    public final void setLiveChannelCity(String str) {
        this.liveChannelCity = str;
    }

    public final String getLiveChannelFollow() {
        return this.liveChannelFollow;
    }

    public final void setLiveChannelFollow(String str) {
        this.liveChannelFollow = str;
    }

    public final String getLiveChannelChat() {
        return this.liveChannelChat;
    }

    public final void setLiveChannelChat(String str) {
        this.liveChannelChat = str;
    }

    public final String getLiveChannelGame() {
        return this.liveChannelGame;
    }

    public final void setLiveChannelGame(String str) {
        this.liveChannelGame = str;
    }

    public final String getLiveChannelShopping() {
        return this.liveChannelShopping;
    }

    public final void setLiveChannelShopping(String str) {
        this.liveChannelShopping = str;
    }

    public final String getLiveChannelMusic() {
        return this.liveChannelMusic;
    }

    public final void setLiveChannelMusic(String str) {
        this.liveChannelMusic = str;
    }

    public final String getLiveChannelScience() {
        return this.liveChannelScience;
    }

    public final void setLiveChannelScience(String str) {
        this.liveChannelScience = str;
    }

    public final String getLiveChannelBook() {
        return this.liveChannelBook;
    }

    public final void setLiveChannelBook(String str) {
        this.liveChannelBook = str;
    }
}
