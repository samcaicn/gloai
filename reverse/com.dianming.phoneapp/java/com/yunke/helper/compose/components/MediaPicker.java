package com.yunke.helper.compose.components;
public final class MediaPicker {
    public static final int f = 8;
    private final androidx.activity.result.ActivityResultLauncher a;
    private final androidx.activity.result.ActivityResultLauncher b;
    private final androidx.activity.result.ActivityResultLauncher c;
    private final androidx.compose.runtime.MutableState d;
    private final boolean e;

    static MediaPicker()
    {
        return;
    }

    public MediaPicker(androidx.activity.result.ActivityResultLauncher p2, androidx.activity.result.ActivityResultLauncher p3, androidx.activity.result.ActivityResultLauncher p4, androidx.compose.runtime.MutableState p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "photoPickerLauncher");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "getContentLauncher");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "fileLauncher");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "pendingKind");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public final varargs void a(String[] p3)
    {
        String[] v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mimes");
        this.d.setValue(com.yunke.helper.compose.components.MediaKind.c);
        if (p3.length != 0) {
            v3_1 = ((String[]) java.util.Arrays.copyOf(p3, p3.length));
        } else {
            v3_1 = new String[1];
            v3_1[0] = "*/*";
        }
        this.c.launch(v3_1);
        return;
    }

    public final void b()
    {
        this.d.setValue(com.yunke.helper.compose.components.MediaKind.a);
        if (!this.e) {
            this.b.launch("image/*");
            return;
        } else {
            this.a.launch(androidx.activity.result.PickVisualMediaRequestKt.PickVisualMediaRequest(androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageOnly.INSTANCE));
            return;
        }
    }

    public final void c()
    {
        this.d.setValue(com.yunke.helper.compose.components.MediaKind.b);
        if (!this.e) {
            this.b.launch("video/*");
            return;
        } else {
            this.a.launch(androidx.activity.result.PickVisualMediaRequestKt.PickVisualMediaRequest(androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VideoOnly.INSTANCE));
            return;
        }
    }
}
