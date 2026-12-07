package com.yunke.helper.floating;
public final class PanelDescriptorKt {

    public static final synthetic com.yunke.helper.floating.PanelDescriptor panelDescriptor(String p7, com.yunke.helper.floating.PanelConfig p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function3 p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "viewModelFactory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "content");
        kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(4, "V");
        kotlin.reflect.KClass v4 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(androidx.lifecycle.ViewModel);
        kotlin.jvm.internal.Intrinsics.needClassReification();
        return new com.yunke.helper.floating.PanelDescriptor(p7, p8, v4, p9, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-375050050, 1, new com.yunke.helper.floating.PanelDescriptorKt$panelDescriptor$1(p10)));
    }

    public static final com.yunke.helper.floating.PanelDescriptor panelDescriptor(String p7, com.yunke.helper.floating.PanelConfig p8, kotlin.jvm.functions.Function2 p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "content");
        return new com.yunke.helper.floating.PanelDescriptor(p7, p8, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(736410814, 1, new com.yunke.helper.floating.PanelDescriptorKt$a(p9)));
    }

    public static synthetic com.yunke.helper.floating.PanelDescriptor panelDescriptor$default(String p17, com.yunke.helper.floating.PanelConfig p18, kotlin.jvm.functions.Function1 p19, kotlin.jvm.functions.Function3 p20, int p21, Object p22)
    {
        com.yunke.helper.floating.PanelConfig v5_0;
        if ((p21 & 2) == 0) {
            v5_0 = p18;
        } else {
            v5_0 = new com.yunke.helper.floating.PanelConfig(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_0, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "viewModelFactory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "content");
        kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(4, "V");
        kotlin.reflect.KClass v6_1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(androidx.lifecycle.ViewModel);
        kotlin.jvm.internal.Intrinsics.needClassReification();
        return new com.yunke.helper.floating.PanelDescriptor(p17, v5_0, v6_1, p19, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-375050050, 1, new com.yunke.helper.floating.PanelDescriptorKt$panelDescriptor$1(p20)));
    }

    public static synthetic com.yunke.helper.floating.PanelDescriptor panelDescriptor$default(String p16, com.yunke.helper.floating.PanelConfig p17, kotlin.jvm.functions.Function2 p18, int p19, Object p20)
    {
        com.yunke.helper.floating.PanelConfig v1_0;
        if ((p19 & 2) == 0) {
            v1_0 = p17;
        } else {
            v1_0 = new com.yunke.helper.floating.PanelConfig(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        }
        return com.yunke.helper.floating.PanelDescriptorKt.panelDescriptor(p16, v1_0, p18);
    }
}
