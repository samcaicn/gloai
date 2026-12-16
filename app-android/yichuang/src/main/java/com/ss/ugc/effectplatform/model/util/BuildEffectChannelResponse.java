package com.ss.ugc.effectplatform.model.util;

import c.a.e.b;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.EffectCategoryModel;
import com.ss.ugc.effectplatform.model.EffectCategoryResponse;
import com.ss.ugc.effectplatform.model.EffectChannelModel;
import com.ss.ugc.effectplatform.model.EffectChannelResponse;
import com.ss.ugc.effectplatform.model.UrlModel;
import com.ss.ugc.effectplatform.util.EffectUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: BuildEffectChannelResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ*\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u0012H\u0002J*\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u0012H\u0002J(\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u0012H\u0002J*\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\r2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/ss/ugc/effectplatform/model/util/BuildEffectChannelResponse;", "", "panel", "", "fileDirectory", "isCache", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "buildChannelResponse", "Lcom/ss/ugc/effectplatform/model/EffectChannelResponse;", "channelModel", "Lcom/ss/ugc/effectplatform/model/EffectChannelModel;", "getCategoryAllEffects", "", "Lcom/ss/ugc/effectplatform/model/Effect;", "categoryModel", "Lcom/ss/ugc/effectplatform/model/EffectCategoryModel;", "effectMap", "", "getChildEffect", "", "allEffect", "getEffect", "effectId", "initCategory", "Lcom/ss/ugc/effectplatform/model/EffectCategoryResponse;", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.model.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class BuildEffectChannelResponse {
    public static final a a = new a(null);
    private final String b;
    private final String c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f1133d;

    public BuildEffectChannelResponse(String panel, String fileDirectory, boolean z) {
        l.d(panel, "panel");
        l.d(fileDirectory, "fileDirectory");
        this.b = panel;
        this.c = fileDirectory;
        this.f1133d = z;
    }

    public final EffectChannelResponse a(EffectChannelModel channelModel) {
        l.d(channelModel, "channelModel");
        Map<String, ? extends Effect> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        Map<String, ? extends Effect> map2 = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        Iterator<Effect> it = channelModel.getEffect_list().iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) ZeusTransformUtils.preCheckCast(it.next(), Effect.class, "com.byted.broadcast.lite");
            map.put(effect.getEffect_id(), effect);
        }
        Iterator<Effect> it2 = channelModel.getCollection_list().iterator();
        while (it2.hasNext()) {
            Effect effect2 = (Effect) ZeusTransformUtils.preCheckCast(it2.next(), Effect.class, "com.byted.broadcast.lite");
            map2.put(effect2.getEffect_id(), effect2);
        }
        EffectChannelResponse effectChannelResponse = new EffectChannelResponse(null, null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null);
        effectChannelResponse.setPanel(this.b);
        effectChannelResponse.setVersion(channelModel.getVersion());
        effectChannelResponse.setAll_category_effects(channelModel.getEffect_list());
        effectChannelResponse.setCollection_list(channelModel.getCollection_list());
        effectChannelResponse.setUrl_prefix(channelModel.getUrl_prefix());
        effectChannelResponse.setCategory_responses(a(channelModel, map));
        a(channelModel.getEffect_list(), map2);
        effectChannelResponse.setPanel_model(channelModel.getPanel());
        effectChannelResponse.setFront_effect(a(channelModel.getFront_effect_id(), map));
        effectChannelResponse.setRear_effect(a(channelModel.getRear_effect_id(), map));
        if (!this.f1133d) {
            EffectUtils.a.a(this.c, this.b, channelModel.getEffect_list());
            EffectUtils.a.a(this.c, this.b, channelModel.getCollection_list());
        }
        return effectChannelResponse;
    }

    private final List<EffectCategoryResponse> a(EffectChannelModel effectChannelModel, Map<String, ? extends Effect> map) {
        List<String> url_list;
        List<String> url_list2;
        List<String> url_list3;
        List<String> url_list4;
        Map<String, ? extends Effect> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        List<EffectCategoryResponse> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        if (!((Collection) ZeusTransformUtils.preCheckCast(effectChannelModel.getCategory_list(), Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            Iterator<EffectCategoryModel> it = effectChannelModel.getCategory_list().iterator();
            while (it.hasNext()) {
                EffectCategoryModel effectCategoryModel = (EffectCategoryModel) ZeusTransformUtils.preCheckCast(it.next(), EffectCategoryModel.class, "com.byted.broadcast.lite");
                String str = null;
                EffectCategoryResponse effectCategoryResponse = new EffectCategoryResponse(null, null, null, null, null, null, null, null, null, null, null, false, null, 8191, null);
                effectCategoryResponse.setId(effectCategoryModel.getId());
                effectCategoryResponse.setName(effectCategoryModel.getName());
                effectCategoryResponse.setKey(effectCategoryModel.getKey());
                UrlModel icon = effectCategoryModel.getIcon();
                if (icon != null && (url_list3 = icon.getUrl_list()) != null && (!((Collection) ZeusTransformUtils.preCheckCast(url_list3, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                    UrlModel icon2 = effectCategoryModel.getIcon();
                    effectCategoryResponse.setIcon_normal_url((icon2 == null || (url_list4 = icon2.getUrl_list()) == null) ? null : (String) ZeusTransformUtils.preCheckCast(url_list4.get(0), String.class, "com.byted.broadcast.lite"));
                }
                UrlModel icon_selected = effectCategoryModel.getIcon_selected();
                if (icon_selected != null && (url_list = icon_selected.getUrl_list()) != null) {
                    if (!((Collection) ZeusTransformUtils.preCheckCast(url_list, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                        UrlModel icon_selected2 = effectCategoryModel.getIcon_selected();
                        if (icon_selected2 != null && (url_list2 = icon_selected2.getUrl_list()) != null) {
                            str = (String) ZeusTransformUtils.preCheckCast(url_list2.get(0), String.class, "com.byted.broadcast.lite");
                        }
                        effectCategoryResponse.setIcon_selected_url(str);
                    }
                }
                effectCategoryResponse.setTotal_effects(a(effectCategoryModel, map2));
                effectCategoryResponse.setTags(effectCategoryModel.getTags());
                effectCategoryResponse.setTags_update_time(effectCategoryModel.getTags_updated_at());
                effectCategoryResponse.setCollection_effect(effectChannelModel.getCollection_list());
                effectCategoryResponse.setExtra(effectCategoryModel.getExtra());
                effectCategoryResponse.set_default(effectCategoryModel.getIs_default());
                list.add(effectCategoryResponse);
            }
        }
        return list;
    }

    private final Effect a(String str, Map<String, ? extends Effect> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (str != null) {
            return (Effect) ZeusTransformUtils.preCheckCast(map2.get(str), Effect.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    /* compiled from: BuildEffectChannelResponse.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/model/util/BuildEffectChannelResponse$Companion;", "", "()V", "TAG", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.model.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    private final List<Effect> a(EffectCategoryModel effectCategoryModel, Map<String, ? extends Effect> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        List<Effect> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        if (effectCategoryModel.getEffects() == null) {
            b.a.a("BuildEffectChannelResponse", "categoryModel is null");
        }
        List<String> effects = effectCategoryModel.getEffects();
        if (effects != null) {
            Iterator<String> it = effects.iterator();
            while (it.hasNext()) {
                Effect effect = (Effect) ZeusTransformUtils.preCheckCast(map2.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")), Effect.class, "com.byted.broadcast.lite");
                if (effect != null) {
                    list.add(effect);
                }
            }
        }
        return list;
    }

    private final void a(List<? extends Effect> list, Map<String, ? extends Effect> map) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) ZeusTransformUtils.preCheckCast(it.next(), Effect.class, "com.byted.broadcast.lite");
            if (effect.getEffect_type() == 1) {
                List<? extends Effect> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                List<String> children = effect.getChildren();
                if (children == null) {
                    children = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                }
                Iterator<String> it2 = children.iterator();
                while (it2.hasNext()) {
                    Effect effect2 = (Effect) ZeusTransformUtils.preCheckCast(map2.get((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite")), Effect.class, "com.byted.broadcast.lite");
                    if (effect2 != null) {
                        list3.add(effect2);
                    }
                }
                effect.setChild_effects(list3);
            }
        }
    }
}
