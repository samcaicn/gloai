package com.bytedance.android.livesdk.widget.crop;

import a.h;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.widget.crop.SwitchModeFrameLayout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.BitmapUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.ranges.RangesKt;

/* compiled from: CropFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 @2\u00020\u0001:\u0002@AB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0002J(\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020!H\u0002J*\u0010)\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u00110*2\b\u0010+\u001a\u0004\u0018\u00010\u000b2\b\u0010,\u001a\u0004\u0018\u00010!H\u0002J\b\u0010-\u001a\u00020#H\u0002J\u0012\u0010.\u001a\u00020#2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0012\u00101\u001a\u00020#2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u0012\u00104\u001a\u00020#2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J&\u00105\u001a\u0004\u0018\u00010\u00182\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u0001092\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u0010:\u001a\u00020#H\u0002J \u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020\u001dH\u0002J\u0016\u0010?\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u00110*H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/bytedance/android/livesdk/widget/crop/CropFragment;", "Landroidx/fragment/app/DialogFragment;", "()V", "cropCallback", "Lcom/bytedance/android/livesdk/widget/crop/CropFragment$OnCoverCropCallback;", "isOval", "", "mCancel", "Landroid/widget/TextView;", "mConfirm", "mCoverImage", "Lcom/bytedance/android/livesdk/widget/crop/PinchImageView;", "mCoverWindow", "Lcom/bytedance/android/livesdk/widget/crop/PreviewBoxView;", "mCropContainer", "Lcom/bytedance/android/livesdk/widget/crop/SwitchModeFrameLayout;", "mMinCropHeight", "", "mMinCropWidth", "mRectMargin", "mRectRatio", "", "mReturnFlag", "mRootView", "Landroid/view/View;", "mTitleText", "mWindowRect", "Landroid/graphics/Rect;", "originPath", "", "originUri", "Landroid/net/Uri;", "originalBitmap", "Landroid/graphics/Bitmap;", "bindViewById", "", "checkImageConsistence", "sourceBitmap", "xOffset", "yOffset", "croppedBitmap", "getCropBitmap", "Lkotlin/Pair;", "unsafeview", "unsafebitmap", "initView", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "reset", "saveBitmapToSD", "bitmap", "dirPath", "name", "saveToFile", "Companion", "OnCoverCropCallback", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.widget.crop.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class CropFragment extends DialogFragment {
    public static final a a = new a(null);
    private b b;
    private SwitchModeFrameLayout c;
    private PinchImageView d;
    private PreviewBoxView e;
    private TextView f;
    private TextView g;
    private View h;
    private TextView i;
    private boolean j;
    private Bitmap k;
    private Rect l;
    private Uri m;
    private boolean o;
    private int s;
    private HashMap t;
    private String n = "original_url";
    private int p = 750;
    private int q = 750;
    private float r = 1.0f;

    /* compiled from: CropFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/widget/crop/CropFragment$OnCoverCropCallback;", "", "onCropCancel", "", "returnFlag", "", "onCropComplete", "file", "Ljava/io/File;", "onCropError", "throwable", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.crop.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(File file);

        void a(Throwable th);

        void a(boolean z);
    }

    public void a() {
        HashMap hashMap = this.t;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    public static final /* synthetic */ void a(CropFragment cropFragment, b bVar) {
        cropFragment.b = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: CropFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JT\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/widget/crop/CropFragment$Companion;", "", "()V", "BITMAP_SIZE", "", "CROP_MIN_SIZE", "DELAY_MILLS", "", "EXTRA_ORIGINAL_URL", "", "FULL_QUALITY", "TAG", "gotoCrop", "", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "originUri", "Landroid/net/Uri;", "originalUrl", "isOval", "", "rectRatio", "", "rectMargin", "minImageWidth", "minImageHeight", "callback", "Lcom/bytedance/android/livesdk/widget/crop/CropFragment$OnCoverCropCallback;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.crop.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(FragmentManager fragmentManager, Uri uri, String str, boolean z, float f, int i, int i2, int i3, b bVar) {
            b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(fragmentManager, "fragmentManager");
            l.d(bVar2, "callback");
            CropFragment cropFragment = new CropFragment();
            cropFragment.m = uri;
            if (str == null) {
                str = "";
            }
            cropFragment.n = str;
            cropFragment.o = z;
            cropFragment.r = f;
            cropFragment.s = i;
            cropFragment.p = i2;
            cropFragment.q = i3;
            CropFragment.a(cropFragment, bVar2);
            cropFragment.show(fragmentManager, "CropFragment");
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_full_screen_dialog, "style", "ttlive_full_screen_dialog"));
        setCancelable(false);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        Window window;
        Window window2;
        Window window3;
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null && (window3 = dialog.getWindow()) != null) {
            window3.setLayout(-1, -1);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
                window2.addFlags(Integer.MIN_VALUE);
            }
            Dialog dialog3 = getDialog();
            if (dialog3 == null || (window = dialog3.getWindow()) == null) {
                return;
            }
            window.setStatusBarColor(0);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        this.h = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_cover_crop, "layout", "ttlive_cover_crop"), container, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b();
        c();
        return this.h;
    }

    private final void b() {
        View view = this.h;
        if (view != null) {
            this.c = (SwitchModeFrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.crop_container, "id", "crop_container")), SwitchModeFrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.d = (PinchImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_iv_cover, "id", "ttlive_iv_cover")), PinchImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.e = (PreviewBoxView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_iv_cover_window, "id", "ttlive_iv_cover_window")), PreviewBoxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.i = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_title_bar, "id", "tv_title_bar")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.f = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_cancel, "id", "tv_cancel")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.g = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_confirm, "id", "tv_confirm")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    private final void c() {
        if (this.m != null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(requireContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(context, "requireContext()");
            Bitmap decodeBitmap = BitmapUtils.decodeBitmap(context.getContentResolver(), this.m, 2000, 2000);
            if (decodeBitmap == null) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_action_error, "string", "ttlive_live_profile_action_error"));
                dismiss();
                return;
            }
            this.k = BitmapUtils.rotateBitmap(decodeBitmap, com.bytedance.android.live.core.utils.d.a(decodeBitmap));
        } else {
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.n, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_photo_error_no_photo, "string", "ttlive_photo_error_no_photo"));
                dismiss();
                return;
            }
            Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(this.n, 2000, 2000);
            if (bitmapFromSD == null) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_action_error, "string", "ttlive_live_profile_action_error"));
                dismiss();
                return;
            }
            this.k = BitmapUtils.rotateBitmap(bitmapFromSD, BitmapUtils.readPictureDegree(this.n));
        }
        PinchImageView pinchImageView = this.d;
        if (pinchImageView != null) {
            pinchImageView.setImageBitmap(this.k);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("original bitmap byteCount:");
        Bitmap bitmap = this.k;
        sb.append(bitmap != null ? Integer.valueOf(bitmap.getByteCount()) : null);
        com.bytedance.android.live.core.b_.a.c("CropFragment", sb.toString());
        PreviewBoxView previewBoxView = this.e;
        if (previewBoxView != null) {
            previewBoxView.addOnLayoutChangeListener((View.OnLayoutChangeListener) ZeusTransformUtils.preCheckCast(new c(), View.OnLayoutChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        SwitchModeFrameLayout switchModeFrameLayout = this.c;
        if (switchModeFrameLayout != null) {
            switchModeFrameLayout.setIntercepter((SwitchModeFrameLayout.b) ZeusTransformUtils.preCheckCast(new d(), SwitchModeFrameLayout.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (this.p == 0) {
            this.p = 250;
        }
        if (this.q == 0) {
            this.q = 250;
        }
        TextView textView = this.i;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("封面最小尺寸要求为" + this.p + " x " + this.q, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        PreviewBoxView previewBoxView2 = this.e;
        if (previewBoxView2 != null) {
            previewBoxView2.a(this.o ? 1 : 0);
            previewBoxView2.a(this.r);
            previewBoxView2.b(this.s);
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        TextView textView3 = this.g;
        if (textView3 != null) {
            textView3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        PreviewBoxView previewBoxView3 = this.e;
        if (previewBoxView3 != null) {
            previewBoxView3.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new g(previewBoxView3), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CropFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\n¢\u0006\u0002\b\u000e"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "<anonymous parameter 2>", "<anonymous parameter 3>", "<anonymous parameter 4>", "<anonymous parameter 5>", "<anonymous parameter 6>", "<anonymous parameter 7>", "<anonymous parameter 8>", "onLayoutChange"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.crop.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements View.OnLayoutChangeListener {
        c() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (CropFragment.this.l == null) {
                CropFragment cropFragment = CropFragment.this;
                PreviewBoxView previewBoxView = cropFragment.e;
                cropFragment.l = previewBoxView != null ? previewBoxView.getVisibleRect() : null;
                PinchImageView pinchImageView = CropFragment.this.d;
                if (pinchImageView != null) {
                    pinchImageView.setDisplayWindowRect(CropFragment.this.l);
                }
            }
        }
    }

    /* compiled from: CropFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/widget/crop/CropFragment$initView$2", "Lcom/bytedance/android/livesdk/widget/crop/SwitchModeFrameLayout$SimpleTouchEventIntercepter;", "onInterceptTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.crop.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends SwitchModeFrameLayout.a {
        d() {
        }

        @Override // com.bytedance.android.livesdk.widget.crop.SwitchModeFrameLayout.a, com.bytedance.android.livesdk.widget.crop.SwitchModeFrameLayout.b
        public void a(MotionEvent motionEvent) {
            if (motionEvent != null && motionEvent.getAction() == 0) {
                PreviewBoxView previewBoxView = CropFragment.this.e;
                if (previewBoxView != null) {
                    previewBoxView.b();
                    return;
                }
                return;
            }
            if (motionEvent == null || motionEvent.getAction() != 1) {
                return;
            }
            if (CropFragment.this.l == null) {
                CropFragment cropFragment = CropFragment.this;
                PreviewBoxView previewBoxView2 = cropFragment.e;
                cropFragment.l = previewBoxView2 != null ? previewBoxView2.getVisibleRect() : null;
            }
            PreviewBoxView previewBoxView3 = CropFragment.this.e;
            if (previewBoxView3 != null) {
                previewBoxView3.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CropFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.crop.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PinchImageView pinchImageView = CropFragment.this.d;
            if (pinchImageView == null || pinchImageView.getPinchMode() != 0) {
                return;
            }
            CropFragment.this.dismiss();
            b bVar = CropFragment.this.b;
            if (bVar != null) {
                bVar.a(CropFragment.this.j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CropFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.crop.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PinchImageView pinchImageView = CropFragment.this.d;
            if (pinchImageView == null || pinchImageView.getPinchMode() != 0) {
                return;
            }
            h.a((Callable) ZeusTransformUtils.preCheckCast(new Callable<n<? extends String, ? extends Integer>>() { // from class: com.bytedance.android.livesdk.widget.crop.a.f.1
                @Override // java.util.concurrent.Callable
                public final n<? extends String, ? extends Integer> call() {
                    return CropFragment.this.d();
                }
            }, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((a.f) ZeusTransformUtils.preCheckCast(new a.f<n<? extends String, ? extends Integer>, Void>() { // from class: com.bytedance.android.livesdk.widget.crop.a.f.2
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Void a(h<n<String, Integer>> hVar) {
                    l.b(hVar, "task");
                    if (hVar.b()) {
                        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(((n) ZeusTransformUtils.preCheckCast(hVar.e(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (!(charSequence == null || charSequence.length() == 0)) {
                            b bVar = CropFragment.this.b;
                            if (bVar != null) {
                                bVar.a(new File((String) ZeusTransformUtils.preCheckCast(((n) ZeusTransformUtils.preCheckCast(hVar.e(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                            }
                            CropFragment.this.dismiss();
                            return null;
                        }
                    }
                    if (hVar.b()) {
                        au.a(((Number) ZeusTransformUtils.preCheckCast(((n) ZeusTransformUtils.preCheckCast(hVar.e(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                    } else {
                        com.bytedance.android.live.core.b_.a.e("CropFragment", "saveToFile task failed");
                    }
                    Exception exc = new Exception("saveToFile task failed,task complete status:" + hVar.b());
                    b bVar2 = CropFragment.this.b;
                    if (bVar2 == null) {
                        return null;
                    }
                    bVar2.a((Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return null;
                }
            }, a.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), h.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CropFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.crop.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements Runnable {
        final /* synthetic */ PreviewBoxView a;

        g(PreviewBoxView previewBoxView) {
            this.a = previewBoxView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.a();
        }
    }

    private final n<Bitmap, Integer> a(PinchImageView pinchImageView, Bitmap bitmap) {
        if (pinchImageView != null && bitmap != null) {
            RectF a2 = pinchImageView.a((RectF) null);
            if (this.l == null) {
                com.bytedance.android.live.core.b_.a.b("CropFragment", "getCropBitmap mWindowRect is null");
            }
            if (this.l == null) {
                return new n<>(bitmap, Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_live_backtrack_dialog_retry, "string", "ttlive_live_backtrack_dialog_retry")));
            }
            float width = bitmap.getWidth() / a2.width();
            float height = bitmap.getHeight() / a2.height();
            int coerceAtLeast = RangesKt.coerceAtLeast((int) ((r1.left - a2.left) * width), 0);
            int coerceAtLeast2 = RangesKt.coerceAtLeast((int) ((r1.top - a2.top) * height), 0);
            int coerceAtMost = RangesKt.coerceAtMost((int) (r1.width() * width), bitmap.getWidth() - coerceAtLeast);
            int coerceAtMost2 = RangesKt.coerceAtMost((int) (r1.height() * height), bitmap.getHeight() - coerceAtLeast2);
            if (coerceAtMost < this.p || coerceAtMost2 < this.q) {
                if (coerceAtLeast == 0 || coerceAtLeast2 == 0) {
                    com.bytedance.android.live.core.b_.a.c("CropFragment", "crop image too small :minWidth=" + this.p + ",minHeight=" + this.q + ",w=" + coerceAtMost + ",h=" + coerceAtMost2);
                    this.j = true;
                    return new n<>((Object) null, Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_picture_too_total_small, "string", "ttlive_picture_too_total_small")));
                }
                com.bytedance.android.live.core.b_.a.c("CropFragment", "whole image too small w=" + coerceAtMost + ",h=" + coerceAtMost2);
                return new n<>((Object) null, Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_picture_too_small_retry, "string", "ttlive_picture_too_small_retry")));
            }
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, coerceAtLeast, coerceAtLeast2, coerceAtMost, coerceAtMost2);
            if (createBitmap != null && a(bitmap, coerceAtLeast, coerceAtLeast2, createBitmap)) {
                com.bytedance.android.live.core.b_.a.c("CropFragment", "crop is successful " + width + ' ' + height + ' ' + coerceAtLeast + ' ' + coerceAtLeast2 + ' ' + coerceAtMost + ' ' + coerceAtMost2 + ",croppedBitmap byteCount:" + createBitmap.getByteCount());
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(coerceAtLeast);
                sb.append(' ');
                sb.append(coerceAtLeast2);
                sb.append(' ');
                sb.append(coerceAtMost);
                sb.append(' ');
                sb.append(coerceAtMost2);
                sb.append(' ');
                sb.append(bitmap.getWidth());
                sb.append(' ');
                sb.append(bitmap.getHeight());
                sb.append(' ');
                sb.append(bitmap.getConfig());
                com.bytedance.android.live.core.b_.a.e("CropFragment", sb.toString());
            }
            return new n<>(createBitmap, Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_live_backtrack_dialog_retry, "string", "ttlive_live_backtrack_dialog_retry")));
        }
        return new n<>((Object) null, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n<String, Integer> d() {
        File file = new File(com.bytedance.android.live.core.utils.d.b((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "head"), "liveCoverCrop.png_" + System.currentTimeMillis());
        n<Bitmap, Integer> a2 = a(this.d, this.k);
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(a2.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bitmap == null) {
            return new n<>((Object) null, a2.b());
        }
        String parent = file.getParent();
        l.b(parent, "file.parent");
        String name = file.getName();
        l.b(name, "file.name");
        boolean a3 = a(bitmap, parent, name);
        StringBuilder sb = new StringBuilder();
        sb.append("saveToFile:");
        sb.append(a3 ? file.getAbsolutePath() : "null");
        com.bytedance.android.live.core.b_.a.b("CropFragment", sb.toString());
        com.bytedance.android.live.core.b_.a.b("CropFragment", "saveBitmapToSD status: " + a3 + ' ' + file.length());
        return new n<>(a3 ? file.getAbsolutePath() : null, Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_picture_common_failed, "string", "ttlive_picture_common_failed")));
    }

    private final void e() {
        this.l = (Rect) ZeusTransformUtils.preCheckCast((Object) null, Rect.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        PinchImageView pinchImageView = this.d;
        if (pinchImageView != null) {
            pinchImageView.a();
        }
    }

    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        e();
    }

    private final boolean a(Bitmap bitmap, int i, int i2, Bitmap bitmap2) {
        int coerceAtMost = RangesKt.coerceAtMost(bitmap2.getWidth(), bitmap.getWidth() - i);
        int coerceAtMost2 = RangesKt.coerceAtMost(bitmap2.getHeight(), bitmap.getHeight() - i2);
        for (int i3 = 0; i3 < coerceAtMost; i3++) {
            for (int coerceAtLeast = RangesKt.coerceAtLeast(coerceAtMost2 - 10, 0); coerceAtLeast < coerceAtMost2; coerceAtLeast++) {
                try {
                } catch (IllegalArgumentException e2) {
                    com.bytedance.android.live.core.b_.a.b("CropFragment", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } catch (IllegalStateException e3) {
                    com.bytedance.android.live.core.b_.a.b("CropFragment", (Throwable) ZeusTransformUtils.preCheckCast(e3, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                if (bitmap.getPixel(i + i3, i2 + coerceAtLeast) != bitmap2.getPixel(i3, coerceAtLeast)) {
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean a(Bitmap bitmap, String str, String str2) {
        if (!l.a("mounted", Environment.getExternalStorageState())) {
            com.bytedance.android.live.core.b_.a.e("CropFragment", "saveBitmapToSD failed ,not mounted");
            return false;
        }
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            com.bytedance.android.live.core.b_.a.e("CropFragment", "saveBitmapToSD failed ,mkdirs fails");
            return false;
        }
        File file2 = new File(file.getPath() + "/" + str2);
        try {
            if (!file2.exists() && !file2.createNewFile()) {
                com.bytedance.android.live.core.b_.a.e("CropFragment", "saveBitmapToSD failed ,createNewFile fails");
                return false;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                try {
                    boolean compress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, (OutputStream) ZeusTransformUtils.preCheckCast(fileOutputStream, OutputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    if (!compress) {
                        com.bytedance.android.live.core.b_.a.e("CropFragment", "saveBitmapToSD failed ,compress fails");
                    }
                    fileOutputStream.flush();
                    try {
                        fileOutputStream.close();
                        bitmap.recycle();
                    } catch (Exception e2) {
                        com.bytedance.android.live.core.b_.a.b("CropFragment", "saveBitmapToSD failed(catch3)", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                    return compress;
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                        bitmap.recycle();
                    } catch (Exception e3) {
                        com.bytedance.android.live.core.b_.a.b("CropFragment", "saveBitmapToSD failed(catch3)", (Throwable) ZeusTransformUtils.preCheckCast(e3, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                    throw th;
                }
            } catch (Exception e4) {
                com.bytedance.android.live.core.b_.a.b("CropFragment", "saveBitmapToSD failed(catch2)", (Throwable) ZeusTransformUtils.preCheckCast(e4, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                try {
                    fileOutputStream.close();
                    bitmap.recycle();
                } catch (Exception e5) {
                    com.bytedance.android.live.core.b_.a.b("CropFragment", "saveBitmapToSD failed(catch3)", (Throwable) ZeusTransformUtils.preCheckCast(e5, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                return false;
            }
        } catch (Exception e6) {
            com.bytedance.android.live.core.b_.a.b("CropFragment", "saveBitmapToSD failed(catch1)", (Throwable) ZeusTransformUtils.preCheckCast(e6, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return false;
        }
    }
}
