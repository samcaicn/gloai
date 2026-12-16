package com.ss.android.ugc.effectmanager.effect.model.template;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.ugc.effectplatform.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: EffectTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 g2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001gB\u0011\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J\b\u0010a\u001a\u00020%H\u0016J\u0018\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020%H\u0016R&\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR6\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R&\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR&\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR&\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\fR&\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\fR&\u0010\"\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\n\"\u0004\b$\u0010\fR&\u0010&\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020%8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R&\u0010,\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R&\u00101\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\n\"\u0004\b3\u0010\fR&\u00104\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R&\u00107\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020%8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010(\"\u0004\b9\u0010*R&\u0010:\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010.\"\u0004\b<\u00100R&\u0010=\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010.\"\u0004\b?\u00100R&\u0010@\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\n\"\u0004\bB\u0010\fR&\u0010D\u001a\u00020C2\u0006\u0010\u0006\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR&\u0010H\u001a\u00020C2\u0006\u0010\u0006\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010E\"\u0004\bI\u0010GR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR*\u0010L\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\n\"\u0004\bN\u0010\fR*\u0010O\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\n\"\u0004\bQ\u0010\fR&\u0010S\u001a\u00020R2\u0006\u0010\u0006\u001a\u00020R8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR&\u0010X\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\n\"\u0004\bZ\u0010\fR&\u0010[\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\n\"\u0004\b]\u0010\fR&\u0010^\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\n\"\u0004\b`\u0010\f¨\u0006h"}, d2 = {"Lcom/ss/android/ugc/effectmanager/effect/model/template/EffectTemplate;", "Lcom/ss/ugc/effectplatform/model/Effect;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "kEffect", "(Lcom/ss/ugc/effectplatform/model/Effect;)V", "value", "", "adRawData", "getAdRawData", "()Ljava/lang/String;", "setAdRawData", "(Ljava/lang/String;)V", "", "bindIds", "getBindIds", "()Ljava/util/List;", "setBindIds", "(Ljava/util/List;)V", "childEffects_Own", "getChildEffects_Own", "setChildEffects_Own", "composerParams", "getComposerParams", "setComposerParams", "designerEncryptedId", "getDesignerEncryptedId", "setDesignerEncryptedId", "designerId", "getDesignerId", "setDesignerId", "devicePlatform", "getDevicePlatform", "setDevicePlatform", "effectId", "getEffectId", "setEffectId", "", "effectType", "getEffectType", "()I", "setEffectType", "(I)V", "Lcom/ss/android/ugc/effectmanager/common/model/UrlModel;", "fileUrl", "getFileUrl", "()Lcom/ss/android/ugc/effectmanager/common/model/UrlModel;", "setFileUrl", "(Lcom/ss/android/ugc/effectmanager/common/model/UrlModel;)V", "gradeKey", "getGradeKey", "setGradeKey", "hintFile", "getHintFile", "setHintFile", "hintFileFormat", "getHintFileFormat", "setHintFileFormat", "hintIcon", "getHintIcon", "setHintIcon", DBDefinition.ICON_URL, "getIconUrl", "setIconUrl", "iopId", "getIopId", "setIopId", "", "isBusiness", "()Z", "setBusiness", "(Z)V", "isIsIop", "setIsIop", "getKEffect", "()Lcom/ss/ugc/effectplatform/model/Effect;", "modelNames", "getModelNames", "setModelNames", "parentId", "getParentId", "setParentId", "", "publishTime", "getPublishTime", "()J", "setPublishTime", "(J)V", "resourceId", "getResourceId", "setResourceId", "sdkExtra", "getSdkExtra", "setSdkExtra", "tagsUpdatedAt", "getTagsUpdatedAt", "setTagsUpdatedAt", "describeContents", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "CREATOR", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.android.ugc.effectmanager.effect.model.a.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class EffectTemplate extends Effect implements Parcelable, Serializable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String adRawData;
    private List<String> bindIds;
    private List<? extends EffectTemplate> childEffects_Own;
    private String composerParams;
    private String designerEncryptedId;
    private String designerId;
    private String devicePlatform;
    private String effectId;
    private int effectType;
    private UrlModel fileUrl;
    private String gradeKey;
    private UrlModel hintFile;
    private int hintFileFormat;
    private UrlModel hintIcon;
    private UrlModel iconUrl;
    private String iopId;
    private boolean isBusiness;
    private boolean isIsIop;
    private final transient Effect kEffect;
    private String modelNames;
    private String parentId;
    private long publishTime;
    private String resourceId;
    private String sdkExtra;
    private String tagsUpdatedAt;

    /* JADX WARN: Multi-variable type inference failed */
    public EffectTemplate() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.ss.ugc.effectplatform.model.Effect, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EffectTemplate(Effect effect) {
        super(null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, 0 == true ? 1 : 0, null, null, 0, 0, null, null, null, null, null, null, null, null, null, false, null, false, null, null, 0L, null, null, null, null, null, false, null, null, null, null, null, null, -1, 32767, null);
        this.kEffect = effect;
        this.effectId = "";
        int i = 1;
        this.fileUrl = new UrlModel(0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.iconUrl = new UrlModel(0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.hintIcon = new UrlModel(0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.hintFile = new UrlModel(0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.tagsUpdatedAt = "";
        this.childEffects_Own = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.designerId = "";
        this.designerEncryptedId = "";
        this.sdkExtra = "";
        this.adRawData = "";
        this.iopId = "";
        this.resourceId = "";
        this.gradeKey = "";
        this.devicePlatform = "";
        this.composerParams = "";
    }

    public /* synthetic */ EffectTemplate(Effect effect, int i, g gVar) {
        this((i & 1) != 0 ? (Effect) ZeusTransformUtils.preCheckCast(null, Effect.class, "com.byted.broadcast.lite") : effect);
    }

    public Effect getKEffect() {
        return this.kEffect;
    }

    public String getEffectId() {
        String effect_id;
        Effect kEffect = getKEffect();
        return (kEffect == null || (effect_id = kEffect.getEffect_id()) == null) ? super.getEffect_id() : effect_id;
    }

    public void setEffectId(String value) {
        l.d(value, "value");
        this.effectId = value;
        if (getKEffect() == null) {
            super.setEffect_id(value);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setEffect_id(value);
        }
    }

    public UrlModel getFileUrl() {
        com.ss.ugc.effectplatform.model.UrlModel file_url;
        Effect kEffect = getKEffect();
        if (kEffect == null || (file_url = kEffect.getFile_url()) == null) {
            file_url = super.getFile_url();
        }
        if (ZeusTransformUtils.instanceOf(file_url, UrlModel.class)) {
            return (UrlModel) ZeusTransformUtils.preCheckCast(file_url, UrlModel.class, "com.byted.broadcast.lite");
        }
        UrlModel urlModel = new UrlModel(file_url);
        Effect kEffect2 = getKEffect();
        if (kEffect2 != null) {
            kEffect2.setFile_url((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(urlModel, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
        }
        super.setFile_url((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(urlModel, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
        return urlModel;
    }

    public void setFileUrl(UrlModel value) {
        l.d(value, "value");
        this.fileUrl = value;
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setFile_url((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(value, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
        }
        super.setFile_url((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(value, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
    }

    public UrlModel getIconUrl() {
        com.ss.ugc.effectplatform.model.UrlModel icon_url;
        Effect kEffect = getKEffect();
        if (kEffect == null || (icon_url = kEffect.getIcon_url()) == null) {
            icon_url = super.getIcon_url();
        }
        if (ZeusTransformUtils.instanceOf(icon_url, UrlModel.class)) {
            return (UrlModel) ZeusTransformUtils.preCheckCast(icon_url, UrlModel.class, "com.byted.broadcast.lite");
        }
        UrlModel urlModel = new UrlModel(icon_url);
        Effect kEffect2 = getKEffect();
        if (kEffect2 != null) {
            kEffect2.setIcon_url((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(urlModel, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
        }
        super.setIcon_url((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(urlModel, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
        return urlModel;
    }

    public void setIconUrl(UrlModel value) {
        l.d(value, "value");
        this.iconUrl = value;
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setIcon_url((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(value, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
        }
        super.setIcon_url((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(value, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
    }

    public UrlModel getHintIcon() {
        com.ss.ugc.effectplatform.model.UrlModel hint_icon;
        Effect kEffect = getKEffect();
        if (kEffect == null || (hint_icon = kEffect.getHint_icon()) == null) {
            hint_icon = super.getHint_icon();
        }
        if (ZeusTransformUtils.instanceOf(hint_icon, UrlModel.class)) {
            return (UrlModel) ZeusTransformUtils.preCheckCast(hint_icon, UrlModel.class, "com.byted.broadcast.lite");
        }
        UrlModel urlModel = new UrlModel(hint_icon);
        Effect kEffect2 = getKEffect();
        if (kEffect2 != null) {
            kEffect2.setHint_icon((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(urlModel, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
        }
        super.setHint_icon((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(urlModel, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
        return urlModel;
    }

    public void setHintIcon(UrlModel value) {
        l.d(value, "value");
        this.hintIcon = value;
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setHint_icon((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(value, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
        }
        super.setHint_icon((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(value, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
    }

    public UrlModel getHintFile() {
        com.ss.ugc.effectplatform.model.UrlModel hint_file;
        Effect kEffect = getKEffect();
        if (kEffect == null || (hint_file = kEffect.getHint_file()) == null) {
            hint_file = super.getHint_file();
        }
        if (ZeusTransformUtils.instanceOf(hint_file, UrlModel.class)) {
            return (UrlModel) ZeusTransformUtils.preCheckCast(hint_file, UrlModel.class, "com.byted.broadcast.lite");
        }
        UrlModel urlModel = new UrlModel(hint_file);
        Effect kEffect2 = getKEffect();
        if (kEffect2 != null) {
            kEffect2.setHint_file((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(urlModel, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
        }
        super.setHint_file((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(urlModel, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
        return urlModel;
    }

    public void setHintFile(UrlModel value) {
        l.d(value, "value");
        this.hintFile = value;
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setHint_file((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(value, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
        }
        super.setHint_file((com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(value, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite"));
    }

    public int getHintFileFormat() {
        Effect kEffect = getKEffect();
        return kEffect != null ? kEffect.getHint_file_format() : super.getHint_file_format();
    }

    public void setHintFileFormat(int i) {
        this.hintFileFormat = i;
        if (getKEffect() == null) {
            super.setHint_file_format(i);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setHint_file_format(i);
        }
    }

    public String getTagsUpdatedAt() {
        String tags_updated_at;
        Effect kEffect = getKEffect();
        return (kEffect == null || (tags_updated_at = kEffect.getTags_updated_at()) == null) ? super.getTags_updated_at() : tags_updated_at;
    }

    public void setTagsUpdatedAt(String value) {
        l.d(value, "value");
        this.tagsUpdatedAt = value;
        if (getKEffect() == null) {
            super.setTags_updated_at(value);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setTags_updated_at(value);
        }
    }

    public final List<EffectTemplate> getChildEffects_Own() {
        return this.childEffects_Own;
    }

    public final void setChildEffects_Own(List<? extends EffectTemplate> list) {
        List<? extends EffectTemplate> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.childEffects_Own = list2;
    }

    public String getParentId() {
        String parent;
        Effect kEffect = getKEffect();
        return (kEffect == null || (parent = kEffect.getParent()) == null) ? super.getParent() : parent;
    }

    public void setParentId(String str) {
        this.parentId = str;
        if (getKEffect() == null) {
            super.setParent(str);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setParent(str);
        }
    }

    public int getEffectType() {
        Effect kEffect = getKEffect();
        return kEffect != null ? kEffect.getEffect_type() : super.getEffect_type();
    }

    public void setEffectType(int i) {
        this.effectType = i;
        if (getKEffect() == null) {
            super.setEffect_type(i);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setEffect_type(i);
        }
    }

    public String getDesignerId() {
        String designer_id;
        Effect kEffect = getKEffect();
        return (kEffect == null || (designer_id = kEffect.getDesigner_id()) == null) ? super.getDesigner_id() : designer_id;
    }

    public void setDesignerId(String value) {
        l.d(value, "value");
        this.designerId = value;
        if (getKEffect() == null) {
            super.setDesigner_id(value);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setDesigner_id(value);
        }
    }

    public String getDesignerEncryptedId() {
        String designer_encrypted_id;
        Effect kEffect = getKEffect();
        return (kEffect == null || (designer_encrypted_id = kEffect.getDesigner_encrypted_id()) == null) ? super.getDesigner_encrypted_id() : designer_encrypted_id;
    }

    public void setDesignerEncryptedId(String value) {
        l.d(value, "value");
        this.designerEncryptedId = value;
        if (getKEffect() == null) {
            super.setDesigner_encrypted_id(value);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setDesigner_encrypted_id(value);
        }
    }

    public String getSdkExtra() {
        String sdk_extra;
        Effect kEffect = getKEffect();
        return (kEffect == null || (sdk_extra = kEffect.getSdk_extra()) == null) ? super.getSdk_extra() : sdk_extra;
    }

    public void setSdkExtra(String value) {
        l.d(value, "value");
        this.sdkExtra = value;
        if (getKEffect() == null) {
            super.setSdk_extra(value);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setSdk_extra(value);
        }
    }

    public String getAdRawData() {
        String ad_raw_data;
        Effect kEffect = getKEffect();
        return (kEffect == null || (ad_raw_data = kEffect.getAd_raw_data()) == null) ? super.getAd_raw_data() : ad_raw_data;
    }

    public void setAdRawData(String value) {
        l.d(value, "value");
        this.adRawData = value;
        if (getKEffect() == null) {
            super.setAd_raw_data(value);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setAd_raw_data(value);
        }
    }

    public boolean isBusiness() {
        Effect kEffect = getKEffect();
        return kEffect != null ? kEffect.getIs_busi() : super.getIs_busi();
    }

    public void setBusiness(boolean z) {
        this.isBusiness = z;
        if (getKEffect() == null) {
            super.set_busi(z);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.set_busi(z);
        }
    }

    public String getIopId() {
        String iop_id;
        Effect kEffect = getKEffect();
        return (kEffect == null || (iop_id = kEffect.getIop_id()) == null) ? super.getIop_id() : iop_id;
    }

    public void setIopId(String value) {
        l.d(value, "value");
        this.iopId = value;
        if (getKEffect() == null) {
            super.setIop_id(value);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setIop_id(value);
        }
    }

    public boolean isIsIop() {
        Effect kEffect = getKEffect();
        return kEffect != null ? kEffect.getIs_iop() : super.getIs_iop();
    }

    public void setIsIop(boolean z) {
        this.isIsIop = z;
        if (getKEffect() == null) {
            super.set_iop(z);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.set_iop(z);
        }
    }

    public String getResourceId() {
        String resource_id;
        Effect kEffect = getKEffect();
        return (kEffect == null || (resource_id = kEffect.getResource_id()) == null) ? super.getResource_id() : resource_id;
    }

    public void setResourceId(String value) {
        l.d(value, "value");
        this.resourceId = value;
        if (getKEffect() == null) {
            super.setResource_id(value);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setResource_id(value);
        }
    }

    public List<String> getBindIds() {
        List<String> bind_ids;
        Effect kEffect = getKEffect();
        return (kEffect == null || (bind_ids = kEffect.getBind_ids()) == null) ? super.getBind_ids() : bind_ids;
    }

    public void setBindIds(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.bindIds = list2;
        if (getKEffect() == null) {
            super.setBind_ids(list2);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setBind_ids(list2);
        }
    }

    public long getPublishTime() {
        Effect kEffect = getKEffect();
        return kEffect != null ? kEffect.getPtime() : super.getPtime();
    }

    public void setPublishTime(long j) {
        this.publishTime = j;
        if (getKEffect() == null) {
            super.setPtime(j);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setPtime(j);
        }
    }

    public String getGradeKey() {
        String grade_key;
        Effect kEffect = getKEffect();
        return (kEffect == null || (grade_key = kEffect.getGrade_key()) == null) ? super.getGrade_key() : grade_key;
    }

    public void setGradeKey(String value) {
        l.d(value, "value");
        this.gradeKey = value;
        if (getKEffect() == null) {
            super.setGrade_key(value);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setGrade_key(value);
        }
    }

    public String getDevicePlatform() {
        String device_platform;
        Effect kEffect = getKEffect();
        return (kEffect == null || (device_platform = kEffect.getDevice_platform()) == null) ? super.getDevice_platform() : device_platform;
    }

    public void setDevicePlatform(String value) {
        l.d(value, "value");
        this.devicePlatform = value;
        if (getKEffect() == null) {
            super.setDevice_platform(value);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setDevice_platform(value);
        }
    }

    public String getModelNames() {
        String model_names;
        Effect kEffect = getKEffect();
        return (kEffect == null || (model_names = kEffect.getModel_names()) == null) ? super.getModel_names() : model_names;
    }

    public void setModelNames(String str) {
        this.modelNames = str;
        if (getKEffect() == null) {
            super.setModel_names(str);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setModel_names(str);
        }
    }

    public String getComposerParams() {
        String composer_params;
        Effect kEffect = getKEffect();
        return (kEffect == null || (composer_params = kEffect.getComposer_params()) == null) ? super.getComposer_params() : composer_params;
    }

    public void setComposerParams(String value) {
        l.d(value, "value");
        this.composerParams = value;
        if (getKEffect() == null) {
            super.setComposer_params(value);
            return;
        }
        Effect kEffect = getKEffect();
        if (kEffect != null) {
            kEffect.setComposer_params(value);
        }
    }

    @Override // com.ss.ugc.effectplatform.model.Effect, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        l.d(parcel, "parcel");
        if (getKEffect() != null) {
            Effect kEffect = getKEffect();
            if (kEffect != null) {
                kEffect.writeToParcel(parcel, flags);
                return;
            }
            return;
        }
        super.writeToParcel(parcel, flags);
    }

    /* compiled from: EffectTemplate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ss/android/ugc/effectmanager/effect/model/template/EffectTemplate$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ss/android/ugc/effectmanager/effect/model/template/EffectTemplate;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/ss/android/ugc/effectmanager/effect/model/template/EffectTemplate;", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.android.ugc.effectmanager.effect.model.a.l$a, reason: from kotlin metadata */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class Companion implements Parcelable.Creator<EffectTemplate> {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EffectTemplate createFromParcel(Parcel parcel) {
            l.d(parcel, "parcel");
            Effect effect = null;
            try {
                Object obj = Effect.class.getField("CREATOR").get(null);
                if (!ZeusTransformUtils.instanceOf(obj, Parcelable.Creator.class)) {
                    obj = null;
                }
                Parcelable.Creator creator = (Parcelable.Creator) ZeusTransformUtils.preCheckCast(obj, Parcelable.Creator.class, "com.byted.broadcast.lite");
                Object createFromParcel = creator != null ? creator.createFromParcel(parcel) : null;
                if (!ZeusTransformUtils.instanceOf(createFromParcel, Effect.class)) {
                    createFromParcel = null;
                }
                effect = (Effect) ZeusTransformUtils.preCheckCast(createFromParcel, Effect.class, "com.byted.broadcast.lite");
            } catch (Exception unused) {
            }
            return new EffectTemplate(effect);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EffectTemplate[] newArray(int i) {
            return new EffectTemplate[i];
        }
    }
}
