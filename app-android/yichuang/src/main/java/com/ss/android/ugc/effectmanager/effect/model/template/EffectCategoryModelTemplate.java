package com.ss.android.ugc.effectmanager.effect.model.template;

import com.ss.ugc.effectplatform.model.EffectCategoryModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: EffectCategoryModelTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R&\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR*\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/ss/android/ugc/effectmanager/effect/model/template/EffectCategoryModelTemplate;", "Lcom/ss/ugc/effectplatform/model/EffectCategoryModel;", "kCategoryModel", "(Lcom/ss/ugc/effectplatform/model/EffectCategoryModel;)V", "value", "", "isDefault", "()Z", "setDefault", "(Z)V", "getKCategoryModel", "()Lcom/ss/ugc/effectplatform/model/EffectCategoryModel;", "", "tagsUpdateTime", "getTagsUpdateTime", "()Ljava/lang/String;", "setTagsUpdateTime", "(Ljava/lang/String;)V", "setIsDefault", "", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.android.ugc.effectmanager.effect.model.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class EffectCategoryModelTemplate extends EffectCategoryModel {
    private boolean isDefault;
    private final transient EffectCategoryModel kCategoryModel;
    private String tagsUpdateTime;

    /* JADX WARN: Multi-variable type inference failed */
    public EffectCategoryModelTemplate() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public EffectCategoryModelTemplate(EffectCategoryModel effectCategoryModel) {
        super(null, null, null, null, null, null, null, null, false, null, 1023, null);
        this.kCategoryModel = effectCategoryModel;
    }

    public /* synthetic */ EffectCategoryModelTemplate(EffectCategoryModel effectCategoryModel, int i, g gVar) {
        this((i & 1) != 0 ? (EffectCategoryModel) ZeusTransformUtils.preCheckCast(null, EffectCategoryModel.class, "com.byted.broadcast.lite") : effectCategoryModel);
    }

    public EffectCategoryModel getKCategoryModel() {
        return this.kCategoryModel;
    }

    public String getTagsUpdateTime() {
        String tags_updated_at;
        EffectCategoryModel kCategoryModel = getKCategoryModel();
        return (kCategoryModel == null || (tags_updated_at = kCategoryModel.getTags_updated_at()) == null) ? super.getTags_updated_at() : tags_updated_at;
    }

    public void setTagsUpdateTime(String str) {
        this.tagsUpdateTime = str;
        EffectCategoryModel kCategoryModel = getKCategoryModel();
        if (kCategoryModel != null) {
            kCategoryModel.setTags_updated_at(str);
        }
        super.setTags_updated_at(str);
    }

    public boolean isDefault() {
        EffectCategoryModel kCategoryModel = getKCategoryModel();
        return kCategoryModel != null ? kCategoryModel.getIs_default() : super.getIs_default();
    }

    public void setDefault(boolean z) {
        this.isDefault = z;
        EffectCategoryModel kCategoryModel = getKCategoryModel();
        if (kCategoryModel != null) {
            kCategoryModel.set_default(z);
        }
        super.set_default(z);
    }

    public void setIsDefault(boolean isDefault) {
        EffectCategoryModel kCategoryModel = getKCategoryModel();
        if (kCategoryModel != null) {
            kCategoryModel.set_default(getIs_default());
        }
        super.set_default(getIs_default());
    }
}
