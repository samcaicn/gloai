package com.google.android.material.a;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ImageMatrixProperty.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f extends Property<ImageView, Matrix> {
    private final Matrix a;

    @Override // android.util.Property
    public /* synthetic */ Matrix get(ImageView imageView) {
        return a((ImageView) ZeusTransformUtils.preCheckCast(imageView, ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // android.util.Property
    public /* synthetic */ void set(ImageView imageView, Matrix matrix) {
        a((ImageView) ZeusTransformUtils.preCheckCast(imageView, ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Matrix) ZeusTransformUtils.preCheckCast(matrix, Matrix.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public f() {
        super(Matrix.class, "imageMatrixProperty");
        this.a = new Matrix();
    }

    public void a(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }

    public Matrix a(ImageView imageView) {
        this.a.set(imageView.getImageMatrix());
        return this.a;
    }
}
