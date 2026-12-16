package com.bytedance.android.livesdk.chatroom.model;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import com.bytedance.android.live.base.model.ImageModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ParseSpannableResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class aj {
    private Spannable a = new SpannableString("");
    private List<a> b = new ArrayList();

    public Spannable a() {
        return this.a;
    }

    public void a(Spannable spannable) {
        this.a = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
    }

    public List<a> b() {
        return this.b;
    }

    public void a(a aVar) {
        this.b.add(aVar);
    }

    /* compiled from: ParseSpannableResult.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        public int a;
        public ImageModel b;
        public ImageSpan c;

        public a(int i, ImageModel imageModel) {
            this.a = i;
            this.b = imageModel;
        }

        public ImageSpan a() {
            return this.c;
        }

        public void a(ImageSpan imageSpan) {
            this.c = imageSpan;
        }
    }
}
