package com.ss.android.ugc.effectmanager.effect.model.template;

import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectPanelModel;
import com.ss.ugc.effectplatform.model.PanelInfoModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PanelInfoModelTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0019H\u0016R*\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR2\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R2\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/ss/android/ugc/effectmanager/effect/model/template/PanelInfoModelTemplate;", "Lcom/ss/ugc/effectplatform/model/PanelInfoModel;", "kPanelModel", "(Lcom/ss/ugc/effectplatform/model/PanelInfoModel;)V", "value", "Lcom/ss/android/ugc/effectmanager/effect/model/CategoryEffectModel;", "categoryEffectModel", "getCategoryEffectModel", "()Lcom/ss/android/ugc/effectmanager/effect/model/CategoryEffectModel;", "setCategoryEffectModel", "(Lcom/ss/android/ugc/effectmanager/effect/model/CategoryEffectModel;)V", "", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectCategoryModel;", "categoryList", "getCategoryList", "()Ljava/util/List;", "setCategoryList", "(Ljava/util/List;)V", "getKPanelModel", "()Lcom/ss/ugc/effectplatform/model/PanelInfoModel;", "", "urlPrefix", "getUrlPrefix", "setUrlPrefix", "getPanel", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectPanelModel;", "getRecID", "setPanel", "", "panel", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.android.ugc.effectmanager.effect.model.a.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class PanelInfoModelTemplate extends PanelInfoModel {
    private CategoryEffectModel categoryEffectModel;
    private List<EffectCategoryModel> categoryList;
    private final transient PanelInfoModel kPanelModel;
    private List<String> urlPrefix;

    /* JADX WARN: Multi-variable type inference failed */
    public PanelInfoModelTemplate() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public PanelInfoModelTemplate(PanelInfoModel panelInfoModel) {
        super(null, null, null, null, null, null, null, null, 255, null);
        this.kPanelModel = panelInfoModel;
        this.categoryList = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.urlPrefix = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ PanelInfoModelTemplate(PanelInfoModel panelInfoModel, int i, g gVar) {
        this((i & 1) != 0 ? (PanelInfoModel) ZeusTransformUtils.preCheckCast(null, PanelInfoModel.class, "com.byted.broadcast.lite") : panelInfoModel);
    }

    public PanelInfoModel getKPanelModel() {
        return this.kPanelModel;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r1 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel> getCategoryList() {
        /*
            r6 = this;
            com.ss.ugc.effectplatform.model.PanelInfoModel r0 = r6.getKPanelModel()
            if (r0 == 0) goto Ld
            java.util.List r1 = r0.getCategory_list()
            if (r1 == 0) goto Ld
            goto L11
        Ld:
            java.util.List r1 = super.getCategory_list()
        L11:
            java.lang.Class<java.util.Collection> r2 = java.util.Collection.class
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            r2 = r2 ^ 1
            if (r2 == 0) goto L86
            r2 = 0
            java.lang.Object r2 = r1.get(r2)
            java.lang.Class<com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel> r4 = com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r4)
            if (r2 == 0) goto L3b
            if (r1 == 0) goto L33
            goto L94
        L33:
            kotlin.u r0 = new kotlin.u
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel>"
            r0.<init>(r1)
            throw r0
        L3b:
            java.lang.Class<java.lang.Iterable> r2 = java.lang.Iterable.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.s.a(r1, r4)
            r2.<init>(r4)
            java.lang.Class<java.util.Collection> r4 = java.util.Collection.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r3)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r1 = r1.iterator()
        L5a:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L75
            java.lang.Object r4 = r1.next()
            java.lang.Class<com.ss.ugc.effectplatform.model.EffectCategoryModel> r5 = com.ss.ugc.effectplatform.model.EffectCategoryModel.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r3)
            com.ss.ugc.effectplatform.model.EffectCategoryModel r4 = (com.ss.ugc.effectplatform.model.EffectCategoryModel) r4
            com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel r5 = new com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel
            r5.<init>(r4)
            r2.add(r5)
            goto L5a
        L75:
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r1, r3)
            java.util.List r1 = (java.util.List) r1
            if (r0 == 0) goto L82
            r0.setCategory_list(r1)
        L82:
            super.setCategory_list(r1)
            goto L94
        L86:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r3)
            r1 = r0
            java.util.List r1 = (java.util.List) r1
        L94:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.effect.model.template.PanelInfoModelTemplate.getCategoryList():java.util.List");
    }

    public void setCategoryList(List<EffectCategoryModel> list) {
        List<EffectCategoryModel> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        this.categoryList = value;
        PanelInfoModel kPanelModel = getKPanelModel();
        if (kPanelModel != null) {
            kPanelModel.setCategory_list(value);
        }
        super.setCategory_list(value);
    }

    public CategoryEffectModel getCategoryEffectModel() {
        com.ss.ugc.effectplatform.model.CategoryEffectModel category_effects;
        PanelInfoModel kPanelModel = getKPanelModel();
        if (kPanelModel == null || (category_effects = kPanelModel.getCategory_effects()) == null) {
            category_effects = super.getCategory_effects();
        }
        return new CategoryEffectModel(category_effects);
    }

    public void setCategoryEffectModel(CategoryEffectModel categoryEffectModel) {
        this.categoryEffectModel = categoryEffectModel;
        PanelInfoModel kPanelModel = getKPanelModel();
        if (kPanelModel != null) {
            kPanelModel.setCategory_effects((com.ss.ugc.effectplatform.model.CategoryEffectModel) ZeusTransformUtils.preCheckCast(categoryEffectModel, com.ss.ugc.effectplatform.model.CategoryEffectModel.class, "com.byted.broadcast.lite"));
        }
        super.setCategory_effects((com.ss.ugc.effectplatform.model.CategoryEffectModel) ZeusTransformUtils.preCheckCast(categoryEffectModel, com.ss.ugc.effectplatform.model.CategoryEffectModel.class, "com.byted.broadcast.lite"));
    }

    public List<String> getUrlPrefix() {
        List<String> url_prefix;
        PanelInfoModel kPanelModel = getKPanelModel();
        return (kPanelModel == null || (url_prefix = kPanelModel.getUrl_prefix()) == null) ? super.getUrl_prefix() : url_prefix;
    }

    public void setUrlPrefix(List<String> list) {
        List<String> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        this.urlPrefix = value;
        PanelInfoModel kPanelModel = getKPanelModel();
        if (kPanelModel != null) {
            kPanelModel.setUrl_prefix(value);
        }
        super.setUrl_prefix(value);
    }

    public EffectPanelModel getPanel() {
        com.ss.ugc.effectplatform.model.EffectPanelModel panel;
        PanelInfoModel kPanelModel = getKPanelModel();
        if (kPanelModel == null || (panel = kPanelModel.getPanel()) == null) {
            panel = super.getPanel();
        }
        return new EffectPanelModel(panel);
    }

    public void setPanel(EffectPanelModel panel) {
        PanelInfoModel kPanelModel = getKPanelModel();
        if (kPanelModel != null) {
            kPanelModel.setEffect_panel((com.ss.ugc.effectplatform.model.EffectPanelModel) ZeusTransformUtils.preCheckCast(panel, com.ss.ugc.effectplatform.model.EffectPanelModel.class, "com.byted.broadcast.lite"));
        }
        super.setEffect_panel((com.ss.ugc.effectplatform.model.EffectPanelModel) ZeusTransformUtils.preCheckCast(panel, com.ss.ugc.effectplatform.model.EffectPanelModel.class, "com.byted.broadcast.lite"));
    }

    public String getRecID() {
        PanelInfoModel.Extra extra = getExtra();
        if (extra != null) {
            return extra.getRec_id();
        }
        return null;
    }
}
