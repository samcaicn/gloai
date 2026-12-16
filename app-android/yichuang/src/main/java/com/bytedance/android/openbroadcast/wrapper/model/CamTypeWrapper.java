package com.bytedance.android.openbroadcast.wrapper.model;

import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.openbroadcast.plugin.WrapperUtils;
import com.bytedance.geckox.Constants;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CamTypeWrapper.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/CamTypeWrapper;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "APP", "CAM", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum CamTypeWrapper {
    APP(1),
    CAM(2);

    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.model.CamType";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int value;

    CamTypeWrapper(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    /* compiled from: CamTypeWrapper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/CamTypeWrapper$Companion;", "", "()V", "BASE_CLASS_NAME", "", "camString", "Lcom/bytedance/android/openbroadcast/wrapper/model/CamTypeWrapper;", "getCamString", "(Lcom/bytedance/android/openbroadcast/wrapper/model/CamTypeWrapper;)Ljava/lang/String;", "getCamType", "obj", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }

        public final String getCamString(CamTypeWrapper camTypeWrapper) {
            return camTypeWrapper == CamTypeWrapper.CAM ? "cam" : HotsoonAd.AdType.TYPE_APP;
        }

        public final CamTypeWrapper getCamType(Object obj) {
            l.e(obj, "obj");
            Integer num = (Integer) WrapperUtils.INSTANCE.getField(obj, "value");
            for (CamTypeWrapper camTypeWrapper : CamTypeWrapper.values()) {
                if (num != null && camTypeWrapper.getValue() == num.intValue()) {
                    return camTypeWrapper;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
    }
}
