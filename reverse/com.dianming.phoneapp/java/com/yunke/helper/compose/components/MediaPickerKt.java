package com.yunke.helper.compose.components;
public final class MediaPickerKt {

    public static final synthetic boolean access$isPhotoPickerAvailable(android.content.Context p0)
    {
        return com.yunke.helper.compose.components.MediaPickerKt.isPhotoPickerAvailable(p0);
    }

    public static final synthetic void access$rememberMediaPicker$dispatch(androidx.compose.runtime.MutableState p0, kotlin.jvm.functions.Function2 p1, kotlin.jvm.functions.Function1 p2, android.net.Uri p3)
    {
        com.yunke.helper.compose.components.MediaPickerKt.rememberMediaPicker$dispatch(p0, p1, p2, p3);
        return;
    }

    private static final boolean isPhotoPickerAvailable(android.content.Context p1)
    {
        return androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia.Companion.isPhotoPickerAvailable(p1);
    }

    public static final com.yunke.helper.compose.components.MediaPicker rememberLocalMediaPicker(kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, androidx.compose.runtime.Composer p4, int p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "onPicked");
        p4.startReplaceableGroup(-1320647389);
        if ((p6 & 2) != 0) {
            p3 = com.yunke.helper.compose.components.MediaPickerKt$a.a;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1320647389, p5, -1, "com.yunke.helper.compose.components.rememberLocalMediaPicker (MediaPicker.kt:159)");
        }
        android.content.Context v6_4 = ((android.content.Context) p4.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()));
        p4.startReplaceableGroup(773894976);
        p4.startReplaceableGroup(-492369756);
        kotlinx.coroutines.CoroutineScope v0_4 = p4.rememberedValue();
        if (v0_4 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
            com.yunke.helper.compose.components.MediaPickerKt$b v1_4 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, p4));
            p4.updateRememberedValue(v1_4);
            v0_4 = v1_4;
        }
        p4.endReplaceableGroup();
        kotlinx.coroutines.CoroutineScope v0_8 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) v0_4).getCoroutineScope();
        p4.endReplaceableGroup();
        com.yunke.helper.compose.components.MediaPicker v2_2 = com.yunke.helper.compose.components.MediaPickerKt.rememberMediaPicker(new com.yunke.helper.compose.components.MediaPickerKt$b(v0_8, p3, p2, v6_4), p3, p4, (p5 & 112));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        p4.endReplaceableGroup();
        return v2_2;
    }

    public static final com.yunke.helper.compose.components.MediaPicker rememberMediaPicker(kotlin.jvm.functions.Function2 p9, kotlin.jvm.functions.Function1 p10, androidx.compose.runtime.Composer p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "onPicked");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "onCancelled");
        p11.startReplaceableGroup(-1753333127);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1753333127, p12, -1, "com.yunke.helper.compose.components.rememberMediaPicker (MediaPicker.kt:106)");
        }
        p11.startReplaceableGroup(-492369756);
        androidx.activity.compose.ManagedActivityResultLauncher v0_1 = p11.rememberedValue();
        androidx.compose.runtime.Composer$Companion v1_0 = androidx.compose.runtime.Composer.Companion;
        if (v0_1 == v1_0.getEmpty()) {
            v0_1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
            p11.updateRememberedValue(v0_1);
        }
        p11.endReplaceableGroup();
        androidx.compose.runtime.MutableState v6_1 = ((androidx.compose.runtime.MutableState) v0_1);
        androidx.activity.compose.ManagedActivityResultLauncher v0_5 = new androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia();
        p11.startReplaceableGroup(1618982084);
        androidx.activity.compose.ManagedActivityResultLauncher v3_3 = ((p11.changed(v6_1) | p11.changed(p9)) | p11.changed(p10));
        androidx.activity.compose.ManagedActivityResultLauncher v4_2 = p11.rememberedValue();
        if ((v3_3 != null) || (v4_2 == v1_0.getEmpty())) {
            v4_2 = new com.yunke.helper.compose.components.MediaPickerKt$e(v6_1, p9, p10);
            p11.updateRememberedValue(v4_2);
        }
        p11.endReplaceableGroup();
        androidx.activity.compose.ManagedActivityResultLauncher v0_7 = androidx.activity.compose.ActivityResultRegistryKt.rememberLauncherForActivityResult(v0_5, ((kotlin.jvm.functions.Function1) v4_2), p11, 8);
        androidx.activity.compose.ManagedActivityResultLauncher v4_6 = new androidx.activity.result.contract.ActivityResultContracts$GetContent();
        p11.startReplaceableGroup(1618982084);
        androidx.activity.compose.ManagedActivityResultLauncher v5_3 = ((p11.changed(v6_1) | p11.changed(p9)) | p11.changed(p10));
        boolean v7_3 = p11.rememberedValue();
        if ((v5_3 != null) || (v7_3 == v1_0.getEmpty())) {
            v7_3 = new com.yunke.helper.compose.components.MediaPickerKt$d(v6_1, p9, p10);
            p11.updateRememberedValue(v7_3);
        }
        p11.endReplaceableGroup();
        androidx.activity.compose.ManagedActivityResultLauncher v4_7 = androidx.activity.compose.ActivityResultRegistryKt.rememberLauncherForActivityResult(v4_6, ((kotlin.jvm.functions.Function1) v7_3), p11, 8);
        androidx.activity.compose.ManagedActivityResultLauncher v5_6 = new androidx.activity.result.contract.ActivityResultContracts$OpenDocument();
        p11.startReplaceableGroup(1618982084);
        boolean v7_8 = ((p11.changed(v6_1) | p11.changed(p9)) | p11.changed(p10));
        kotlin.jvm.functions.Function1 v8_2 = p11.rememberedValue();
        if ((v7_8) || (v8_2 == v1_0.getEmpty())) {
            v8_2 = new com.yunke.helper.compose.components.MediaPickerKt$c(v6_1, p9, p10);
            p11.updateRememberedValue(v8_2);
        }
        p11.endReplaceableGroup();
        androidx.activity.compose.ManagedActivityResultLauncher v5_0 = androidx.activity.compose.ActivityResultRegistryKt.rememberLauncherForActivityResult(v5_6, ((kotlin.jvm.functions.Function1) v8_2), p11, 8);
        boolean v9_3 = ((android.content.Context) p11.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()));
        p11.startReplaceableGroup(-492369756);
        com.yunke.helper.compose.components.MediaPicker v10_1 = p11.rememberedValue();
        if (v10_1 == v1_0.getEmpty()) {
            v10_1 = Boolean.valueOf(com.yunke.helper.compose.components.MediaPickerKt.access$isPhotoPickerAvailable(v9_3));
            p11.updateRememberedValue(v10_1);
        }
        p11.endReplaceableGroup();
        boolean v7_0 = ((Boolean) v10_1).booleanValue();
        p11.startReplaceableGroup(1618982084);
        boolean v9_7 = ((p11.changed(v0_7) | p11.changed(v4_7)) | p11.changed(v5_0));
        com.yunke.helper.compose.components.MediaPicker v10_5 = p11.rememberedValue();
        if ((v9_7) || (v10_5 == v1_0.getEmpty())) {
            com.yunke.helper.compose.components.MediaPicker v2_2 = new com.yunke.helper.compose.components.MediaPicker(v0_7, v4_7, v5_0, v6_1, v7_0);
            p11.updateRememberedValue(v2_2);
            v10_5 = v2_2;
        }
        p11.endReplaceableGroup();
        com.yunke.helper.compose.components.MediaPicker v10_6 = ((com.yunke.helper.compose.components.MediaPicker) v10_5);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        p11.endReplaceableGroup();
        return v10_6;
    }

    private static final void rememberMediaPicker$dispatch(androidx.compose.runtime.MutableState p2, kotlin.jvm.functions.Function2 p3, kotlin.jvm.functions.Function1 p4, android.net.Uri p5)
    {
        com.yunke.helper.compose.components.MediaKind v0_1 = ((com.yunke.helper.compose.components.MediaKind) p2.getValue());
        p2.setValue(0);
        if (v0_1 != null) {
            if (p5 == null) {
                p4.invoke(v0_1);
                return;
            } else {
                p3.invoke(p5, v0_1);
                return;
            }
        } else {
            return;
        }
    }
}
