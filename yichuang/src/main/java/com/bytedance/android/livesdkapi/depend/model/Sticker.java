package com.bytedance.android.livesdkapi.depend.model;

import com.bytedance.android.live.base.model.i;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.geckox.Constants;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: Sticker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b+\u0018\u0000 \u0082\u00012\u00020\u0001:\b\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002J\u0013\u0010~\u001a\u00020\u00132\b\u0010\u007f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u0010\u0080\u0001\u001a\u00020\u0005H\u0016J\u0007\u0010\u0081\u0001\u001a\u00020\u0013R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u00020\u00138FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u00020\u001f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010$\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u001a\u0010'\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010!\"\u0004\b2\u0010#R \u00103\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001e\u00109\u001a\u00020:8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0015\"\u0004\b@\u0010\u0017R\u001a\u0010A\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0015\"\u0004\bB\u0010\u0017R\u001a\u0010C\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0015\"\u0004\bD\u0010\u0017R\u001a\u0010E\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0015\"\u0004\bF\u0010\u0017R\u001a\u0010G\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0015\"\u0004\bH\u0010\u0017R\u001e\u0010I\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u0010\n\u0002\u0010M\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR \u0010N\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010!\"\u0004\bP\u0010#R\u001c\u0010Q\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010!\"\u0004\bS\u0010#R\u001a\u0010T\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010!\"\u0004\bV\u0010#R\u001c\u0010W\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010!\"\u0004\bY\u0010#R\u001c\u0010Z\u001a\u0004\u0018\u00010[X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001c\u0010`\u001a\u0004\u0018\u00010\r8FX\u0087\u0004¢\u0006\f\u0012\u0004\ba\u0010\u0002\u001a\u0004\bb\u0010cR\u001a\u0010d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010i\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010\u000f\"\u0004\bk\u0010\u0011R&\u0010l\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010\u000f\"\u0004\bn\u0010\u0011R\u001c\u0010o\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010!\"\u0004\bq\u0010#R&\u0010r\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010\u000f\"\u0004\bt\u0010\u0011R\u001a\u0010u\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010!\"\u0004\bw\u0010#R*\u0010x\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u0004j\b\u0012\u0004\u0012\u00020\u001f`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010\b\"\u0004\bz\u0010\nR\u001c\u0010{\u001a\u00020\u001f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010!\"\u0004\b}\u0010#¨\u0006\u0086\u0001"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "", "()V", "coexistGroup", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getCoexistGroup", "()Ljava/util/ArrayList;", "setCoexistGroup", "(Ljava/util/ArrayList;)V", "composerConfigList", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;", "getComposerConfigList", "()Ljava/util/List;", "setComposerConfigList", "(Ljava/util/List;)V", Constants.DEFAULT_GROUP, "", "getDefault", "()Z", "setDefault", "(Z)V", "effect", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "getEffect", "()Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "setEffect", "(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)V", "effectId", "", "getEffectId", "()Ljava/lang/String;", "setEffectId", "(Ljava/lang/String;)V", "extra", "getExtra", "setExtra", LiveMode.SCENE_GAME, "getGame", "setGame", "gameInfo", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker$EffectGameInfo;", "getGameInfo", "()Lcom/bytedance/android/livesdkapi/depend/model/Sticker$EffectGameInfo;", "setGameInfo", "(Lcom/bytedance/android/livesdkapi/depend/model/Sticker$EffectGameInfo;)V", "hint", "getHint", "setHint", "icon", "Lcom/bytedance/android/live/base/model/UrlModel;", "getIcon", "()Lcom/bytedance/android/live/base/model/UrlModel;", "setIcon", "(Lcom/bytedance/android/live/base/model/UrlModel;)V", "id", "", "getId", "()J", "setId", "(J)V", "isBlessing", "setBlessing", "isDownloaded", "setDownloaded", "isDownloading", "setDownloading", "isNew", "setNew", "isVideoUsedSticker", "setVideoUsedSticker", "isWithoutFace", "()Ljava/lang/Boolean;", "setWithoutFace", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "name", "getName", "setName", "parentResId", "getParentResId", "setParentResId", "realId", "getRealId", "setRealId", "sdkExtra", "getSdkExtra", "setSdkExtra", "sdkExtraModel", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker$StickerSDKExtra;", "getSdkExtraModel", "()Lcom/bytedance/android/livesdkapi/depend/model/Sticker$StickerSDKExtra;", "setSdkExtraModel", "(Lcom/bytedance/android/livesdkapi/depend/model/Sticker$StickerSDKExtra;)V", "smallItemConfig", "smallItemConfig$annotations", "getSmallItemConfig", "()Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;", "stickerFeature", "getStickerFeature", "()I", "setStickerFeature", "(I)V", "subStickers", "getSubStickers", "setSubStickers", "tags", "getTags", "setTags", "tagsUpdatedAt", "getTagsUpdatedAt", "setTagsUpdatedAt", "types", "getTypes", "setTypes", "unzipPath", "getUnzipPath", "setUnzipPath", "updateKeys", "getUpdateKeys", "setUpdateKeys", "videoTag", "getVideoTag", "setVideoTag", "equals", "other", "hashCode", "isSubItem", "Companion", "ComposerConfig", "EffectGameInfo", "StickerSDKExtra", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Sticker {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String ID_NO_STICKER = "";
    public static final int STICKER_FEATURE_BEAUTY = 4;
    public static final int STICKER_FEATURE_FILTER = 1;
    public static final int STICKER_FEATURE_GESTURE = 8;
    public static final int STICKER_FEATURE_MAKEUPS = 2;
    private boolean default;
    private Effect effect;

    @SerializedName("extra")
    private String extra;
    private boolean game;
    private String hint;

    @SerializedName("icon_url")
    private i icon;

    @SerializedName("id")
    private long id;
    private boolean isBlessing;
    private boolean isDownloaded;
    private boolean isDownloading;
    private boolean isNew;
    private boolean isVideoUsedSticker;
    private Boolean isWithoutFace;

    @SerializedName("name")
    private String name;
    private String parentResId;
    private String sdkExtra;
    private StickerSDKExtra sdkExtraModel;
    private int stickerFeature;
    private List<Sticker> subStickers;

    @SerializedName("tags")
    private List<String> tags;
    private String tagsUpdatedAt;

    @SerializedName("types")
    private List<String> types;
    private String realId = "";
    private String effectId = "";
    private String unzipPath = "";
    private List<ComposerConfig> composerConfigList = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private ArrayList<String> updateKeys = new ArrayList<>();
    private ArrayList<Integer> coexistGroup = new ArrayList<>();
    private String videoTag = "";
    private EffectGameInfo gameInfo = new EffectGameInfo();

    @JvmStatic
    public static final boolean equals(Sticker sticker, Sticker sticker2) {
        return INSTANCE.equals(sticker, sticker2);
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "composerConfigList.firstOrNull()", imports = {}))
    public static /* synthetic */ void smallItemConfig$annotations() {
    }

    public final long getId() {
        return this.id;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final String getRealId() {
        return this.realId;
    }

    public final void setRealId(String str) {
        l.d(str, "<set-?>");
        this.realId = str;
    }

    public final void setEffectId(String str) {
        l.d(str, "<set-?>");
        this.effectId = str;
    }

    public final String getEffectId() {
        if (StringUtils.isEmpty(this.effectId)) {
            return this.unzipPath;
        }
        return this.effectId;
    }

    public final i getIcon() {
        return this.icon;
    }

    public final void setIcon(i iVar) {
        this.icon = iVar;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final String getHint() {
        return this.hint;
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final String getUnzipPath() {
        return this.unzipPath;
    }

    public final void setUnzipPath(String str) {
        l.d(str, "<set-?>");
        this.unzipPath = str;
    }

    /* renamed from: isNew, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    public final void setNew(boolean z) {
        this.isNew = z;
    }

    public final int getStickerFeature() {
        return this.stickerFeature;
    }

    public final void setStickerFeature(int i) {
        this.stickerFeature = i;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final void setTags(List<String> list) {
        this.tags = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final List<String> getTypes() {
        return this.types;
    }

    public final void setTypes(List<String> list) {
        this.types = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final String getTagsUpdatedAt() {
        return this.tagsUpdatedAt;
    }

    public final void setTagsUpdatedAt(String str) {
        this.tagsUpdatedAt = str;
    }

    /* renamed from: isDownloaded, reason: from getter */
    public final boolean getIsDownloaded() {
        return this.isDownloaded;
    }

    public final void setDownloaded(boolean z) {
        this.isDownloaded = z;
    }

    /* renamed from: isDownloading, reason: from getter */
    public final boolean getIsDownloading() {
        return this.isDownloading;
    }

    public final void setDownloading(boolean z) {
        this.isDownloading = z;
    }

    public final ComposerConfig getSmallItemConfig() {
        return (ComposerConfig) ZeusTransformUtils.preCheckCast(s.h(this.composerConfigList), ComposerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final List<ComposerConfig> getComposerConfigList() {
        return this.composerConfigList;
    }

    public final void setComposerConfigList(List<ComposerConfig> list) {
        List<ComposerConfig> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(list2, "<set-?>");
        this.composerConfigList = list2;
    }

    public final List<Sticker> getSubStickers() {
        return this.subStickers;
    }

    public final void setSubStickers(List<Sticker> list) {
        this.subStickers = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final ArrayList<String> getUpdateKeys() {
        return this.updateKeys;
    }

    public final void setUpdateKeys(ArrayList<String> arrayList) {
        l.d(arrayList, "<set-?>");
        this.updateKeys = arrayList;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final ArrayList<Integer> getCoexistGroup() {
        return this.coexistGroup;
    }

    public final void setCoexistGroup(ArrayList<Integer> arrayList) {
        l.d(arrayList, "<set-?>");
        this.coexistGroup = arrayList;
    }

    /* renamed from: isWithoutFace, reason: from getter */
    public final Boolean getIsWithoutFace() {
        return this.isWithoutFace;
    }

    public final void setWithoutFace(Boolean bool) {
        this.isWithoutFace = bool;
    }

    /* renamed from: isBlessing, reason: from getter */
    public final boolean getIsBlessing() {
        return this.isBlessing;
    }

    public final void setBlessing(boolean z) {
        this.isBlessing = z;
    }

    public final boolean getGame() {
        return this.game;
    }

    public final void setGame(boolean z) {
        this.game = z;
    }

    /* renamed from: isVideoUsedSticker, reason: from getter */
    public final boolean getIsVideoUsedSticker() {
        return this.isVideoUsedSticker;
    }

    public final void setVideoUsedSticker(boolean z) {
        this.isVideoUsedSticker = z;
    }

    public final String getParentResId() {
        return this.parentResId;
    }

    public final void setParentResId(String str) {
        this.parentResId = str;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setDefault(boolean z) {
        this.default = z;
    }

    public final boolean getDefault() {
        try {
            if (this.extra != null) {
                JsonElement parse = new JsonParser().parse(this.extra);
                l.b(parse, "JsonParser().parse(extra)");
                JsonElement jsonElement = parse.getAsJsonObject().get(Constants.DEFAULT_GROUP);
                if (jsonElement != null) {
                    return jsonElement.getAsBoolean();
                }
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public final void setVideoTag(String str) {
        l.d(str, "<set-?>");
        this.videoTag = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        if (r1 != null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getVideoTag() {
        /*
            r5 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = r5.videoTag
            java.lang.Class<java.lang.CharSequence> r2 = java.lang.CharSequence.class
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L60
            java.lang.String r1 = r5.videoTag
            java.lang.String r2 = r5.extra     // Catch: java.lang.Exception -> L3f
            if (r2 == 0) goto L43
            com.google.gson.JsonParser r2 = new com.google.gson.JsonParser     // Catch: java.lang.Exception -> L3f
            r2.<init>()     // Catch: java.lang.Exception -> L3f
            java.lang.String r4 = r5.extra     // Catch: java.lang.Exception -> L3f
            com.google.gson.JsonElement r2 = r2.parse(r4)     // Catch: java.lang.Exception -> L3f
            java.lang.String r4 = "JsonParser().parse(extra)"
            kotlin.jvm.internal.l.b(r2, r4)     // Catch: java.lang.Exception -> L3f
            com.google.gson.JsonObject r2 = r2.getAsJsonObject()     // Catch: java.lang.Exception -> L3f
            java.lang.String r4 = "video_tag"
            com.google.gson.JsonElement r2 = r2.get(r4)     // Catch: java.lang.Exception -> L3f
            if (r2 == 0) goto L3d
            java.lang.String r1 = r2.getAsString()     // Catch: java.lang.Exception -> L3f
            if (r1 == 0) goto L3d
            goto L43
        L3d:
            r1 = r0
            goto L43
        L3f:
            r2 = move-exception
            r2.printStackTrace()
        L43:
            java.lang.Class<java.lang.CharSequence> r2 = java.lang.CharSequence.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L62
            com.bytedance.android.livesdkapi.depend.model.Sticker$ComposerConfig r1 = r5.getSmallItemConfig()
            if (r1 == 0) goto L5e
            java.lang.String r1 = r1.getTag()
            if (r1 == 0) goto L5e
            r0 = r1
        L5e:
            r1 = r0
            goto L62
        L60:
            java.lang.String r1 = r5.videoTag
        L62:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.depend.model.Sticker.getVideoTag():java.lang.String");
    }

    public final String getSdkExtra() {
        return this.sdkExtra;
    }

    public final void setSdkExtra(String str) {
        this.sdkExtra = str;
    }

    public final StickerSDKExtra getSdkExtraModel() {
        return this.sdkExtraModel;
    }

    public final void setSdkExtraModel(StickerSDKExtra stickerSDKExtra) {
        this.sdkExtraModel = stickerSDKExtra;
    }

    public final EffectGameInfo getGameInfo() {
        return this.gameInfo;
    }

    public final void setGameInfo(EffectGameInfo effectGameInfo) {
        l.d(effectGameInfo, "<set-?>");
        this.gameInfo = effectGameInfo;
    }

    /* compiled from: Sticker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/Sticker$StickerSDKExtra;", "", "()V", "isAudioEffect", "", "()Z", "setAudioEffect", "(Z)V", "livebase_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class StickerSDKExtra {

        @SerializedName("audio_effect")
        private boolean isAudioEffect;

        /* renamed from: isAudioEffect, reason: from getter */
        public final boolean getIsAudioEffect() {
            return this.isAudioEffect;
        }

        public final void setAudioEffect(boolean z) {
            this.isAudioEffect = z;
        }
    }

    public final boolean isSubItem() {
        return this.parentResId != null;
    }

    /* compiled from: Sticker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;", "", "()V", "defaultValue", "", "getDefaultValue", "()I", "setDefaultValue", "(I)V", "doubleDirection", "", "getDoubleDirection", "()Z", "setDoubleDirection", "(Z)V", "maxValue", "getMaxValue", "setMaxValue", "minValue", "getMinValue", "setMinValue", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "tag", "getTag", "setTag", "livebase_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ComposerConfig {

        @SerializedName("value")
        private int defaultValue;

        @SerializedName("doubleDirection")
        private boolean doubleDirection;

        @SerializedName("name")
        private String name = "";

        @SerializedName("tag")
        private String tag = "";

        @SerializedName("max")
        private int maxValue = 100;

        @SerializedName("min")
        private int minValue = 100;

        public final String getName() {
            return this.name;
        }

        public final void setName(String str) {
            l.d(str, "<set-?>");
            this.name = str;
        }

        public final int getDefaultValue() {
            return this.defaultValue;
        }

        public final void setDefaultValue(int i) {
            this.defaultValue = i;
        }

        public final String getTag() {
            return this.tag;
        }

        public final void setTag(String str) {
            l.d(str, "<set-?>");
            this.tag = str;
        }

        public final int getMaxValue() {
            return this.maxValue;
        }

        public final void setMaxValue(int i) {
            this.maxValue = i;
        }

        public final int getMinValue() {
            return this.minValue;
        }

        public final void setMinValue(int i) {
            this.minValue = i;
        }

        public final boolean getDoubleDirection() {
            return this.doubleDirection;
        }

        public final void setDoubleDirection(boolean z) {
            this.doubleDirection = z;
        }
    }

    /* compiled from: Sticker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010'\u001a\u00020\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001a\u0010!\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR\u001a\u0010$\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010\u0011¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/Sticker$EffectGameInfo;", "", "()V", "guide_name", "", "getGuide_name", "()Ljava/lang/String;", "setGuide_name", "(Ljava/lang/String;)V", "guide_res_path", "getGuide_res_path", "setGuide_res_path", "guide_show_count", "", "getGuide_show_count", "()I", "setGuide_show_count", "(I)V", "guide_url", "getGuide_url", "setGuide_url", "loadgame_when_guide", "", "getLoadgame_when_guide", "()Z", "setLoadgame_when_guide", "(Z)V", "need_beat", "getNeed_beat", "setNeed_beat", "need_bgmusic", "getNeed_bgmusic", "setNeed_bgmusic", "support_effect_mix_stream", "getSupport_effect_mix_stream", "setSupport_effect_mix_stream", "support_mode", "getSupport_mode", "setSupport_mode", "isGuideDownloaded", "livebase_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class EffectGameInfo {
        private int guide_show_count;
        private boolean loadgame_when_guide;
        private boolean need_beat;
        private boolean need_bgmusic;
        private boolean support_effect_mix_stream;
        private int support_mode;
        private String guide_url = "";
        private String guide_name = "";
        private String guide_res_path = "";

        public final String getGuide_url() {
            return this.guide_url;
        }

        public final void setGuide_url(String str) {
            l.d(str, "<set-?>");
            this.guide_url = str;
        }

        public final String getGuide_name() {
            return this.guide_name;
        }

        public final void setGuide_name(String str) {
            l.d(str, "<set-?>");
            this.guide_name = str;
        }

        public final int getGuide_show_count() {
            return this.guide_show_count;
        }

        public final void setGuide_show_count(int i) {
            this.guide_show_count = i;
        }

        public final boolean getLoadgame_when_guide() {
            return this.loadgame_when_guide;
        }

        public final void setLoadgame_when_guide(boolean z) {
            this.loadgame_when_guide = z;
        }

        public final boolean getNeed_beat() {
            return this.need_beat;
        }

        public final void setNeed_beat(boolean z) {
            this.need_beat = z;
        }

        public final boolean getNeed_bgmusic() {
            return this.need_bgmusic;
        }

        public final void setNeed_bgmusic(boolean z) {
            this.need_bgmusic = z;
        }

        public final int getSupport_mode() {
            return this.support_mode;
        }

        public final void setSupport_mode(int i) {
            this.support_mode = i;
        }

        public final boolean getSupport_effect_mix_stream() {
            return this.support_effect_mix_stream;
        }

        public final void setSupport_effect_mix_stream(boolean z) {
            this.support_effect_mix_stream = z;
        }

        public final String getGuide_res_path() {
            return this.guide_res_path;
        }

        public final void setGuide_res_path(String str) {
            l.d(str, "<set-?>");
            this.guide_res_path = str;
        }

        public final boolean isGuideDownloaded() {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.guide_url, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!(charSequence == null || n.a(charSequence))) {
                CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(this.guide_res_path, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if ((charSequence2 == null || n.a(charSequence2)) || !new File(this.guide_res_path).exists()) {
                    return false;
                }
            }
            return true;
        }
    }

    public int hashCode() {
        return Long.valueOf(this.id).hashCode();
    }

    public boolean equals(Object other) {
        if (((Sticker) ZeusTransformUtils.preCheckCast(this, Sticker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == other) {
            return true;
        }
        if (!l.a(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        if (other != null) {
            return this.id == ((Sticker) ZeusTransformUtils.preCheckCast(other, Sticker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).id;
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.Sticker");
    }

    /* compiled from: Sticker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/Sticker$Companion;", "", "()V", "ID_NO_STICKER", "", "STICKER_FEATURE_BEAUTY", "", "STICKER_FEATURE_FILTER", "STICKER_FEATURE_GESTURE", "STICKER_FEATURE_MAKEUPS", "equals", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "sticker1", "livebase_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final boolean equals(Sticker sticker, Sticker sticker1) {
            return (sticker == null || sticker1 == null || sticker1.getId() != sticker.getId()) ? false : true;
        }
    }
}
