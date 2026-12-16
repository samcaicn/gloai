package com.ss.android.ugc.effectmanager.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.common.logger.EPLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: UrlModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0017\u0018\u0000 \u001f2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001fB\u0011\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR0\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u000e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R0\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u000e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013¨\u0006 "}, d2 = {"Lcom/ss/android/ugc/effectmanager/common/model/UrlModel;", "Lcom/ss/android/ugc/effectmanager/common/model/UrlModelTemplate;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "urlModel", "Lcom/ss/ugc/effectplatform/model/UrlModel;", "(Lcom/ss/ugc/effectplatform/model/UrlModel;)V", "value", "", "uri", "getUri", "()Ljava/lang/String;", "setUri", "(Ljava/lang/String;)V", "", "urlList", "getUrlList", "()Ljava/util/List;", "setUrlList", "(Ljava/util/List;)V", "getUrlModel", "()Lcom/ss/ugc/effectplatform/model/UrlModel;", "url_list", "getUrl_list", "setUrl_list", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "", "Companion", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class UrlModel extends UrlModelTemplate implements Parcelable, Serializable {
    private final transient com.ss.ugc.effectplatform.model.UrlModel urlModel;
    public static final Parcelable.Creator<UrlModel> CREATOR = (Parcelable.Creator) ZeusTransformUtils.preCheckCast(new b(), Parcelable.Creator.class, "com.byted.broadcast.lite");

    /* JADX WARN: Multi-variable type inference failed */
    public UrlModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ UrlModel(com.ss.ugc.effectplatform.model.UrlModel urlModel, int i, g gVar) {
        this((i & 1) != 0 ? (com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(null, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite") : urlModel);
    }

    @Override // com.ss.android.ugc.effectmanager.common.model.UrlModelTemplate
    public com.ss.ugc.effectplatform.model.UrlModel getUrlModel() {
        return this.urlModel;
    }

    public UrlModel(com.ss.ugc.effectplatform.model.UrlModel urlModel) {
        super(urlModel);
        this.urlModel = urlModel;
        com.ss.ugc.effectplatform.model.UrlModel urlModel2 = getUrlModel();
        if (urlModel2 != null) {
            String uri = urlModel2.getUri();
            if (uri != null) {
                super.setUri(uri);
            }
            List<String> url_list = urlModel2.getUrl_list();
            if (url_list != null) {
                super.setUrl_list(url_list);
            }
        }
    }

    @Override // com.ss.ugc.effectplatform.model.UrlModel
    public String getUri() {
        String uri;
        com.ss.ugc.effectplatform.model.UrlModel urlModel = getUrlModel();
        return (urlModel == null || (uri = urlModel.getUri()) == null) ? super.getUri() : uri;
    }

    @Override // com.ss.ugc.effectplatform.model.UrlModel
    public void setUri(String str) {
        com.ss.ugc.effectplatform.model.UrlModel urlModel = getUrlModel();
        if (urlModel != null) {
            urlModel.setUri(str);
        }
        super.setUri(str);
    }

    @Override // com.ss.ugc.effectplatform.model.UrlModel
    public List<String> getUrl_list() {
        List<String> url_list;
        com.ss.ugc.effectplatform.model.UrlModel urlModel = getUrlModel();
        return (urlModel == null || (url_list = urlModel.getUrl_list()) == null) ? super.getUrl_list() : url_list;
    }

    @Override // com.ss.ugc.effectplatform.model.UrlModel
    public void setUrl_list(List<String> list) {
        List<String> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        com.ss.ugc.effectplatform.model.UrlModel urlModel = getUrlModel();
        if (urlModel != null) {
            urlModel.setUrl_list(value);
        }
        super.setUrl_list(value);
    }

    @Override // com.ss.android.ugc.effectmanager.common.model.UrlModelTemplate
    public List<String> getUrlList() {
        return super.getUrlList();
    }

    @Override // com.ss.android.ugc.effectmanager.common.model.UrlModelTemplate
    public void setUrlList(List<String> list) {
        List<String> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        super.setUrlList(value);
    }

    @Override // com.ss.android.ugc.effectmanager.common.model.UrlModelTemplate, com.ss.ugc.effectplatform.model.UrlModel, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        l.d(dest, "dest");
        if (getUrlModel() != null) {
            com.ss.ugc.effectplatform.model.UrlModel urlModel = getUrlModel();
            if (urlModel != null) {
                urlModel.writeToParcel(dest, flags);
                return;
            }
            return;
        }
        super.writeToParcel(dest, flags);
    }

    /* compiled from: UrlModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001d\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"com/ss/android/ugc/effectmanager/common/model/UrlModel$Companion$CREATOR$1", "Landroid/os/Parcelable$Creator;", "Lcom/ss/android/ugc/effectmanager/common/model/UrlModel;", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/ss/android/ugc/effectmanager/common/model/UrlModel;", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements Parcelable.Creator<UrlModel> {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UrlModel createFromParcel(Parcel parcel) {
            l.d(parcel, "parcel");
            com.ss.ugc.effectplatform.model.UrlModel urlModel = null;
            try {
                Object obj = com.ss.ugc.effectplatform.model.UrlModel.class.getField("CREATOR").get(null);
                if (!ZeusTransformUtils.instanceOf(obj, Parcelable.Creator.class)) {
                    obj = null;
                }
                Parcelable.Creator creator = (Parcelable.Creator) ZeusTransformUtils.preCheckCast(obj, Parcelable.Creator.class, "com.byted.broadcast.lite");
                Object createFromParcel = creator != null ? creator.createFromParcel(parcel) : null;
                if (!ZeusTransformUtils.instanceOf(createFromParcel, com.ss.ugc.effectplatform.model.UrlModel.class)) {
                    createFromParcel = null;
                }
                urlModel = (com.ss.ugc.effectplatform.model.UrlModel) ZeusTransformUtils.preCheckCast(createFromParcel, com.ss.ugc.effectplatform.model.UrlModel.class, "com.byted.broadcast.lite");
            } catch (Exception e2) {
                EPLog.a("createFromParcel", "get creator failed!", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            }
            return new UrlModel(urlModel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UrlModel[] newArray(int i) {
            return new UrlModel[i];
        }
    }
}
