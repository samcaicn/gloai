package com.ss.ugc.effectplatform.util;

import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.UrlModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* compiled from: EffectUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0004J\u001e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0004J \u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0004J\u001e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0004J&\u0010\u001b\u001a\u00020\u00122\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0004¨\u0006\u001c"}, d2 = {"Lcom/ss/ugc/effectplatform/util/EffectUtils;", "", "()V", "appendUriForUrlPrefix", "", "", "urlPrefix", "uri", "getUrl", "effect", "Lcom/ss/ugc/effectplatform/model/ProviderEffect;", "urlModel", "Lcom/ss/ugc/effectplatform/model/UrlModel;", "isEffectValid", "", "Lcom/ss/ugc/effectplatform/model/Effect;", "isUrlModelEmpty", "setEffectField", "", "parentDir", "panel", "effects", "setEffectPath", "setEffectRecId", "recId", "setInfoEffectPath", "Lcom/ss/ugc/effectplatform/model/net/InfoStickerEffect;", "setUrlModel", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.util.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectUtils {
    public static final EffectUtils a = new EffectUtils();

    private EffectUtils() {
    }

    public final void a(String parentDir, String str, List<? extends Effect> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(parentDir, "parentDir");
        if (list2 == null) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) ZeusTransformUtils.preCheckCast(it.next(), Effect.class, "com.byted.broadcast.lite");
            effect.setZipPath(parentDir + c.a.d.a.d.a.a() + effect.getId() + ".zip");
            StringBuilder sb = new StringBuilder();
            sb.append(parentDir);
            sb.append(c.a.d.a.d.a.a());
            sb.append(effect.getId());
            effect.setUnzipPath(sb.toString());
            effect.setPanel(str != null ? str : "");
        }
    }

    public final void a(List<String> list, List<? extends Effect> list2) {
        List<String> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        if (list4 == null) {
            return;
        }
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) ZeusTransformUtils.preCheckCast(it.next(), Effect.class, "com.byted.broadcast.lite");
            UrlModel file_url = effect.getFile_url();
            List<String> a2 = a(list3, effect.getFile_url().getUri());
            if (a2 == null) {
                a2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
            file_url.setUrl_list(a2);
            UrlModel icon_url = effect.getIcon_url();
            List<String> a3 = a(list3, effect.getIcon_url().getUri());
            if (a3 == null) {
                a3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
            icon_url.setUrl_list(a3);
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(effect.getHint_icon().getUrl_list(), Collection.class, "com.byted.broadcast.lite");
            if (!(collection == null || collection.isEmpty())) {
                UrlModel hint_icon = effect.getHint_icon();
                List<String> a4 = a(list3, effect.getHint_icon().getUri());
                if (a4 == null) {
                    a4 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                }
                hint_icon.setUrl_list(a4);
            }
        }
    }

    public final boolean a(UrlModel urlModel) {
        if (urlModel != null) {
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(urlModel.getUrl_list(), Collection.class, "com.byted.broadcast.lite");
            if (!(collection == null || collection.isEmpty())) {
                return false;
            }
        }
        return true;
    }

    public final List<String> b(UrlModel urlModel) {
        if (urlModel == null || a(urlModel)) {
            return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
        return urlModel.getUrl_list();
    }

    public final boolean a(Effect effect) {
        if (effect == null) {
            return false;
        }
        return !a(effect.getFile_url());
    }

    private final List<String> a(List<String> list, String str) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return null;
        }
        List<String> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            list3.add(((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")) + str);
        }
        return list3;
    }
}
