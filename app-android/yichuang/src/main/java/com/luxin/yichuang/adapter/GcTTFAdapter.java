package com.luxin.yichuang.adapter;

import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GcTTFAdapter extends BaseRecyclerAdapter<String> {
    public String a;

    public GcTTFAdapter(@Nullable List<String> list) {
        super(R.layout.item_gc_ttf, list);
        this.a = "默认字体";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        if (r6.equals("仓耳渔阳体") == false) goto L7;
     */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder r5, java.lang.String r6) {
        /*
            r4 = this;
            r0 = 2131362244(0x7f0a01c4, float:1.8344263E38)
            android.view.View r0 = r5.getView(r0)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r1 = 2131364680(0x7f0a0b48, float:1.8349204E38)
            android.view.View r1 = r5.getView(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r2 = 2131362614(0x7f0a0336, float:1.8345014E38)
            android.view.View r5 = r5.getView(r2)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r2 = 8
            r1.setVisibility(r2)
            r5.setVisibility(r2)
            java.lang.String r2 = "默认字体"
            boolean r2 = android.text.TextUtils.equals(r6, r2)
            r3 = 0
            if (r2 == 0) goto L32
            r1.setVisibility(r3)
            goto L9f
        L32:
            r5.setVisibility(r3)
            r6.hashCode()
            r1 = -1
            int r2 = r6.hashCode()
            switch(r2) {
                case -1833102124: goto L70;
                case -1682796006: goto L65;
                case 112667056: goto L59;
                case 128369920: goto L4d;
                case 742739046: goto L42;
                default: goto L40;
            }
        L40:
            r3 = -1
            goto L79
        L42:
            java.lang.String r2 = "幼圆字体"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L4b
            goto L40
        L4b:
            r3 = 4
            goto L79
        L4d:
            java.lang.String r2 = "站酷黄油体"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L57
            goto L40
        L57:
            r3 = 3
            goto L79
        L59:
            java.lang.String r2 = "站酷快乐体"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L63
            goto L40
        L63:
            r3 = 2
            goto L79
        L65:
            java.lang.String r2 = "优设标题黑"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L6e
            goto L40
        L6e:
            r3 = 1
            goto L79
        L70:
            java.lang.String r2 = "仓耳渔阳体"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L79
            goto L40
        L79:
            switch(r3) {
                case 0: goto L99;
                case 1: goto L92;
                case 2: goto L8b;
                case 3: goto L84;
                case 4: goto L7d;
                default: goto L7c;
            }
        L7c:
            goto L9f
        L7d:
            r1 = 2131232009(0x7f080509, float:1.8080115E38)
            r5.setImageResource(r1)
            goto L9f
        L84:
            r1 = 2131232010(0x7f08050a, float:1.8080117E38)
            r5.setImageResource(r1)
            goto L9f
        L8b:
            r1 = 2131232011(0x7f08050b, float:1.808012E38)
            r5.setImageResource(r1)
            goto L9f
        L92:
            r1 = 2131232008(0x7f080508, float:1.8080113E38)
            r5.setImageResource(r1)
            goto L9f
        L99:
            r1 = 2131232007(0x7f080507, float:1.8080111E38)
            r5.setImageResource(r1)
        L9f:
            r5 = 2131232638(0x7f08077e, float:1.808139E38)
            r0.setBackgroundResource(r5)
            java.lang.String r5 = r4.a
            boolean r5 = android.text.TextUtils.equals(r6, r5)
            if (r5 == 0) goto Lb3
            r5 = 2131232629(0x7f080775, float:1.8081373E38)
            r0.setBackgroundResource(r5)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.adapter.GcTTFAdapter.convert(com.chad.library.adapter.base.viewholder.BaseViewHolder, java.lang.String):void");
    }

    public String b() {
        return this.a;
    }

    public void c(String str) {
        this.a = str;
        notifyDataSetChanged();
    }
}
