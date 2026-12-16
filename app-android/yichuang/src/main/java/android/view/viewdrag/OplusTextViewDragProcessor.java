package android.view.viewdrag;

import android.content.ClipData;
import android.telephony.OplusTelephonyManager;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.viewdrag.OplusViewDragShadowBuilder;
import android.widget.ITextViewWrapper;
import android.widget.TextView;
import com.oplus.bluetooth.OplusBluetoothClass;
import com.oplus.util.OplusResolverIntentUtil;
import java.util.function.BiConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusTextViewDragProcessor extends OplusViewDragProcessor {
    private static final float DEFAULT_LINE_HEIGHT = 17.43f;
    private static final float DEFAULT_TEXT_SIZE = 12.27f;
    private static final String TAG = "TextViewDragProcessor";

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if ((r5.getDragType() & 1) != 0) goto L10;
     */
    @Override // android.view.viewdrag.OplusViewDragProcessor, android.view.viewdrag.IOplusViewDragProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isSupport(android.view.View r4, android.view.viewdrag.OplusViewDragManager.BaseDragConfig r5) {
        /*
            r3 = this;
            boolean r0 = r3.couldBeTextView(r4)
            if (r0 == 0) goto L15
            boolean r0 = r3.isInvalidId(r4)
            if (r0 != 0) goto L15
            int r0 = r5.getDragType()
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto L15
            goto L16
        L15:
            r1 = 0
        L16:
            r0 = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "For "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r2 = " isSupported "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "TextViewDragProcessor"
            android.util.Log.d(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.viewdrag.OplusTextViewDragProcessor.isSupport(android.view.View, android.view.viewdrag.OplusViewDragManager$BaseDragConfig):boolean");
    }

    @Override // android.view.viewdrag.OplusViewDragProcessor, android.view.viewdrag.IOplusViewDragProcessor
    public void processView(View view, MotionEvent ev, int bitmapConfig, float bitmapScale, BiConsumer<ClipData, View.DragShadowBuilder> dragTask) {
        if (!couldBeTextView(view)) {
            return;
        }
        try {
            CharSequence text = "";
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                text = ((ITextViewWrapper) textView.getWrapper()).getText();
            }
            if (TextUtils.isEmpty(text)) {
                text = view.getViewWrapper().getContentDescription();
            }
            if (!TextUtils.isEmpty(text)) {
                Log.d(TAG, "processView " + view + " text is " + ((Object) text));
                ClipData clipData = ClipData.newPlainText(OplusTelephonyManager.BUNDLE_CONTENT, text);
                int x = (int) ev.getX();
                int y = (int) ev.getY();
                int width = view.getMeasuredWidth();
                int height = view.getMeasuredHeight();
                float density = view.getResources().getDisplayMetrics().density;
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(density * DEFAULT_TEXT_SIZE);
                textPaint.setColor(OplusBluetoothClass.Device.UNKNOWN);
                textPaint.setAntiAlias(true);
                int textRealWidth = (int) textPaint.measureText(text.toString());
                int width2 = Math.min(textRealWidth, width);
                int xOffset = (int) Math.min(width2 * 0.55f, (width2 * 0.5f) + 48);
                int yOffset = (int) Math.min(height * 0.55f, (height * 0.5f) + 48);
                int dragShadowWidth = (int) (width2 * 1.05f);
                try {
                    dragTask.accept(clipData, new OplusViewDragShadowBuilder.Text(view).text(text.toString()).fontSize(DEFAULT_TEXT_SIZE * density).lineHeight(DEFAULT_LINE_HEIGHT * density).scale(1).touch(x, y).layout(x - xOffset, y - yOffset, dragShadowWidth, height));
                    return;
                } catch (Exception e) {
                    e = e;
                    Log.e(TAG, "Failed to processView " + view + " " + e.getMessage());
                    return;
                }
            }
            super.processView(view, ev, bitmapConfig, bitmapScale, dragTask);
        } catch (Exception e2) {
            e = e2;
        }
    }

    private boolean couldBeTextView(View view) {
        String className = view.getClass().getSimpleName();
        return (view instanceof TextView) || className.contains("extView");
    }

    private boolean isInvalidId(View view) {
        if (view == null || view.getContext() == null) {
            return false;
        }
        String packageName = view.getContext().getPackageName();
        return isTaobaoInvalidId(packageName, view) || isXhsInvalidId(packageName, view) || isKuaiShouInvalidId(packageName, view) || isZhihuInvalidId(packageName, view) || isWechatInvalidId(packageName, view) || isDouyinInvalidId(packageName, view);
    }

    private boolean isTaobaoInvalidId(String packageName, View view) {
        if (!"com.taobao.taobao".equals(packageName)) {
            return false;
        }
        try {
            String entryName = view.getContext().getResources().getResourceEntryName(view.getId());
            if (!"tv_chat_text_local".equals(entryName)) {
                if (!"tv_chat_text".equals(entryName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, "isTaobaoValidId " + e.getMessage());
            return true;
        }
    }

    private boolean isXhsInvalidId(String packageName, View view) {
        if (!"com.xingin.xhs".equals(packageName)) {
            return false;
        }
        try {
            String entryName = view.getContext().getResources().getResourceEntryName(view.getId());
            if (!"az1".equals(entryName) && !"ayi".equals(entryName) && !"ga7".equals(entryName) && !"drl".equals(entryName)) {
                if (!"ayq".equals(entryName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, "isXhsInvalidId " + e.getMessage());
            return true;
        }
    }

    private boolean isKuaiShouInvalidId(String packageName, View view) {
        if (!"com.smile.gifmaker".equals(packageName) && !"com.kuaishou.nebula".equals(packageName)) {
            return false;
        }
        try {
            String entryName = view.getContext().getResources().getResourceEntryName(view.getId());
            return !OplusResolverIntentUtil.DEFAULT_APP_MESSAGE.equals(entryName);
        } catch (Exception e) {
            Log.e(TAG, "isKuaiShouInvalidId " + e.getMessage());
            return true;
        }
    }

    private boolean isZhihuInvalidId(String packageName, View view) {
        if (!"com.zhihu.android".equals(packageName)) {
            return false;
        }
        try {
            if (!"SDUIHtmlTextView".equals(view.getClass().getSimpleName()) && !"TextViewSupportEllipsize".equals(view.getClass().getSimpleName())) {
                if (view.getId() == -1) {
                    return true;
                }
                String entryName = view.getContext().getResources().getResourceEntryName(view.getId());
                if (view.getClass().getSimpleName().equals("ZHTextView") && !"title".equals(entryName) && !OplusTelephonyManager.BUNDLE_CONTENT.equals(entryName) && !"digest".equals(entryName)) {
                    if (!"text".equals(entryName)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, "isZhihuInvalidId " + e.getMessage());
            return false;
        }
    }

    private boolean isWechatInvalidId(String packageName, View view) {
        if (!"com.tencent.mm".equals(packageName)) {
            return false;
        }
        try {
            String entryName = view.getContext().getResources().getResourceEntryName(view.getId());
            if (!"bkl".equals(entryName) && !"cut".equals(entryName)) {
                if (!"c6p".equals(entryName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, "isWechatInvalidId " + e.getMessage());
            return true;
        }
    }

    private boolean isDouyinInvalidId(String packageName, View view) {
        if (!"com.ss.android.ugc.aweme".equals(packageName) && !"com.ss.android.ugc.aweme.lite".equals(packageName)) {
            return false;
        }
        try {
            String entryName = view.getContext().getResources().getResourceEntryName(view.getId());
            return !"content_layout".equals(entryName);
        } catch (Exception e) {
            Log.e(TAG, "isDouyinInvalidId " + e.getMessage());
            return true;
        }
    }
}
