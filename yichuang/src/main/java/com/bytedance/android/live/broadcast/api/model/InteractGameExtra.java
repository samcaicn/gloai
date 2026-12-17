package com.bytedance.android.live.broadcast.api.model;

import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

/* compiled from: InteractEntranceResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b?\b\u0086\b\u0018\u00002\u00020\u0001BÁ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u000b\u0012\u0006\u0010\u001c\u001a\u00020\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u000b\u0012\u0006\u0010\u001e\u001a\u00020\u000b\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u000b\u0012\u0006\u0010#\u001a\u00020\u000b\u0012\u0006\u0010$\u001a\u00020\u000b\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u000b\u0012\u0006\u0010'\u001a\u00020\u0005\u0012\u0006\u0010(\u001a\u00020\u0007\u0012\u0006\u0010)\u001a\u00020\u0007\u0012\u0006\u0010*\u001a\u00020\u0003\u0012\b\b\u0002\u0010+\u001a\u00020\u0007¢\u0006\u0002\u0010,J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0007HÆ\u0003J\t\u0010_\u001a\u00020\u000bHÆ\u0003J\t\u0010`\u001a\u00020\u000bHÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0007HÆ\u0003J\t\u0010c\u001a\u00020\u0007HÆ\u0003J\u0011\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0016HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\u0011\u0010f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0016HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0005HÆ\u0003J\t\u0010i\u001a\u00020\u0007HÆ\u0003J\t\u0010j\u001a\u00020\u000bHÆ\u0003J\t\u0010k\u001a\u00020\u0007HÆ\u0003J\t\u0010l\u001a\u00020\u000bHÆ\u0003J\t\u0010m\u001a\u00020\u000bHÆ\u0003J\t\u0010n\u001a\u00020\u0005HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u000bHÆ\u0003J\t\u0010r\u001a\u00020\u000bHÆ\u0003J\t\u0010s\u001a\u00020\u0007HÆ\u0003J\t\u0010t\u001a\u00020\u000bHÆ\u0003J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\t\u0010v\u001a\u00020\u000bHÆ\u0003J\t\u0010w\u001a\u00020\u0005HÆ\u0003J\t\u0010x\u001a\u00020\u0007HÆ\u0003J\t\u0010y\u001a\u00020\u0007HÆ\u0003J\t\u0010z\u001a\u00020\u0003HÆ\u0003J\t\u0010{\u001a\u00020\u0007HÆ\u0003J\t\u0010|\u001a\u00020\u0003HÆ\u0003J\t\u0010}\u001a\u00020\u0003HÆ\u0003J\t\u0010~\u001a\u00020\u000bHÆ\u0003J\t\u0010\u007f\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0007HÆ\u0003J\u008e\u0003\u0010\u0082\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00072\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00032\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020\u00072\b\b\u0002\u0010)\u001a\u00020\u00072\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u0007HÆ\u0001J\u0015\u0010\u0083\u0001\u001a\u00020\u000b2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00072\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0007H\u0002J\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0007J\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0007J\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0007J\n\u0010\u008b\u0001\u001a\u00020\u0003HÖ\u0001J\n\u0010\u008c\u0001\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0014\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0016\u0010\u001c\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0016\u0010\u001b\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0016\u0010\u0011\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0016\u0010\u001a\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010.R\u0016\u0010\u001f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010.R\u0016\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010.R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00105R\u0016\u0010\u000f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010.R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0016\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010.R\u0018\u0010 \u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010.R\u0016\u0010!\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010;R\u0016\u0010\"\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u00101R\u0016\u0010)\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010.R\u0016\u0010\u0013\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010.R\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010;R\u0016\u0010#\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u00101R\u0016\u0010$\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u00101R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u00101R\u0016\u0010\u001e\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u00101R\u0016\u0010\u001d\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u00101R\u0016\u0010\u0010\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u00101R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010.R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010;R\u0016\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010;R\u0016\u0010+\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010.R\u001c\u0010M\u001a\u0004\u0018\u00010NX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0016\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010;R\u0016\u0010&\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u00101R\u0016\u0010%\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010;R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010;R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010TR\u0016\u0010(\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010.R\u0016\u0010*\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u0010;R\u0016\u0010'\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\u00105¨\u0006\u008d\u0001"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/InteractGameExtra;", "", "game_type", "", "game_id", "", "open_type", "", "support_players", "orientation", "need_game_desc", "", "game_description_snippet", "game_cover", "game_video", "game_package", "new_game", "autodownload", "loading_time", "loading_text", "ab_param_key", "url_prefix", "", "repelPanel", "supportLiveMode", "supportLiveRole", "bigCover", "audience_show_loading", "audience_loading_text", "need_show_rematch_entrance", "need_local_mix_stream", "effect_id", "guide_name", "guide_show_count", "loadgame_when_guide", "need_beat", "need_bgmusic", "support_mode", "support_effect_mix_stream", "wmini_game_ttid", "wmini_game_id", "loading_bg_url", "wmini_game_matching_players", "schema", "(IJLjava/lang/String;IIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZILjava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/util/List;ILjava/lang/String;ZLjava/lang/String;ZZJLjava/lang/String;IZZZIZJLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getAb_param_key", "()Ljava/lang/String;", "getAudience_loading_text", "getAudience_show_loading", "()Z", "getAutodownload", "getBigCover", "getEffect_id", "()J", "getGame_cover", "getGame_description_snippet", "getGame_id", "getGame_package", "getGame_type", "()I", "getGame_video", "getGuide_name", "getGuide_show_count", "getLoadgame_when_guide", "getLoading_bg_url", "getLoading_text", "getLoading_time", "getNeed_beat", "getNeed_bgmusic", "getNeed_game_desc", "getNeed_local_mix_stream", "getNeed_show_rematch_entrance", "getNew_game", "getOpen_type", "getOrientation", "getRepelPanel", "getSchema", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "getSticker", "()Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "setSticker", "(Lcom/bytedance/android/livesdkapi/depend/model/Sticker;)V", "getSupportLiveMode", "()Ljava/util/List;", "getSupportLiveRole", "getSupport_effect_mix_stream", "getSupport_mode", "getSupport_players", "getUrl_prefix", "getWmini_game_id", "getWmini_game_matching_players", "getWmini_game_ttid", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "getBigCoverUrl", "getCompleteUrl", "key", "getGameCoverUrl", "getGamePackageUrl", "getGameVideoUrl", "hashCode", "toString", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.model.InteractGameExtra, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class InteractGameExtra {

    /* renamed from: A, reason: from toString */
    @SerializedName("guide_name")
    private final String guide_name;

    /* renamed from: B, reason: from toString */
    @SerializedName("guide_show_count")
    private final int guide_show_count;

    /* renamed from: C, reason: from toString */
    @SerializedName("loadgame_when_guide")
    private final boolean loadgame_when_guide;

    /* renamed from: D, reason: from toString */
    @SerializedName("need_beat")
    private final boolean need_beat;

    /* renamed from: E, reason: from toString */
    @SerializedName("need_bgmusic")
    private final boolean need_bgmusic;

    /* renamed from: F, reason: from toString */
    @SerializedName("support_mode")
    private final int support_mode;

    /* renamed from: G, reason: from toString */
    @SerializedName("support_effect_mix_stream")
    private final boolean support_effect_mix_stream;

    /* renamed from: H, reason: from toString */
    @SerializedName("wtimor_game_ttid")
    private final long wmini_game_ttid;

    /* renamed from: I, reason: from toString */
    @SerializedName("wtimor_game_id")
    private final String wmini_game_id;

    /* renamed from: J, reason: from toString */
    @SerializedName("loading_bg_url")
    private final String loading_bg_url;

    /* renamed from: K, reason: from toString */
    @SerializedName("wtimor_game_matching_players")
    private final int wmini_game_matching_players;

    /* renamed from: L, reason: from toString */
    @SerializedName("schema")
    private final String schema;

    /* renamed from: a, reason: collision with root package name */
    private Sticker f2356a;

    /* renamed from: b, reason: collision with root package name and from toString */
    @SerializedName("game_type")
    private final int game_type;

    /* renamed from: c, reason: collision with root package name and from toString */
    @SerializedName("game_id")
    private final long game_id;

    /* renamed from: d, reason: from toString */
    @SerializedName("open_type")
    private final String open_type;

    /* renamed from: e, reason: from toString */
    @SerializedName("support_players")
    private final int support_players;

    /* renamed from: f, reason: from toString */
    @SerializedName("orientation")
    private final int orientation;

    /* renamed from: g, reason: from toString */
    @SerializedName("need_game_desc")
    private final boolean need_game_desc;

    /* renamed from: h, reason: from toString */
    @SerializedName("game_description_snippet")
    private final String game_description_snippet;

    /* renamed from: InteractGameExtra, reason: from toString */
    @SerializedName("game_cover")
    private final String game_cover;

    /* renamed from: j, reason: from toString */
    @SerializedName("game_video")
    private final String game_video;

    /* renamed from: k, reason: from toString */
    @SerializedName("game_package")
    private final String game_package;

    /* renamed from: l, reason: from toString */
    @SerializedName("new_game")
    private final boolean new_game;

    /* renamed from: m, reason: from toString */
    @SerializedName("autodownload")
    private final boolean autodownload;

    /* renamed from: n, reason: from toString */
    @SerializedName("loading_time")
    private final int loading_time;

    /* renamed from: o, reason: from toString */
    @SerializedName("loading_text")
    private final String loading_text;

    /* renamed from: p, reason: from toString */
    @SerializedName("ab_param_key")
    private final String ab_param_key;

    /* renamed from: q, reason: from toString */
    @SerializedName("url_prefix")
    private final List<String> url_prefix;

    /* renamed from: r, reason: from toString */
    @SerializedName("RepelPanel")
    private final int repelPanel;

    /* renamed from: s, reason: from toString */
    @SerializedName("support_live_mode")
    private final List<Integer> supportLiveMode;

    /* renamed from: t, reason: from toString */
    @SerializedName("support_live_role")
    private final int supportLiveRole;

    /* renamed from: u, reason: from toString */
    @SerializedName("support_pk_end_cover")
    private final String bigCover;

    /* renamed from: v, reason: from toString */
    @SerializedName("audience_show_loading")
    private final boolean audience_show_loading;

    /* renamed from: w, reason: from toString */
    @SerializedName("audience_loading_text")
    private final String audience_loading_text;

    /* renamed from: x, reason: from toString */
    @SerializedName("need_show_rematch_entrance")
    private final boolean need_show_rematch_entrance;

    /* renamed from: y, reason: from toString */
    @SerializedName("need_local_mix_stream")
    private final boolean need_local_mix_stream;

    /* renamed from: z, reason: from toString */
    @SerializedName("effect_id")
    private final long effect_id;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, InteractGameExtra.class)) {
            return false;
        }
        InteractGameExtra interactGameExtra = (InteractGameExtra) ZeusTransformUtils.preCheckCast(other, InteractGameExtra.class, "com.byted.broadcast.lite");
        return this.game_type == interactGameExtra.game_type && this.game_id == interactGameExtra.game_id && kotlin.jvm.internal.l.a(this.open_type, interactGameExtra.open_type) && this.support_players == interactGameExtra.support_players && this.orientation == interactGameExtra.orientation && this.need_game_desc == interactGameExtra.need_game_desc && kotlin.jvm.internal.l.a(this.game_description_snippet, interactGameExtra.game_description_snippet) && kotlin.jvm.internal.l.a(this.game_cover, interactGameExtra.game_cover) && kotlin.jvm.internal.l.a(this.game_video, interactGameExtra.game_video) && kotlin.jvm.internal.l.a(this.game_package, interactGameExtra.game_package) && this.new_game == interactGameExtra.new_game && this.autodownload == interactGameExtra.autodownload && this.loading_time == interactGameExtra.loading_time && kotlin.jvm.internal.l.a(this.loading_text, interactGameExtra.loading_text) && kotlin.jvm.internal.l.a(this.ab_param_key, interactGameExtra.ab_param_key) && kotlin.jvm.internal.l.a(this.url_prefix, interactGameExtra.url_prefix) && this.repelPanel == interactGameExtra.repelPanel && kotlin.jvm.internal.l.a(this.supportLiveMode, interactGameExtra.supportLiveMode) && this.supportLiveRole == interactGameExtra.supportLiveRole && kotlin.jvm.internal.l.a(this.bigCover, interactGameExtra.bigCover) && this.audience_show_loading == interactGameExtra.audience_show_loading && kotlin.jvm.internal.l.a(this.audience_loading_text, interactGameExtra.audience_loading_text) && this.need_show_rematch_entrance == interactGameExtra.need_show_rematch_entrance && this.need_local_mix_stream == interactGameExtra.need_local_mix_stream && this.effect_id == interactGameExtra.effect_id && kotlin.jvm.internal.l.a(this.guide_name, interactGameExtra.guide_name) && this.guide_show_count == interactGameExtra.guide_show_count && this.loadgame_when_guide == interactGameExtra.loadgame_when_guide && this.need_beat == interactGameExtra.need_beat && this.need_bgmusic == interactGameExtra.need_bgmusic && this.support_mode == interactGameExtra.support_mode && this.support_effect_mix_stream == interactGameExtra.support_effect_mix_stream && this.wmini_game_ttid == interactGameExtra.wmini_game_ttid && kotlin.jvm.internal.l.a(this.wmini_game_id, interactGameExtra.wmini_game_id) && kotlin.jvm.internal.l.a(this.loading_bg_url, interactGameExtra.loading_bg_url) && this.wmini_game_matching_players == interactGameExtra.wmini_game_matching_players && kotlin.jvm.internal.l.a(this.schema, interactGameExtra.schema);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((this.game_type * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.game_id)) * 31;
        String str = this.open_type;
        int hashCode2 = (((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.support_players) * 31) + this.orientation) * 31;
        boolean z = this.need_game_desc;
        int InteractGameExtra = z;
        if (z != 0) {
            InteractGameExtra = 1;
        }
        int i2 = (hashCode2 + InteractGameExtra) * 31;
        String str2 = this.game_description_snippet;
        int hashCode3 = (i2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.game_cover;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.game_video;
        int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.game_package;
        int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        boolean z2 = this.new_game;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (hashCode6 + i3) * 31;
        boolean z3 = this.autodownload;
        int i5 = z3;
        if (z3 != 0) {
            i5 = 1;
        }
        int i6 = (((i4 + i5) * 31) + this.loading_time) * 31;
        String str6 = this.loading_text;
        int hashCode7 = (i6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.ab_param_key;
        int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        List<String> list = this.url_prefix;
        int hashCode9 = (((hashCode8 + (list != null ? list.hashCode() : 0)) * 31) + this.repelPanel) * 31;
        List<Integer> list2 = this.supportLiveMode;
        int hashCode10 = (((hashCode9 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.supportLiveRole) * 31;
        String str8 = this.bigCover;
        int hashCode11 = (hashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31;
        boolean z4 = this.audience_show_loading;
        int i7 = z4;
        if (z4 != 0) {
            i7 = 1;
        }
        int i8 = (hashCode11 + i7) * 31;
        String str9 = this.audience_loading_text;
        int hashCode12 = (i8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        boolean z5 = this.need_show_rematch_entrance;
        int i9 = z5;
        if (z5 != 0) {
            i9 = 1;
        }
        int i10 = (hashCode12 + i9) * 31;
        boolean z6 = this.need_local_mix_stream;
        int i11 = z6;
        if (z6 != 0) {
            i11 = 1;
        }
        int hashCode13 = (((i10 + i11) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.effect_id)) * 31;
        String str10 = this.guide_name;
        int hashCode14 = (((hashCode13 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.guide_show_count) * 31;
        boolean z7 = this.loadgame_when_guide;
        int i12 = z7;
        if (z7 != 0) {
            i12 = 1;
        }
        int i13 = (hashCode14 + i12) * 31;
        boolean z8 = this.need_beat;
        int i14 = z8;
        if (z8 != 0) {
            i14 = 1;
        }
        int i15 = (i13 + i14) * 31;
        boolean z9 = this.need_bgmusic;
        int i16 = z9;
        if (z9 != 0) {
            i16 = 1;
        }
        int i17 = (((i15 + i16) * 31) + this.support_mode) * 31;
        boolean z10 = this.support_effect_mix_stream;
        int hashCode15 = (((i17 + (z10 ? 1 : z10 ? 1 : 0)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.wmini_game_ttid)) * 31;
        String str11 = this.wmini_game_id;
        int hashCode16 = (hashCode15 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.loading_bg_url;
        int hashCode17 = (((hashCode16 + (str12 != null ? str12.hashCode() : 0)) * 31) + this.wmini_game_matching_players) * 31;
        String str13 = this.schema;
        return hashCode17 + (str13 != null ? str13.hashCode() : 0);
    }

    public String toString() {
        return "InteractGameExtra(game_type=" + this.game_type + ", game_id=" + this.game_id + ", open_type=" + this.open_type + ", support_players=" + this.support_players + ", orientation=" + this.orientation + ", need_game_desc=" + this.need_game_desc + ", game_description_snippet=" + this.game_description_snippet + ", game_cover=" + this.game_cover + ", game_video=" + this.game_video + ", game_package=" + this.game_package + ", new_game=" + this.new_game + ", autodownload=" + this.autodownload + ", loading_time=" + this.loading_time + ", loading_text=" + this.loading_text + ", ab_param_key=" + this.ab_param_key + ", url_prefix=" + this.url_prefix + ", repelPanel=" + this.repelPanel + ", supportLiveMode=" + this.supportLiveMode + ", supportLiveRole=" + this.supportLiveRole + ", bigCover=" + this.bigCover + ", audience_show_loading=" + this.audience_show_loading + ", audience_loading_text=" + this.audience_loading_text + ", need_show_rematch_entrance=" + this.need_show_rematch_entrance + ", need_local_mix_stream=" + this.need_local_mix_stream + ", effect_id=" + this.effect_id + ", guide_name=" + this.guide_name + ", guide_show_count=" + this.guide_show_count + ", loadgame_when_guide=" + this.loadgame_when_guide + ", need_beat=" + this.need_beat + ", need_bgmusic=" + this.need_bgmusic + ", support_mode=" + this.support_mode + ", support_effect_mix_stream=" + this.support_effect_mix_stream + ", wmini_game_ttid=" + this.wmini_game_ttid + ", wmini_game_id=" + this.wmini_game_id + ", loading_bg_url=" + this.loading_bg_url + ", wmini_game_matching_players=" + this.wmini_game_matching_players + ", schema=" + this.schema + ")";
    }

    /* renamed from: d, reason: from getter */
    public final long getGame_id() {
        return this.game_id;
    }

    /* renamed from: e, reason: from getter */
    public final int getOrientation() {
        return this.orientation;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getNeed_game_desc() {
        return this.need_game_desc;
    }

    /* renamed from: g, reason: from getter */
    public final String getGame_description_snippet() {
        return this.game_description_snippet;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getNew_game() {
        return this.new_game;
    }

    /* renamed from: InteractGameExtra, reason: from getter */
    public final int getLoading_time() {
        return this.loading_time;
    }

    /* renamed from: j, reason: from getter */
    public final String getLoading_text() {
        return this.loading_text;
    }

    /* renamed from: k, reason: from getter */
    public final int getSupportLiveRole() {
        return this.supportLiveRole;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getAudience_show_loading() {
        return this.audience_show_loading;
    }

    /* renamed from: m, reason: from getter */
    public final String getAudience_loading_text() {
        return this.audience_loading_text;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getNeed_local_mix_stream() {
        return this.need_local_mix_stream;
    }

    /* renamed from: o, reason: from getter */
    public final long getWmini_game_ttid() {
        return this.wmini_game_ttid;
    }

    /* renamed from: p, reason: from getter */
    public final String getWmini_game_id() {
        return this.wmini_game_id;
    }

    /* renamed from: q, reason: from getter */
    public final String getSchema() {
        return this.schema;
    }

    /* renamed from: a, reason: from getter */
    public final Sticker getF2356a() {
        return this.f2356a;
    }

    public final String b() {
        return a(this.game_cover);
    }

    public final String c() {
        return a(this.game_video);
    }

    private final String a(String str) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        boolean z = true;
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            return null;
        }
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(this.url_prefix, Collection.class, "com.byted.broadcast.lite");
        if (collection != null && !collection.isEmpty()) {
            z = false;
        }
        if (z) {
            return null;
        }
        return ((String) ZeusTransformUtils.preCheckCast(this.url_prefix.get(0), String.class, "com.byted.broadcast.lite")) + str;
    }
}
