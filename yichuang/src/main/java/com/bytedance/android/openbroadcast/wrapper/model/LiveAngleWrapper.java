package com.bytedance.android.openbroadcast.wrapper.model;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.WrapperUtils;
import com.bytedance.geckox.Constants;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveAngleWrapper.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/LiveAngleWrapper;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "STANDARD", "ANGLE_180", "ANGLE_360", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum LiveAngleWrapper {
    STANDARD(1),
    ANGLE_180(2),
    ANGLE_360(3);

    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.model.LiveAngle";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int value;

    LiveAngleWrapper(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    /* compiled from: LiveAngleWrapper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/LiveAngleWrapper$Companion;", "", "()V", "BASE_CLASS_NAME", "", "angleString", "Lcom/bytedance/android/openbroadcast/wrapper/model/LiveAngleWrapper;", "getAngleString", "(Lcom/bytedance/android/openbroadcast/wrapper/model/LiveAngleWrapper;)Ljava/lang/String;", "getLiveAngle", "obj", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {

        /* compiled from: LiveAngleWrapper.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LiveAngleWrapper.values().length];
                try {
                    iArr[LiveAngleWrapper.ANGLE_180.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LiveAngleWrapper.ANGLE_360.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }

        public final String getAngleString(LiveAngleWrapper liveAngleWrapper) {
            int i = liveAngleWrapper == null ? -1 : WhenMappings.$EnumSwitchMapping$0[liveAngleWrapper.ordinal()];
            return i != 1 ? i != 2 ? "vlog" : AppConstants.CHANNEL_360 : "180";
        }

        public final LiveAngleWrapper getLiveAngle(Object obj) {
            l.e(obj, "obj");
            Integer num = (Integer) WrapperUtils.INSTANCE.getField(obj, "value");
            for (LiveAngleWrapper liveAngleWrapper : LiveAngleWrapper.values()) {
                if (num != null && liveAngleWrapper.getValue() == num.intValue()) {
                    return liveAngleWrapper;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
    }
}
