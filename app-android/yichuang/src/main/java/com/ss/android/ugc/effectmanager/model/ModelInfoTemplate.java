package com.ss.android.ugc.effectmanager.model;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: ModelInfoTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R*\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/ss/android/ugc/effectmanager/model/ModelInfoTemplate;", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "kModelInfo", "(Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;)V", "value", "Lcom/ss/android/ugc/effectmanager/model/ExtendedUrlModel;", "fileUrl", "getFileUrl", "()Lcom/ss/android/ugc/effectmanager/model/ExtendedUrlModel;", "setFileUrl", "(Lcom/ss/android/ugc/effectmanager/model/ExtendedUrlModel;)V", "getKModelInfo", "()Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "getMD5", "", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.android.ugc.effectmanager.model.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class ModelInfoTemplate extends com.ss.ugc.effectplatform.model.algorithm.ModelInfo {
    private ExtendedUrlModel fileUrl;
    private final transient com.ss.ugc.effectplatform.model.algorithm.ModelInfo kModelInfo;

    /* JADX WARN: Multi-variable type inference failed */
    public ModelInfoTemplate() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ModelInfoTemplate(com.ss.ugc.effectplatform.model.algorithm.ModelInfo modelInfo) {
        super(null, null, null, null, 0L, 0, 0, 127, null);
        this.kModelInfo = modelInfo;
    }

    public /* synthetic */ ModelInfoTemplate(com.ss.ugc.effectplatform.model.algorithm.ModelInfo modelInfo, int i, g gVar) {
        this((i & 1) != 0 ? (com.ss.ugc.effectplatform.model.algorithm.ModelInfo) ZeusTransformUtils.preCheckCast(null, com.ss.ugc.effectplatform.model.algorithm.ModelInfo.class, "com.byted.broadcast.lite") : modelInfo);
    }

    public com.ss.ugc.effectplatform.model.algorithm.ModelInfo getKModelInfo() {
        return this.kModelInfo;
    }

    public ExtendedUrlModel getFileUrl() {
        com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel file_url;
        com.ss.ugc.effectplatform.model.algorithm.ModelInfo kModelInfo = getKModelInfo();
        if (kModelInfo == null || (file_url = kModelInfo.getFile_url()) == null) {
            file_url = super.getFile_url();
        }
        return new ExtendedUrlModel(file_url);
    }

    public void setFileUrl(ExtendedUrlModel extendedUrlModel) {
        this.fileUrl = extendedUrlModel;
        com.ss.ugc.effectplatform.model.algorithm.ModelInfo kModelInfo = getKModelInfo();
        if (kModelInfo != null) {
            kModelInfo.setFile_url((com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel) ZeusTransformUtils.preCheckCast(extendedUrlModel, com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel.class, "com.byted.broadcast.lite"));
        }
        super.setFile_url((com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel) ZeusTransformUtils.preCheckCast(extendedUrlModel, com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel.class, "com.byted.broadcast.lite"));
    }

    public String getMD5() {
        com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel file_url = getFile_url();
        if (file_url != null) {
            return file_url.getUri();
        }
        return null;
    }
}
