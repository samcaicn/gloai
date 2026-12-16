package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatDialog;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.widget.crop.PinchImageView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: FullScreenImageViewDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d extends AppCompatDialog {
    private PinchImageView a;
    private Bitmap b;
    private a c;

    /* compiled from: FullScreenImageViewDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a();

        void b();
    }

    static /* synthetic */ a a(d dVar, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        dVar.c = aVar2;
        return aVar2;
    }

    public d(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.style.ttlive_FullScreenBlackDialog, "style", "ttlive_FullScreenBlackDialog"));
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_fullscreen_image_view_dialog, "layout", "ttlive_fullscreen_image_view_dialog"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), RelativeLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        PinchImageView pinchImageView = (PinchImageView) ZeusTransformUtils.preCheckCast(relativeLayout.findViewById(ZeusTransformUtils.mapRes(R.id.pinch_image_view, "id", "pinch_image_view")), PinchImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = pinchImageView;
        pinchImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.widget.-$$Lambda$d$0kT3BDtFYsJYXxbdWEm2VgBVavg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.this.a(view);
            }
        });
        Bitmap bitmap = this.b;
        if (bitmap != null) {
            this.a.setImageBitmap(bitmap);
            this.b = null;
        }
        setContentView(relativeLayout);
        a aVar = this.c;
        if (aVar != null) {
            aVar.a();
            this.c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        dismiss();
    }

    public void a(String str, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        final com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a2 = com.facebook.imagepipeline.core.l.a().j().a(com.facebook.imagepipeline.k.c.a(Uri.parse(str)).s(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a2.a(new com.facebook.imagepipeline.d.b(this, aVar2) { // from class: com.bytedance.android.livesdk.widget.d.1
            final /* synthetic */ a a;
            final /* synthetic */ d b;

            {
                a aVar3 = (a) ZeusTransformUtils.wrapperContextForParams(aVar2, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = aVar3;
            }

            @Override // com.facebook.imagepipeline.d.b
            public void onNewResultImpl(@Nullable Bitmap bitmap) {
                if (bitmap == null || bitmap.isRecycled()) {
                    return;
                }
                if (this.b.a == null) {
                    this.b.b = bitmap;
                    d.a(this.b, this.a);
                    return;
                }
                this.b.a.setImageBitmap(bitmap);
                this.b.b = null;
                a aVar3 = this.a;
                if (aVar3 != null) {
                    aVar3.a();
                }
            }

            @Override // com.facebook.b.b
            public void onFailureImpl(com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar) {
                ((com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h();
                Toast makeText = Toast.makeText((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.string.ttlive_preview_image_load_failed, "string", "ttlive_preview_image_load_failed"), 0);
                makeText.setGravity(17, 0, 0);
                makeText.show();
                a aVar3 = this.a;
                if (aVar3 != null) {
                    aVar3.b();
                }
                this.b.dismiss();
            }
        }, com.facebook.common.b.i.b());
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.livesdk.widget.-$$Lambda$d$kfOUl1g9ccbR7EQE-NPQHNqm6D0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                d.this.a(a2, dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.facebook.b.c cVar, DialogInterface dialogInterface) {
        com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar2.b()) {
            return;
        }
        cVar2.h();
        this.c = null;
    }

    public void onBackPressed() {
        dismiss();
    }
}
