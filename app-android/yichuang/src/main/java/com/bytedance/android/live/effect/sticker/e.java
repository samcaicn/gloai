package com.bytedance.android.live.effect.sticker;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.i;
import com.bytedance.android.live.effect.LiveSmallItemBeautyHelper;
import com.bytedance.android.live.effect.utils.LiveEffectExtraHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: LiveStickerUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e {
    public static i a(UrlModel urlModel) {
        if (urlModel == null) {
            return new i();
        }
        i iVar = new i();
        iVar.a(urlModel.getUri());
        iVar.a(urlModel.getUrlList());
        return iVar;
    }

    public static UrlModel a(i iVar) {
        if (iVar == null) {
            return new UrlModel();
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(iVar.a());
        urlModel.setUrlList(iVar.b());
        return urlModel;
    }

    public static void a(Sticker sticker) {
        if (sticker == null || StringUtils.isEmpty(sticker.getSdkExtra())) {
            return;
        }
        sticker.setSdkExtraModel((Sticker.StickerSDKExtra) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(sticker.getSdkExtra(), Sticker.StickerSDKExtra.class), Sticker.StickerSDKExtra.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.bytedance.android.live.effect.sticker.e$1] */
    public static void b(Sticker sticker) {
        if (sticker == null || StringUtils.isEmpty(sticker.getExtra())) {
            return;
        }
        try {
            JsonObject asJsonObject = new JsonParser().parse(sticker.getExtra()).getAsJsonObject();
            if (asJsonObject.has("RepelPanel")) {
                sticker.setStickerFeature(asJsonObject.get("RepelPanel").getAsInt());
            }
            if (asJsonObject.has("is_blessing_sticker")) {
                sticker.setBlessing(asJsonObject.get("is_blessing_sticker").getAsBoolean());
            }
            if (asJsonObject.has("game")) {
                sticker.setGame(asJsonObject.get("game").getAsBoolean());
            }
            if (asJsonObject.has("video_tag")) {
                sticker.setVideoTag(asJsonObject.get("video_tag").getAsString());
            }
            if (asJsonObject.has("beautyConfig")) {
                List list = (List) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(new JsonParser().parse(asJsonObject.get("beautyConfig").getAsString()).getAsJsonObject().getAsJsonArray("items"), new TypeToken<List<Sticker.ComposerConfig>>() { // from class: com.bytedance.android.live.effect.sticker.e.1
                }.getType()), List.class, "com.byted.broadcast.lite");
                sticker.setComposerConfigList(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    sticker.getUpdateKeys().add(((Sticker.ComposerConfig) ZeusTransformUtils.preCheckCast(it.next(), Sticker.ComposerConfig.class, "com.byted.broadcast.lite")).getTag());
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static Sticker a(Effect effect) {
        Sticker sticker = new Sticker();
        sticker.setIcon(a(effect.getIconUrl()));
        sticker.setId(Long.valueOf(effect.getEffectId()).longValue());
        sticker.setRealId(effect.getId());
        sticker.setEffectId(effect.getEffectId());
        sticker.setUnzipPath(effect.getUnzipPath());
        sticker.setHint(effect.getHint());
        sticker.setDownloaded(effect.isDownloaded());
        sticker.setTags(effect.getTags());
        sticker.setTagsUpdatedAt(effect.getTagsUpdatedAt());
        sticker.setTypes(effect.getTypes());
        sticker.setName(effect.getName());
        sticker.setEffect(effect);
        sticker.setExtra(effect.getExtra());
        sticker.setComposerConfigList(LiveSmallItemBeautyHelper.f4003a.a(effect.getExtra()));
        sticker.setSdkExtra(effect.getSdkExtra());
        b(sticker);
        a(sticker);
        return LiveEffectExtraHelper.f4033a.a(sticker.getEffect(), sticker);
    }

    public static Effect c(Sticker sticker) {
        if (sticker.getEffect() != null) {
            return sticker.getEffect();
        }
        Effect effect = new Effect();
        effect.setId(sticker.getRealId());
        effect.setEffectId(sticker.getEffectId());
        effect.setIconUrl(a(sticker.getIcon()));
        effect.setUnzipPath(sticker.getUnzipPath());
        effect.setHint(sticker.getHint());
        effect.setTags(sticker.getTags());
        effect.setDownloaded(sticker.isDownloaded());
        effect.setEffectId(sticker.getEffectId());
        effect.setTagsUpdatedAt(sticker.getTagsUpdatedAt());
        effect.setExtra(sticker.getExtra());
        effect.setTypes(sticker.getTypes());
        effect.setSdkExtra(sticker.getSdkExtra());
        return effect;
    }
}
