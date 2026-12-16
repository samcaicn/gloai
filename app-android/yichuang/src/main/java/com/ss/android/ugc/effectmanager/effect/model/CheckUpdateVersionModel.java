package com.ss.android.ugc.effectmanager.effect.model;

import com.ss.android.ugc.effectmanager.effect.model.template.CheckUpdateVersionModelTemplate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: CheckUpdateVersionModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005R(\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR(\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\fR(\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/ss/android/ugc/effectmanager/effect/model/CheckUpdateVersionModel;", "Lcom/ss/android/ugc/effectmanager/effect/model/template/CheckUpdateVersionModelTemplate;", "Ljava/io/Serializable;", "kUpdateModel", "Lcom/ss/ugc/effectplatform/model/CheckUpdateVersionModel;", "(Lcom/ss/ugc/effectplatform/model/CheckUpdateVersionModel;)V", "value", "", "cursor", "getCursor", "()Ljava/lang/String;", "setCursor", "(Ljava/lang/String;)V", "getKUpdateModel", "()Lcom/ss/ugc/effectplatform/model/CheckUpdateVersionModel;", "sorting_position", "getSorting_position", "setSorting_position", "version", "getVersion", "setVersion", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class CheckUpdateVersionModel extends CheckUpdateVersionModelTemplate implements Serializable {
    private final transient com.ss.ugc.effectplatform.model.CheckUpdateVersionModel kUpdateModel;

    /* JADX WARN: Multi-variable type inference failed */
    public CheckUpdateVersionModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ CheckUpdateVersionModel(com.ss.ugc.effectplatform.model.CheckUpdateVersionModel checkUpdateVersionModel, int i, g gVar) {
        this((i & 1) != 0 ? (com.ss.ugc.effectplatform.model.CheckUpdateVersionModel) ZeusTransformUtils.preCheckCast(null, com.ss.ugc.effectplatform.model.CheckUpdateVersionModel.class, "com.byted.broadcast.lite") : checkUpdateVersionModel);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.template.CheckUpdateVersionModelTemplate
    public com.ss.ugc.effectplatform.model.CheckUpdateVersionModel getKUpdateModel() {
        return this.kUpdateModel;
    }

    public CheckUpdateVersionModel(com.ss.ugc.effectplatform.model.CheckUpdateVersionModel checkUpdateVersionModel) {
        super(checkUpdateVersionModel);
        this.kUpdateModel = checkUpdateVersionModel;
        com.ss.ugc.effectplatform.model.CheckUpdateVersionModel kUpdateModel = getKUpdateModel();
        if (kUpdateModel != null) {
            String cursor = kUpdateModel.getCursor();
            if (cursor != null) {
                super.setCursor(cursor);
            }
            String sorting_position = kUpdateModel.getSorting_position();
            if (sorting_position != null) {
                super.setSorting_position(sorting_position);
            }
            String version = kUpdateModel.getVersion();
            if (version != null) {
                super.setVersion(version);
            }
        }
    }

    @Override // com.ss.ugc.effectplatform.model.CheckUpdateVersionModel
    public String getCursor() {
        String cursor;
        com.ss.ugc.effectplatform.model.CheckUpdateVersionModel kUpdateModel = getKUpdateModel();
        return (kUpdateModel == null || (cursor = kUpdateModel.getCursor()) == null) ? super.getCursor() : cursor;
    }

    @Override // com.ss.ugc.effectplatform.model.CheckUpdateVersionModel
    public void setCursor(String str) {
        com.ss.ugc.effectplatform.model.CheckUpdateVersionModel kUpdateModel = getKUpdateModel();
        if (kUpdateModel != null) {
            kUpdateModel.setCursor(str);
        }
        super.setCursor(str);
    }

    @Override // com.ss.ugc.effectplatform.model.CheckUpdateVersionModel
    public String getSorting_position() {
        String sorting_position;
        com.ss.ugc.effectplatform.model.CheckUpdateVersionModel kUpdateModel = getKUpdateModel();
        return (kUpdateModel == null || (sorting_position = kUpdateModel.getSorting_position()) == null) ? super.getSorting_position() : sorting_position;
    }

    @Override // com.ss.ugc.effectplatform.model.CheckUpdateVersionModel
    public void setSorting_position(String str) {
        com.ss.ugc.effectplatform.model.CheckUpdateVersionModel kUpdateModel = getKUpdateModel();
        if (kUpdateModel != null) {
            kUpdateModel.setSorting_position(str);
        }
        super.setSorting_position(str);
    }

    @Override // com.ss.ugc.effectplatform.model.CheckUpdateVersionModel
    public String getVersion() {
        String version;
        com.ss.ugc.effectplatform.model.CheckUpdateVersionModel kUpdateModel = getKUpdateModel();
        return (kUpdateModel == null || (version = kUpdateModel.getVersion()) == null) ? super.getVersion() : version;
    }

    @Override // com.ss.ugc.effectplatform.model.CheckUpdateVersionModel
    public void setVersion(String str) {
        com.ss.ugc.effectplatform.model.CheckUpdateVersionModel kUpdateModel = getKUpdateModel();
        if (kUpdateModel != null) {
            kUpdateModel.setVersion(str);
        }
        super.setVersion(str);
    }
}
