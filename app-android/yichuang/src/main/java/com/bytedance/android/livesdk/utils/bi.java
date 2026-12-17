package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: RichTextUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class bi {
    public static boolean a(ViewGroup viewGroup, List<FirstChargeCheck.FirstChargeCheckExtra.RichTextModel> list, final int i, String str, int i2) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (viewGroup == null || list2 == null || list2.isEmpty()) {
            return false;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            FirstChargeCheck.FirstChargeCheckExtra.RichTextModel richTextModel = (FirstChargeCheck.FirstChargeCheckExtra.RichTextModel) ZeusTransformUtils.preCheckCast(it.next(), FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (richTextModel != null) {
                if (TextUtils.equals(richTextModel.getType(), FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.IMG_MODEL)) {
                    final ImageView a = a();
                    viewGroup.addView(a);
                    com.bytedance.android.livesdk.chatroom.utils.l.a(a, richTextModel.getImg(), new z.a() { // from class: com.bytedance.android.livesdk.utils.bi.1
                        public void a(ImageModel imageModel) {
                        }

                        public void a(ImageModel imageModel, Exception exc) {
                        }

                        public void a(ImageModel imageModel, int i3, int i4, boolean z) {
                            ViewGroup.LayoutParams layoutParams = a.getLayoutParams();
                            layoutParams.height = i;
                            layoutParams.width = (int) (((i3 * 1.0f) / i4) * i);
                            a.setLayoutParams(layoutParams);
                        }
                    });
                } else if (TextUtils.equals(richTextModel.getType(), FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL)) {
                    viewGroup.addView(a(richTextModel.getText(), str, i2, 0));
                } else if (TextUtils.equals(richTextModel.getType(), FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.RICH_TEXT_MODEL)) {
                    viewGroup.addView(a(richTextModel.getText(), richTextModel.getFontColor(), (int) richTextModel.getFontSize(), richTextModel.getWeight()));
                }
            }
        }
        return viewGroup.getChildCount() > 0;
    }

    private static TextView a(String str, String str2, int i, int i2) {
        if (i <= 0) {
            i = 13;
        }
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        textView.setText(str);
        textView.setTextColor(com.bytedance.android.live.core.utils.an.a(str2, -1));
        textView.setTextSize(1, i);
        if (i2 >= 700) {
            textView.setTypeface(null, 1);
        } else {
            textView.setTypeface(null, 0);
        }
        return textView;
    }

    private static ImageView a() {
        return new ImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
