package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.FrameMetricsAggregator;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.activity.GeneratePluginActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import org.json.JSONObject;

/* compiled from: OcrTakePhotoMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class aq extends com.bytedance.ies.web.jsbridge2.e<a, JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    private Fragment f2887a;

    /* renamed from: b, reason: collision with root package name */
    private IHostOCRApiProxy f2888b;

    /* renamed from: c, reason: collision with root package name */
    private a f2889c;

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public aq(Fragment fragment) {
        this.f2887a = fragment;
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        IHostOCRApiProxy iHostOCRApiProxy = (IHostOCRApiProxy) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostOCRApiProxy.class), IHostOCRApiProxy.class, "com.byted.broadcast.lite");
        this.f2888b = iHostOCRApiProxy;
        if (iHostOCRApiProxy == null) {
            finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, "ocr service proxy is unavaliable"));
            return;
        }
        this.f2889c = aVar;
        GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2887a.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        int i = aVar.f2890a;
        if (i != 0) {
            if (i == 1) {
                com.bytedance.android.live.core.utils.d.a(generatePluginActivity, this.f2887a, 512);
                return;
            } else {
                finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, "input param error"));
                return;
            }
        }
        Intent takeOCRPhotoIntent = this.f2888b.getTakeOCRPhotoIntent(generatePluginActivity, aVar.f2891b);
        if (takeOCRPhotoIntent == null) {
            finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, "ocr plugin not ready"));
        }
        ZeusTransformUtils.startActivityForResult(this.f2887a, takeOCRPhotoIntent, FrameMetricsAggregator.EVERY_DURATION, "com.byted.broadcast.lite");
    }

    public void a(int i, int i2, Intent intent) {
        IHostOCRApiProxy iHostOCRApiProxy = this.f2888b;
        if (iHostOCRApiProxy == null || this.f2889c == null) {
            finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, "ocr service proxy is unavaliable"));
            return;
        }
        if (i == 511) {
            if (i2 == -1) {
                finishWithResult(iHostOCRApiProxy.convertOCRData((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2887a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0, this.f2889c.f2891b, this.f2889c.f2892c, this.f2889c.d));
                return;
            } else {
                finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(1, ""));
                return;
            }
        }
        if (i == 512) {
            if (i2 != -1 || intent == null || intent.getData() == null) {
                finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(1, "action canceled"));
                return;
            }
            GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2887a.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (generatePluginActivity == null) {
                finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, "ocr service proxy is unavaliable"));
                return;
            }
            Uri data = intent.getData();
            String a2 = com.bytedance.android.live.core.utils.d.a((Context) generatePluginActivity, data);
            if (StringUtils.isEmpty(a2)) {
                UIUtils.displayToastWithIcon(generatePluginActivity, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_photo_error_no_photo, "string", "ttlive_photo_error_no_photo"));
                finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, "ocr service proxy is unavaliable"));
            } else if (!new File(a2).exists()) {
                UIUtils.displayToastWithIcon(generatePluginActivity, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_photo_error_no_photo, "string", "ttlive_photo_error_no_photo"));
                finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, "ocr service proxy is unavaliable"));
            } else {
                if ("file".equals(data.getScheme())) {
                    data = com.bytedance.android.live.core.utils.d.a((Context) generatePluginActivity, a2);
                }
                this.f2888b.keepUriPhoto((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2887a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.f2889c.f2891b, data);
                finishWithResult(this.f2888b.convertOCRData((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2887a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0, this.f2889c.f2891b, this.f2889c.f2892c, this.f2889c.d));
            }
        }
    }

    public void onTerminate() {
        this.f2888b = null;
        this.f2889c = null;
        this.f2887a = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OcrTakePhotoMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("action_type")
        public int f2890a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("type")
        public String f2891b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("max_side")
        public int f2892c;

        @SerializedName("compress")
        public int d;

        a() {
        }
    }
}
