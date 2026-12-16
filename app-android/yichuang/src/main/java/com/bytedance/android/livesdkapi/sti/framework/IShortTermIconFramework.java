package com.bytedance.android.livesdkapi.sti.framework;

import com.bytedance.ies.xelement.LynxVideoManagerLite;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: IShortTermIconFramework.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\u0002\u001a\u00020\u0003\"\f\b\u0000\u0010\u0004*\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u0002H\u00042\u0006\u0010\u0007\u001a\u00020\u0001H&¢\u0006\u0002\u0010\bJ$\u0010\u0002\u001a\u00020\u0003\"\f\b\u0000\u0010\u0004*\u0006\u0012\u0002\b\u00030\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00040\nH&J2\u0010\u0002\u001a\u00020\u0003\"\f\b\u0000\u0010\u0004*\u0006\u0012\u0002\b\u00030\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00040\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00040\fH&J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdkapi/sti/framework/IShortTermIconFramework;", "", "load", "", "M", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel;", "model", "uniqueId", "(Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel;Ljava/lang/Object;)V", "modelClass", "Ljava/lang/Class;", "factory", "Lkotlin/Function0;", LynxVideoManagerLite.EVENT_ON_PAUSE, "onResume", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IShortTermIconFramework {

    /* compiled from: IShortTermIconFramework.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static void onPause(IShortTermIconFramework iShortTermIconFramework) {
        }

        public static void onResume(IShortTermIconFramework iShortTermIconFramework) {
        }
    }

    <M extends IIconModel<?>> void load(M model, Object uniqueId);

    <M extends IIconModel<?>> void load(Class<M> modelClass);

    <M extends IIconModel<?>> void load(Class<M> modelClass, Function0<? extends M> factory);

    void onPause();

    void onResume();
}
