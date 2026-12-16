package com.bytedance.android.live.effect;

import android.content.Context;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys;
import com.bytedance.android.live.effect.model.FilterModel;
import com.bytedance.android.live.effect.model.LocalFilterModel;
import com.bytedance.android.live.effect.utils.EffectLogHelper;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: LiveFilterManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static String f3988a;

    /* renamed from: b, reason: collision with root package name */
    private final List<FilterModel> f3989b;

    /* renamed from: c, reason: collision with root package name */
    private com.ss.android.ugc.effectmanager.e f3990c;
    private final List<a> d;
    private final List<b> e;
    private String f;
    private String g;

    /* compiled from: LiveFilterManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(int i);

        void b(int i);
    }

    /* compiled from: LiveFilterManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void c(boolean z);
    }

    static /* synthetic */ void a(h hVar, com.ss.android.ugc.effectmanager.effect.b.c cVar) {
        hVar.a((com.ss.android.ugc.effectmanager.effect.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.android.ugc.effectmanager.effect.b.c.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ void a(h hVar, List list) {
        hVar.a((List<Effect>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    static {
        f3988a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_effect_filter_panel, "string", "ttlive_effect_live_effect_filter_panel"));
        if (LiveEffectContext.f().b().a()) {
            f3988a = "mtfeature";
        }
        if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.effect.base.a.a.f3844a.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() < 0) {
            com.bytedance.android.live.effect.base.a.a.f3844a.setValue(0);
            com.bytedance.android.live.effect.base.a.a.f3846c.setValue(Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveFilterManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private static final h f4002a = new h();
    }

    public static final h a() {
        return c.f4002a;
    }

    private h() {
        this.f3990c = LiveEffectContext.f().a();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f3989b = new ArrayList();
        f();
    }

    public void a(b bVar) {
        this.e.add((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
    }

    public void b(b bVar) {
        this.e.remove((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
    }

    public void a(FilterModel filterModel) {
        if (filterModel.getFilterType() != 2) {
            return;
        }
        a(filterModel.getEffect(), this.f3989b.indexOf(filterModel));
    }

    public List<FilterModel> b() {
        return this.f3989b;
    }

    public boolean b(FilterModel filterModel) {
        if (filterModel == null) {
            return false;
        }
        if (filterModel.getFilterType() != 2) {
            return true;
        }
        if (com.ss.android.ugc.effectmanager.b.a() && filterModel.getEffect() != null) {
            return this.f3990c != null && com.ss.android.ugc.effectmanager.b.b().a(this.f3990c, filterModel.getEffect());
        }
        com.ss.android.ugc.effectmanager.e eVar = this.f3990c;
        return eVar != null && eVar.a(filterModel.getEffect());
    }

    public boolean c(FilterModel filterModel) {
        com.ss.android.ugc.effectmanager.e eVar;
        return filterModel.getFilterType() == 2 && (eVar = this.f3990c) != null && eVar.b(filterModel.getEffect());
    }

    private void f() {
        this.f3989b.clear();
        LocalFilterModel localFilterModel = new LocalFilterModel();
        localFilterModel.setId("0");
        localFilterModel.setName(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_filter_name_normal, "string", "ttlive_effect_live_filter_name_normal")));
        localFilterModel.setCoverResId(ZeusTransformUtils.mapRes(R.drawable.ttlive_effect_img_karaoke_fx_none, "drawable", "ttlive_effect_img_karaoke_fx_none"));
        localFilterModel.setFilterFilePath("");
        FilterModel filterModel = new FilterModel();
        filterModel.setFilterType(0);
        filterModel.setLocalFilter(localFilterModel);
        this.f3989b.add(filterModel);
    }

    public void c() {
        if ((!((Boolean) ZeusTransformUtils.preCheckCast(LiveEffectSettingKeys.ENABLE_EFFECT_TOOL_DIALOG.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || com.bytedance.android.live.m.b.b()) && this.f3990c != null) {
            final long currentTimeMillis = System.currentTimeMillis();
            com.ss.android.ugc.effectmanager.effect.b.c cVar = new com.ss.android.ugc.effectmanager.effect.b.c() { // from class: com.bytedance.android.live.effect.h.1
                public /* synthetic */ void a(Object obj) {
                    a((EffectChannelResponse) ZeusTransformUtils.preCheckCast(obj, EffectChannelResponse.class, "com.byted.broadcast.lite"));
                }

                public void a(EffectChannelResponse effectChannelResponse) {
                    if (effectChannelResponse == null || Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                        return;
                    }
                    if (effectChannelResponse.getPanelModel().getTags().contains("new")) {
                        h.this.f = effectChannelResponse.getPanelModel().getId();
                        h.this.g = effectChannelResponse.getPanelModel().getTags_updated_at();
                    }
                    h.a(h.this, effectChannelResponse.getAllCategoryEffects());
                    EffectLogHelper.a(currentTimeMillis);
                }

                public void a(com.ss.android.ugc.effectmanager.common.c.a aVar) {
                    h.this.a(false);
                }
            };
            if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                this.f3990c.a(f3988a, new com.ss.android.ugc.effectmanager.effect.b.a(this, cVar) { // from class: com.bytedance.android.live.effect.h.2

                    /* renamed from: a, reason: collision with root package name */
                    final /* synthetic */ com.ss.android.ugc.effectmanager.effect.b.c f3993a;

                    /* renamed from: b, reason: collision with root package name */
                    final /* synthetic */ h f3994b;

                    {
                        com.ss.android.ugc.effectmanager.effect.b.c cVar2 = (com.ss.android.ugc.effectmanager.effect.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.android.ugc.effectmanager.effect.b.c.class, "com.byted.broadcast.lite");
                        this.f3994b = this;
                        this.f3993a = cVar2;
                    }

                    public void a(boolean z) {
                        if (z) {
                            this.f3994b.f3990c.a(h.f3988a, false, this.f3993a);
                        } else {
                            h.a(this.f3994b, this.f3993a);
                        }
                    }

                    public void a(com.ss.android.ugc.effectmanager.common.c.a aVar) {
                        this.f3994b.f3990c.a(h.f3988a, false, this.f3993a);
                    }
                });
            } else {
                a(cVar);
            }
        }
    }

    private void a(com.ss.android.ugc.effectmanager.effect.b.c cVar) {
        this.f3990c.a(f3988a, new com.ss.android.ugc.effectmanager.effect.b.c(this, (com.ss.android.ugc.effectmanager.effect.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.android.ugc.effectmanager.effect.b.c.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.live.effect.h.3

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.ss.android.ugc.effectmanager.effect.b.c f3995a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f3996b;

            {
                com.ss.android.ugc.effectmanager.effect.b.c cVar2 = (com.ss.android.ugc.effectmanager.effect.b.c) ZeusTransformUtils.wrapperContextForParams(r4, com.ss.android.ugc.effectmanager.effect.b.c.class, "com.byted.broadcast.lite");
                this.f3996b = this;
                this.f3995a = cVar2;
            }

            public /* synthetic */ void a(Object obj) {
                a((EffectChannelResponse) ZeusTransformUtils.preCheckCast(obj, EffectChannelResponse.class, "com.byted.broadcast.lite"));
            }

            public void a(EffectChannelResponse effectChannelResponse) {
                this.f3995a.a(effectChannelResponse);
            }

            public void a(com.ss.android.ugc.effectmanager.common.c.a aVar) {
                this.f3996b.f3990c.a(h.f3988a, false, this.f3995a);
            }
        });
    }

    private void a(List<Effect> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        f();
        for (int i = 0; i < list2.size(); i++) {
            Effect effect = (Effect) ZeusTransformUtils.preCheckCast(list2.get(i), Effect.class, "com.byted.broadcast.lite");
            FilterModel filterModel = new FilterModel();
            filterModel.setFilterType(2);
            filterModel.setEffect(effect);
            filterModel.setFilterConfig(effect.getExtra());
            filterModel.setTags(effect.getTags());
            if (com.ss.android.ugc.effectmanager.b.a()) {
                if (this.f3990c != null && !com.ss.android.ugc.effectmanager.b.b().a(this.f3990c, effect)) {
                    a(effect, i);
                }
            } else {
                com.ss.android.ugc.effectmanager.e eVar = this.f3990c;
                if (eVar != null && !eVar.a(effect) && !this.f3990c.b(effect)) {
                    a(effect, i);
                }
            }
            this.f3989b.add(filterModel);
            d(filterModel);
        }
        a(true);
    }

    private void d(final FilterModel filterModel) {
        if (filterModel.getEffect().getTags().contains("new")) {
            a().a(filterModel.getEffect().getId(), filterModel.getEffect().getTagsUpdatedAt(), new com.ss.android.ugc.effectmanager.effect.b.e() { // from class: com.bytedance.android.live.effect.h.4
                public void b() {
                    filterModel.setNew(true);
                }

                public void a() {
                    filterModel.setNew(false);
                }
            });
        }
    }

    private void a(Effect effect, final int i) {
        if (effect == null || !NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            return;
        }
        this.f3990c.a(effect, new com.ss.android.ugc.effectmanager.effect.b.d() { // from class: com.bytedance.android.live.effect.h.5
            public void b(Effect effect2) {
            }

            public /* synthetic */ void a(Object obj) {
                a((Effect) ZeusTransformUtils.preCheckCast(obj, Effect.class, "com.byted.broadcast.lite"));
            }

            public void a(Effect effect2) {
                h.this.a(i, true);
            }

            public void a(Effect effect2, com.ss.android.ugc.effectmanager.common.c.a aVar) {
                h.this.a(i, false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (Lists.isEmpty(this.e)) {
            return;
        }
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).c(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, boolean z) {
        if (Lists.isEmpty(this.d)) {
            return;
        }
        for (int i2 = 0; i2 < this.d.size(); i2++) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(this.d.get(i2), a.class, "com.byted.broadcast.lite");
            if (z) {
                aVar.a(i);
            } else {
                aVar.b(i);
            }
        }
    }

    public void a(String str, String str2, com.ss.android.ugc.effectmanager.effect.b.e eVar) {
        com.ss.android.ugc.effectmanager.effect.b.e eVar2 = (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite");
        if (eVar2 == null) {
            return;
        }
        if (this.f3990c == null || str == null || str2 == null || TextUtils.equals("NULL", str2.toUpperCase())) {
            eVar2.a();
        } else {
            this.f3990c.a(str, str2, eVar2);
        }
    }

    public void a(String str, String str2, com.ss.android.ugc.effectmanager.effect.b.f fVar) {
        com.ss.android.ugc.effectmanager.effect.b.f fVar2 = (com.ss.android.ugc.effectmanager.effect.b.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.ss.android.ugc.effectmanager.effect.b.f.class, "com.byted.broadcast.lite");
        com.ss.android.ugc.effectmanager.e eVar = this.f3990c;
        if (eVar != null) {
            eVar.a(str, str2, fVar2);
        }
    }

    public void a(String str, boolean z) {
        if (this.f3989b == null || TextUtils.isEmpty(str)) {
            return;
        }
        Iterator<FilterModel> it = this.f3989b.iterator();
        while (it.hasNext()) {
            FilterModel filterModel = (FilterModel) ZeusTransformUtils.preCheckCast(it.next(), FilterModel.class, "com.byted.broadcast.lite");
            if (filterModel.getEffect() != null && str.equals(filterModel.getEffect().getId())) {
                filterModel.setNew(z);
                a(str, filterModel.getEffect().getTagsUpdatedAt(), (com.ss.android.ugc.effectmanager.effect.b.f) null);
            }
        }
    }

    public boolean d() {
        List<FilterModel> list = this.f3989b;
        if (list == null) {
            return false;
        }
        Iterator<FilterModel> it = list.iterator();
        while (it.hasNext()) {
            if (((FilterModel) ZeusTransformUtils.preCheckCast(it.next(), FilterModel.class, "com.byted.broadcast.lite")).isNew()) {
                return true;
            }
        }
        return false;
    }
}
